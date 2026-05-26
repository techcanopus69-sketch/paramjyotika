package com.astro.paramjyotika;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.astro.paramjyotika.Fragments.Home_Fragment;
import com.astro.paramjyotika.Fragments.User_Fragment;
import com.astro.paramjyotika.Helper.Contains;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Home_Activity extends AppCompatActivity {

    DrawerLayout drawer;

    NavigationView navigation_view;

    Toolbar main_tool;

    boolean press_back = false;

    Toast toast;

    ImageView wallet_btn;

    BottomNavigationView bottom_view;

    String user_id;

    TextView user_names,bal,rech_text;
    ImageView user_img;

    Button no_button,yes_button;

    ImageView cancel_btn,refresh_btn;

    TextView check_btn;

    RelativeLayout wallet_button;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        setContentView(R.layout.activity_home);

        main_tool = findViewById(R.id.main_tool);
        drawer = findViewById(R.id.drawer);
        navigation_view = findViewById(R.id.navigation_view);
        bottom_view = findViewById(R.id.bottom_view);
        wallet_btn = findViewById(R.id.wallet_btn);
        bal = findViewById(R.id.bal);
        wallet_button = findViewById(R.id.wallet_button);
        refresh_btn = findViewById(R.id.refresh_btn);



        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(Home_Activity.this,drawer,main_tool,R.string.open,R.string.close);
        toggle.syncState();
        drawer.addDrawerListener(toggle);
        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.white));

        loadFragment(new Home_Fragment());

        bottom_items();

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        nav_items();

        refresh_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Home_Activity.class);
                intent.putExtra("offerPopup","");
                startActivity(intent);
            }
        });


        wallet_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Wallet_Activity.class));
            }
        });

        View view = navigation_view.getHeaderView(0);

        user_names = view.findViewById(R.id.user_names);
        user_img = view.findViewById(R.id.user_img);

        get_profile_api();

        String get_offer = getIntent().getStringExtra("offerPopup");

        if (get_offer==null){
            home_dialog();
        }else {

        }

        FirebaseMessaging.getInstance().subscribeToTopic("all")
                .addOnCompleteListener(task -> {
                    String msg = "Subscribed to topic!";
                    if (!task.isSuccessful()) {
                        msg = "Subscription failed.";
                    }
                    Log.d("FCM", msg);
                });

    }

    @Override
    protected void onResume() {
        super.onResume();

        get_profile_api();
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.container, fragment);
        transaction.commit();
    }

    void bottom_items(){

        bottom_view.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int get_id = item.getItemId();
                Fragment selectedFragment = null;

                if (get_id==R.id.home){
                    Intent intent = new Intent(getApplicationContext(), Home_Activity.class);
                    intent.putExtra("offerPopup","");
                    startActivity(intent);
                    overridePendingTransition(0,0);
//                    selectedFragment = new Home_Fragment();
                } else if (get_id==R.id.services) {
                   startActivity(new Intent(getApplicationContext(), Services_Activity.class));

                } else if (get_id==R.id.wallet) {
                    startActivity(new Intent(getApplicationContext(), Wallet_Activity.class));

                }else {
                    selectedFragment = new User_Fragment();
                }

                if (selectedFragment != null) {
                    loadFragment(selectedFragment);
                }

                return true;
            }
        });
    }

    void nav_items(){

        navigation_view.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int get_ids = item.getItemId();

                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

                if (get_ids==R.id.home){
                    Intent intent = new Intent(getApplicationContext(), Home_Activity.class);
                    intent.putExtra("offerPopup","");
                    startActivity(intent);
                    overridePendingTransition(0,0);
                }else if (get_ids==R.id.my_account) {
                    transaction.replace(R.id.container,new User_Fragment());
                    transaction.commit();
                } else if (get_ids==R.id.my_wallet) {
                    startActivity(new Intent(getApplicationContext(), Wallet_Activity.class));
                } else if (get_ids==R.id.as_profile) {
                    startActivity(new Intent(getApplicationContext(), Astro_Profile.class));
                } else if (get_ids==R.id.notify) {
                    startActivity(new Intent(getApplicationContext(), Notification_Activity.class));
                } else {
                    Logout_Dialog();
                }
                drawer.closeDrawers();
                return false;
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (press_back){
            finishAffinity();
            toast.cancel();
        }else {
            press_back = true;
            toast = Toast.makeText(getApplicationContext(),"Please click back again to exit",Toast.LENGTH_SHORT);
            toast.show();
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    press_back = false;
                }
            },1000);
        }
    }
    void get_profile_api(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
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
                            String wallet = object.getString("wallet");


                            user_names.setText(firstName+" "+lastName);
                            bal.setText("₹ "+wallet);

                            String path = Contains.img_path+profileImage;
                            Glide.with(getApplicationContext()).load(path).placeholder(R.drawable.boy).into(user_img);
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

    void Logout_Dialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(Home_Activity.this);
        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.logout_dialog_lyt,null);
        builder.setView(view);

        AlertDialog dialog = builder.create();

        no_button = view.findViewById(R.id.no_button);
        yes_button = view.findViewById(R.id.yes_btn);

        no_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        yes_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear();
                editor.apply();

                startActivity(new Intent(getApplicationContext(),LoginActivity.class));
                finish();

                dialog.dismiss();

            }
        });

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.show();
    }

    @SuppressLint("MissingInflatedId")
    void home_dialog(){
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Home_Activity.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.home_dialog,null);
        builder.setView(view);
        builder.setCancelable(false);

        android.app.AlertDialog dialog = builder.create();

        check_btn = view.findViewById(R.id.check_btn);
        cancel_btn = view.findViewById(R.id.cancel_btn);
        rech_text = view.findViewById(R.id.rech_text);

        cancel_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        check_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), UserRewardActivity.class));
                dialog.dismiss();
            }
        });

        Recharge_data(dialog);

    }

    void Recharge_data(android.app.AlertDialog dialog){
//        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
//        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getValues", new Response.Listener<String>() {
//            @Override
//            public void onResponse(String response) {
//
//                try {
//                    JSONObject jsonObject = new JSONObject(response);
//
//                    String get_status = jsonObject.getString("status");
//
//                    if (get_status.equals("200")){
//                        String get_data = jsonObject.getString("data");
//
//                        JSONArray jsonArray = new JSONArray(get_data);

                        dialog.show();

                        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));


//                        for (int i=0; i<jsonArray.length();i++){
//                            JSONObject object = jsonArray.getJSONObject(0);
//
//                            String get_amt = object.getString("amount");
//                            String get_offer = object.getString("offerType");
//                            String get_off_amt = object.getString("offerAmount");
//                            String id = object.getString("id");
//
//
////                            if (get_offer.equals("value")){
////                                rech_text.setText("Do Recharge ₹ "+get_amt+"/- get ₹ "+get_off_amt+" extra /-");
////                            }else {
////                                rech_text.setText("Do Recharge ₹ "+get_amt+"/- get "+get_off_amt+" % per extra.");
////
////                            }
//                        }else if (get_status.equals("404")){
//                        dialog.dismiss();
//                    }
////                    }
//
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//
//            }
//        });
//        queue.add(request);


    }

}