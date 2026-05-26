package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SplashActivity extends AppCompatActivity {

    String getUserId;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);

        findViewById(R.id.img_bg).setAnimation(AnimationUtils.loadAnimation(getApplicationContext(),R.anim.anim_rotation_trbl));

        sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                String get_user_id = sharedPreferences.getString("user_id",null);

                if (get_user_id==null){
                    startActivity(new Intent(getApplicationContext(), LoginActivity.class));
                    finish();
                }else {
                    get_profile_api(get_user_id);
                }

            }
        },1000);

    }

    void get_profile_api(String get_user_id){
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

                            getUserId = object.getString("id");
                            String get_userType = object.getString("userType");
                            if (get_userType.equals("users")){
                                startActivity(new Intent(getApplicationContext(), Home_Activity.class));
                                finish();
                            }else {
                                startActivity(new Intent(getApplicationContext(), Astro_Page.class));
                                finish();
                            }

                            SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedPreferences.edit();
                            editor.putString("user_id",get_user_id);
                            editor.putString("type",get_userType);
                            editor.apply();

                        }
                    }else {

                        String types = sharedPreferences.getString("type",null);

                        if (getUserId==null){
                            startActivity(new Intent(getApplicationContext(), LoginActivity.class));
                            finish();
                        }else {
                            if (types.equals("users")){
                                startActivity(new Intent(getApplicationContext(), Home_Activity.class));
                                finish();
                            }else {
                                startActivity(new Intent(getApplicationContext(), Astro_Page.class));
                                finish();
                            }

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
                params.put("userId",get_user_id);
                return params;
            }
        };

        queue.add(request);
    }
}