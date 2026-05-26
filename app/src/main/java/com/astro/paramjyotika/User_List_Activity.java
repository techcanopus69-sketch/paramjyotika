package com.astro.paramjyotika;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.User_list_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.User_List_Modal;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class User_List_Activity extends AppCompatActivity {

    ImageView back_btn;

    RecyclerView user_list_recycler;

    ArrayList<User_List_Modal> user_list_modals;

    TextView total_user;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_list);

        back_btn = findViewById(R.id.back_btn);
        user_list_recycler = findViewById(R.id.user_list_recycler);
        total_user = findViewById(R.id.total_user);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        User_List_Api();
    }

    void User_List_Api(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getUsers", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dlfkjsdf",response);

                    if (get_status.equals("200")){
                        user_list_modals = new ArrayList<>();
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String f_name = object.getString("firstName");
                            String l_name = object.getString("lastName");
                            String gender = object.getString("gender");
                            String dob = object.getString("dob");
                            String mobile = object.getString("mobile");
                            String createdDate = object.getString("createdDate");
                            String email = object.getString("email");
                            String audioTotalTime = object.getString("audioTotalTime");
                            String videoTotalTime = object.getString("videoTotalTime");

                            User_List_Modal modal = new User_List_Modal();
                            modal.setDobs(dob);
                            modal.setCr_date(createdDate);
                            modal.setF_name(f_name);
                            modal.setL_name(l_name);
                            modal.setGenders(gender);
                            modal.setMob_no(mobile);
                            modal.setEmail_id(email);
                            modal.setAudio_min(audioTotalTime);
                            modal.setVideo_min(videoTotalTime);

                            user_list_modals.add(modal);
                        }
                        total_user.setText("Total Users ( "+user_list_modals.size()+" )");
                        user_list_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        User_list_Adapter adapter = new User_list_Adapter(user_list_modals,getApplicationContext());
                        user_list_recycler.setAdapter(adapter);
                    }

                } catch (JSONException e) {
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

}