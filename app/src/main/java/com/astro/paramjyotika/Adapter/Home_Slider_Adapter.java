package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Home_Slider_Modal;
import com.astro.paramjyotika.R;


import java.util.ArrayList;

public class Home_Slider_Adapter extends RecyclerView.Adapter<Home_Slider_Adapter.viewholder> {

    ArrayList<Home_Slider_Modal> home_slider_modals;
    Context context;

    public Home_Slider_Adapter(ArrayList<Home_Slider_Modal> home_slider_modals, Context context) {
        this.home_slider_modals = home_slider_modals;
        this.context = context;
    }

    @NonNull
    @Override
    public viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.home_slider_lyt,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(Home_Slider_Adapter.viewholder viewHolder, int position) {

        String path = Contains.img_path+home_slider_modals.get(position).getImages();

        Glide.with(context).load(path).into(viewHolder.home_slider);
    }

    @Override
    public int getItemCount() {
        return home_slider_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        ImageView home_slider;

        public viewholder(View itemView) {
            super(itemView);
            home_slider = itemView.findViewById(R.id.home_sliders);
        }
    }

}
