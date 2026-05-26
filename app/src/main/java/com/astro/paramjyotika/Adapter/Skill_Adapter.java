package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.Skill_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class Skill_Adapter extends RecyclerView.Adapter<Skill_Adapter.viewholder> {

    ArrayList<Skill_Modal> skill_modals;
    Context context;

    public Skill_Adapter(ArrayList<Skill_Modal> skill_modals, Context context) {
        this.skill_modals = skill_modals;
        this.context = context;
    }

    @NonNull
    @Override
    public Skill_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.skill_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Skill_Adapter.viewholder holder, int position) {

        holder.skill_name.setText(skill_modals.get(position).getSkill_name());
    }

    @Override
    public int getItemCount() {
        return skill_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView skill_name;
        public viewholder(@NonNull View itemView) {
            super(itemView);
           skill_name = itemView.findViewById(R.id.skill_name);
        }
    }
}
