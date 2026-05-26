package com.astro.paramjyotika.Fragments;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.astro.paramjyotika.Adapter.User_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.LoginActivity;
import com.astro.paramjyotika.Modal.User_Modal;
import com.astro.paramjyotika.R;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class User_Fragment extends Fragment {

    RecyclerView user_recycler;

    ArrayList<User_Modal> user_modals;

    TextView user_name,user_email,user_reffer;

    ImageView u_profile;

    String user_id;

    Button no_btn,yes_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.fragment_user_, container, false);

        user_recycler = view.findViewById(R.id.user_recycler);
        user_name = view.findViewById(R.id.user_name);
        u_profile = view.findViewById(R.id.u_profile);
        user_email = view.findViewById(R.id.user_email);
        user_reffer = view.findViewById(R.id.user_reffer);


        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        user_data();

        return view;
    }

    void user_data(){

        user_modals = new ArrayList<>();

        user_modals.add(new User_Modal("Edit Profile",R.drawable.user_icon));
        user_modals.add(new User_Modal("Get Rewards",R.drawable.rewards_img));
        user_modals.add(new User_Modal("My Wallet",R.drawable.wallet2));
        user_modals.add(new User_Modal("Contact Us",R.drawable.about_icon));
        user_modals.add(new User_Modal("About Us",R.drawable.about_icon));
        user_modals.add(new User_Modal("Terms & Conditions",R.drawable.about_icon));
        user_modals.add(new User_Modal("Privacy Policy",R.drawable.about_icon));
        user_modals.add(new User_Modal("Share App",R.drawable.share));
        user_modals.add(new User_Modal("Delete Account",R.drawable.delete));
        user_modals.add(new User_Modal("Logout",R.drawable.log_out));

        user_recycler.setLayoutManager(new LinearLayoutManager(getContext(),RecyclerView.VERTICAL,false));

        User_Adapter adapter = new User_Adapter(user_modals, getContext(), new User_Adapter.Dialog_Click() {
            @Override
            public void dialog() {
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

                View view = LayoutInflater.from(getContext()).inflate(R.layout.logout_dialog_lyt,null);

                builder.setView(view);

                AlertDialog dialog = builder.create();

                no_btn = view.findViewById(R.id.no_button);
                yes_btn = view.findViewById(R.id.yes_btn);

                no_btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                yes_btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("userId",MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.clear();
                        editor.apply();

                        startActivity(new Intent(getActivity(), LoginActivity.class));
                        getActivity().finish();
                        dialog.dismiss();
                    }
                });
                dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                dialog.show();
            }
        });
        user_recycler.setAdapter(adapter);

        get_profile_api();
    }
    void get_profile_api(){
        RequestQueue queue = Volley.newRequestQueue(getActivity());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdfhas",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for(int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String firstName = object.getString("firstName");
                            String lastName = object.getString("lastName");
                            String profileImage = object.getString("profileImage");
                            String email = object.getString("email");
                            String referalCode = object.getString("referalCode");


                            if (email.equals("null")){
                                user_name.setText(firstName+" "+lastName);
                                user_email.setVisibility(View.GONE);
                            }else{
                                user_name.setText(firstName+" "+lastName);
                                user_email.setText(email);
                                user_email.setVisibility(View.VISIBLE);
                            }

                            user_reffer.setText("Referral Code: "+referalCode);

                            String path = Contains.img_path+profileImage;
                            Glide.with(getActivity()).load(path).placeholder(R.drawable.boy).into(u_profile);
                        }
                    }

                } catch (Exception e) {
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
                params.put("userId",user_id);
                return params;
            }
        };

        queue.add(request);
    }
}