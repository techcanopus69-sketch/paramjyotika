package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.media.Image;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.AuthFailureError;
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

public class AccountActivity extends AppCompatActivity {

    RecyclerView accountRecycler;

    ArrayList<AccountModel> accountModels;

    TextView noData;

    ProgressBar progress_bar;

    ImageView back_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        accountRecycler = findViewById(R.id.accountRecycler);
        back_btn = findViewById(R.id.back_btn);
        progress_bar = findViewById(R.id.progress_bar);
        noData = findViewById(R.id.noData);

        getAccounts();

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }
    private void getAccounts(){

        noData.setVisibility(View.GONE);
        progress_bar.setVisibility(View.VISIBLE);
        accountRecycler.setVisibility(View.GONE);
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=getTableData", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dlkfsdj",response);

                    if (get_status.equals("200")){

                        accountModels = new ArrayList<>();

                        JSONArray jsonArray = jsonObject.getJSONArray("data");

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String userId = object.getString("userId");
                            String reason = object.getString("reason");
                            String des = object.getString("description");
                            String id = object.getString("id");
                            String userName = object.getString("userName");

                            AccountModel model = new AccountModel();
                            model.setDes(des);
                            model.setId(id);
                            model.setReason(reason);
                            model.setUserId(userId);
                            model.setUserName(userName);

                            accountModels.add(model);
                        }

                        if (jsonArray.length()>0){
                            noData.setVisibility(View.GONE);
                            progress_bar.setVisibility(View.GONE);
                            accountRecycler.setVisibility(View.VISIBLE);
                        }else{
                            noData.setVisibility(View.VISIBLE);
                            progress_bar.setVisibility(View.GONE);
                            accountRecycler.setVisibility(View.GONE);
                        }

                        accountRecycler.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));

                        AccountAdapter adapter = new AccountAdapter(accountModels,AccountActivity.this);
                        accountRecycler.setAdapter(adapter);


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
}