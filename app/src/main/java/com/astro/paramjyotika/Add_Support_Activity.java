package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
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

public class Add_Support_Activity extends AppCompatActivity {

    Button sub_button;

    EditText edit_num,edit_mail,edit_add,edit_facebook,edit_insta,edit_twitter;

    ImageView back_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_support);

        sub_button = findViewById(R.id.sub_button);
        edit_num = findViewById(R.id.edit_num);
        edit_mail = findViewById(R.id.edit_mail);
        edit_add = findViewById(R.id.edit_add);
        edit_facebook = findViewById(R.id.edit_facebook);
        edit_insta = findViewById(R.id.edit_insta);
        edit_twitter = findViewById(R.id.edit_twitter);
        back_btn = findViewById(R.id.back_btn);


        get_contact_detials();

        sub_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_num = edit_num.getText().toString();
                String get_mail = edit_mail.getText().toString();
                String get_add = edit_add.getText().toString();
                String get_facebook = edit_facebook.getText().toString();
                String get_insta = edit_insta.getText().toString();
                String get_twitter = edit_twitter.getText().toString();

                if (get_num.isEmpty() || get_mail.isEmpty() || get_add.isEmpty()){
                    Toast.makeText(Add_Support_Activity.this, "All Field Required", Toast.LENGTH_SHORT).show();
                } else if (get_num.length()<10) {
                    Toast.makeText(Add_Support_Activity.this, "Minimum 10 Digit Number", Toast.LENGTH_SHORT).show();
                }else {
                    update_pro_api(get_num,get_mail,get_add,get_facebook,get_insta,get_twitter);
                }
            }
        });

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }

    void get_contact_detials(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url+"index.php?p=getSiteData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("sdjfsd",response);

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject jsonObject1 = jsonArray.getJSONObject(i);

                            String mobile = jsonObject1.getString("mobile");

                            String address = jsonObject1.getString("address");
                            String email = jsonObject1.getString("email");

                            String insta = jsonObject1.getString("insta");
                            String facebook = jsonObject1.getString("facebook");
                            String twitter = jsonObject1.getString("twitter");


                            edit_num.setText(mobile);
                            edit_mail.setText(email);
                            edit_add.setText(address);
                            edit_insta.setText(insta);
                            edit_facebook.setText(facebook);
                            edit_twitter.setText(twitter);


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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();

                return params;
            }
        };
        queue.add(request);
    }
    private void update_pro_api(String get_num, String get_mail, String get_add, String get_facebook, String get_insta, String get_twitter) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateSettings", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sskdjs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Add_Support_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(getApplicationContext(), Astro_Page.class);
                        startActivity(intent);

                    }else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Add_Support_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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

                params.put("mobile",get_num);
                params.put("address",get_add);
                params.put("email",get_mail);
                params.put("insta",get_insta);
                params.put("facebook",get_facebook);
                params.put("twitter", get_twitter);
                return params;
            }
        };
        queue.add(request);
    }

}