package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.NotifyModel;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class NotifyAdapter extends RecyclerView.Adapter<NotifyAdapter.ViewHolder> {

    ArrayList<NotifyModel> notifyModels;
    Context context;

    Notify clickNotify;

    public NotifyAdapter(ArrayList<NotifyModel> notifyModels, Context context,Notify clickNotify) {
        this.notifyModels = notifyModels;
        this.context = context;
        this.clickNotify = clickNotify;
    }

    @NonNull
    @Override
    public NotifyAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.notify_lyt,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotifyAdapter.ViewHolder holder, int position) {

        clickNotify.clickNotify(notifyModels.get(position).getText());
    }

    @Override
    public int getItemCount() {
        return notifyModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView chcekcImg;
        TextView text;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            text = itemView.findViewById(R.id.text);
            chcekcImg = itemView.findViewById(R.id.chcekcImg);
        }
    }

    public interface Notify{
        void clickNotify(String text);
    }
}
