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

import com.bumptech.glide.Glide;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Gift_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Gift_Adapter extends RecyclerView.Adapter<Gift_Adapter.viewholder> {


    ArrayList<Gift_Modal> gift_modals;
    Context context;

    Gift_Click gift_click;

    public Gift_Adapter(ArrayList<Gift_Modal> gift_modals, Context context,Gift_Click gift_click) {
        this.gift_modals = gift_modals;
        this.context = context;
        this.gift_click = gift_click;
    }

    @NonNull
    @Override
    public Gift_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.gift_lyt,parent,false);

        return new viewholder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull Gift_Adapter.viewholder holder, @SuppressLint("RecyclerView") int position){

        String path = Contains.img_path+gift_modals.get(position).getGift_img();

        Glide.with(context).load(path).into(holder.gift_img);

        holder.gift_text.setText(gift_modals.get(position).getGift_txt()+"\n"+"₹ "+gift_modals.get(position).getGift_price());

        holder.delete_btn.setVisibility(View.GONE);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gift_click.giftclick(gift_modals.get(position).getGift_img(),gift_modals.get(position).getGift_price());
            }
        });
    }

    @Override
    public int getItemCount() {
        return gift_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        ImageView gift_img,delete_btn;
        TextView gift_text;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            gift_text = itemView.findViewById(R.id.gift_text);
            gift_img = itemView.findViewById(R.id.gift_img);
            delete_btn = itemView.findViewById(R.id.delete_btn);

        }
    }
    public interface Gift_Click{
        void giftclick(String gift_img, String gift_price);
    }
}
