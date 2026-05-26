package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Recharge_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Update_Recharge_Adapter extends RecyclerView.Adapter<Update_Recharge_Adapter.viewholder> {

    ArrayList<Recharge_Modal> recharge_modals;
    Context context;

    click_int click_int;

    Delete_Value delete_value;

    public Update_Recharge_Adapter(ArrayList<Recharge_Modal> recharge_modals, Context context,click_int click_int,Delete_Value delete_value) {
        this.recharge_modals = recharge_modals;
        this.context = context;
        this.click_int = click_int;
        this.delete_value = delete_value;
    }

    @NonNull
    @Override
    public Update_Recharge_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View viwe = LayoutInflater.from(context).inflate(R.layout.update_recharge_lyt,parent,false);
        return new viewholder(viwe);
    }

    @Override
    public void onBindViewHolder(@NonNull Update_Recharge_Adapter.viewholder holder, @SuppressLint("RecyclerView") int position) {
        holder.rech_amt.setText("₹ "+recharge_modals.get(position).getRecharge_amt());

        if (recharge_modals.get(position).getOffer_type().equals("value")){
            holder.bonus_txt.setText("Get ₹ "+recharge_modals.get(position).getOffer_amt()+" extra");
        }else {
            holder.bonus_txt.setText("Get "+recharge_modals.get(position).getOffer_amt()+" % Per. extra");

        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                click_int.click(recharge_modals.get(position).getId(),recharge_modals.get(position).getOffer_amt(),recharge_modals.get(position).getRecharge_amt(),recharge_modals.get(position).getOffer_type(),recharge_modals.get(position).getPopular());

            }
        });

        holder.delete_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                delete_value.delete_click(recharge_modals.get(position).getId(),position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return recharge_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        ImageView delete_btn;

        TextView rech_amt,bonus_txt;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            delete_btn = itemView.findViewById(R.id.delete_btn);
            rech_amt = itemView.findViewById(R.id.rech_amt);
            bonus_txt = itemView.findViewById(R.id.bonus_txt);
        }
    }
    public interface click_int{
        void click(String id, String offer_amt, String recharge_amt, String offer_type, String popular);
    }

    public interface Delete_Value{
        void delete_click(String id, int position);
    }
}
