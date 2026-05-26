package com.astro.paramjyotika;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

public class PolicyActivity extends AppCompatActivity {

    WebView webview;

    ImageView back_btn;

    TextView cate_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_policy);

        webview = findViewById(R.id.webview);
        back_btn = findViewById(R.id.back_btn);
        cate_name = findViewById(R.id.cate_name);

        String type = getIntent().getStringExtra("type");
        

        webview.getSettings().setJavaScriptEnabled(true);
        webview.setWebViewClient(new WebViewClient());
        webview.setWebChromeClient(new WebChromeClient());
        
        if (type.equals("terms")){
            cate_name.setText("Terms and Condition");
            webview.loadUrl("https://paramjyotikasanjay.in/paramjyotika/terms_condition.html");

        } else if (type.equals("policy")) {
            cate_name.setText("Privacy Policy");
            webview.loadUrl("https://paramjyotikasanjay.in/paramjyotika/parmjyotikapolicy.html");
        }



        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }
}