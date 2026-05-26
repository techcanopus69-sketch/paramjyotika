package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.Button;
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
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Add_Policy_Activity extends AppCompatActivity {

    TextView type_name,data_type;

    EditText edit_data;

    Button save_btn;

    String get_type;

    ImageView back_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_policy);

        type_name = findViewById(R.id.type_name);
        data_type = findViewById(R.id.data_type);
        edit_data = findViewById(R.id.edit_data);
        save_btn = findViewById(R.id.save_btn);
        back_btn = findViewById(R.id.back_btn);

        get_type = getIntent().getStringExtra("data_type");

        if (get_type.equals("Add About Us")){
            type_name.setText(get_type);
            data_type.setText(get_type);
            edit_data.setHint("Enter About Us");
        } else if (get_type.equals("Add Privacy Policy")) {
            type_name.setText(get_type);
            data_type.setText(get_type);
            edit_data.setHint("Enter Privacy Policy");
        }else {
            edit_data.setHint("Enter Terms & Conditions");
            type_name.setText(get_type);
            data_type.setText(get_type);
        }

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        get_contact_detials();

        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                update_data();
            }
        });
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


                            String privacy = jsonObject1.getString("privacy");
                            String terms = jsonObject1.getString("terms");


                            if (get_type.equals("Add About Us")){
                                edit_data.setText(Html.fromHtml(about_us));
                            }else if (get_type.equals("Add Privacy Policy")){
                                edit_data.setText(Html.fromHtml(privacy));
                            }else {
                                edit_data.setText(Html.fromHtml(terms));
                            }
                        }

                    }

//                    if (response!=null){
//                        nest.setVisibility(View.VISIBLE);
//                        progress_bar.setVisibility(View.GONE);
//                    }else {
//                        nest.setVisibility(View.GONE);
//                        progress_bar.setVisibility(View.VISIBLE);
//                    }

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

    void update_data(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url+"index.php?p=updateSettings", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("sdfshd",response);

                    if (get_status.equals("200")){
                        onBackPressed();
                        Toast.makeText(Add_Policy_Activity.this, "Update", Toast.LENGTH_SHORT).show();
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
                if (get_type.equals("Add About Us")){
                    params.put("aboutUs",edit_data.getText().toString());
                } else if (get_type.equals("Add Privacy Policy")) {
                    params.put("privacy",edit_data.getText().toString());
                }else {
                    params.put("terms",edit_data.getText().toString());
                }


                return params;
            }
        };
        queue.add(request);
    }
}