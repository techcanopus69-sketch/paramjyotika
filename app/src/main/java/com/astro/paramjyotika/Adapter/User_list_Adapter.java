package com.astro.paramjyotika.Adapter;

import android.companion.WifiDeviceFilter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Modal.User_List_Modal;
import com.astro.paramjyotika.R;

import java.util.ArrayList;

public class User_list_Adapter extends RecyclerView.Adapter<User_list_Adapter.viewholder> {

    ArrayList<User_List_Modal> user_list_modals;
    Context context;

    public User_list_Adapter(ArrayList<User_List_Modal> user_list_modals, Context context) {
        this.user_list_modals = user_list_modals;
        this.context = context;
    }

    @NonNull
    @Override
    public User_list_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.user_list_lyt,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull User_list_Adapter.viewholder holder, int position) {

        User_List_Modal modal = user_list_modals.get(position);

        holder.name.setText("Name : "+modal.getF_name()+" "+modal.getL_name());
        holder.genders.setText("Gender : "+modal.getGenders());
        holder.mob_no.setText("Mob. : "+modal.getMob_no());
        holder.dobs.setText("D.O.B : "+modal.getDobs());
        holder.cr_date.setText("Create Date : "+modal.getCr_date());
        holder.email.setText("Email ID : "+modal.getEmail_id());
        holder.videoTxt.setText("Video Call : "+modal.getVideo_min()+" Min.");
        holder.audioTxt.setText("Audio Call : "+modal.getAudio_min()+" Min.");


        float audioMin = 0;
        float videoMin = 0;

        try {
            audioMin = Float.parseFloat(modal.getAudio_min());
        } catch (NumberFormatException e) {
            audioMin = 0;
        }

        try {
            videoMin = Float.parseFloat(modal.getVideo_min());
        } catch (NumberFormatException e) {
            videoMin = 0;
        }

        if (audioMin == 0 && videoMin == 0) {
            holder.audioTxt.setTextColor(context.getResources().getColor(R.color.red));
            holder.videoTxt.setTextColor(context.getResources().getColor(R.color.red));
        } else if (videoMin == 0) {
            holder.audioTxt.setTextColor(context.getResources().getColor(R.color.new_green));
            holder.videoTxt.setTextColor(context.getResources().getColor(R.color.red));
        } else if (audioMin == 0) {
            holder.audioTxt.setTextColor(context.getResources().getColor(R.color.red));
            holder.videoTxt.setTextColor(context.getResources().getColor(R.color.new_green));
        } else {
            holder.audioTxt.setTextColor(context.getResources().getColor(R.color.new_green));
            holder.videoTxt.setTextColor(context.getResources().getColor(R.color.new_green));
        }

    }

    @Override
    public int getItemCount() {
        return user_list_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView name,mob_no,genders,dobs,cr_date,email,audioTxt,videoTxt;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(R.id.name);
            mob_no = itemView.findViewById(R.id.mob_no);
            genders = itemView.findViewById(R.id.genders);
            dobs = itemView.findViewById(R.id.dobs);
            cr_date = itemView.findViewById(R.id.cr_date);
            email = itemView.findViewById(R.id.email_id);
            audioTxt = itemView.findViewById(R.id.audioTxt);
            videoTxt = itemView.findViewById(R.id.videoTxt);
        }
    }
}
