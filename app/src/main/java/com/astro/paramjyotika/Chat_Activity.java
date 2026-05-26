    package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

    public class Chat_Activity extends AppCompatActivity {

    TextView male,female,submit_btn,edit_birth_date,edit_birth_time;

    ImageView male_img,female_img,back_btn,notify,cal_btn,timer_btn;

    String get_gender,user_id;

    LinearLayout male_btn,female_btn;

    EditText edit_birth_location,edit_name,edit_number;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        male = findViewById(R.id.male);
        female = findViewById(R.id.female);
        male_img = findViewById(R.id.male_img);
        female_img = findViewById(R.id.female_img);
        male_btn = findViewById(R.id.male_btns);
        female_btn = findViewById(R.id.female_btns);
        back_btn = findViewById(R.id.back_btn);
        notify = findViewById(R.id.notify);
        edit_birth_date = findViewById(R.id.edit_birth_date);
        edit_birth_time = findViewById(R.id.edit_birth_time);
        edit_birth_location = findViewById(R.id.edit_birth_location);
        edit_name = findViewById(R.id.edit_name);
        submit_btn = findViewById(R.id.submit_btn);
        edit_number = findViewById(R.id.edit_number);
        cal_btn = findViewById(R.id.cal_btn);
        timer_btn = findViewById(R.id.timer_btn);


        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);


        male_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                get_gender = "Male";

                male_img.setImageResource(R.drawable.selected_male);
                female_img.setImageResource(R.drawable.female);
                updateSelection();
            }
        });

        notify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Notification_Activity.class));
            }
        });

        cal_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        timer_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show_timer_dialog();
            }
        });

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        female_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               get_gender = "Female";
               female_img.setImageResource(R.drawable.selected_female);
               male_img.setImageResource(R.drawable.male);

                updateSelection();
            }
        });



        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_name = edit_name.getText().toString().trim();
                String get_birth_date = edit_birth_date.getText().toString();
                String get_birth_time = edit_birth_time.getText().toString();
                String get_birth_location = edit_birth_location.getText().toString();
                String get_number = edit_number.getText().toString();

                if (get_name.isEmpty() || get_birth_date.isEmpty() || get_birth_time.isEmpty() || get_gender==null || get_birth_location.isEmpty() || get_number.isEmpty()){
                    Toast.makeText(Chat_Activity.this, "Please Fill All Details", Toast.LENGTH_SHORT).show();
                } else if (get_number.length()<10) {
                    Toast.makeText(Chat_Activity.this, "Please Enter 10 Digit Number", Toast.LENGTH_SHORT).show();

                } else {
                    ask_expert_api(get_name,get_birth_date,get_birth_time,get_birth_location,get_number,get_gender);
                }
            }
        });
     }

        private void updateSelection() {
            male.setSelected(get_gender.equals("Male"));
            female.setSelected(get_gender.equals("Female"));
        }

        private void ask_expert_api(String get_name, String get_birth_date, String get_birth_time, String get_birth_location, String get_number, String get_gender) {
            RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
            StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=saveEnquiry", new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {

                    try {
                        JSONObject jsonObject = new JSONObject(response);

                        Log.d("dfjsja",response);

                        String get_status = jsonObject.getString("status");

                        if (get_status.equals("200")){
                            String get_message = jsonObject.getString("data");
                            Toast.makeText(Chat_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getApplicationContext(), Chat_Activity.class));
                            finish();
                        } else if (get_status.equals("404")) {
                            String get_message = jsonObject.getString("data");
                            Toast.makeText(Chat_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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
                    params.put("name",get_name);
                    params.put("dob",get_birth_date);
                    params.put("birthTime",get_birth_time);
                    params.put("location",get_birth_location);
                    params.put("mobile",get_number);
                    params.put("gender",get_gender);
                    params.put("userId",user_id);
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

            DatePickerDialog datePickerDialog = new DatePickerDialog(Chat_Activity.this,R.style.MyDatePickerDialogTheme,
                    new DatePickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                            try {
                                String createdAt = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);

                                SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
                                Date parsedDate = originalFormat.parse(createdAt);
                                SimpleDateFormat desiredFormat = new SimpleDateFormat("dd-MMM-yyyy");

                                edit_birth_date.setText(desiredFormat.format(parsedDate));
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                        }
                    },
                    year, month, dayOfMonth);

            datePickerDialog.show();
        }

        void show_timer_dialog(){
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(Chat_Activity.this, R.style.MyTimePickerDialogTheme,
                    new TimePickerDialog.OnTimeSetListener() {
                        @Override
                        public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                            // Format the selected time and set it to the EditText
                            String selectedTime = String.format("%02d:%02d", hourOfDay, minute);
                            edit_birth_time.setText(selectedTime);
                        }
                    },
                    hour, minute, false);

            timePickerDialog.show();

        }
}