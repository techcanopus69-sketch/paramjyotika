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
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class YTActivity extends AppCompatActivity {

    Button submit_btn;

    EditText edtVideo;

    String id;

    ImageView back_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ytactivity);

        submit_btn = findViewById(R.id.submit_btn);
        edtVideo = findViewById(R.id.edtVideo);
        back_btn = findViewById(R.id.back_btn);

        VideoData();

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String getUrl = edtVideo.getText().toString();

                if (getUrl.isEmpty()){
                    Toast.makeText(YTActivity.this, "Please Add Url", Toast.LENGTH_SHORT).show();
                }else{

                    updateVideo(getUrl);
                }
            }
        });
    }

    void VideoData(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            id = object.getString("id");
                            String url = object.getString("url");

                            edtVideo.setText(url);
                        }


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
                params.put("tableName","video");
                return params;
            }
        };

        queue.add(request);
    }

    private void updateVideo(String getUrl) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_stauts= jsonObject.getString("status");

                    Log.d("djkfhdsj",response);

                    if (get_stauts.equals("200")){
                        onBackPressed();
                        Toast.makeText(YTActivity.this, "Video Updated", Toast.LENGTH_SHORT).show();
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

                params.put("tableName","video");
                params.put("act","edit");
                params.put("id",id);
                params.put("url",getUrl);

                return params;
            }
        };

        queue.add(request);
    }
}