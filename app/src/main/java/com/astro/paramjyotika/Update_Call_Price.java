package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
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

public class Update_Call_Price extends AppCompatActivity {

    EditText edit_audio,edit_video;

    ImageView back_btn;

    Button sub_btn;

    String perMinuteChargeAudio,perMinuteChargeVideo;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_call_price);

        edit_audio = findViewById(R.id.edit_audio);
        edit_video = findViewById(R.id.edit_video);
        back_btn = findViewById(R.id.back_btn);
        sub_btn = findViewById(R.id.sub_btn);


        Call_charges();

        sub_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_audio = edit_audio.getText().toString();
                String get_video = edit_video.getText().toString();

                if (get_audio.isEmpty() || get_video.isEmpty()){
                    Toast.makeText(Update_Call_Price.this, "Please Enter Price", Toast.LENGTH_SHORT).show();
                }else {
                    update_call_price_api(get_audio,get_video);
                }
            }
        });

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
    void Call_charges(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url+"index.php?p=getSiteData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdfkjhdf",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            perMinuteChargeAudio = object.getString("perMinuteChargeAudio");
                            perMinuteChargeVideo = object.getString("perMinuteChargeVideo");

                            edit_video.setText(perMinuteChargeVideo);
                            edit_audio.setText(perMinuteChargeAudio);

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
        });

        queue.add(request);
    }

    void update_call_price_api(String get_audio, String get_video){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateSettings", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdfksh",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        onBackPressed();
                        Toast.makeText(Update_Call_Price.this, "Update Successfully", Toast.LENGTH_SHORT).show();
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
                params.put("perMinuteChargeAudio",get_audio);
                params.put("perMinuteChargeVideo",get_video);

                return params;
            }
        };

        queue.add(request);
    }
}