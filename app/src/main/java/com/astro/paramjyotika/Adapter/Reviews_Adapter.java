package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Reviews_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Reviews_Adapter extends RecyclerView.Adapter<Reviews_Adapter.viewholder> {


    ArrayList<Reviews_Modal> reviews_modals;
    Context context;

    int max_length;

    String get_delete;

    Delete_Click delete_click;

    public Reviews_Adapter(ArrayList<Reviews_Modal>   reviews_modals, Context context,int max_length) {
        this.reviews_modals = reviews_modals;
        this.context = context;
        this.max_length = max_length;
    }

    public Reviews_Adapter(ArrayList<Reviews_Modal>   reviews_modals, Context context,String get_delete,Delete_Click delete_click) {
        this.reviews_modals = reviews_modals;
        this.context = context;
        this.max_length = Integer.MAX_VALUE;
        this.get_delete = get_delete;
        this.delete_click = delete_click;
    }

    @NonNull
    @Override
    public Reviews_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.user_reviews_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Reviews_Adapter.viewholder holder, @SuppressLint("RecyclerView") int position) {

        holder.r_user_name.setText(reviews_modals.get(position).getR_user_name());
        holder.r_user_review.setText(reviews_modals.get(position).getR_user_review());

        float stars = Float.parseFloat(reviews_modals.get(position).getRating_star());
        holder.rating_star.setRating(stars);

        if (get_delete==null){
            holder.delete_btn.setVisibility(View.GONE);
        }else {
            holder.delete_btn.setVisibility(View.VISIBLE);
            holder.delete_btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    delete_click.delete(reviews_modals.get(position).getId(),position);
                }
            });

        }

    }

    @Override
    public int getItemCount() {
        return Math.min(reviews_modals.size(),max_length);
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView r_user_review,r_user_name;

        RatingBar rating_star;

        LinearLayout delete_btn;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            rating_star = itemView.findViewById(R.id.rating_star);
            r_user_name = itemView.findViewById(R.id.r_user_name);
            r_user_review = itemView.findViewById(R.id.r_user_review);
            delete_btn = itemView.findViewById(R.id.delete_btn);
        }
    }

    public interface Delete_Click{
        void delete(String id, int position);
    }
}
