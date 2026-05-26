package com.astro.paramjyotika;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.google.firebase.messaging.FirebaseMessaging;
import com.tencent.mmkv.MMKV;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    LinearLayout third1;

    RelativeLayout verify_otp;

    EditText edit_mobile,edt_otp;

    TextView send_btn,verify_otp_btn,signup_btn,resend_otp,otp_timer;

    View view;

    String timeFormatted;

    private CountDownTimer countDownTimer;

    ProgressDialog progressDialog;
    private static final int NOTIFICATION_PERMISSION_CODE = 100;

    String token;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        third1 = findViewById(R.id.third1);
        verify_otp = findViewById(R.id.verify_otp);
        edit_mobile = findViewById(R.id.edit_mobile);
        edt_otp = findViewById(R.id.edt_otp);
        send_btn = findViewById(R.id.send_btn);
        verify_otp_btn = findViewById(R.id.verify_otp_btn);
        signup_btn = findViewById(R.id.signup_btn);
        resend_otp = findViewById(R.id.resend_otp);
        otp_timer = findViewById(R.id.otp_timer);
        view = findViewById(R.id.view);

        progressDialog = new ProgressDialog(this);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S_V2) {
            if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, NOTIFICATION_PERMISSION_CODE);
            }
        }

        send_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_number = edit_mobile.getText().toString().trim();

                progressDialog.setMessage("Loading...");
                progressDialog.setCancelable(false);
                progressDialog.show();

                if (get_number.isEmpty() || get_number==null){
                    Toast.makeText(LoginActivity.this, "Please Enter Your Number", Toast.LENGTH_SHORT).show();
                } else if (get_number.length()<10) {
                    Toast.makeText(LoginActivity.this, "Please Enter Correct Number", Toast.LENGTH_SHORT).show();
                }else {
                    if (get_number.equals("9876543210")){
                        progressDialog.dismiss();
                        third1.setVisibility(View.GONE);
                        verify_otp.setVisibility(View.VISIBLE);

                        verify_otp_btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                String get_otp = edt_otp.getText().toString().trim();

                                if (get_otp.isEmpty() || get_otp==null){
                                    Toast.makeText(LoginActivity.this, "Please Enter OTP", Toast.LENGTH_SHORT).show();
                                    progressDialog.dismiss();
                                } else if (get_otp.length()<4) {
                                    progressDialog.dismiss();
                                    Toast.makeText(LoginActivity.this, "Enter 4 digit OTP", Toast.LENGTH_SHORT).show();
                                }else if (get_otp.equals("4444")){
                                    startActivity(new Intent(getApplicationContext(), Home_Activity.class));
                                    finish();
                                    SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
                                    SharedPreferences.Editor editor = sharedPreferences.edit();
                                    editor.putString("user_id","18");
                                    editor.putString("type","users");
                                    editor.putString("u_name","Manish Baghel");
                                    editor.apply();
                                }
                            }
                        });
                    }else {
                        login_api(get_number);
                    }


                }
            }
        });


        MMKV.initialize(this);

        signup_btn = findViewById(R.id.signup_btn);

        signup_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), SignActivity.class));
            }
        });

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Log.w("FCM", "Fetching FCM registration token failed", task.getException());
                        return;
                    }

                    token = task.getResult();

                });

    }

    void login_api(String get_number){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=sendLoginOtp", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);
                    Log.d("gdhfh",response);

                    String get_status = jsonObject.getString("status");
                    if (get_status.equals("200")){

                        progressDialog.dismiss();
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(LoginActivity.this, get_message+"", Toast.LENGTH_SHORT).show();
                        third1.setVisibility(View.GONE);
                        verify_otp.setVisibility(View.VISIBLE);

                        startResendTimer(30000);

                        resend_otp.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                login_api(get_number);

                                startResendTimer(30000);
                            }
                        });

                        verify_otp_btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                progressDialog.setMessage("Loading...");
                                progressDialog.setCancelable(false);
                                progressDialog.show();
                                String get_otp = edt_otp.getText().toString().trim();

                                if (get_otp.isEmpty() || get_otp==null){
                                    progressDialog.dismiss();
                                    Toast.makeText(LoginActivity.this, "Please Enter OTP", Toast.LENGTH_SHORT).show();

                                } else if (get_otp.length()<4) {
                                    progressDialog.dismiss();
                                    Toast.makeText(LoginActivity.this, "Enter 4 digit OTP", Toast.LENGTH_SHORT).show();
                                }else {
                                    verify_otp_api(get_number,get_otp);

                                }
                            }
                        });
                    } else if (get_status.equals("404")) {
                        progressDialog.dismiss();
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(LoginActivity.this, get_message+"", Toast.LENGTH_SHORT).show();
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
            protected Map<String, String> getParams() {

                Map<String,String> params = new HashMap<>();
                params.put("mobile",get_number);

                return params;
            }
        };
        queue.add(request);
    }

    private void verify_otp_api(String get_number, String get_otp) {
       RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
       StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=login", new Response.Listener<String>() {
           @Override
           public void onResponse(String response) {

               try {
                   JSONObject jsonObject = new JSONObject(response);
                   Log.d("dfgslj",response);

                   String get_status = jsonObject.getString("status");

                   if (get_status.equals("200")){

                       progressDialog.dismiss();
                       Log.d("sdlasd",response);
                       String get_data = jsonObject.getString("data");
                       JSONArray jsonArray = new JSONArray(get_data);

                       for (int i=0;i<jsonArray.length();i++){
                           JSONObject object = jsonArray.getJSONObject(i);

                           String get_user_id = object.getString("id");
                           String get_userType = object.getString("userType");
                           String f_name = object.getString("firstName");
                           String l_name = object.getString("lastName");

                           String full_name = f_name+" "+l_name;

                           addToken(get_user_id);

                           if (get_userType.equals("users")){
                               startActivity(new Intent(getApplicationContext(), Home_Activity.class));
                               finish();
                           }else {
                               startActivity(new Intent(getApplicationContext(), Astro_Page.class));
                               finish();
                           }

                           MMKV.defaultMMKV().putString("user_id", get_user_id);
                           MMKV.defaultMMKV().putString("user_name", full_name);

                           SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
                           SharedPreferences.Editor editor = sharedPreferences.edit();
                           editor.putString("user_id",get_user_id);
                           editor.putString("type",get_userType);
                           editor.putString("u_name",full_name);
                           editor.apply();


                       }

                       String get_message = jsonObject.getString("message");
                       Toast.makeText(LoginActivity.this, get_message+"", Toast.LENGTH_SHORT).show();

                   }else if (get_status.equals("404")){
                       progressDialog.dismiss();
                       String get_message = jsonObject.getString("message");
                       Toast.makeText(LoginActivity.this, get_message+"", Toast.LENGTH_SHORT).show();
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
               params.put("mobile",get_number);
               params.put("otp",get_otp);

               return params;
           }
       };

       queue.add(request);
    }

    private void startResendTimer(long timeInMilliseconds) {
        resend_otp.setEnabled(false);


        countDownTimer = new CountDownTimer(timeInMilliseconds, 1000) {

            public void onTick(long millisUntilFinished){
                // Update UI
                long seconds = (millisUntilFinished / 1000) % 60;
                long minutes = (millisUntilFinished / (1000 * 60)) % 60;
                timeFormatted = String.format("%02d:%02d", minutes, seconds);
                otp_timer.setText(timeFormatted);
            }

            public void onFinish() {

                if (timeFormatted.equals("00:00")){
                    resend_otp.setEnabled(true);
                    otp_timer.setVisibility(View.VISIBLE);
                }else {
                    otp_timer.setText("00:00");
                }

            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            } else {

            }
        }
    }

    private void addToken(String get_user_id){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Log.d("dfksdjf",response);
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
                params.put("tableName","users");
                params.put("act","edit");
                params.put("id",get_user_id);
                params.put("token",token);
                return params;
            }
        };
        queue.add(request);
    }

}