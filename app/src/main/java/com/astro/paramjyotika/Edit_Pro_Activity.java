package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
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
import com.bumptech.glide.Glide;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Helper.Image_picker;
import com.github.dhaval2404.imagepicker.ImagePicker;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;

public class Edit_Pro_Activity extends AppCompatActivity {

    EditText first_name,last_name,edit_email;

    TextView edit_dob,save_btn;

    RadioGroup radioGroup;
    RadioButton rt_male,rt_female;

    CircleImageView user_profile;

    String user_id,get_gender,img_base64;

    ImageView calender_btn,camera_btn,back_btn;

    Uri selectedImage;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_pro);

        first_name = findViewById(R.id.first_name);
        last_name = findViewById(R.id.last_name);
        edit_email = findViewById(R.id.edit_emails);
        edit_dob = findViewById(R.id.edit_dob);
        rt_male = findViewById(R.id.male_btn);
        rt_female = findViewById(R.id.female_btn);
        radioGroup = findViewById(R.id.radioGroup);
        user_profile = findViewById(R.id.user_profile);
        calender_btn = findViewById(R.id.calender_btn);
        save_btn = findViewById(R.id.save_btn);
        camera_btn = findViewById(R.id.camera_btn);
        back_btn = findViewById(R.id.back_btn);


        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        get_profile_api();

        calender_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        user_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImagePicker.with(Edit_Pro_Activity.this)
                        .maxResultSize(1080,1080)
                        .compress(1024)
                        .crop()
                        .start(100);
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId==R.id.male_btn) {
                    get_gender = rt_male.getText().toString().trim();
                } else if (checkedId==R.id.female_btn) {
                    get_gender = rt_female.getText().toString().trim();
                }
            }
        });

        save_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_first_name = first_name.getText().toString();
                String get_last_name = last_name.getText().toString();
                String get_email = edit_email.getText().toString();
                String get_dob = edit_dob.getText().toString();

                if (get_first_name.isEmpty() || get_last_name.isEmpty() || get_dob.isEmpty() || get_email.isEmpty()){
                    Toast.makeText(Edit_Pro_Activity.this, "All Field Are Required", Toast.LENGTH_SHORT).show();

                }else {
                    try {

                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
                        Date dobDate = dateFormat.parse(get_dob);

                        Calendar today = Calendar.getInstance();
                        int currentYear = today.get(Calendar.YEAR);
                        int currentMonth = today.get(Calendar.MONTH);
                        int currentDay = today.get(Calendar.DAY_OF_MONTH);

                        Calendar dobCalendar = Calendar.getInstance();
                        dobCalendar.setTime(dobDate);
                        int dobYear = dobCalendar.get(Calendar.YEAR);
                        int dobMonth = dobCalendar.get(Calendar.MONTH);
                        int dobDay = dobCalendar.get(Calendar.DAY_OF_MONTH);


                        int age = currentYear - dobYear;

                        if (dobMonth > currentMonth || (dobMonth == currentMonth && dobDay > currentDay)) {
                            age--;
                        }


                        if (age < 18) {
                            Toast.makeText(Edit_Pro_Activity.this, "You must be 18 or older to update profile", Toast.LENGTH_SHORT).show();
                        } else {
                            update_pro_api(get_first_name,get_last_name,get_email,get_dob,get_gender);
                            update_pro_img();
                        }

                    } catch (ParseException e) {
                        e.printStackTrace();
                        Toast.makeText(Edit_Pro_Activity.this, "Invalid date format", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode==RESULT_OK){
            selectedImage = data.getData();

            if (!selectedImage.equals("")){
                user_profile.setImageURI(selectedImage);
            }
            img_base64 = Image_picker.convertImageToBase64(user_profile,selectedImage);
        }
    }

    private void update_pro_img() {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateProfileImage", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                       String get_message = jsonObject.getString("message");
                        Toast.makeText(Edit_Pro_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
                    } else if (get_status.equals("404")) {
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Edit_Pro_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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
                params.put("userId",user_id);
                params.put("file",img_base64);

                return params;
            }
        };
        queue.add(request);
    }

    private void update_pro_api(String get_first_name, String get_last_name, String get_email, String get_dob, String get_gender) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=updateProfile", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sskdjs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Edit_Pro_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(getApplicationContext(), Home_Activity.class);
                        intent.putExtra("offerPopup","test");
                        startActivity(intent);

                    }else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Edit_Pro_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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

                params.put("firstName",get_first_name);
                params.put("lastName",get_last_name);
                params.put("gender",get_gender);
                params.put("dob",get_dob);
                params.put("email",get_email);
                params.put("userId",user_id);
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

                            String firstName = object.getString("firstName");
                            String lastName = object.getString("lastName");
                            String profileImage = object.getString("profileImage");
                            String email = object.getString("email");
                            String gender = object.getString("gender");
                            String dob = object.getString("dob");

                                first_name.setText(firstName);
                                last_name.setText(lastName);

                                edit_email.setText(email);

                                if (gender.equals("Male")){
                                    rt_male.setChecked(true);
                                }else if (gender.equals("Female")){
                                    rt_female.setChecked(true);
                                }

                                edit_dob.setText(dob);

                            String path = Contains.img_path+profileImage;
                            Glide.with(getApplicationContext()).load(path).placeholder(R.drawable.boy).into(user_profile);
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

        DatePickerDialog datePickerDialog = new DatePickerDialog(Edit_Pro_Activity.this,R.style.MyDatePickerDialogTheme,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                        try {
                            String createdAt = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);

                            SimpleDateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd");
                            Date parsedDate = originalFormat.parse(createdAt);
                            SimpleDateFormat desiredFormat = new SimpleDateFormat("dd-MMM-yyyy");

                            edit_dob.setText(desiredFormat.format(parsedDate));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                },
                year, month, dayOfMonth);

        datePickerDialog.show();
    }
}