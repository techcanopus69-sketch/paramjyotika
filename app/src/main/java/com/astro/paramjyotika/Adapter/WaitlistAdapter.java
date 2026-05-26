package com.astro.paramjyotika.Adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.WaitlistModel;
import com.astro.paramjyotika.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class WaitlistAdapter extends RecyclerView.Adapter<WaitlistAdapter.ViewHolder> {

    ArrayList<WaitlistModel> waitlistModels;
    Context context;

    NotificationClick click;

    TextView noData;

    public WaitlistAdapter(ArrayList<WaitlistModel> waitlistModels, Context context, NotificationClick click, TextView noData) {
        this.waitlistModels = waitlistModels;
        this.context = context;
        this.click = click;
        this.noData = noData;
    }

    @NonNull
    @Override
    public WaitlistAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.waitlist_lyt,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WaitlistAdapter.ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        WaitlistModel model = waitlistModels.get(position);

        holder.userName.setText("UserName : "+model.getName());
        holder.callType.setText("Call Type : "+model.getType());
        holder.reqTime.setText("Requested at : "+model.getTime());
        holder.audioTxt.setText("Audio Call : "+model.getAudioCall()+" Min.");
        holder.videoTxt.setText("Video Call : "+model.getVideoCall()+" Min.");

        holder.sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                click.click(model.getId(),model.getUserId(),model.getToken());
            }
        });

        getNotification(holder.sendBtn,model.getId(),holder.checkImg,holder.sendLinear);

        holder.deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteNotifition(model.getId(),position);
            }
        });



        float audioMin = 0;
        float videoMin = 0;

        try {
            audioMin = Float.parseFloat(model.getAudioCall());
        } catch (NumberFormatException e) {
            audioMin = 0;
        }

        try {
            videoMin = Float.parseFloat(model.getVideoCall());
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
        return waitlistModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView userName,reqTime,callType,sendBtn,videoTxt,audioTxt;

        LinearLayout sendLinear;
        ImageView checkImg;

        AppCompatButton deleteBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            userName = itemView.findViewById(R.id.userName);
            reqTime = itemView.findViewById(R.id.reqTime);
            callType = itemView.findViewById(R.id.callType);
            sendBtn = itemView.findViewById(R.id.sendBtn);
            sendLinear = itemView.findViewById(R.id.sendLinear);
            checkImg = itemView.findViewById(R.id.checkImg);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
            videoTxt = itemView.findViewById(R.id.videoTxt);
            audioTxt = itemView.findViewById(R.id.audioTxt);
        }
    }

    public interface NotificationClick{
      void click(String id, String userId, String token);
    }

    void getNotification(TextView sendBtn, String id, ImageView checkImg, LinearLayout sendLinear){
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("djkfhs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        ArrayList<WaitlistModel> waitlistModels = new ArrayList<>();

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        String userId = "";

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            userId = object.getString("waitlistId");

                            WaitlistModel model = new WaitlistModel();

                            model.setId(userId);

                            waitlistModels.add(model);
                        }

                        boolean isProductinCart = false;

                        for (WaitlistModel modal : waitlistModels){
                            if (id.equals(modal.getId())){
                                isProductinCart = true;
                                break;
                            }
                        }

                        if (isProductinCart){
                            sendBtn.setText("Sent Notifications");
                            sendBtn.setClickable(false);
                            checkImg.setVisibility(View.VISIBLE);
                        }else {
                            sendBtn.setText("Send Notification");
                            sendBtn.setClickable(true);
                            checkImg.setVisibility(View.GONE);
                        }

                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("tableName","notifications");
                return params;
            }
        };

        queue.add(request);
    }

    private void deleteNotifition(String id, int position) {
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=deleteValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dfhs",response);

                    if (get_status.equals("200")){
                        waitlistModels.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, waitlistModels.size());

                        if (waitlistModels.size()>0){
                            noData.setVisibility(View.GONE);
                        }else {
                            noData.setVisibility(View.VISIBLE);
                        }

                        Toast.makeText(context, "Notification Delete", Toast.LENGTH_SHORT).show();
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        }){
            @Nullable
            @Override
            protected Map<String, String> getParams()  {
                Map<String,String> params = new HashMap<>();
                params.put("table","waitlist");
                params.put("id",id);
                return params;
            }
        };
        queue.add(request);
    }
}
