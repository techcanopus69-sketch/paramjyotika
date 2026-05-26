package com.astro.paramjyotika.Fragments;

import static android.content.Context.MODE_PRIVATE;

import static java.security.AccessController.getContext;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Home_Slider_Adapter;
import com.astro.paramjyotika.Astro_Profile;
import com.astro.paramjyotika.Chat_Activity;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Home_Slider_Modal;
import com.astro.paramjyotika.R;
import com.bumptech.glide.Glide;
import com.tencent.mmkv.MMKV;
import com.zegocloud.uikit.plugin.invitation.ZegoInvitationType;
import com.zegocloud.uikit.prebuilt.call.ZegoUIKitPrebuiltCallConfig;
import com.zegocloud.uikit.prebuilt.call.ZegoUIKitPrebuiltCallService;
import com.zegocloud.uikit.prebuilt.call.config.DurationUpdateListener;
import com.zegocloud.uikit.prebuilt.call.config.ZegoCallDurationConfig;
import com.zegocloud.uikit.prebuilt.call.config.ZegoHangUpConfirmDialogInfo;
import com.zegocloud.uikit.prebuilt.call.config.ZegoMenuBarButtonName;
import com.zegocloud.uikit.prebuilt.call.core.invite.ZegoCallInvitationData;
import com.zegocloud.uikit.prebuilt.call.event.CallEndListener;
import com.zegocloud.uikit.prebuilt.call.event.ZegoCallEndReason;
import com.zegocloud.uikit.prebuilt.call.event.ZegoMenuBarButtonClickListener;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationConfig;
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationService;

import com.zegocloud.uikit.prebuilt.call.invite.internal.IncomingCallButtonListener;
import com.zegocloud.uikit.prebuilt.call.invite.internal.OutgoingCallButtonListener;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoCallType;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoCallUser;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoInvitationCallListener;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoUIKitPrebuiltCallConfigProvider;
import com.zegocloud.uikit.prebuilt.call.invite.widget.ZegoSendCallInvitationButton;
import com.zegocloud.uikit.service.defines.ZegoUIKitUser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import de.hdodenhof.circleimageview.CircleImageView;
import me.relex.circleindicator.CircleIndicator3;

public class Home_Fragment extends Fragment {

    ViewPager2 home_slider;

    ArrayList<Home_Slider_Modal> home_slider_modals;

    WebView yt_webview;

    RelativeLayout ask_btn;

    String get_name,get_id,random;

    ZegoSendCallInvitationButton new_voice_call,new_video_call;
    boolean audioButtonClicked = false;

    String wallet,perMinuteChargeAudio,perMinuteChargeVideo;

   String astro_name = "Paramjotika Sanjay";

   int get_wallet,audio_charge,video_charge;

    RelativeLayout rela_data;

    ProgressBar progressBar;

    TextView name_txt,language,exp,audio_ch,video_ch,views,online;

    String calls,currentTime,end_time,durations;

    CircleImageView pro_img;

    CircleIndicator3 dots;

    Handler sliderHandler;

    CardView cardView;

   boolean isUserOnCall = false;

   String userName,type,currentDateTime;

   PowerManager.WakeLock wakeLock;

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view =  inflater.inflate(R.layout.fragment_home_, container, false);

        home_slider = view.findViewById(R.id.home_slider);
        yt_webview = view.findViewById(R.id.yt_webview);
        ask_btn = view.findViewById(R.id.ask_btn);
        new_voice_call = view.findViewById(R.id.new_voice_call);
        new_video_call = view.findViewById(R.id.new_video_call);
        rela_data = view.findViewById(R.id.rela_data);
        progressBar = view.findViewById(R.id.progress_bar);
        name_txt = view.findViewById(R.id.name_txt);
        pro_img = view.findViewById(R.id.pro_img);
        exp = view.findViewById(R.id.exp);
        language = view.findViewById(R.id.language);
        audio_ch = view.findViewById(R.id.audio_ch);
        video_ch = view.findViewById(R.id.video_ch);
        views = view.findViewById(R.id.view);
        dots = view.findViewById(R.id.dots);
        online = view.findViewById(R.id.online);
        cardView = view.findViewById(R.id.cardView);


        slider_home();

        views.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getContext(), Astro_Profile.class));
            }
        });

        Call_charges();

        SharedPreferences sharedPreferences = getContext().getSharedPreferences("userId",MODE_PRIVATE);
        get_name = sharedPreferences.getString("u_name",null);
        get_id = sharedPreferences.getString("user_id",null);


        ask_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), Chat_Activity.class));
                audioButtonClicked = false;
            }
        });

        audioButtonClicked = false;

        MMKV.initialize(requireContext());


//        long appID = 1239308462;
//        String appSign = "eb42455e5f9e3629dc3a3c64eafc6cddec8bbcd65ec92a60c26765fa13425eb3";

        String userID = get_id;
        String userName = get_name;

        VideoData();

        initCallInviteService(Contains.appID,Contains.appSign,userID,userName);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        get_profile_api();
        astro_profile_api();
    }

    void slider_home(){
        RequestQueue queue = Volley.newRequestQueue(getActivity());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getBanner", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");
                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");
                        home_slider_modals = new ArrayList<>();

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String get_image = object.getString("image");

                            Home_Slider_Modal modal = new Home_Slider_Modal();
                            modal.setImages(get_image);

                            home_slider_modals.add(modal);
                        }

                        sliderHandler = new Handler(Looper.getMainLooper());

                        Home_Slider_Adapter adapter = new Home_Slider_Adapter(home_slider_modals,getContext());
                        home_slider.setAdapter(adapter);

                        Runnable slideRunnable = new Runnable() {
                            @Override
                            public void run() {
                                if (!home_slider_modals.isEmpty()) {
                                    int currentItem = home_slider.getCurrentItem();
                                    int nextItem = (currentItem + 1) % home_slider_modals.size();
                                    home_slider.setCurrentItem(nextItem, true);
                                    sliderHandler.postDelayed(this, 3000);
                                }
                            }
                        };
                        sliderHandler.postDelayed(slideRunnable, 3000);

                        dots.setViewPager(home_slider);
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
        queue.add(request);
    }

    void VideoData(){
        RequestQueue queue = Volley.newRequestQueue(getContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String url = object.getString("url");

                            yt_webview.getSettings().setJavaScriptEnabled(true);
                            yt_webview.setWebViewClient(new WebViewClient());
                            yt_webview.setWebChromeClient(new WebChromeClient());

                            yt_webview.setWebViewClient(new WebViewClient() {
                                @Override
                                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                                    if (url.startsWith("https://www.youtube.com/")) {
                                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                                        startActivity(intent);
                                        return true;
                                    }
                                    return false;
                                }
                            });

                            String html = "<html><body><iframe width=\"100%\" height=\"100%\" src=\""+url+"\" title=\"YouTube video player\" frameborder=\"0\" allow=\"accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share\" referrerpolicy=\"strict-origin-when-cross-origin\" allowfullscreen></iframe></body></html>";

                            try {
                                yt_webview.loadData(html, "text/html", "utf-8");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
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
                params.put("tableName","video");
                return params;
            }
        };

        queue.add(request);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (sliderHandler != null) {
            sliderHandler.removeCallbacksAndMessages(null);
        }
    }

    private void initVoiceButton() {
            random = generateRandomText();

            new_voice_call.setIsVideoCall(false);
            String targetUserID ="1";
            String[] split = targetUserID.split(",");
            List<ZegoUIKitUser> users = new ArrayList<>();
            for (String userID : split) {
                String userName = astro_name;
                users.add(new ZegoUIKitUser(userID,userName));
            }
            new_voice_call.setInvitees(users);
            calls = "1";

    }

    private void initVideoButton() {

        random = generateRandomText();

        new_video_call.setIsVideoCall(true);
        String targetUserID ="1";
        String[] split = targetUserID.split(",");
        List<ZegoUIKitUser> users = new ArrayList<>();
        for (String userID : split) {
            String userName = userID + astro_name;
            users.add(new ZegoUIKitUser(userID, userName));
        }
        new_video_call.setInvitees(users);
        calls = "2";


    }

    public void initCallInviteService(long appID, String appSign, String userID, String userName) {

        try {



            ZegoUIKitPrebuiltCallInvitationConfig callInvitationConfig = new ZegoUIKitPrebuiltCallInvitationConfig();


            callInvitationConfig.provider = new ZegoUIKitPrebuiltCallConfigProvider() {
                @Override
                public ZegoUIKitPrebuiltCallConfig requireConfig(ZegoCallInvitationData invitationData) {
                    ZegoUIKitPrebuiltCallConfig config ;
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

                    config.hangUpConfirmDialogInfo = new ZegoHangUpConfirmDialogInfo();
                    config.hangUpConfirmDialogInfo.title= "Hangup confirm";
                    config.hangUpConfirmDialogInfo.message= "Do you want to hangup?";
                    config.hangUpConfirmDialogInfo.cancelButtonName= "Cancel";
                    config.hangUpConfirmDialogInfo.confirmButtonName= "Confirm";


                    config.topMenuBarConfig.isVisible = true;
                    config.topMenuBarConfig.buttons.add(ZegoMenuBarButtonName.MINIMIZING_BUTTON);

                    acquireWakeLock();

                    config.durationConfig.durationUpdateListener = new DurationUpdateListener() {
                        @Override
                        public void onDurationUpdate(long seconds){
                            try {
                                durations = String.valueOf(seconds);
                                if (seconds==1){
                                    currentTime = getCurrentTime();
                                }
                                if (seconds % 60==30) {
                                    if (calls.equals("1")) {
                                        wallet_deducation(random, calls);
                                    } else if (calls.equals("2")) {
                                        wallet_deducation(random, calls);
                                    }
                                }

                            }catch (NullPointerException e){
                                e.printStackTrace();
                            }
                        }
                    };
                    return config;
                }
            };

            ZegoUIKitPrebuiltCallService.events.callEvents.setCallEndListener(new CallEndListener() {
                @Override
                public void onCallEnd(ZegoCallEndReason callEndReason, String jsonObject) {
                    end_time = endTime();
                    end_call_api(end_time,durations,currentTime,random);
                    isUserOnCall = false;
                    releaseWakeLock();
                }
            });


            ZegoUIKitPrebuiltCallService.events.invitationEvents.setInvitationListener(new ZegoInvitationCallListener() {
                @Override
                public void onIncomingCallReceived(String callID, ZegoCallUser caller, ZegoCallType callType, List<ZegoCallUser> callees) {
                    acquireWakeLock();
                }

                @Override
                public void onIncomingCallCanceled(String callID, ZegoCallUser caller) {
                    releaseWakeLock();
                }

                @Override
                public void onIncomingCallTimeout(String callID, ZegoCallUser caller) {
                    releaseWakeLock();
                }

                @Override
                public void onOutgoingCallAccepted(String callID, ZegoCallUser callee) {
                    acquireWakeLock();
                }

                @Override
                public void onOutgoingCallRejectedCauseBusy(String callID, ZegoCallUser callee) {
                    releaseWakeLock();
                   addWaitList();
                }

                @Override
                public void onOutgoingCallDeclined(String callID, ZegoCallUser callee) {
                    releaseWakeLock();
                    addWaitList();
                }

                @Override
                public void onOutgoingCallTimeout(String callID, List<ZegoCallUser> callees) {
                    releaseWakeLock();

                }
            });

            ZegoUIKitPrebuiltCallService.init(getActivity().getApplication(), appID, appSign, userID, userName,callInvitationConfig);


        } catch (NullPointerException e){
            e.printStackTrace();
        }
    }

    private void acquireWakeLock() {
        if (wakeLock == null || !wakeLock.isHeld()) {
            PowerManager powerManager = (PowerManager) getActivity().getSystemService(Context.POWER_SERVICE);
            wakeLock = powerManager.newWakeLock(PowerManager.SCREEN_BRIGHT_WAKE_LOCK | PowerManager.ACQUIRE_CAUSES_WAKEUP, "YourAppName::CallWakeLock");
            wakeLock.acquire();
        }
    }

    private void releaseWakeLock() {
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
            wakeLock = null;
        }
    }


    public void getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        currentDateTime = sdf.format(new Date());
    }
    private void addWaitList() {
        RequestQueue queue = Volley.newRequestQueue(getContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dlsfjk",response);

                    if (get_status.equals("200")){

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

                params.put("tableName","waitlist");
                params.put("act","add");
                params.put("userName",userName);
                params.put("time",currentDateTime);
                params.put("type",type);
                params.put("userId",get_id);

                return params;
            }
        };
        queue.add(request);
    }

    private String generateRandomText() {
        StringBuilder randomTextBuilder = new StringBuilder();
        Random random = new Random();

        // Generate random digits and characters until the length is at least 8
        while (randomTextBuilder.length() < 8) {
            // Generate a random number between 0 and 9
            int randomNum = random.nextInt(10);
            // Generate a random character from A to Z
            char randomChar = (char) (random.nextInt(26) + 'A');

            if (randomTextBuilder.length() % 2 == 0) {
                randomTextBuilder.append(randomNum);
            } else {
                randomTextBuilder.append(randomChar);
            }
        }

        return randomTextBuilder.toString();
    }

    void wallet_deducation(String random, String calls){
        RequestQueue queue = Volley.newRequestQueue(getContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=walletDeducation", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {

                    JSONObject jsonObject = new JSONObject(response);


                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Log.d("dfsjdjk",random);


                    } else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(getContext(), get_message+"", Toast.LENGTH_SHORT).show();
                        ZegoUIKitPrebuiltCallService.endCall();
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
                Map<String,String> parmas = new HashMap<>();



                if (calls.equals("1")){
                    parmas.put("userId",get_id);
                    parmas.put("amount",perMinuteChargeAudio);
                    parmas.put("type",calls);
                    parmas.put("transactionId",random);
                }else if (calls.equals("2")){
                    parmas.put("userId",get_id);
                    parmas.put("amount",perMinuteChargeVideo);
                    parmas.put("type",calls);
                    parmas.put("transactionId",random);
                }

                return parmas;
            }
        };

        queue.add(request);
    }

    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    private String endTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    @Override
    public void onDestroy(){
        super.onDestroy();
        ZegoUIKitPrebuiltCallInvitationService.unInit();

    }

    void get_profile_api(){
        try {
            RequestQueue queue = Volley.newRequestQueue(getActivity());
            StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getProfile", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    try {
                        JSONObject jsonObject = new JSONObject(response);

                        Log.d("gdfjjs",response);

                        String get_status = jsonObject.getString("status");

                        if (get_status.equals("200")){
                            String get_data = jsonObject.getString("data");

                            progressBar.setVisibility(View.GONE);
                            rela_data.setVisibility(View.VISIBLE);

                            JSONArray jsonArray = new JSONArray(get_data);

                            for(int i=0;i<jsonArray.length();i++){
                                JSONObject object = jsonArray.getJSONObject(i);

                                wallet = object.getString("wallet");
                               String firstName = object.getString("firstName");
                               String lastName = object.getString("lastName");

                                get_wallet  = Integer.parseInt(wallet);

                                userName = firstName+" "+lastName;

                            }
                        }else if (get_status.equals("404")) {
                            progressBar.setVisibility(View.VISIBLE);
                            rela_data.setVisibility(View.GONE);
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
        }catch (NullPointerException e){
            e.printStackTrace();
        }

    }

    void astro_profile_api(){
        try {
        RequestQueue queue = Volley.newRequestQueue(getContext().getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("glkdjghs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        progressBar.setVisibility(View.GONE);
                        rela_data.setVisibility(View.VISIBLE);

                        JSONArray jsonArray = new JSONArray(get_data);

                        for(int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String  isLive = object.getString("isLive");
                            String profileImage = object.getString("profileImage");
                            String firstName = object.getString("firstName");
                            String lastName = object.getString("lastName");
                            String astroExp = object.getString("astroExp");
                            String skills = object.getString("skills");

                            // for Experience

                            String txt = "Exp : "+astroExp;
                            SpannableString spannable = new SpannableString(txt);
                            spannable.setSpan(new StyleSpan(Typeface.BOLD), 0, 5, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);


                            if (isLive.equals("1")){
                                cardView.setCardBackgroundColor(getResources().getColor(R.color.new_green));
                                online.setText("Online");
                                online.setTextColor(getResources().getColor(R.color.white));

                                new_voice_call.setOnClickListener(new View.OnClickListener(){
                                    @Override
                                    public void onClick(View v) {
                                        try {
                                            type = "Audio";
                                            getCurrentDateTime();
                                            if (get_wallet<audio_charge){
                                                Toast.makeText(getContext(), "Your balance is Low", Toast.LENGTH_SHORT).show();
                                            }else {
                                                initVoiceButton();
                                                audioButtonClicked = true;
                                            }
                                        }catch (NullPointerException e){
                                            e.printStackTrace();
                                        }

                                    }
                                });

                                new_video_call.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        try {
                                            type = "Video";
                                            getCurrentDateTime();
                                            if (get_wallet<video_charge){
                                                Toast.makeText(getContext(), "Your Balance is Low", Toast.LENGTH_SHORT).show();
                                            } else {
                                                initVideoButton();
                                                audioButtonClicked = true;
                                            }

                                        }catch (NullPointerException e){
                                            e.printStackTrace();
                                        }


                                    }
                                });

                            }else{
                                cardView.setCardBackgroundColor(getResources().getColor(R.color.red));
                                online.setText("Offline");
                                online.setTextColor(getResources().getColor(R.color.white));

                                new_voice_call.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        type = "Audio";
                                        getCurrentDateTime();
                                        addWaitList();
                                       showPopup();
                                    }
                                });

                                new_video_call.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View view) {
                                        type = "Video";
                                        getCurrentDateTime();
                                        addWaitList();
                                        showPopup();
                                    }
                                });
                            }

                            String skill = "Skills : "+skills;
                            SpannableString spannable1 = new SpannableString(skill);
                            spannable1.setSpan(new StyleSpan(Typeface.BOLD), 0, 8, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                            language.setText(spannable1);
                            language.setTextColor(Color.BLACK);
                            language.setSelected(true);

                            exp.setText(spannable);
                            exp.setTextColor(Color.BLACK);


                            name_txt.setText(firstName+" "+lastName);


                            String path = Contains.img_path+profileImage;
                            Glide.with(getContext()).load(path).placeholder(R.drawable.boy).into(pro_img);



//                            if (isLive.equals("1")){
//                                astro.setText("Astrologer is Online");
//                                astro_live();
//                            }else {
//                                astro.setText("Astrologer is Offline");
//                            }


                        }
                    }else if (get_status.equals("404")) {
                        progressBar.setVisibility(View.VISIBLE);
                        rela_data.setVisibility(View.GONE);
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
                params.put("userId","1");
                return params;
            }
        };
        queue.add(request);
        }catch (NullPointerException e){
            e.printStackTrace();
        }
    }

    @SuppressLint("MissingInflatedId")
    private void showPopup() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());

        View view = LayoutInflater.from(getContext()).inflate(R.layout.home_dialog,null);
        builder.setView(view);
        builder.setCancelable(false);

        android.app.AlertDialog dialog = builder.create();

       TextView check_btn = view.findViewById(R.id.check_btn);
       TextView offer = view.findViewById(R.id.offer);
       ImageView cancel_btn = view.findViewById(R.id.cancel_btn);
       CardView cardView = view.findViewById(R.id.cardView);
       ImageView emoji = view.findViewById(R.id.emoji);

       cancel_btn.setVisibility(View.GONE);
       check_btn.setVisibility(View.GONE);
       cardView.setVisibility(View.GONE);
       emoji.setImageResource(R.drawable.sad);
       emoji.setPadding(20,20,20,20);
       offer.setText("Your call has been added to waitList, you will be notified as soon as Paramjyotika will be online.");

       new Handler().postDelayed(new Runnable() {
           @Override
           public void run() {
               dialog.dismiss();
           }
       },4000);

       dialog.show();
    }

    void Call_charges(){
        try {
            RequestQueue queue = Volley.newRequestQueue(getContext());
            StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url+"index.php?p=getSiteData", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    try {
                        JSONObject jsonObject = new JSONObject(response);

                        String get_status = jsonObject.getString("status");

                        if (get_status.equals("200")){
                            String get_data = jsonObject.getString("data");

                            JSONArray jsonArray = new JSONArray(get_data);

                            for (int i=0;i<jsonArray.length();i++){
                                JSONObject object = jsonArray.getJSONObject(i);

                                perMinuteChargeAudio = object.getString("perMinuteChargeAudio");
                                perMinuteChargeVideo = object.getString("perMinuteChargeVideo");

                                String txt = "Audio Ch. : "+"₹ "+perMinuteChargeAudio+" /Min";

                                SpannableString spannable = new SpannableString(txt);
                                spannable.setSpan(new StyleSpan(Typeface.BOLD), 0, 12, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                                audio_ch.setText(spannable);
                                audio_ch.setTextColor(Color.BLACK);

                                String video = "Video Ch. : "+"₹ "+perMinuteChargeVideo+" /Min";

                                SpannableString spannable1 = new SpannableString(video);
                                spannable1.setSpan(new StyleSpan(Typeface.BOLD), 0, 12, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                                video_ch.setText(spannable1);
                                video_ch.setTextColor(Color.BLACK);

                                video_charge = Integer.parseInt(perMinuteChargeVideo);

                                audio_charge = Integer.parseInt(perMinuteChargeAudio);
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
            });

            queue.add(request);
        }catch (NullPointerException e){
            e.printStackTrace();
        }

    }

//    void astro_live(){
//        live_astro.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (astro.getText().toString().equals("Astrologer is Online")){
//                    Intent intent = new Intent(getActivity(), LiveActivity.class);
//                    intent.putExtra("liveID","1");
//                    startActivity(intent);
//                }else {
//                    Toast.makeText(getContext(), "Astro is Offline", Toast.LENGTH_SHORT).show();
//                }
//
//            }
//        });
//    }
    void end_call_api(String end_time, String durations, String currentTime, String random){
        RequestQueue queue = Volley.newRequestQueue(getContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url +"index.php?p=callEnd", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String status = jsonObject.getString("status");

                    Log.d("dfjshf",response);

                    if (status.equals("200")){
                        Toast.makeText(getContext(), "Call End", Toast.LENGTH_SHORT).show();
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
                params.put("startTime",currentTime);
                params.put("endTime", end_time);
                params.put("transactionId",random);
                params.put("userId",get_id);
                params.put("duration",durations);

                return params;
            }
        };

        queue.add(request);
    }

}