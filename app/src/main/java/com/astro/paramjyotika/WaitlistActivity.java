package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.NotifyAdapter;
import com.astro.paramjyotika.Adapter.WaitlistAdapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.NotifyModel;
import com.astro.paramjyotika.Modal.WaitlistModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WaitlistActivity extends AppCompatActivity {

    RecyclerView waitlistRecycler;

    ArrayList<WaitlistModel> waitlistModels;

    ImageView back_btn;

    ArrayList<NotifyModel> notifyModels;

    String getValue;

    AppCompatButton notifyBtn;

    String currentDateTime;

    ProgressBar progressBar;
    TextView noData;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_waitlist);

        waitlistRecycler = findViewById(R.id.waitlistRecycler);
        back_btn = findViewById(R.id.back_btn);
        progressBar = findViewById(R.id.progressBar);
        noData = findViewById(R.id.noData);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        Waitlist_Data();
    }

    void Waitlist_Data(){

        progressBar.setVisibility(View.VISIBLE);
        noData.setVisibility(View.GONE);
        waitlistRecycler.setVisibility(View.GONE);

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dfdhsf",response);

                    if (get_status.equals("200")){

                        waitlistModels = new ArrayList<>();

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String id = object.getString("id");
                            String userName = object.getString("userName");
                            String time = object.getString("time");
                            String type = object.getString("type");
                            String userId = object.getString("userId");


                            if (object.has("audioTotalTime") && object.has("videoTotalTime")) {
                                String audioTime = object.getString("audioTotalTime");
                                String videoTime = object.getString("videoTotalTime");
                                String token = object.getString("token");

                                if (!audioTime.isEmpty() && !videoTime.isEmpty()) {
                                    WaitlistModel model = new WaitlistModel();
                                    model.setName(userName);
                                    model.setTime(time);
                                    model.setType(type);
                                    model.setId(id);
                                    model.setUserId(userId);
                                    model.setAudioCall(audioTime);
                                    model.setVideoCall(videoTime);
                                    model.setToken(token);

                                    waitlistModels.add(model);
                                }
                            }


                        }

                        if (jsonArray.length()>0){
                            progressBar.setVisibility(View.GONE);
                            noData.setVisibility(View.GONE);
                            waitlistRecycler.setVisibility(View.VISIBLE);
                        }else {
                            progressBar.setVisibility(View.GONE);
                            noData.setVisibility(View.VISIBLE);
                            waitlistRecycler.setVisibility(View.GONE);
                        }

                        waitlistRecycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));

                        WaitlistAdapter adapter = new WaitlistAdapter(waitlistModels, getApplicationContext(), new WaitlistAdapter.NotificationClick() {
                            @Override
                            public void click(String id, String userId, String token) {
                                notificationDialog(id,userId,token);
                            }
                        },noData);
                        waitlistRecycler.setAdapter(adapter);
                        adapter.notifyDataSetChanged();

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
                params.put("tableName","waitlist");
                return params;
            }
        };

        queue.add(request);
    }

    @SuppressLint("MissingInflatedId")
    private void notificationDialog(String id, String userId, String token) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.notification_dialog,null);
        builder.setView(view);

        AlertDialog dialog = builder.create();

        RecyclerView notifyRecycler;

        notifyRecycler = view.findViewById(R.id.notifyRecycler);

        notifyBtn = view.findViewById(R.id.notifyBtn);

        notifyModels = new ArrayList<>();

        notifyModels.add(new NotifyModel("I m available, you will be able to connect now."));

        notifyRecycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));

        NotifyAdapter adapter = new NotifyAdapter(notifyModels, getApplicationContext(), new NotifyAdapter.Notify() {
            @Override
            public void clickNotify(String text) {
                getValue = text;
            }
        });
        notifyRecycler.setAdapter(adapter);

        notifyBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getCurrentDateTime();
                sendNotification(userId,id,token);
                dialog.dismiss();
            }
        });

        dialog.show();
    }
    public void getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        currentDateTime = sdf.format(new Date());
    }
    private void sendNotification(String userId, String id, String token) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_stauts= jsonObject.getString("status");

                    if (get_stauts.equals("200")){
                        startActivity(new Intent(getApplicationContext(),WaitlistActivity.class));
                        overridePendingTransition(0,0);
                        finish();

                        pushNotification(token);
                        Toast.makeText(WaitlistActivity.this, "Message Sent", Toast.LENGTH_SHORT).show();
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
                params.put("act","add");
                params.put("userId",userId);
                params.put("message",getValue);
                params.put("time",currentDateTime);
                params.put("waitlistId",id);

                return params;
            }
        };

        queue.add(request);
    }

    private void pushNotification(String token){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url2 + "pushNotification.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String getName = jsonObject.getString("name");

                    Log.d("dfksjf",getName);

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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();
                params.put("title","Paramjyotika Mam is available");
                params.put("body","I m available, you can connect now.");
                params.put("token",token);
                return params;
            }
        };

        queue.add(request);
    }

}