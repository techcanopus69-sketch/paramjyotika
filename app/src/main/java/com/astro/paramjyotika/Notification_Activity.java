package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.NotificationAdapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.NotificationModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Notification_Activity extends AppCompatActivity {

    ImageView back_btn;

    RecyclerView notifiyRecycler;

    ArrayList<NotificationModel> notificationModel;

    RelativeLayout no_data;

    ProgressBar progress_bar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        back_btn = findViewById(R.id.back_btn);
        notifiyRecycler = findViewById(R.id.notifiyRecycler);
        no_data = findViewById(R.id.no_data);
        progress_bar = findViewById(R.id.progress_bar);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        getNotification();
    }

    void getNotification(){
        no_data.setVisibility(View.GONE);
        progress_bar.setVisibility(View.VISIBLE);
        notifiyRecycler.setVisibility(View.GONE);
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("djkfhs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        notificationModel = new ArrayList<>();

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        String userId = "";

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            userId = object.getString("message");
                           String time = object.getString("time");

                            NotificationModel model = new NotificationModel();

                            model.setMessage(userId);
                            model.setTime(time);
                            notificationModel.add(model);
                        }

                        if (jsonArray.length()==0){
                            no_data.setVisibility(View.VISIBLE);
                            progress_bar.setVisibility(View.GONE);
                            notifiyRecycler.setVisibility(View.GONE);
                        }else {
                            no_data.setVisibility(View.GONE);
                            progress_bar.setVisibility(View.GONE);
                            notifiyRecycler.setVisibility(View.VISIBLE);
                        }

                        notifiyRecycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        NotificationAdapter adapter = new NotificationAdapter(notificationModel,getApplicationContext());

                        notifiyRecycler.setAdapter(adapter);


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
                params.put("tableName","notifications");
                return params;
            }
        };

        queue.add(request);
    }
}