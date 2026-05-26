package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Astro_Adapter;
import com.astro.paramjyotika.Adapter.WaitlistAdapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Astro_Modal;
import com.astro.paramjyotika.Modal.WaitlistModel;
import com.bumptech.glide.Glide;
import com.tencent.mmkv.MMKV;
import com.zegocloud.uikit.plugin.invitation.ZegoInvitationType;
import com.zegocloud.uikit.prebuilt.call.ZegoUIKitPrebuiltCallConfig;
import com.zegocloud.uikit.prebuilt.call.config.ZegoCallDurationConfig;
import com.zegocloud.uikit.prebuilt.call.config.ZegoMenuBarButtonName;
import com.zegocloud.uikit.prebuilt.call.core.invite.ZegoCallInvitationData;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationConfig;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationService;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoUIKitPrebuiltCallConfigProvider;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class   Astro_Page extends AppCompatActivity {

    RecyclerView astro_recycler;

    ArrayList<Astro_Modal> astro_modals;

    String get_name,get_id;

    boolean press_back = false;

    Toast toast;

    Button no_button,yes_button;

    Switch switchBtn;
    int dots;

    Astro_Adapter adapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_astro_page);

        astro_recycler = findViewById(R.id.astro_recycler);
        switchBtn = findViewById(R.id.switchBtn);


        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        get_name = sharedPreferences.getString("u_name",null);
        get_id = sharedPreferences.getString("user_id",null);

        MMKV.initialize(this);

//        long appID = 1508349668;
//        String appSign = "be46058af66d19ede816a9167efaffe5ea7e4599fde07eb7b8c96eca46005258";

        String userID = get_id;
        String userName = get_name;

        initCallInviteService(getApplication(),Contains.appID,Contains.appSign,userID,userName);


        astro_settings();

        get_profile_api();

        Waitlist_Data();
    }

    private void updateStatus(String s) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dfsdh",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                      startActivity(new Intent(getApplicationContext(),Astro_Page.class));
                      finish();
                      overridePendingTransition(0,0);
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
                params.put("userId",get_id);
                params.put("isLive",s);
                return params;
            }
        };

        queue.add(request);
    }

    private void pushNotification(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url2 + "pushNotification.php", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String getName = jsonObject.getString("name");

                    Log.d("dfksjf",getName);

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
                params.put("title","Connect with Paramjyotika");
                params.put("body","Paramjyotika is Online, Connect now.\uD83C\uDF81 ✨");
                params.put("token","all");
                return params;
            }
        };

        queue.add(request);
    }

    void get_profile_api(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("gfjss",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for(int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String live = object.getString("isLive");

                            if (live.equals("1")){
                                switchBtn.setChecked(true);
                                Update();
                            }else {
                                Update();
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
                params.put("userId",get_id);
                return params;
            }
        };

        queue.add(request);
    }

    void astro_settings(){
        astro_modals = new ArrayList<>();
        astro_modals.add(new Astro_Modal("Audio Call",R.drawable.telephone));
        astro_modals.add(new Astro_Modal("Video Call",R.drawable.video_camera));
        astro_modals.add(new Astro_Modal("Wallet",R.drawable.wallet));
        astro_modals.add(new Astro_Modal("Setting",R.drawable.settings));
        astro_modals.add(new Astro_Modal("Reviews",R.drawable.review));
        astro_modals.add(new Astro_Modal("Kundlis",R.drawable.review));
        astro_modals.add(new Astro_Modal("Waitlist",R.drawable.waitlist));
        astro_modals.add(new Astro_Modal("Delete Account \nRequest",R.drawable.bin));
        astro_modals.add(new Astro_Modal("Log out",R.drawable.logout1));
        astro_modals.add(new Astro_Modal("Chat",R.drawable.chat));
        astro_modals.add(new Astro_Modal("Go Live",R.drawable.live));
        astro_modals.add(new Astro_Modal("Bonus",R.drawable.bonus));
        astro_modals.add(new Astro_Modal("Reward",R.drawable.reward));


        astro_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),2));
        adapter = new Astro_Adapter(astro_modals, getApplicationContext(), new Astro_Adapter.Logout_Click() {
            @Override
            public void log_out() {
                Logout_Dialog();
            }
        });
        astro_recycler.setAdapter(adapter);
        adapter.notifyDataSetChanged();

    }

    void Update(){
        switchBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b) {
                    pushNotification();
                    updateStatus("1");
                } else {
                    updateStatus("0");
                }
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
    public void initCallInviteService(Application application, long appID, String appSign, String userID, String userName) {

        ZegoUIKitPrebuiltCallInvitationConfig callInvitationConfig = new ZegoUIKitPrebuiltCallInvitationConfig();

        callInvitationConfig.provider = new ZegoUIKitPrebuiltCallConfigProvider() {
            @Override
            public ZegoUIKitPrebuiltCallConfig requireConfig(ZegoCallInvitationData invitationData) {
                ZegoUIKitPrebuiltCallConfig config = null;
                boolean isVideoCall = invitationData.type == ZegoInvitationType.VIDEO_CALL.getValue();
                boolean isGroupCall = invitationData.invitees.size() > 1;
                if (isVideoCall && isGroupCall) {
                    config = ZegoUIKitPrebuiltCallConfig.groupVideoCall();
                } else if (!isVideoCall && isGroupCall) {
                    config = ZegoUIKitPrebuiltCallConfig.groupVoiceCall();
                } else if (!isVideoCall) {
                    config = ZegoUIKitPrebuiltCallConfig.oneOnOneVoiceCall();
                } else {
                    config = ZegoUIKitPrebuiltCallConfig.oneOnOneVideoCall();
                }
                config.durationConfig = new ZegoCallDurationConfig();
                config.durationConfig.isVisible = true;

                config.topMenuBarConfig.isVisible = true;
                config.topMenuBarConfig.buttons.add(ZegoMenuBarButtonName.MINIMIZING_BUTTON);

                return config;
            }
        };

        ZegoUIKitPrebuiltCallInvitationService.init(application, appID, appSign, userID, userName,
                callInvitationConfig);

    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        ZegoUIKitPrebuiltCallInvitationService.unInit();
    }
    void Logout_Dialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Page.this);
        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.logout_dialog_lyt,null);
        builder.setView(view);

        AlertDialog dialog = builder.create();

        no_button = view.findViewById(R.id.no_button);
        yes_button = view.findViewById(R.id.yes_btn);

        no_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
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

    void Waitlist_Data(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dfjh",response);

                    if (get_status.equals("200")){

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        dots = jsonArray.length();
                        if (adapter != null) {
                            adapter.updateDots(dots);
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
                params.put("tableName","waitlist");
                return params;
            }
        };

        queue.add(request);
    }
}