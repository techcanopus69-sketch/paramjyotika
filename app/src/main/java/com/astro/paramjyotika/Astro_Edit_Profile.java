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

public class Astro_Edit_Profile extends AppCompatActivity {

    EditText first_name,last_name,edit_email,edit_skills,edit_exp,edit_about;

    TextView edit_dob,save_btn;

    RadioGroup radioGroup;
    RadioButton rt_male,rt_female;

    CircleImageView astro_profile;

    String get_gender,img_base64;

    ImageView calender_btn,camera_btn,back_btn;

    Uri selectedImage;

    String user_id;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_astro_edit_profile);

        first_name = findViewById(R.id.first_name);
        last_name = findViewById(R.id.last_name);
        edit_email = findViewById(R.id.edit_emails);
        edit_dob = findViewById(R.id.edit_dob);
        rt_male = findViewById(R.id.male_btnss);
        rt_female = findViewById(R.id.female_btnss);
        radioGroup = findViewById(R.id.radioGroup);
        astro_profile = findViewById(R.id.astro_profile);
        calender_btn = findViewById(R.id.calender_btn);
        save_btn = findViewById(R.id.save_btn);
        camera_btn = findViewById(R.id.camera_btn);
        back_btn = findViewById(R.id.back_btn);
        edit_skills = findViewById(R.id.edit_skills);
        edit_exp = findViewById(R.id.edit_exp);
        edit_about = findViewById(R.id.edit_about);

        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("userId",MODE_PRIVATE);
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

        astro_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImagePicker.with(Astro_Edit_Profile.this)
                        .maxResultSize(1080,1080)
                        .compress(1024)
                        .crop()
                        .start(100);
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId==R.id.male_btnss) {
                    get_gender = rt_male.getText().toString().trim();
                } else if (checkedId==R.id.female_btnss) {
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
                String get_skills = edit_skills.getText().toString();
                String get_exp = edit_exp.getText().toString();
                String get_about = edit_about.getText().toString();

                update_pro_api(get_first_name,get_last_name,get_email,get_dob,get_gender,get_skills,get_exp,get_about);
                update_pro_img();
            }
        });
    }

    private void update_pro_api(String get_first_name, String get_last_name, String get_email, String get_dob, String get_gender, String get_skills, String get_exp, String get_about) {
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
                        Toast.makeText(Astro_Edit_Profile.this, get_message+"", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(getApplicationContext(), Astro_Page.class);
                        startActivity(intent);

                    }else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Astro_Edit_Profile.this, get_message+"", Toast.LENGTH_SHORT).show();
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
                params.put("skills", get_skills);
                params.put("aboutMe",get_about);
                params.put("astroExp",get_exp);
                params.put("userId","1");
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
                            String skills = object.getString("skills");
                            String aboutMe = object.getString("aboutMe");
                            String astroExp = object.getString("astroExp");

                            first_name.setText(firstName);
                            last_name.setText(lastName);

                            edit_email.setText(email);
                            edit_exp.setText(astroExp);
                            edit_about.setText(aboutMe);
                            edit_skills.setText(skills);

                            if (gender.equals("male") || gender.equals("Male")){
                                rt_male.setChecked(true);
                            }else if (gender.equals("female") || gender.equals("Female")){
                                rt_female.setChecked(true);
                            }

                            edit_dob.setText(dob);

                            String path = Contains.img_path+profileImage;
                            Glide.with(getApplicationContext()).load(path).placeholder(R.drawable.boy).into(astro_profile);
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
                params.put("userId","1");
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

        DatePickerDialog datePickerDialog = new DatePickerDialog(Astro_Edit_Profile.this,R.style.MyDatePickerDialogTheme,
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
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode==RESULT_OK){
            selectedImage = data.getData();

            if (!selectedImage.equals("")){
                astro_profile.setImageURI(selectedImage);
            }
            img_base64 = Image_picker.convertImageToBase64(astro_profile,selectedImage);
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
                        Toast.makeText(Astro_Edit_Profile.this, get_message+"", Toast.LENGTH_SHORT).show();
                    } else if (get_status.equals("404")) {
                        String get_message = jsonObject.getString("message");
                        Toast.makeText(Astro_Edit_Profile.this, get_message+"", Toast.LENGTH_SHORT).show();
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
                params.put("file",img_base64);

                return params;
            }
        };
        queue.add(request);
    }
}