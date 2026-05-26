package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Recharge_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Recharge_Adapter extends RecyclerView.Adapter<Recharge_Adapter.viewholder> {

    ArrayList<Recharge_Modal> recharge_modals;
    Context context;

    R_Click r_click;

    int selectedPosition = RecyclerView.NO_POSITION;
    public Recharge_Adapter(ArrayList<Recharge_Modal> recharge_modals, Context context,R_Click r_click) {
        this.recharge_modals = recharge_modals;
        this.context = context;
        this.r_click = r_click;
    }

    @NonNull
    @Override
    public Recharge_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.recharge_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Recharge_Adapter.viewholder holder, @SuppressLint("RecyclerView") int position) {

        holder.rech_amt.setText("₹ "+recharge_modals.get(position).getRecharge_amt());

        if (recharge_modals.get(position).getOffer_type().equals("value")){
            holder.bonus_txt.setText("Get ₹ "+recharge_modals.get(position).getOffer_amt()+" extra");
        }else {
            holder.bonus_txt.setText("Get "+recharge_modals.get(position).getOffer_amt()+" % Per. extra");

        }

//        int lowestPricePosition = getLowestPricePosition();

        if (recharge_modals.get(position).getPopular().equals("1")){
            holder.recharge_rela.setBackground(context.getResources().getDrawable(R.drawable.recharge_bg2));
            holder.most_popular.setVisibility(View.VISIBLE);
        }else {
            holder.recharge_rela.setBackground(context.getResources().getDrawable(R.drawable.bl_outline_bg));
            holder.most_popular.setVisibility(View.VISIBLE);
            holder.most_popular.setBackground(context.getResources().getDrawable(R.drawable.top_corner_bg));
        }

        if (selectedPosition==position){
            holder.recharge_rela.setBackground(context.getResources().getDrawable(R.drawable.recharge_bg2));
        }else {
            holder.recharge_rela.setBackground(context.getResources().getDrawable(R.drawable.bl_outline_bg));
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                r_click.recharge(recharge_modals.get(position).getRecharge_amt());

                selectedPosition = position;
                notifyDataSetChanged();

            }
        });

    }

    @Override
    public int getItemCount() {
        return recharge_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView rech_amt,bonus_txt,most_popular;

        RelativeLayout recharge_rela;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            rech_amt = itemView.findViewById(R.id.rech_amt);
            bonus_txt = itemView.findViewById(R.id.bonus_txt);
            most_popular = itemView.findViewById(R.id.most_popular_txt);
            recharge_rela = itemView.findViewById(R.id.recharge_rela);
        }
    }

//    private int getLowestPricePosition() {
//        double lowestPrice = Double.MAX_VALUE;
//        int lowestPricePosition = -1;
//
//        for (int i = 0; i < recharge_modals.size(); i++) {
//            double price = Double.parseDouble(recharge_modals.get(i).getRecharge_amt());
//            if (price < lowestPrice) {
//                lowestPrice = price;
//                lowestPricePosition = i;
//            }
//        }
//
//        return lowestPricePosition;
//    }

    public interface R_Click{
        void recharge(String recharge_amt);
    }

}
