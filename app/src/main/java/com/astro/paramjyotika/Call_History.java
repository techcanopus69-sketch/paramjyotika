package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Call_History_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Call_History_Modal;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Call_History extends AppCompatActivity {


    String get_name,get_id,get_type;

    String get_call_name;

    TextView call_name,no_history;

    ArrayList<Call_History_Modal> call_history_modals;

    RecyclerView call_history_recycler;

    Call_History_Adapter adapter;

    ImageView back_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_call_history);


        call_name = findViewById(R.id.call_names);
        call_history_recycler = findViewById(R.id.call_history_recycler);
        no_history = findViewById(R.id.no_history);
        back_btn = findViewById(R.id.back_btn);

        get_type = getIntent().getStringExtra("type");

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        get_name = sharedPreferences.getString("u_name",null);
        get_id = sharedPreferences.getString("user_id",null);

        get_call_name = getIntent().getStringExtra("call_name");

        call_name.setText(get_call_name);

        call_history();

        call_history_recycler.setVisibility(View.GONE);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                call_history_recycler.setVisibility(View.VISIBLE);
                no_history.setVisibility(View.GONE);
                filter(get_type);
            }
        },500);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    void call_history(){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url+"index.php?p=getTransactionHistory", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        String get_data = jsonObject.getString("data");

                        call_history_modals = new ArrayList<>();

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
                            Call_History_Modal modal = new Call_History_Modal();

//                            if (get_type.equals("1")){
                                modal.setCall_bal(amount);
                                modal.setCall_date(dates);
                                modal.setTypes(allTypes);
                                modal.setEnd_time(endTime);
                                modal.setStart_time(startTime);

                                call_history_modals.add(modal);
//                            }



                        }

                        call_history_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(), RecyclerView.VERTICAL,false));

                        adapter= new Call_History_Adapter(call_history_modals,getApplicationContext(),get_call_name);
                        call_history_recycler.setAdapter(adapter);

                    } else if (get_status.equals("404")) {
                        call_history_recycler.setVisibility(View.GONE);
                        no_history.setVisibility(View.VISIBLE);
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
                params.put("userId","1");
                return params;
            }
        };
        queue.add(request);


    }
    private String extractDate(String dateTime) {
        String[] parts = dateTime.split(" ");
        return parts[0];
    }
    private void filter(String text) {
        ArrayList<Call_History_Modal> filteredList = new ArrayList<>();

        try {
            for (Call_History_Modal item : call_history_modals) {
                if (item.getTypes().equals(text)) {
                    filteredList.add(item);
                }
            }
            adapter.filterList(filteredList);
        }catch (NullPointerException e){
            e.printStackTrace();
        }

  }

}