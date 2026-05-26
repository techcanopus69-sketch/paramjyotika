package com.astro.paramjyotika.Adapter;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.AccountActivity;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.AccountModel;
import com.astro.paramjyotika.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AccountAdapter extends RecyclerView.Adapter<AccountAdapter.viewholder> {

    ArrayList<AccountModel> accountModels;
    Activity context;

    public AccountAdapter(ArrayList<AccountModel> accountModels, Activity context) {
        this.accountModels = accountModels;
        this.context = context;
    }

    @NonNull
    @Override
    public AccountAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.delete_account_lyt,parent,false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AccountAdapter.viewholder holder, @SuppressLint("RecyclerView") int position) {

        AccountModel model = accountModels.get(position);

        holder.reasonTxt.setText("Reason : "+model.getReason());
        holder.desTxt.setText("Description : "+model.getDes());
        holder.nameTxt.setText("Name : "+model.getUserName());

        holder.deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteUser(position,model.getUserId(),model.getId());
            }
        });
    }


    @Override
    public int getItemCount() {
        return accountModels.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {

        TextView reasonTxt,desTxt,deleteBtn,nameTxt;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            reasonTxt = itemView.findViewById(R.id.reasonTxt);
            desTxt = itemView.findViewById(R.id.desTxt);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
            nameTxt = itemView.findViewById(R.id.nameTxt);
        }
    }
    private void deleteUser(int position, String userId, String id) {
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=deleteValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        deleteApi(position,id);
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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();
                params.put("table","users");
                params.put("id",userId);
                return params;
            }
        };

        queue.add(request);
    }

    private void deleteApi(int position, String id) {
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=deleteValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Toast.makeText(context, "Account Delete Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(context, AccountActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        context.startActivity(intent);
                        context.overridePendingTransition(0,0);
                        context.finish();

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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();
                params.put("table","deleteRequest");
                params.put("id",id);
                return params;
            }
        };

        queue.add(request);
    }

}
