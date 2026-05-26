package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Adaptor_Reward;
import com.astro.paramjyotika.Adapter.Adaptor_User_Rewards;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Model_Reward;
import com.astro.paramjyotika.Modal.Model_User_Rewards;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UserRewardActivity extends AppCompatActivity {

    RecyclerView cycle_user_rewards;

    ImageView back_btn;

    ArrayList<Model_User_Rewards> arrayList;

    ProgressBar progress_bar_Bonus;

    String user_id;

    CardView crd_bonus_amount;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_reward);

        cycle_user_rewards=findViewById(R.id.cycle_user_rewards);
        progress_bar_Bonus=findViewById(R.id.progress_bar_Bonus_user);
        back_btn=findViewById(R.id.back_btn);
        crd_bonus_amount=findViewById(R.id.crd_bonus_amount);
        back_btn.setOnClickListener(v->onBackPressed());

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        get_data();

    }
    @Override
    protected void onResume() {
        super.onResume();
        get_data();
    }
    void get_data(){

        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getRewardList", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);
                    Log.d("mhvbighbfibjhvuerh",response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")) {
                        arrayList=new ArrayList<>();
                        String get_msz = jsonObject.getString("data");
                        progress_bar_Bonus.setVisibility(View.GONE);
                        cycle_user_rewards.setVisibility(View.VISIBLE);
                        crd_bonus_amount.setVisibility(View.VISIBLE);

                        JSONArray jsonArray = new JSONArray(get_msz);
                        for (int vl = 0; jsonArray.length() > vl; vl++) {

                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                            String bonus = jsonObject1.getString("bonus");
                            String team = jsonObject1.getString("team");
                            String status_bonus = jsonObject1.getString("status");
                            String id = jsonObject1.getString("reward_id");

                            Model_User_Rewards mdl=new Model_User_Rewards();
                            mdl.setBonus(bonus);
                            mdl.setStatus(status_bonus);
                            mdl.setTeam(team);
                            mdl.setUser_id(user_id);
                            mdl.setId(id);

                            arrayList.add(mdl);


                        }
                        cycle_user_rewards.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        Adaptor_User_Rewards adp=new Adaptor_User_Rewards(arrayList,getApplicationContext());
                        cycle_user_rewards.setAdapter(adp);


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
                params.put("user_id",user_id);
                return params;
            }
        };requestQueue1.add(stringRequest1);

    }
}