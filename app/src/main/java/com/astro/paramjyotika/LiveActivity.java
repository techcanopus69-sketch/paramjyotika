package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.zegocloud.uikit.prebuilt.livestreaming.ZegoUIKitPrebuiltLiveStreamingConfig;
import com.zegocloud.uikit.prebuilt.livestreaming.ZegoUIKitPrebuiltLiveStreamingFragment;
import com.zegocloud.uikit.prebuilt.livestreaming.core.ZegoDialogInfo;
import com.zegocloud.uikit.prebuilt.livestreaming.internal.components.ZegoLeaveLiveStreamingListener;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LiveActivity extends AppCompatActivity {

    String get_name,get_id;

    boolean isHost;

    String liveID;

    ZegoUIKitPrebuiltLiveStreamingConfig config;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_live);

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        get_name = sharedPreferences.getString("u_name",null);
        get_id = sharedPreferences.getString("user_id",null);

        isHost = getIntent().getBooleanExtra("host", false);
        liveID = getIntent().getStringExtra("liveID");


        addFragment();

    }
    private void addFragment() {
        long appID = 583815624;
        String appSign = "67d50d64399c3391c406a399c03164a1db77775410cb6d4a629ed7f07b17823c";



        if (isHost) {
            online_astro_api();
            config = ZegoUIKitPrebuiltLiveStreamingConfig.host();
        } else {
            config =  ZegoUIKitPrebuiltLiveStreamingConfig.audience();
        }

        config.translationText.startLiveStreamingButton = "Start Live";
        config.translationText.noHostOnline = "No host online";

        ZegoDialogInfo confirmDialogInfo = new ZegoDialogInfo();
        confirmDialogInfo.title= "Leave confirm";
        confirmDialogInfo.message= "Do you want to leave?";
        confirmDialogInfo.cancelButtonName= "Cancel";
        confirmDialogInfo.confirmButtonName= "Confirm";
        config.confirmDialogInfo = confirmDialogInfo;


        config.leaveLiveStreamingListener = new ZegoLeaveLiveStreamingListener() {
            @Override
            public void onLeaveLiveStreaming(){
                if (isHost){
                    offline_astro_api();
                    finish();
                }else {
                    finish();
                }
            }
        };


        ZegoUIKitPrebuiltLiveStreamingFragment fragment = ZegoUIKitPrebuiltLiveStreamingFragment.newInstance(
                appID, appSign, get_id, get_name, liveID, config);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.live_container, fragment)
                .commitNow();
    }
    private void online_astro_api() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sskdjs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();

                params.put("userId","1");
                params.put("isLive","1");
                return params;
            }
        };
        queue.add(request);
    }

    private void offline_astro_api() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("gjdfgjhd",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();

                params.put("userId","1");
                params.put("isLive","0");
                return params;
            }
        };
        queue.add(request);
    }

    @Override
    public void onBackPressed() {
    }
}