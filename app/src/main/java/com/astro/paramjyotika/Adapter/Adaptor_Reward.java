package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.EditRewardActivity;
import com.astro.paramjyotika.Modal.Model_Reward;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Adaptor_Reward extends RecyclerView.Adapter<Adaptor_Reward.holder> {

    ArrayList<Model_Reward> arrayList;

    Context context;

    public Adaptor_Reward(ArrayList<Model_Reward> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
    }

    @NonNull
    @Override
    public Adaptor_Reward.holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view= LayoutInflater.from(context).inflate(R.layout.layout_reward,parent,false);

        return new holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptor_Reward.holder holder, @SuppressLint("RecyclerView") int position) {

        holder.get_amout_reward_layout.setText("₹"+arrayList.get(position).getBonus());
        holder.get_team_reward_layout.setText(arrayList.get(position).getTeam());

        if (arrayList.get(position).getStatus().equals("0")){
            holder.get_status_reward_layout.setText("Inactive");
        } else if (arrayList.get(position).getStatus().equals("1")) {

            holder.get_status_reward_layout.setText("Active");
        }
        holder.edit_layout_reward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, EditRewardActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("id",arrayList.get(position).getId());
                context.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public class holder extends RecyclerView.ViewHolder {

        TextView get_team_reward_layout,get_amout_reward_layout,get_status_reward_layout,edit_layout_reward;

        public holder(@NonNull View itemView) {
            super(itemView);

            get_team_reward_layout=itemView.findViewById(R.id.get_team_reward_layout);
            get_amout_reward_layout=itemView.findViewById(R.id.get_amout_reward_layout);
            get_status_reward_layout=itemView.findViewById(R.id.get_status_reward_layout);
            edit_layout_reward=itemView.findViewById(R.id.edit_layout_reward);
        }
    }
}
