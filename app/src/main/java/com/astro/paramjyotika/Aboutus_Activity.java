package com.astro.paramjyotika;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;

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

public class Aboutus_Activity extends AppCompatActivity {

    ImageView back_btn;

    TextView cate_name,about_us_tv;

    NestedScrollView nest;

    ProgressBar progress_bar;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aboutus);

        back_btn = findViewById(R.id.back_btn);
        cate_name = findViewById(R.id.cate_name);
        about_us_tv = findViewById(R.id.about_us_tv);

        nest = findViewById(R.id.nest);
        progress_bar = findViewById(R.id.progress_bar);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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

                    Log.d("sdfshd",response);

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);

                            String about_us = jsonObject1.getString("aboutUs");

                            String terms = jsonObject1.getString("terms");


                            String get_policy = getIntent().getStringExtra("policy");


                            if (get_policy==null){
                                cate_name.setText("About Us");
                                about_us_tv.setText(Html.fromHtml(about_us));
                            }else if (get_policy.equals("Terms and Conditions")) {
                                cate_name.setText(get_policy);
                                about_us_tv.setText(Html.fromHtml(terms));
                            }
                        }

                    }

                    if (response!=null){
                        nest.setVisibility(View.VISIBLE);
                        progress_bar.setVisibility(View.GONE);
                    }else {
                        nest.setVisibility(View.GONE);
                        progress_bar.setVisibility(View.VISIBLE);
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