package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Support_Activity extends AppCompatActivity {

    ImageView back_btn,insta_btn,facebook_btn,twitter_btn,whatsapp_btn;

    TextView call_number,address,email;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support);

        back_btn = findViewById(R.id.back_btn);
        insta_btn = findViewById(R.id.insta_btn);
        facebook_btn = findViewById(R.id.facebook_btn);
        twitter_btn = findViewById(R.id.twitter_btn);
        call_number = findViewById(R.id.call_number);
        address = findViewById(R.id.address);
        email = findViewById(R.id.email);
        whatsapp_btn = findViewById(R.id.whatsapp_btn);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        get_contact_detials();


    }

    void get_contact_detials(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url+"index.php?p=getSiteData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("sdjfsd",response);

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);

                            String mobile = jsonObject1.getString("mobile");

                            String addres = jsonObject1.getString("address");
                            String emails = jsonObject1.getString("email");

                           String insta = jsonObject1.getString("insta");
                            String facebook = jsonObject1.getString("facebook");
                            String twitter = jsonObject1.getString("twitter");

                            call_number.setText("+91 "+mobile);
                            address.setText(addres);
                            email.setText(emails);

                            insta_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    if (insta.isEmpty()){
                                        Toast.makeText(Support_Activity.this, "No Instagram Link", Toast.LENGTH_SHORT).show();
                                    }else {
                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setData(Uri.parse(insta));
                                        startActivity(intent);
                                    }

                                }
                            });

                            facebook_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    if (facebook.isEmpty()){
                                        Toast.makeText(Support_Activity.this, "No Facebook Link", Toast.LENGTH_SHORT).show();
                                    }else {
                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setData(Uri.parse(facebook));
                                        startActivity(intent);
                                    }
                                }
                            });


                            twitter_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    if (twitter.isEmpty()){
                                        Toast.makeText(Support_Activity.this, "No Twitter Link", Toast.LENGTH_SHORT).show();
                                    }else {
                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setData(Uri.parse(twitter));
                                        startActivity(intent);
                                    }
                                }
                            });

                            whatsapp_btn.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    try {

                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setData(Uri.parse("https://wa.me/" + "+91 "+mobile));
                                        intent.setPackage("com.whatsapp");

                                        // Check if WhatsApp is installed
                                        if (intent.resolveActivity(getPackageManager()) != null) {
                                            startActivity(intent);
                                        } else {
                                            Toast.makeText(Support_Activity.this, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
                                        }

                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        Toast.makeText(Support_Activity.this, "Error opening WhatsApp", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            });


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

                return params;
            }
        };
        queue.add(request);
    }

}