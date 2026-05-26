package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class EditRewardActivity extends AppCompatActivity {

    EditText get_details_bonus,get_amount_bonus;

    ProgressBar progress_bar_Bonus;

    RadioGroup radio_group;

    RadioButton activeStatus,InActiveStatus;

    TextView submit_btn_bonus,cate_nameedit_reward;

    RelativeLayout rltv;

    ImageView back_btn;

    String get_id;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_reward);

        get_details_bonus=findViewById(R.id.get_details_bonusedit_reward);
        get_amount_bonus=findViewById(R.id.get_amount_bonusedit_reward);
        activeStatus=findViewById(R.id.activeStatusedit_reward);
        progress_bar_Bonus=findViewById(R.id.progress_bar_edit_reward);
        back_btn=findViewById(R.id.back_btn);
        InActiveStatus=findViewById(R.id.InActiveStatusedit_reward);
        radio_group=findViewById(R.id.radio_groupedit_reward);
        cate_nameedit_reward=findViewById(R.id.cate_nameedit_reward);
        submit_btn_bonus=findViewById(R.id.submit_btn_edit_reward);
        rltv=findViewById(R.id.rltvedit_reward);
        back_btn.setOnClickListener(v->onBackPressed());
        get_id=getIntent().getStringExtra("id");

        if (get_id.isEmpty()){
            cate_nameedit_reward.setText("Add Reward");
            add_data();
        }else {

            cate_nameedit_reward.setText("Edit Reward");
            get_data();
        }


    }
    void get_data(){
        RequestQueue requestQueue1= Volley.newRequestQueue(getApplicationContext());
        StringRequest stringRequest1=new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject=new JSONObject(response);
                    Log.d("jhvgyuwqgdjhbywe",response);

                    String get_sts=jsonObject.getString("status");

                    if (get_sts.equals("200")) {
                        String get_msz = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_msz);
                        for (int vl = 0; jsonArray.length() > vl; vl++) {

                            JSONObject jsonObject1 = jsonArray.getJSONObject(vl);
                            String amount = jsonObject1.getString("bonus");
                            String detail = jsonObject1.getString("team");
                            String status_bonus = jsonObject1.getString("status");
                            get_amount_bonus.setText(amount);
                            get_details_bonus.setText(detail);

                            if ("1".equals(status_bonus)) {
                                activeStatus.setChecked(true);
                            } else if ("0".equals(status_bonus)) {
                                InActiveStatus.setChecked(true);
                            }

                        }


                        submit_btn_bonus.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                String get_emt = get_amount_bonus.getText().toString();
                                String get_dtl = get_details_bonus.getText().toString();

                                if (get_emt.isEmpty() || get_dtl.isEmpty()) {
                                    Toast.makeText(EditRewardActivity.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                                } else {
                                    progress_bar_Bonus.setVisibility(View.VISIBLE);
                                    rltv.setVisibility(View.GONE);
                                    // yaha status decide karo
                                    String statusVal;
                                    if (activeStatus.isChecked()) {
                                        statusVal = "1"; // Active
                                    } else {
                                        statusVal = "0"; // Inactive
                                    }

                                    RequestQueue requestQueue1 = Volley.newRequestQueue(getApplicationContext());
                                    StringRequest stringRequest1 = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate",
                                            response1 -> {
                                                try {
                                                    Log.d("weicqiueciqwciqwcw", response1);
                                                    JSONObject jsonObject1 = new JSONObject(response1);
                                                    String get_sts1 = jsonObject1.getString("status");

                                                    if (get_sts1.equals("200")) {
                                                        progress_bar_Bonus.setVisibility(View.GONE);
                                                        rltv.setVisibility(View.VISIBLE);
                                                        Toast.makeText(EditRewardActivity.this, "Updated!", Toast.LENGTH_SHORT).show();
                                                        onBackPressed();
                                                    }

                                                } catch (JSONException e) {
                                                    e.printStackTrace();
                                                }
                                            }, error -> {
                                        // handle error
                                    }) {
                                        @Nullable
                                        @Override
                                        protected Map<String, String> getParams() {
                                            Map<String, String> params = new HashMap<>();
                                            params.put("tableName", "reward");
                                            params.put("bonus", get_emt);
                                            params.put("team", get_dtl);
                                            params.put("status", statusVal);
                                            params.put("act", "edit");
                                            params.put("id", get_id);
                                            return params;
                                        }
                                    };
                                    requestQueue1.add(stringRequest1);
                                }
                            }
                        });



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
            protected Map<String, String> getParams()  {
                Map<String,String> params=new HashMap<>();
                params.put("tableName","reward");
                params.put("id",get_id);
                return params;
            }
        };requestQueue1.add(stringRequest1);
    }

    void add_data(){

        submit_btn_bonus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String get_emt = get_amount_bonus.getText().toString();
                String get_dtl = get_details_bonus.getText().toString();

                if (get_emt.isEmpty() || get_dtl.isEmpty()) {
                    Toast.makeText(EditRewardActivity.this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                }else if (!activeStatus.isChecked() && !InActiveStatus.isChecked()) {
                    Toast.makeText(EditRewardActivity.this, "Please select status!", Toast.LENGTH_SHORT).show();
                } else {
                    progress_bar_Bonus.setVisibility(View.VISIBLE);
                    rltv.setVisibility(View.GONE);
                    // yaha status decide karo
                    String statusVal;
                    if (activeStatus.isChecked()) {
                        statusVal = "1"; // Active
                    } else {
                        statusVal = "0"; // Inactive
                    }

                    RequestQueue requestQueue1 = Volley.newRequestQueue(getApplicationContext());
                    StringRequest stringRequest1 = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate",
                            response1 -> {
                                try {
                                    Log.d("weicqiueciqwciqwcw", response1);
                                    JSONObject jsonObject1 = new JSONObject(response1);
                                    String get_sts1 = jsonObject1.getString("status");

                                    if (get_sts1.equals("200")) {
                                        progress_bar_Bonus.setVisibility(View.GONE);
                                        rltv.setVisibility(View.VISIBLE);
                                        Toast.makeText(EditRewardActivity.this, "Updated!", Toast.LENGTH_SHORT).show();
                                        onBackPressed();
                                    }

                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                            }, error -> {
                        // handle error
                    }) {
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<>();
                            params.put("tableName", "reward");
                            params.put("bonus", get_emt);
                            params.put("team", get_dtl);
                            params.put("status", statusVal);
                            params.put("act", "add");
                            params.put("id", get_id);
                            return params;
                        }
                    };
                    requestQueue1.add(stringRequest1);
                }
            }
        });


    }

}