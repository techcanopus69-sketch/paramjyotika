package com.astro.paramjyotika;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;

import com.astro.paramjyotika.Adapter.Service_Adapter;
import com.astro.paramjyotika.Modal.Service_Modal;

import java.util.ArrayList;

public class Services_Activity extends AppCompatActivity {

    ImageView back_btn;

    RecyclerView service_recycler;

    ArrayList<Service_Modal> service_modals;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0,0);
        setContentView(R.layout.activity_services);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(true);
        }



        back_btn= findViewById(R.id.back_btn);
        service_recycler = findViewById(R.id.service_recycler);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        service_data();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(0,0);
    }

    void service_data(){
        service_modals = new ArrayList<>();

        service_modals.add(new Service_Modal("Tarot Card Reading",R.drawable.tarot_card));
        service_modals.add(new Service_Modal("Numberology",R.drawable.numberlogy));
        service_modals.add(new Service_Modal("Match Making",R.drawable.match_making));
        service_modals.add(new Service_Modal("Counsellor",R.drawable.counceller));
        service_modals.add(new Service_Modal("Name Correction",R.drawable.name_correction));
        service_modals.add(new Service_Modal("Face Reading",R.drawable.face_read));
        service_modals.add(new Service_Modal("KP Astrology",R.drawable.kp_astro));
        service_modals.add(new Service_Modal("Abroad Settlement",R.drawable.abroad));
        service_modals.add(new Service_Modal("Switch Word",R.drawable.switch_word));
        service_modals.add(new Service_Modal("Child Study",R.drawable.study));
        service_modals.add(new Service_Modal("Yantra",R.drawable.yantra));

        service_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),2));

        Service_Adapter adapter = new Service_Adapter(service_modals,getApplicationContext());
        service_recycler.setAdapter(adapter);
    }
}