package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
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
import com.astro.paramjyotika.Adapter.Gift_Adapter;
import com.astro.paramjyotika.Adapter.Reviews_Adapter;
import com.astro.paramjyotika.Adapter.Skill_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Gift_Modal;
import com.astro.paramjyotika.Modal.Reviews_Modal;
import com.astro.paramjyotika.Modal.Skill_Modal;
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
import com.zegocloud.uikit.prebuilt.call.invite.ZegoUIKitPrebuiltCallInvitationConfig;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoCallType;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoCallUser;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoInvitationCallListener;
import com.zegocloud.uikit.prebuilt.call.invite.internal.ZegoUIKitPrebuiltCallConfigProvider;
import com.zegocloud.uikit.prebuilt.call.invite.widget.ZegoSendCallInvitationButton;
import com.zegocloud.uikit.service.defines.ZegoUIKitUser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import pl.droidsonroids.gif.GifImageView;

public class Astro_Profile extends AppCompatActivity {

    RecyclerView skill_recycler;

    ArrayList<Skill_Modal> skill_modals;

    TextView astro_about,post_review_btn,astro_names,exp,astro_rating;

    private boolean isExpanded = false;

    RatingBar add_rating;
    EditText edit_name,edit_review;

    TextView sub_review;

    String get_rating,get_name,get_review;
    RecyclerView review_recycler;
    ArrayList<Reviews_Modal> reviews_modals;

    ImageView back_btn;

    ImageView share_btn,astro_img;


    GifImageView gift_btn;

    ArrayList<Gift_Modal> gift_modals;

    RecyclerView gift_recycler;

    ImageView hold_img;

     Handler handler;
     Runnable holdRunnable;

     String perMinuteChargeAudio,perMinuteChargeVideo,wallet,get_id,get_names;

     int video_charge,audio_charge,get_wallet;

     TextView video_charges,audio_charges,see_all,con_amt,new_con_amt;

     LinearLayout audio_btn;

    String astro_name = "Paramjotika Sanjay";

    String randomText;

    String aboutMe,about;
    ZegoSendCallInvitationButton new_voice_call,new_video_call;

    RelativeLayout rating_view;

    String random,calls,currentTime,end_time,durations;

    boolean audioButtonClicked = false;

    String currentDateTime,type,userNames;

    PowerManager.WakeLock wakeLock;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_astro_profile);

        skill_recycler = findViewById(R.id.skill_recycler);
        astro_about = findViewById(R.id.astro_about);
        post_review_btn = findViewById(R.id.post_review_btn);
        review_recycler = findViewById(R.id.review_recycler);
        back_btn = findViewById(R.id.back_btn);
        share_btn = findViewById(R.id.share_btn);
        gift_btn = findViewById(R.id.gift_btn);
        hold_img = findViewById(R.id.hold_img);
        video_charges = findViewById(R.id.video_charge);
        audio_charges = findViewById(R.id.audio_charge);
        new_voice_call = findViewById(R.id.new_voice_call);
        new_video_call = findViewById(R.id.new_video_call);
        audio_btn = findViewById(R.id.audio_btn);
        astro_names = findViewById(R.id.astro_name);
        astro_img = findViewById(R.id.astro_img);
        exp = findViewById(R.id.exp);
        see_all = findViewById(R.id.see_all);
        astro_rating = findViewById(R.id.astro_rating);
        rating_view = findViewById(R.id.rating_view);
        new_con_amt = findViewById(R.id.new_con_amt);
        con_amt = findViewById(R.id.con_amt);

        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        get_id = sharedPreferences.getString("user_id",null);
        get_names = sharedPreferences.getString("u_name",null);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        astro_about.setMovementMethod(LinkMovementMethod.getInstance());

        post_review_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                review_dialog();
            }
        });


        see_all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Review_Activity.class);
                startActivity(intent);
            }
        });

        share_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                share_data();
            }
        });


        gift_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gift_dialog();
            }
        });

        get_reviews_data();


        Call_charges();

        get_profile_api();

        get_user_profile();

//        long appID = 1508349668;
//        String appSign = "be46058af66d19ede816a9167efaffe5ea7e4599fde07eb7b8c96eca46005258";

        String userID = get_id;
        String userName = get_names;


        initCallInviteService(Contains.appID,Contains.appSign,userID,userName);



        handler = new Handler();

        holdRunnable = new Runnable() {
            @Override
            public void run() {
                hideImage();
            }
        };

    }

    @Override
    protected void onResume() {
        super.onResume();

        get_reviews_data();
    }

    void share_data(){
        BitmapDrawable bitmapDrawable = (BitmapDrawable) getResources().getDrawable(R.drawable.astro_img);
        Bitmap bitmap = bitmapDrawable.getBitmap();

        File cachePath = new File(getExternalCacheDir(), "images");
        cachePath.mkdirs();
        File imagePath = new File(cachePath, "image.png");
        try {
            FileOutputStream stream = new FileOutputStream(imagePath);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            stream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Uri contentUri = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".provider", imagePath);

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("images/*");
        intent.setPackage("com.whatsapp");
        intent.putExtra(Intent.EXTRA_STREAM,contentUri);
        intent.putExtra(Intent.EXTRA_TEXT, "Your text here");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(intent);
    }


    private void review_dialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Profile.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.review_dialog,null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        add_rating = view.findViewById(R.id.add_rating);
        edit_name = view.findViewById(R.id.edit_name);
        edit_review = view.findViewById(R.id.edit_review);
        sub_review = view.findViewById(R.id.sub_review);

        sub_review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                 get_rating = String.valueOf(add_rating.getRating());
                 get_name = edit_name.getText().toString().trim();
                 get_review = edit_review.getText().toString().trim();

                if (get_name.isEmpty() || get_review.isEmpty()){
                    Toast.makeText(Astro_Profile.this, "Please Fill All Details", Toast.LENGTH_SHORT).show();
                } else if (get_rating.equals("0.0")) {
                    Toast.makeText(Astro_Profile.this, "Please Fill Star", Toast.LENGTH_SHORT).show();

                } else {
                    add_review_api(get_rating,get_review,get_name);
                   dialog.dismiss();
                }
            }
        });

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.show();

    }

    void add_review_api(String get_rating, String get_review, String get_name){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=addRating", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("jkhash",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Toast.makeText(Astro_Profile.this, "Review Submit", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(getApplicationContext(), Astro_Profile.class));
                        overridePendingTransition(0,0);
                        finish();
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
                params.put("rating",get_rating);
                params.put("comment",get_review);
                params.put("name",get_name);
                return params;
            }
        };
        queue.add(request);
    }

    void get_reviews_data(){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url +"index.php?p=getRating", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        reviews_modals = new ArrayList<>();
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String get_rating = object.getString("rating");
                            String get_id = object.getString("id");
                            String comment = object.getString("comment");
                            String name = object.getString("name");

                            Reviews_Modal modal = new Reviews_Modal();
                            modal.setRating_star(get_rating);
                            modal.setR_user_review(comment);
                            modal.setR_user_name(name);
                            modal.setId(get_id);
                            reviews_modals.add(modal);

                            if (get_rating.equals("0.0")){
                                rating_view.setVisibility(View.GONE);
                            }else {
                                rating_view.setVisibility(View.VISIBLE);
                                double averageRating = calculateAverageRating(reviews_modals);
                                astro_rating.setText(String.format("%.2f", averageRating));

                            }

                        }

                        Reviews_Adapter adapter = new Reviews_Adapter(reviews_modals,getApplicationContext(),3);
                        review_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        review_recycler.setAdapter(adapter);
                    }

                } catch (JSONException e) {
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
                        skill_modals = new ArrayList<>();

                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for(int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String firstName = object.getString("firstName");
                            String lastName = object.getString("lastName");
                            String profileImage = object.getString("profileImage");
                            String skills = object.getString("skills");
                            aboutMe = object.getString("aboutMe");
                            String astroExp = object.getString("astroExp");
                            String  isLive = object.getString("isLive");

                            astro_names.setText(firstName+" "+lastName);
                            exp.setText(astroExp);

                            if (aboutMe==null){
                                astro_about.setVisibility(View.GONE);
                            }else {
                                astro_about.setVisibility(View.VISIBLE);
                                astro_about.setText(about);
                                setTextViewText(false,aboutMe);

                            }

                            if (isLive.equals("1")){
                                audioButtonClicked = false;

                                new_voice_call.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        type = "Audio";
                                        getCurrentDateTime();

                                        if (get_wallet<audio_charge){
                                            Toast.makeText(getApplicationContext(), "Your Balance is Low", Toast.LENGTH_SHORT).show();
                                        }else {
                                            initVoiceButton();

                                        }
                                    }
                                });

                                new_video_call.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        type = "Video";
                                        getCurrentDateTime();

                                        if (get_wallet<video_charge){
                                            Toast.makeText(getApplicationContext(), "Your Balance is Low", Toast.LENGTH_SHORT).show();
                                        }else {
                                            initVideoButton();
                                        }

                                    }
                                });
                            }else {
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


                            String[] skillsArray = skills.split("\\s*,\\s*");
                            for (String skill : skillsArray) {

                                Skill_Modal modal = new Skill_Modal();

                                modal.setSkill_name(skill);
                                skill_modals.add(modal);
                            }

                            String path = Contains.img_path+profileImage;
                            Glide.with(getApplicationContext()).load(path).placeholder(R.drawable.boy).into(astro_img);


                        }

                        skill_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.HORIZONTAL,false));

                        Skill_Adapter adapter = new Skill_Adapter(skill_modals,getApplicationContext());
                        skill_recycler.setAdapter(adapter);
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
    }

    @SuppressLint("MissingInflatedId")
    private void showPopup() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(Astro_Profile.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.home_dialog,null);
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
        offer.setText("Your call has been added to waitlist, you will be notified as soon as Paramjyotika will be online.");

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                dialog.dismiss();
            }
        },4000);

        dialog.show();
    }
    void get_user_profile(){
        try {
            RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
            StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getProfile", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    try {
                        JSONObject jsonObject = new JSONObject(response);

                        Log.d("gdfjjs",response);

                        String get_status = jsonObject.getString("status");

                        if (get_status.equals("200")){
                            String get_data = jsonObject.getString("data");

                            JSONArray jsonArray = new JSONArray(get_data);

                            for(int i=0;i<jsonArray.length();i++){
                                JSONObject object = jsonArray.getJSONObject(i);

                                wallet = object.getString("wallet");

                                String firstName = object.getString("firstName");
                                String lastName = object.getString("lastName");


                                userNames = firstName+" "+lastName;

                                get_wallet = Integer.parseInt(wallet);

                            }
                        }else if (get_status.equals("404")) {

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

    private void setTextViewText(boolean expanded, String aboutMe) {
        String fullText = aboutMe;
        if (fullText.length() > 300) {
            if (expanded) {
                astro_about.setText(fullText);
                makeLinkInTextView(" Read Less", fullText);
            } else {
                String previewText = fullText.substring(0, 300) + "...";
                makeLinkInTextView(" Read More", previewText);
            }
        } else {
            astro_about.setText(fullText);
        }
    }

    private void makeLinkInTextView(String linkText, String displayText) {
        SpannableString spannableString = new SpannableString(displayText + linkText);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(View widget) {
                isExpanded = !isExpanded;
                setTextViewText(isExpanded, aboutMe);
            }
        };
        int start = displayText.length();
        int end = start + linkText.length();
        spannableString.setSpan(clickableSpan, start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        astro_about.setText(spannableString);
    }
    void gift_dialog(){
        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Profile.this);
        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.gift_dialog,null);

        gift_recycler = view.findViewById(R.id.gift_recycler);

        builder.setView(view);
        AlertDialog dialog = builder.create();

       gift_api(dialog);

        dialog.show();

    }
    private void showAndHideImageWithDelay(String gift_img) {
        hold_img.setVisibility(View.VISIBLE);

        // Scale and fade in animation
        ScaleAnimation scaleAnimation = new ScaleAnimation(
                1.0f, 1.2f, // Start and end values for the X axis scaling
                1.0f, 1.2f, // Start and end values for the Y axis scaling
                Animation.RELATIVE_TO_SELF, 0.5f, // Pivot point of X scaling
                Animation.RELATIVE_TO_SELF, 0.5f);
        scaleAnimation.setDuration(700);

        AlphaAnimation fadeIn = new AlphaAnimation(0.0f, 1.0f);
        fadeIn.setDuration(700); // Duration of the animation

        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(fadeIn);
        hold_img.startAnimation(animationSet);

        String path = Contains.img_path+gift_img;
        Glide.with(getApplicationContext()).load(path).into(hold_img);


        handler.postDelayed(holdRunnable, 3000);
    }

    private void hideImage() {
        // Scale back and fade out animation
        ScaleAnimation scaleAnimation = new ScaleAnimation(
                1.2f, 1.0f, // Start and end values for the X axis scaling
                1.2f, 1.0f, // Start and end values for the Y axis scaling
                Animation.RELATIVE_TO_SELF, 0.5f, // Pivot point of X scaling
                Animation.RELATIVE_TO_SELF, 0.5f); // Pivot point of Y scaling
        scaleAnimation.setDuration(700); // Duration of the animation

        AlphaAnimation fadeOut = new AlphaAnimation(1.0f, 0.0f); // Fade out from fully visible to invisible
        fadeOut.setDuration(700); // Duration of the animation
        fadeOut.setFillAfter(true); // Needed to keep the result of the animation

        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(fadeOut);

        animationSet.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                hold_img.setVisibility(View.GONE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });

        hold_img.startAnimation(animationSet);
    }

    void Call_charges(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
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

                            audio_charges.setText("₹ "+perMinuteChargeAudio+"/Min");
                            video_charges.setText("₹ "+perMinuteChargeVideo+"/Min");


                            con_amt.setText("₹ "+perMinuteChargeAudio+"/Min");
                            new_con_amt.setText("₹ "+perMinuteChargeVideo+"/Min");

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
        new_voice_call.setBackgroundResource(R.drawable.bl_outline_bg);
        new_voice_call.setBackgroundColor(getResources().getColor(R.color.green));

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
        new_video_call.setBackgroundResource(R.drawable.video_call_bg);
        calls= "2";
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

                    config.topMenuBarConfig.isVisible = true;
                    config.topMenuBarConfig.buttons.add(ZegoMenuBarButtonName.MINIMIZING_BUTTON);

                    config.hangUpConfirmDialogInfo = new ZegoHangUpConfirmDialogInfo();
                    config.hangUpConfirmDialogInfo.title= "Hangup confirm";
                    config.hangUpConfirmDialogInfo.message= "Do you want to hangup?";
                    config.hangUpConfirmDialogInfo.cancelButtonName= "Cancel";
                    config.hangUpConfirmDialogInfo.confirmButtonName= "Confirm";


                    config.durationConfig.durationUpdateListener = new DurationUpdateListener() {
                        @Override
                        public void onDurationUpdate(long seconds){
                            try {
                                durations = String.valueOf(seconds);
                                if (seconds==1){
                                    currentTime = getCurrentTime();
                                }
                                if (seconds % 60==30) {
                                    if (calls.equals("1")){
                                        call_wallet_deducation(random, calls);
                                    } else if (calls.equals("2")) {
                                        call_wallet_deducation(random, calls);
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
                    releaseWakeLock();
                    end_time = endTime();
                    end_call_api(end_time,durations,currentTime,random);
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

            ZegoUIKitPrebuiltCallService.init(getApplication(), appID, appSign, userID, userName,callInvitationConfig);

        } catch (NullPointerException e){
            e.printStackTrace();
        }
    }

    private void acquireWakeLock() {
        if (wakeLock == null || !wakeLock.isHeld()) {
            PowerManager powerManager = (PowerManager) getSystemService(Context.POWER_SERVICE);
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
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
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
                params.put("userName",userNames);
                params.put("time",currentDateTime);
                params.put("type",type);
                params.put("userId",get_id);

                return params;
            }
        };
        queue.add(request);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(holdRunnable);
      //  ZegoUIKitPrebuiltCallInvitationService.unInit();
    }

    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    private String endTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    void gift_api(AlertDialog dialog){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getGifts", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dsjjsjs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        gift_modals = new ArrayList<>();

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String gift_id = object.getString("id");
                            String gift_name = object.getString("name");
                            String gift_price = object.getString("price");
                            String gift_image = object.getString("image");

                            Gift_Modal modal = new Gift_Modal();
                            modal.setGift_img(gift_image);
                            modal.setGift_txt(gift_name);
                            modal.setGift_price(gift_price);
                            modal.setId(gift_id);
                            modal.setUserId(get_id);

                            gift_modals.add(modal);
                        }

                        gift_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),3));
                        Gift_Adapter adapter = new Gift_Adapter(gift_modals, getApplicationContext(), new Gift_Adapter.Gift_Click() {
                            @Override
                            public void giftclick(String gift_img, String gift_price){
                                randomText = generateRandomText();

                                wallet_deducation(gift_price,randomText,gift_img);
                                dialog.dismiss();

                            }
                        });
                        gift_recycler.setAdapter(adapter);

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

    void wallet_deducation(String gift_price, String randomText, String gift_img){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=walletDeducation", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        showAndHideImageWithDelay(gift_img);

                    } else if (get_status.equals("404")) {
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Astro_Profile.this, get_message+"", Toast.LENGTH_SHORT).show();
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

                parmas.put("userId",get_id);
                parmas.put("amount",gift_price);
                parmas.put("type","3");
                parmas.put("transactionId",randomText);
                return parmas;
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

    private double calculateAverageRating(ArrayList<Reviews_Modal> ratings) {
        if (ratings.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;

        for (Reviews_Modal rating : ratings) {
            sum += Double.parseDouble(rating.getRating_star());
        }

        return sum / ratings.size();
    }

    void call_wallet_deducation(String random, String calls){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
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
                        Toast.makeText(getApplicationContext(), get_message+"", Toast.LENGTH_SHORT).show();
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

    void end_call_api(String end_time, String durations, String currentTime, String random){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url +"index.php?p=callEnd", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String status = jsonObject.getString("status");

                    Log.d("dfjshf",response);

                    if (status.equals("200")){
                        Toast.makeText(getApplicationContext(), "Call End", Toast.LENGTH_SHORT).show();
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