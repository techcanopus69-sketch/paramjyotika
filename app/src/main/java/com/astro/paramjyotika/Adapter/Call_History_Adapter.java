package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Call_History_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Call_History_Adapter extends RecyclerView.Adapter<Call_History_Adapter.viewholder> {

    ArrayList<Call_History_Modal> call_history_modals;

    Context context;

    String call_names;

    public Call_History_Adapter(ArrayList<Call_History_Modal> call_history_modals, Context context, String get_call_name) {
        this.call_history_modals = call_history_modals;
        this.context = context;
        this.call_names = get_call_name;
    }

    @NonNull
    @Override
    public Call_History_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.bal_history_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Call_History_Adapter.viewholder holder, int position) {


        if (call_names.equals("Audio Call History")){
            if (call_history_modals.get(position).getTypes().equals("1")){
                holder.call_balance.setText("+ ₹ "+call_history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Audio Call");
                holder.time.setText("Start time : "+call_history_modals.get(position).getStart_time()+" , "+"End time : "+call_history_modals.get(position).getEnd_time());
                holder.call_date.setText("Date : "+call_history_modals.get(position).getCall_date());
            }
        } else if (call_names.equals("Video Call History")){
            if (call_history_modals.get(position).getTypes().equals("2")){
                holder.call_balance.setText("+ ₹ "+call_history_modals.get(position).getCall_bal());
                holder.call_balance.setTextColor(context.getResources().getColor(R.color.new_green));
                holder.call_name.setText("Video Call");
                holder.time.setText("Start time : "+call_history_modals.get(position).getStart_time()+" , "+"End time : "+call_history_modals.get(position).getEnd_time());
                holder.call_date.setText("Date : "+call_history_modals.get(position).getCall_date());
            }
        }

    }

    @Override
    public int getItemCount() {
        return call_history_modals.size();
    }

    public void filterList(ArrayList<Call_History_Modal> filteredList) {
        call_history_modals = filteredList;
        notifyDataSetChanged();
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
