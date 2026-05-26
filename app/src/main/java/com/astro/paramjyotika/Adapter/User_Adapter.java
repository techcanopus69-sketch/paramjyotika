package com.astro.paramjyotika.Adapter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.astro.paramjyotika.Aboutus_Activity;
import com.astro.paramjyotika.DeleteAccount;
import com.astro.paramjyotika.Edit_Pro_Activity;
import com.astro.paramjyotika.Modal.User_Modal;
import com.astro.paramjyotika.Notification_Activity;
import com.astro.paramjyotika.PolicyActivity;
import com.astro.paramjyotika.R;
import com.astro.paramjyotika.Support_Activity;
import com.astro.paramjyotika.UserRewardActivity;
import com.astro.paramjyotika.Wallet_Activity;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class User_Adapter extends RecyclerView.Adapter<User_Adapter.viewholder> {

    ArrayList<User_Modal> user_modals;
    Context context;

    Dialog_Click dialog_click;

    public User_Adapter(ArrayList<User_Modal> user_modals, Context context,Dialog_Click dialog_click) {
        this.user_modals = user_modals;
        this.context = context;
        this.dialog_click = dialog_click;
    }

    @NonNull
    @Override
    public User_Adapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.user_acty_lyt,parent,false);

        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull User_Adapter.viewholder holder, int position) {

        holder.data_name.setText(user_modals.get(position).getData_name());
        holder.data_img.setImageResource(user_modals.get(position).getData_img());

        if (position==0){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Edit_Pro_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==1) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, UserRewardActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==2) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Wallet_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==3) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Support_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==4) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Aboutus_Activity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==5) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, PolicyActivity.class);
                    intent.putExtra("type","terms");
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==6) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, PolicyActivity.class);
                    intent.putExtra("type","policy");
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==7) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Drawable drawable = context.getResources().getDrawable(R.drawable.astro_img);


                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    Bitmap bitmap = bitmapDrawable.getBitmap();

                    File cachePath = new File(context.getExternalCacheDir(), "images");
                    cachePath.mkdirs();
                    File imagePath = new File(cachePath, "image.png");
                    try {
                        FileOutputStream stream = new FileOutputStream(imagePath);
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                        stream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    Uri contentUri = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", imagePath);

                    Intent intent = new Intent(Intent.ACTION_SEND);
                    intent.setType("images/*");
                    intent.setPackage("com.whatsapp");
                    intent.putExtra(Intent.EXTRA_STREAM,contentUri);
                    intent.putExtra(Intent.EXTRA_TEXT,"https://play.google.com/store/apps/details?id=com.astro.paramjyotika");
                    intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                    try {
                        context.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(context, "WhatsApp is not installed", Toast.LENGTH_SHORT).show();
                    }



                }
            });
        } else if (position==8){
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, DeleteAccount.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                }
            });
        } else if (position==9) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_click.dialog();
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return user_modals.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView data_name;
        ImageView data_img;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            data_img = itemView.findViewById(R.id.data_img);
            data_name = itemView.findViewById(R.id.data_name);
        }
    }
    public interface Dialog_Click{
        void dialog();
    }
}
