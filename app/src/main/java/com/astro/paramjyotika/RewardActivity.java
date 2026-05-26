package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Adaptor_Reward;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Model_Reward;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RewardActivity extends AppCompatActivity {

    RecyclerView cycle_reward;

    ArrayList<Model_Reward> arrayList;

    ProgressBar progress_bar_reward;

    ImageView back_btn,edit_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);

        cycle_reward=findViewById(R.id.cycle_reward);
        progress_bar_reward=findViewById(R.id.progress_bar_reward);
        back_btn=findViewById(R.id.back_btn);
        edit_btn=findViewById(R.id.edit_btn);
        back_btn.setOnClickListener(v->onBackPressed());
        edit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getApplicationContext(),EditRewardActivity.class);
                intent.putExtra("id","");
                startActivity(intent);
            }
        });

        get_data();
    }

    @Override
    protected void onResume() {
        super.onResume();
        get_data();
    }

    void get_data(){

        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);
                    Log.d("mhvbighbfibjhvuerh",response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")) {
                        arrayList=new ArrayList<>();
                        String get_msz = jsonObject.getString("data");
                        progress_bar_reward.setVisibility(View.GONE);
                        cycle_reward.setVisibility(View.VISIBLE);

                        JSONArray jsonArray = new JSONArray(get_msz);
                        for (int vl = 0; jsonArray.length() > vl; vl++) {

                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                            String bonus = jsonObject1.getString("bonus");
                            String team = jsonObject1.getString("team");
                            String status_bonus = jsonObject1.getString("status");
                            String id = jsonObject1.getString("id");

                            Model_Reward mdl=new Model_Reward();
                            mdl.setBonus(bonus);
                            mdl.setStatus(status_bonus);
                            mdl.setTeam(team);
                            mdl.setId(id);

                            arrayList.add(mdl);


                        }
                        cycle_reward.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        Adaptor_Reward adp=new Adaptor_Reward(arrayList,getApplicationContext());
                        cycle_reward.setAdapter(adp);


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
            protected Map<String, String> getParams()  {
                Map<String,String> params=new HashMap<>();
                params.put("tableName","reward");
                return params;
            }
        };requestQueue1.add(stringRequest1);

    }
}