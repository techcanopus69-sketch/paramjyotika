package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Kundli_Quary_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Kundli_Quary_Adapter extends RecyclerView.Adapter<Kundli_Quary_Adapter.viewholder> {

    ArrayList<Kundli_Quary_Modal> kundli_quary_modals;
    ArrayList<Kundli_Quary_Modal> kundliQuaryModalsFull;
    Context context;

    public Kundli_Quary_Adapter(ArrayList<Kundli_Quary_Modal> kundli_quary_modals, Context context) {
        this.kundli_quary_modals = kundli_quary_modals;
        this.context = context;
        kundliQuaryModalsFull = new ArrayList<>(kundli_quary_modals);
    }

    @NonNull
    @Override
    public Kundli_Quary_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.kundali_quary_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Kundli_Quary_Adapter.viewholder holder, int position) {

        holder.name.setText(kundli_quary_modals.get(position).getName());
        holder.gender.setText("Gender : "+kundli_quary_modals.get(position).getGender());
        holder.location.setText("Location : "+kundli_quary_modals.get(position).getLocation());
        holder.d_o_b.setText("D.O.B : "+kundli_quary_modals.get(position).getDob());
        holder.birth_time.setText("Birth Time : "+kundli_quary_modals.get(position).getBirthTime());
        holder.mobile.setText("Mobile : "+kundli_quary_modals.get(position).getMobile());

    }

    @Override
    public int getItemCount() {
        return kundli_quary_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView name,gender,location,d_o_b,birth_time,mobile;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            gender = itemView.findViewById(R.id.gender);
            location = itemView.findViewById(R.id.location);
            d_o_b = itemView.findViewById(R.id.d_o_b);
            birth_time = itemView.findViewById(R.id.birth_time);
            mobile = itemView.findViewById(R.id.mobile);

        }
    }
    public void filter(String nameText, String locationText) {
        kundli_quary_modals.clear();
        if (nameText.isEmpty() && locationText.isEmpty()) {
            kundli_quary_modals.addAll(kundliQuaryModalsFull);
        } else {
            nameText = nameText.toLowerCase();
            locationText = locationText.toLowerCase();
            for (Kundli_Quary_Modal item : kundliQuaryModalsFull) {
                if (item.getName().toLowerCase().contains(nameText) && item.getLocation().toLowerCase().contains(locationText)) {
                    kundli_quary_modals.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }
}
