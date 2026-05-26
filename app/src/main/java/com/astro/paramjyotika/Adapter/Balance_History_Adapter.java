package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Balance_History_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Balance_History_Adapter extends RecyclerView.Adapter<Balance_History_Adapter.viewholder> {

    ArrayList<Balance_History_Modal> history_modals;
    Context context;

    String get_bals;

    public Balance_History_Adapter(ArrayList<Balance_History_Modal> history_modals, Context context, String get_bal) {
        this.history_modals = history_modals;
        this.context = context;
        this.get_bals = get_bal;
    }

    @NonNull
    @Override
    public Balance_History_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.bal_history_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Balance_History_Adapter.viewholder holder, int position) {


        if (get_bals==null){
            holder.call_date.setText("Date : "+history_modals.get(position).getCall_date());


            if (history_modals.get(position).getTypes().equals("0")){
                holder.time.setVisibility(View.GONE);
                holder.call_balance.setText("+ ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Add Money");
            } else if (history_modals.get(position).getTypes().equals("1")) {
                holder.time.setVisibility(View.VISIBLE);
                holder.time.setText("Start time : "+history_modals.get(position).getStart_time()+" , "+"End time : "+history_modals.get(position).getEnd_time());
                holder.call_balance.setText("- ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.red));
                holder.call_name.setText("Audio Call");
            } else if (history_modals.get(position).getTypes().equals("2")) {
                holder.time.setVisibility(View.VISIBLE);
                holder.time.setText("Start time : "+history_modals.get(position).getStart_time()+" , "+"End time : "+history_modals.get(position).getEnd_time());
                holder.call_balance.setText("- ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.red));
                holder.call_name.setText("Video Call");
            } else if (history_modals.get(position).getTypes().equals("3")) {
                holder.time.setVisibility(View.GONE);
                holder.call_balance.setText("- ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.red));
                holder.call_name.setText("Gift Send");
            }
        }else {
            holder.call_date.setText("Date : "+history_modals.get(position).getCall_date());

       if (history_modals.get(position).getTypes().equals("1")) {
                holder.time.setVisibility(View.VISIBLE);
                holder.time.setText("Start time : "+history_modals.get(position).getStart_time()+" , "+"End time : "+history_modals.get(position).getEnd_time());
                holder.call_balance.setText("+ ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Audio Call");
            } else if (history_modals.get(position).getTypes().equals("2")) {
                holder.time.setVisibility(View.VISIBLE);
                holder.time.setText("Start time : "+history_modals.get(position).getStart_time()+" , "+"End time : "+history_modals.get(position).getEnd_time());
                holder.call_balance.setText("+ ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Video Call");
            } else if (history_modals.get(position).getTypes().equals("3")) {
                holder.time.setVisibility(View.GONE);
                holder.call_balance.setText("+ ₹ "+history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Gift Receive");
            }
        }



    }

    @Override
    public int getItemCount() {
        return history_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView call_name,call_date,call_balance,time;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            call_name = itemView.findViewById(R.id.call_name);
            call_date = itemView.findViewById(R.id.call_date);
            call_balance = itemView.findViewById(R.id.call_balance);
            time = itemView.findViewById(R.id.time);
        }
    }
}
