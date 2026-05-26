package com.astro.paramjyotika.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.AccountActivity;
import com.astro.paramjyotika.Astro_Setting_Act;
import com.astro.paramjyotika.Bonus_Activity;
import com.astro.paramjyotika.Call_History;

import com.astro.paramjyotika.Kundli_Quary;
import com.astro.paramjyotika.Modal.Astro_Modal;
import com.astro.paramjyotika.R;
import com.astro.paramjyotika.Review_Activity;
import com.astro.paramjyotika.RewardActivity;
import com.astro.paramjyotika.WaitlistActivity;
import com.astro.paramjyotika.Wallet_Activity;

import java.util.ArrayList;

public class Astro_Adapter extends RecyclerView.Adapter<Astro_Adapter.viewholder> {

    ArrayList<Astro_Modal> astro_modals;
    Context context;

    Logout_Click click;

    int dots;

    public Astro_Adapter(ArrayList<Astro_Modal> astro_modals, Context context, Logout_Click click) {
        this.astro_modals = astro_modals;
        this.context = context;
        this.click = click;
    }

    @NonNull
    @Override
    public Astro_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.astro_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Astro_Adapter.viewholder holder, int position) {

        holder.img.setImageResource(astro_modals.get(position).getImages());
        holder.text.setText(astro_modals.get(position).getText());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Will be soon!", Toast.LENGTH_SHORT).show();
            }
        });

        if (position==6){
            holder.dot.setVisibility(View.VISIBLE);

            if (dots<1){
                holder.dot.setVisibility(View.GONE);
            }else {
                holder.dot.setVisibility(View.VISIBLE);
            }

        }else {
            holder.dot.setVisibility(View.GONE);
        }

        if (position==0){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Call_History.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("call_name","Audio Call History");
                    intent.putExtra("type","1");
                    context.startActivity(intent);
                }
            });

        }else if (position==1){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Call_History.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("call_name","Video Call History");
                    intent.putExtra("type","2");
                    context.startActivity(intent);
                }
            });

        }else if (position==2) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Wallet_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("balance","1");
                    context.startActivity(intent);
                }
            });
        } else if (position==3) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Astro_Setting_Act.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==4) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Review_Activity.class);
                    intent.putExtra("delete","0");
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        }else if (position==5){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Kundli_Quary.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==6) {

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, WaitlistActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });

        } else if (position==7) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, AccountActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==8){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    click.log_out();
                }
            });
        }else if (position==9){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(context, "Coming Soon!", Toast.LENGTH_SHORT).show();
                }
            });

        }else if (position==10) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                    Intent intent = new Intent(context, LiveActivity.class);
//                    intent.putExtra("host", true);
//                    intent.putExtra("liveID", "1");
//                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    context.startActivity(intent);
                    Toast.makeText(context, "Coming Soon!", Toast.LENGTH_SHORT).show();
                }
            });

        }else if (position==11) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Bonus_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });

        }else if (position==12) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, RewardActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });

        }
    }

    @Override
    public int getItemCount() {
        return astro_modals.size();
    }

    public void updateDots(int newDots) {
        this.dots = newDots;
        notifyItemChanged(6);
    }


    public class viewholder extends RecyclerView.ViewHolder{

        ImageView img;
        TextView text;

        CardView dot;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            img = itemView.findViewById(R.id.img);
            text = itemView.findViewById(R.id.text);
            dot = itemView.findViewById(R.id.dot);
        }
    }
    public interface Logout_Click{
        void log_out();
    }
}
