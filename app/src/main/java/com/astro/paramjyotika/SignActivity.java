package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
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
import com.chaos.view.PinView;
import com.astro.paramjyotika.Helper.Contains;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SignActivity extends AppCompatActivity {

    TextView txt,otp_btn,send_btn,otp_txt,resend_otp,otp_timer,login_btn;

    LinearLayout mobile_liner;

    RelativeLayout mobile_rela,otp_rela;

    PinView PinView;

    EditText edit_mobile;

    String get_otp;

    View view;

    String timeFormatted;

    private CountDownTimer countDownTimer;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);

        txt = findViewById(R.id.txt);
        otp_btn = findViewById(R.id.otp_btn);
        send_btn = findViewById(R.id.send_btn);
        otp_txt = findViewById(R.id.otp_txt);
        mobile_liner = findViewById(R.id.mobile_liner);
        PinView = findViewById(R.id.PinView);
        edit_mobile = findViewById(R.id.edit_mobile);
        resend_otp = findViewById(R.id.resend_otp);
        otp_timer = findViewById(R.id.otp_timer);
        mobile_rela = findViewById(R.id.mobile_rela);
        otp_rela = findViewById(R.id.otp_rela);
        login_btn = findViewById(R.id.login_btn);

        send_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_number = edit_mobile.getText().toString().trim();

                if (get_number.isEmpty()){
                    Toast.makeText(SignActivity.this, "Please Enter your number", Toast.LENGTH_SHORT).show();
                } else if (get_number.length()<10) {
                    Toast.makeText(SignActivity.this, "Please Enter 10 Digit number", Toast.LENGTH_SHORT).show();
                }else {
                    mobile_api(get_number);

                }
            }
        });

        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), LoginActivity.class));
            }
        });


    }

    private void mobile_api(String get_number) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=sendOtpSignup", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        mobile_rela.setVisibility(View.GONE);
                        mobile_liner.setVisibility(View.GONE);
                        otp_rela.setVisibility(View.VISIBLE);

                        String get_message = jsonObject.getString("message");
                        Toast.makeText(SignActivity.this, get_message+"", Toast.LENGTH_SHORT).show();


                        startResendTimer(30000);

                        resend_otp.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                mobile_api(get_number);
                                startResendTimer(30000);
                            }
                        });

                        otp_btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                String get_otps = PinView.getText().toString().trim();

                                if (get_otps.isEmpty()){
                                    Toast.makeText(SignActivity.this, "Please Enter OTP", Toast.LENGTH_SHORT).show();
                                } else if (get_otps.length()<4) {
                                    Toast.makeText(SignActivity.this, "Please Enter 4 Digit OTP", Toast.LENGTH_SHORT).show();
                                }else if (!get_otps.equals(get_otp)){
                                    Toast.makeText(SignActivity.this, "Please Enter Correct OTP", Toast.LENGTH_SHORT).show();
                                }else {
                                    Intent intent = new Intent(getApplicationContext(), User_Activity.class);
                                    intent.putExtra("number",get_number);
                                    startActivity(intent);
                                    finish();
                                }

                            }
                        });

                       get_otp  = jsonObject.getString("otp");
                    } else if (get_status.equals("404")) {
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(SignActivity.this, get_message+"", Toast.LENGTH_SHORT).show();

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

}