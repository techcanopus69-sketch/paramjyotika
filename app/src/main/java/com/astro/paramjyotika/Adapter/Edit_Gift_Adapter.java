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
import com.astro.paramjyotika.Modal.Edit_Gift_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Edit_Gift_Adapter extends RecyclerView.Adapter<Edit_Gift_Adapter.Viewholder> {

    ArrayList<Edit_Gift_Modal> edit_gift_modals;
    Context context;

    Edit_Gift edit_gift;

    Delete delete;

    public Edit_Gift_Adapter(ArrayList<Edit_Gift_Modal> edit_gift_modals, Context context,Edit_Gift edit_gift,Delete delete) {
        this.edit_gift_modals = edit_gift_modals;
        this.context = context;
        this.edit_gift = edit_gift;
        this.delete = delete;
    }

    @NonNull
    @Override
    public Edit_Gift_Adapter.Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.gift_lyt,parent,false);
        return new Viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Edit_Gift_Adapter.Viewholder holder, @SuppressLint("RecyclerView") int position) {

        String path = Contains.img_path+edit_gift_modals.get(position).getGift_img();

        Glide.with(context).load(path).into(holder.gift_imgs);

        holder.gift_text.setText(edit_gift_modals.get(position).getGift_name()+"\n"+"₹ "+edit_gift_modals.get(position).getGift_price());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edit_gift.edit_click(edit_gift_modals.get(position).getId(),edit_gift_modals.get(position).getGift_name(),edit_gift_modals.get(position).getGift_img(),edit_gift_modals.get(position).getGift_price());
            }
        });

        holder.delete_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                delete.deletes(edit_gift_modals.get(position).getId(),position);
            }
        });

    }

    @Override
    public int getItemCount() {
        return edit_gift_modals.size();
    }

    public class Viewholder extends RecyclerView.ViewHolder {

        ImageView gift_imgs,delete_btn;
        TextView gift_text;
        public Viewholder(@NonNull View itemView) {
            super(itemView);

            gift_text = itemView.findViewById(R.id.gift_text);
            gift_imgs = itemView.findViewById(R.id.gift_img);
            delete_btn = itemView.findViewById(R.id.delete_btn);
        }
    }
    public  interface Edit_Gift{
        void edit_click(String id, String gift_name, String gift_img, String gift_price);
    }

    public interface Delete{
        void deletes(String id, int position);
    }
}
