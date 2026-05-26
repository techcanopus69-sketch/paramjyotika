package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Balance_History_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Balance_History_Modal;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Wallet_Activity extends AppCompatActivity {

    ImageView back_btn,notify_btn,calender_icon,from_img,to_img,refresh_btn;

    RecyclerView bal_hitry_recycler;

    ArrayList<Balance_History_Modal> history_modals;

    TextView add_money_btn,balance,from_txt,to_txt,no_data;

    String user_id,get_bal;

    Button sub_btn;

    String get_from_date,get_to_date;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0,0);
        setContentView(R.layout.activity_wallet);

        back_btn = findViewById(R.id.back_btn);
        bal_hitry_recycler = findViewById(R.id.bal_hitry_recycler);
        add_money_btn = findViewById(R.id.add_money_btn);
        balance = findViewById(R.id.balance);
        calender_icon = findViewById(R.id.calender_icon);
        no_data = findViewById(R.id.no_data);
        refresh_btn = findViewById(R.id.refresh_btn);


        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        get_bal = getIntent().getStringExtra("balance");

        if (get_bal==null){
            add_money_btn.setVisibility(View.VISIBLE);
        }else {
            add_money_btn.setVisibility(View.GONE);

        }

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        add_money_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Add_Money_Activity.class));
            }
        });

        calender_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calender_dialog();
            }
        });

        refresh_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Wallet_Activity.class));
                finish();
            }
        });

        balance_history(get_from_date, get_to_date);

        wallet_api();
    }

    private String extractDate(String dateTime) {
        String[] parts = dateTime.split(" ");
        return parts[0];
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(0,0);

    }
    void wallet_api(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getWallet", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdsh",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);

                            String wallet = jsonObject1.getString("wallet");
                            balance.setText("₹ "+wallet);
                        }
                    }

                } catch (Exception e) {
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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();
                params.put("userId",user_id);
                return params;
            }
        };
        queue.add(request);
    }

    void calender_dialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(Wallet_Activity.this);

        View view  = LayoutInflater.from(getApplicationContext()).inflate(R.layout.calender_dialog,null);
        builder.setView(view);

        AlertDialog dialog = builder.create();

        from_img = view.findViewById(R.id.from_img);
        to_img = view.findViewById(R.id.to_img);
        from_txt = view.findViewById(R.id.from_txt);
        to_txt = view.findViewById(R.id.to_txt);
        sub_btn = view.findViewById(R.id.sub_btn);


        from_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                fromDatePickerDialog();
            }
        });

        to_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toDatePickerDialog();
            }
        });

        sub_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                get_from_date = from_txt.getText().toString();
                get_to_date = to_txt.getText().toString();

                if (get_from_date.isEmpty() || get_to_date.isEmpty()){
                    Toast.makeText(Wallet_Activity.this, "Please Select Date", Toast.LENGTH_SHORT).show();
                }else {
                   balance_history(get_from_date,get_to_date);
                    dialog.dismiss();
                }
            }
        });

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.show();

    }

    private void fromDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(Wallet_Activity.this,R.style.MyDatePickerDialogTheme,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                        try {
                            String createdAt = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);

                            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date parsedDate = originalFormat.parse(createdAt);
                            SimpleDateFormat desiredFormat = new SimpleDateFormat("yyyy-MM-dd");

                            from_txt.setText(desiredFormat.format(parsedDate));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                },
                year, month, dayOfMonth);

        datePickerDialog.show();
    }

    private void toDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(Wallet_Activity.this,R.style.MyDatePickerDialogTheme,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                        try {
                            String createdAt = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);

                            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date parsedDate = originalFormat.parse(createdAt);
                            SimpleDateFormat desiredFormat = new SimpleDateFormat("yyyy-MM-dd");

                            to_txt.setText(desiredFormat.format(parsedDate));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                },
                year, month, dayOfMonth);

        datePickerDialog.show();
    }

    void balance_history(String get_from_date, String get_to_date){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url+"index.php?p=getTransactionHistory", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdkahd",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        no_data.setVisibility(View.GONE);
                        bal_hitry_recycler.setVisibility(View.VISIBLE);
                        String get_data = jsonObject.getString("data");

                        history_modals = new ArrayList<>();

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0; i<jsonArray.length(); i++){
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);

                            String transactionId = jsonObject1.getString("transactionId");
                            String amount = jsonObject1.getString("amount");
                            String allTypes = jsonObject1.getString("allTypes");
                            String startTime = jsonObject1.getString("startTime");
                            String endTime = jsonObject1.getString("endTime");
                            String duration = jsonObject1.getString("duration");
                            String date = jsonObject1.getString("date");

                            String dates = extractDate(date);

                            Balance_History_Modal modal = new Balance_History_Modal();
                            modal.setCall_bal(amount);
                            modal.setCall_date(dates);
                            modal.setTypes(allTypes);
                            modal.setEnd_time(endTime);
                            modal.setStart_time(startTime);

                            history_modals.add(modal);

                        }

                        bal_hitry_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));

                        Balance_History_Adapter adapter = new Balance_History_Adapter(history_modals,getApplicationContext(),get_bal);
                        bal_hitry_recycler.setAdapter(adapter);
                        adapter.notifyDataSetChanged();

                    } else if (get_status.equals("404")) {
                        no_data.setVisibility(View.VISIBLE);
                        bal_hitry_recycler.setVisibility(View.GONE);
                    }

                } catch (Exception e) {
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
            protected Map<String, String> getParams(){

                Map<String,String> params = new HashMap<>();

                params.put("userId",user_id);
                if (get_from_date!=null && get_to_date!=null){
                    params.put("userId",user_id);
                    params.put("startDate",get_from_date);
                    params.put("endDate",get_to_date);

                }
                return params;
            }
        };
        queue.add(request);


    }
}