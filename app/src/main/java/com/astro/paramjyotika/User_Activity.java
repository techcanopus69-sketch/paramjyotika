package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.google.firebase.messaging.FirebaseMessaging;
import com.tencent.mmkv.MMKV;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class User_Activity extends AppCompatActivity {

    RadioGroup radioGroup;

    RadioButton male_btn,female_btn;

    TextView dob,sign_up_btn;

    ImageView calender_img;

    String get_mobile,get_gender,token;

    EditText edit_fst_name,edit_last_name,edit_email,edit_reffer;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);


        radioGroup = findViewById(R.id.radioGroup);
        male_btn = findViewById(R.id.male_btn);
        female_btn = findViewById(R.id.female_btn);
        dob = findViewById(R.id.dob);
        calender_img = findViewById(R.id.calender_img);
        sign_up_btn = findViewById(R.id.sign_up_btn);
        edit_fst_name = findViewById(R.id.edit_fst_name);
        edit_reffer = findViewById(R.id.edit_reffer);
        edit_last_name = findViewById(R.id.edit_last_name);
        edit_email = findViewById(R.id.edit_email);

        get_mobile = getIntent().getStringExtra("number");

        MMKV.initialize(this);

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId==R.id.male_btn) {
                    get_gender = male_btn.getText().toString().trim();
                } else if (checkedId==R.id.female_btn) {
                    get_gender = female_btn.getText().toString().trim();
                }
            }
        });

        calender_img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });


        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        Log.w("FCM", "Fetching FCM registration token failed", task.getException());
                        return;
                    }

                    token = task.getResult();

                });

        sign_up_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_first_name = edit_fst_name.getText().toString();
                String get_reffer = edit_reffer.getText().toString();
                String get_last_name = edit_last_name.getText().toString();
                String get_email = edit_email.getText().toString();
                String get_dob = dob.getText().toString();

                if (get_first_name.isEmpty() || get_last_name.isEmpty() || get_dob.isEmpty() || get_gender==null){
                    Toast.makeText(User_Activity.this, "All Field Are Required", Toast.LENGTH_SHORT).show();
                }else {
                    try {
                        // Parse the DOB to calculate the age
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
                        Date dobDate = dateFormat.parse(get_dob);

                        // Get the current date to calculate age
                        Calendar today = Calendar.getInstance();
                        int currentYear = today.get(Calendar.YEAR);
                        int currentMonth = today.get(Calendar.MONTH);
                        int currentDay = today.get(Calendar.DAY_OF_MONTH);

                        // Get the year, month, and day from the user's DOB
                        Calendar dobCalendar = Calendar.getInstance();
                        dobCalendar.setTime(dobDate);
                        int dobYear = dobCalendar.get(Calendar.YEAR);
                        int dobMonth = dobCalendar.get(Calendar.MONTH);
                        int dobDay = dobCalendar.get(Calendar.DAY_OF_MONTH);

                        // Calculate age
                        int age = currentYear - dobYear;

                        // If the birthdate hasn't occurred yet this year, subtract one from the age
                        if (dobMonth > currentMonth || (dobMonth == currentMonth && dobDay > currentDay)) {
                            age--;
                        }

                        // Check if the user is under 18
                        if (age < 18) {
                            Toast.makeText(User_Activity.this, "You must be 18 or older to sign up", Toast.LENGTH_SHORT).show();
                        } else {
                            // Proceed with the signup API call if age is 18 or older
                            signup_api(get_first_name, get_last_name, get_email, get_dob,get_reffer);
                        }

                    } catch (ParseException e) {
                        e.printStackTrace();
                        Toast.makeText(User_Activity.this, "Invalid date format", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }

    private void signup_api(String get_first_name, String get_last_name, String get_email, String get_dob, String get_reffer) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=signup", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dsjdfja",response);

                    if (get_status.equals("200")){
                        String get_message = jsonObject.getString("message");

                        String get_user_id = jsonObject.getString("userId");
                        String get_userType = jsonObject.getString("userType");
                        String f_name = jsonObject.getString("firstName");
                        String l_name = jsonObject.getString("lastName");

                        String full_name = f_name+" "+l_name;

                        addToken(get_user_id);

                        if (get_userType.equals("users")){
                            startActivity(new Intent(getApplicationContext(), Home_Activity.class));
                            finish();
                        }else {
                            startActivity(new Intent(getApplicationContext(), Astro_Page.class));
                            finish();
                        }

                        MMKV.defaultMMKV().putString("user_id", get_user_id);
                        MMKV.defaultMMKV().putString("user_name", full_name);

                        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("user_id",get_user_id);
                        editor.putString("type",get_userType);
                        editor.putString("u_name",full_name);
                        editor.apply();


                        Toast.makeText(User_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
                    } else if (get_status.equals("404")) {
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(User_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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
                params.put("mobile",get_mobile);
                params.put("firstName",get_first_name);
                if (get_reffer != null && !get_reffer.trim().isEmpty()) {
                    params.put("referalCode", get_reffer);
                }
                params.put("lastName",get_last_name);
                params.put("gender",get_gender);
                params.put("dob",get_dob);
                params.put("email",get_email);

                return params;
            }
        };
        queue.add(request);
    }

    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(User_Activity.this,R.style.MyDatePickerDialogTheme,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                        try {
                            String createdAt = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);

                            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date parsedDate = originalFormat.parse(createdAt);
                            SimpleDateFormat desiredFormat = new SimpleDateFormat("dd-MMM-yyyy");

                            dob.setText(desiredFormat.format(parsedDate));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                },
                year, month, dayOfMonth);

        datePickerDialog.show();
    }

    private void addToken(String get_user_id){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Log.d("dfksdjf",response);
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
                params.put("tableName","users");
                params.put("act","edit");
                params.put("id",get_user_id);
                params.put("token",token);
                return params;
            }
        };
        queue.add(request);
    }
}