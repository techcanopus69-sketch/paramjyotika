package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.AccountAdapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.AccountModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class DeleteAccount extends AppCompatActivity {

    Spinner spinner;

    EditText edtDes;

    Button submit_btn;

    String [] reason = {"Select Reason","I don’t find this app useful anymore","I have privacy concerns","I’m not satisfied with the app's features","I’m facing technical issues","I no longer need this service"};

    String reasonType,user_id,userId;

    ImageView back_btn;

    String userNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_account);

        spinner = findViewById(R.id.spinner);
        edtDes = findViewById(R.id.edtDes);
        submit_btn = findViewById(R.id.submit_btn);
        back_btn = findViewById(R.id.back_btn);


        SharedPreferences sharedPreferences = getSharedPreferences("userId",MODE_PRIVATE);
        user_id = sharedPreferences.getString("user_id",null);

        Spinner();

        get_user_profile();

        getAccounts();

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String getDes = edtDes.getText().toString();

                if (!user_id.equals(userId) || userId==null){

                    if(reasonType.equals("Select Reason")){
                        Toast.makeText(DeleteAccount.this, "Please Select Reason", Toast.LENGTH_SHORT).show();
                    }else{
                        deleteAccount(getDes);
                    }

                }else {
                    Toast.makeText(DeleteAccount.this, "Already Request Submitted", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void Spinner(){
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.simple_spinner_item, reason);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                reasonType = reason[position];

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void deleteAccount(String getDes) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=insertUpdate", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        Toast.makeText(DeleteAccount.this, "Delete Request Sent Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(getApplicationContext(), Home_Activity.class);
                        intent.putExtra("offerPopup","");
                        startActivity(intent);
                        overridePendingTransition(0,0);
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

                if (getDes!=null){
                    params.put("description",getDes);
                }

                params.put("tableName","deleteRequest");

                params.put("reason",reasonType);
                params.put("userId",user_id);
                params.put("act","add");
                params.put("userName",userNames);
                return params;
            }
        };
        queue.add(request);
    }

    private void getAccounts(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dlkfsdj",response);

                    if (get_status.equals("200")){

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            userId = object.getString("userId");
                            String reason = object.getString("reason");
                            String des = object.getString("description");
                            String id = object.getString("id");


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
                params.put("tableName","deleteRequest");
                return params;
            }
        };

        queue.add(request);
    }

    private void get_user_profile(){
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

                                String firstName = object.getString("firstName");
                                String lastName = object.getString("lastName");


                                userNames = firstName+" "+lastName;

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
                    params.put("userId",user_id);
                    return params;
                }
            };

            queue.add(request);
        }catch (NullPointerException e){
            e.printStackTrace();
        }

    }
}