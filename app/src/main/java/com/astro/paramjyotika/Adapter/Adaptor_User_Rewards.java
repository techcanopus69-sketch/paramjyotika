package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Model_User_Rewards;
import com.astro.paramjyotika.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Adaptor_User_Rewards extends RecyclerView.Adapter<Adaptor_User_Rewards.holder> {

    ArrayList<Model_User_Rewards> arrayList;

    Context context;

    public Adaptor_User_Rewards(ArrayList<Model_User_Rewards> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_User_Rewards.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_user_rewards,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_User_Rewards.holder holder, @SuppressLint("RecyclerView") int position) {

        holder.get_amout_reward_layout.setText("Refer "+arrayList.get(position).getTeam()+" person");
        holder.get_team_reward_layout.setText("₹"+arrayList.get(position).getBonus());

        if (arrayList.get(position).getStatus().equals("running")){
            holder.edit_layout_reward.setText("Running");
        }else if(arrayList.get(position).getStatus().equals("received")){
            holder.edit_layout_reward.setText("Received");
        }else{
            holder.edit_layout_reward.setText("Active Plan");
            holder.edit_layout_reward.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
            RequestQueue requestQueue1= Volley.newRequestQueue(context);
            StringRequest stringRequest1=new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=activateReward", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {

                    try {
                        JSONObject jsonObject=new JSONObject(response);
                        Log.d("mhvbighbfibjhvuerh",response);

                        String get_sts=jsonObject.getString("status");

                        if (get_sts.equals("200")) {
                            String get_msz=jsonObject.getString("message");
                            Toast.makeText(context, get_msz+"", Toast.LENGTH_SHORT).show();
                            holder.edit_layout_reward.setText("Running");
                            holder.edit_layout_reward.setClickable(false);
                        }else {
                            String get_msz=jsonObject.getString("message");
                            Toast.makeText(context, get_msz+"", Toast.LENGTH_SHORT).show();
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
                    params.put("user_id",arrayList.get(position).getUser_id());
                    params.put("id",arrayList.get(position).getId());
                    return params;
                }
            };requestQueue1.add(stringRequest1);
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {



        TextView get_team_reward_layout,get_amout_reward_layout,edit_layout_reward;

        public holder(@NonNull View itemView) {
            super(itemView);

            get_team_reward_layout=itemView.findViewById(R.id.get_team_reward_layout_user);
            get_amout_reward_layout=itemView.findViewById(R.id.get_amout_reward_layout_user);
            edit_layout_reward=itemView.findViewById(R.id.edit_layout_reward_user);
        }
    }
}
