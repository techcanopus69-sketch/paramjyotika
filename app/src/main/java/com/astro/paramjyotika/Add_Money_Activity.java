package com.astro.paramjyotika;

import static android.content.ContentValues.TAG;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Recharge_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Recharge_Modal;
//import com.phonepe.intent.sdk.api.B2BPGRequest;
//import com.phonepe.intent.sdk.api.B2BPGRequestBuilder;
//import com.phonepe.intent.sdk.api.PhonePe;
//import com.phonepe.intent.sdk.api.PhonePeInitException;
//import com.phonepe.intent.sdk.api.models.PhonePeEnvironment;
import com.google.android.material.snackbar.Snackbar;
import com.razorpay.Checkout;
import com.razorpay.PaymentData;
import com.razorpay.PaymentResultListener;
import com.razorpay.PaymentResultWithDataListener;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Add_Money_Activity extends AppCompatActivity implements PaymentResultListener {

    RecyclerView recharge_recycler;

    ArrayList<Recharge_Modal> recharge_modals;

    ImageView notify_btn;

    EditText rec_amt;

    TextView rec_btn;

    ImageView back_btn;

    String get_amt = ""; // Replace this with actual input retrieval logic
    int check_amt = 0;

    String amountString;

    double new_amt;

    private static final String SALT_KEY = "7605579e-2ca7-45b1-91e2-47a6a6165603";
    private static final String YOUR_MERCHANT_ID = "M1Q4BBAJED57";
    String merchantTransactionId;

    String apiEndPoint = "/pg/v1/pay";

    double tot_amt;

    Checkout checkout;

    String user_id;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_money);

        recharge_recycler = findViewById(R.id.recharge_recycler);
        rec_amt = findViewById(R.id.rec_amt);
        rec_btn = findViewById(R.id.rec_btn);
        back_btn = findViewById(R.id.back_btn);

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        Checkout.preload(getApplicationContext());

//         checkout = new Checkout();
//        checkout.setKeyID("rzp_test_cvSGQW4V0eIXv9");


        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        rec_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                get_amt = rec_amt.getText().toString().trim();

                if (get_amt.isEmpty()) {
                    Toast.makeText(Add_Money_Activity.this, "Please Enter Amount", Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        check_amt = Integer.parseInt(get_amt);
                        if (check_amt < 10) {
                            Toast.makeText(Add_Money_Activity.this, "Minimum Amount : ₹ 10", Toast.LENGTH_SHORT).show();
                        } else {
                            merchantTransactionId = String.valueOf(System.currentTimeMillis());
                            calculateGST(get_amt);
                        }
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        Recharge_data();

    }

    void Recharge_data(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        recharge_modals = new ArrayList<>();

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String get_amt = object.getString("amount");
                            String get_offer = object.getString("offerType");
                            String get_off_amt = object.getString("offerAmount");
                            String id = object.getString("id");
                            String getPopular = object.getString("popular");

                            Recharge_Modal modal = new Recharge_Modal();
                            modal.setId(id);
                            modal.setRecharge_amt(get_amt);
                            modal.setOffer_amt(get_off_amt);
                            modal.setOffer_type(get_offer);
                            modal.setPopular(getPopular);

                            recharge_modals.add(modal);

                        }

                        recharge_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),3));

                        Recharge_Adapter adapter = new Recharge_Adapter(recharge_modals, getApplicationContext(), new Recharge_Adapter.R_Click() {
                            @Override
                            public void recharge(String recharge_amt) {
                                merchantTransactionId = String.valueOf(System.currentTimeMillis());
                                calculateGST(recharge_amt);
                            }
                        });
                        recharge_recycler.setAdapter(adapter);

                    }


                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        queue.add(request);


    }

    private void calculateGST(String recharge_amt) {
        amountString = recharge_amt;

        if (amountString != null && !amountString.isEmpty()) {
            double amount = Double.parseDouble(amountString);
            double gst = amount * 0.18;
            double totalAmount = amount + gst;



            new_amt = totalAmount;



//            phonepeCall(new_amt);
//            startPayment(new_amt);
            Razorpay_API(new_amt);

        }
    }
//    private void phonepeCall(double new_amt) {
//        try {
//
//            JSONObject data = new JSONObject();
//            String merchantUserId = String.valueOf(System.currentTimeMillis());
//            tot_amt = new_amt *100;
//
//            data.put("merchantTransactionId", merchantTransactionId);
//            data.put("merchantId", YOUR_MERCHANT_ID);
////            data.put("merchantUserId", merchantUserId);
//            data.put("amount",tot_amt);
//            data.put("mobileNumber", "9999999999");
//            data.put("callbackUrl","https://webhook.site/callback-url");
//
//            JSONObject paymentInstrument = new JSONObject();
//            paymentInstrument.put("type", "PAY_PAGE");
//            data.put("paymentInstrument", paymentInstrument);
//
//            // Encode the data to Base64
//            String payloadBase64 = Utils.toBase64(data.toString());
//
//            String checksums = Utils.toSha256(payloadBase64 + apiEndPoint + SALT_KEY) + "###1";
//
//
//            B2BPGRequest b2BPGRequest = new B2BPGRequestBuilder()
//                    .setData(payloadBase64)
//                    .setChecksum(checksums)
//                    .setUrl(apiEndPoint)
//                    .build();
//
//            try {
//                Intent intent = PhonePe.getImplicitIntent(getApplicationContext(),b2BPGRequest,"com.phonepe.app");
//                startActivityForResult(intent,1);
//            } catch(PhonePeInitException e){
//            }
//
//
//        } catch (JSONException e) {
//            e.printStackTrace();
//            Toast.makeText(this, "Failed to create JSON data", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//
//        if (requestCode == 1) {
//
//        }
//    }

    void Razorpay_API(double new_amt){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST,Contains.main_url+"index.php?p=razorpayOrderId", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dsfjh",response);

                    String id = jsonObject.getString("id");

                    startPayment(id,new_amt);


                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("amout",String.valueOf(new_amt));
                params.put("apiKey",Contains.key);
                params.put("secret",Contains.kye_secret);
                return params;
            }
        };
        queue.add(request);
    }
    public void startPayment(String id, double new_amt) {

        Checkout checkout = new Checkout();

        checkout.setKeyID(Contains.key);

        try {
            JSONObject options = new JSONObject();

            Log.d("sdhs", String.valueOf(options));

            options.put("order_id",id);
            options.put("currency", "INR");
            options.put("amount",String.valueOf(new_amt));


            checkout.open(Add_Money_Activity.this, options);

        } catch(Exception e) {
            Log.e(TAG, "Error in starting Razorpay Checkout", e);
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentId) {

        addMoneyAPi(razorpayPaymentId);

    }


    @Override
    public void onPaymentError(int code, String response) {

        Toast.makeText(this, "Payment Failed", Toast.LENGTH_SHORT).show();

    }

    private void addMoneyAPi(String razorpayPaymentId) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=addMoney", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                Log.d("dsfjhsd",response);

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String getStatus = jsonObject.getString("status");

                    if (getStatus.equals("200")){
                        showLoadingDialog();
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("userId",user_id);
                params.put("amount",amountString);
                params.put("transId",razorpayPaymentId);
                return params;
            }
        };

        queue.add(request);

    }

    @SuppressLint("MissingInflatedId")
    public void showLoadingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Add_Money_Activity.this);

        View view = LayoutInflater.from(Add_Money_Activity.this).inflate(R.layout.payment_success_lyt, null);
        builder.setView(view);
        builder.setCancelable(false);

        AppCompatButton okBtn;

        okBtn = view.findViewById(R.id.okBtn);

        AlertDialog dialog = builder.create();
        dialog.show();

        okBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Add_Money_Activity.this, Home_Activity.class));
                finish();
                overridePendingTransition(0, 0);
                dialog.dismiss();
            }
        });
    }

}