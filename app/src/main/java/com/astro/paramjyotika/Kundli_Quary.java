package com.astro.paramjyotika;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Kundli_Quary_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Kundli_Quary_Modal;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Kundli_Quary extends AppCompatActivity {

    RecyclerView kundli_recycler;

    ImageView back_btn;

    ArrayList<Kundli_Quary_Modal> kundli_quary_modals;

    EditText edit_search_name,edit_search_location;

    Kundli_Quary_Adapter adapter;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kundli_quary);

        kundli_recycler = findViewById(R.id.kundli_recycler);
        back_btn = findViewById(R.id.back_btn);
        edit_search_name = findViewById(R.id.edit_search_name);
        edit_search_location = findViewById(R.id.edit_search_location);

        kundli_api();

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        TextWatcher filterTextWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(edit_search_name.getText().toString(), edit_search_location.getText().toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        edit_search_name.addTextChangedListener(filterTextWatcher);
        edit_search_location.addTextChangedListener(filterTextWatcher);

    }

    void kundli_api(){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getEnquiry", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){

                        kundli_quary_modals = new ArrayList<>();
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String id = object.getString("id");
                            String name = object.getString("name");
                            String gender = object.getString("gender");
                            String dob = object.getString("dob");
                            String birthTime = object.getString("birthTime");
                            String location = object.getString("location");
                            String mobile = object.getString("mobile");

                            Kundli_Quary_Modal modal = new Kundli_Quary_Modal();
                            modal.setId(id);
                            modal.setDob(dob);
                            modal.setGender(gender);
                            modal.setMobile(mobile);
                            modal.setLocation(location);
                            modal.setName(name);
                            modal.setBirthTime(birthTime);

                            kundli_quary_modals.add(modal);

                        }

                        kundli_recycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        adapter = new Kundli_Quary_Adapter(kundli_quary_modals,getApplicationContext());
                        kundli_recycler.setAdapter(adapter);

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
}