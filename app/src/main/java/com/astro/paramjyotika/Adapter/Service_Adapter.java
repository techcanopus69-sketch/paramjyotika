package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Service_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Service_Adapter extends RecyclerView.Adapter<Service_Adapter.viewholder> {

    ArrayList<Service_Modal> service_modals;
    Context context;

    public Service_Adapter(ArrayList<Service_Modal> service_modals, Context context) {
        this.service_modals = service_modals;
        this.context = context;
    }

    @NonNull
    @Override
    public Service_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.service_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Service_Adapter.viewholder holder, int position) {

        holder.service_name.setText(service_modals.get(position).getService_name());
        holder.service_img.setImageResource(service_modals.get(position).getService_img());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Coming Soon!", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return service_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        ImageView service_img;

        TextView service_name;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            service_img = itemView.findViewById(R.id.service_img);
            service_name = itemView.findViewById(R.id.service_name);
        }
    }
}
