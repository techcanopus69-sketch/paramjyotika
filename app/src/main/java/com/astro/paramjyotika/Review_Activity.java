package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Reviews_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Reviews_Modal;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Review_Activity extends AppCompatActivity {

    RecyclerView review_recy;

    ArrayList<Reviews_Modal> reviews_modals;

    ImageView back_btn;

    TextView tot_review;

    String get_delete;

    Reviews_Adapter adapter;

    Button yes_btn,no_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        review_recy = findViewById(R.id.review_recy);
        back_btn = findViewById(R.id.back_btn);
        tot_review = findViewById(R.id.tot_review);


        get_delete = getIntent().getStringExtra("delete");

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        get_reviews_data();
    }

    void get_reviews_data(){

        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url +"index.php?p=getRating", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    Log.d("dfhsd",response);

                    if (get_status.equals("200")){
                        reviews_modals = new ArrayList<>();
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);
                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String get_rating = object.getString("rating");
                            String get_id = object.getString("id");
                            String comment = object.getString("comment");
                            String name = object.getString("name");

                            Reviews_Modal modal = new Reviews_Modal();
                            modal.setRating_star(get_rating);
                            modal.setR_user_review(comment);
                            modal.setR_user_name(name);
                            modal.setId(get_id);
                            reviews_modals.add(modal);

                        }

                        tot_review.setText("All Reviews");

                        adapter = new Reviews_Adapter(reviews_modals, getApplicationContext(), get_delete, new Reviews_Adapter.Delete_Click() {
                            @Override
                            public void delete(String id, int position) {

                                delete_dialog(position,id);
                            }
                        });
                        review_recy.setLayoutManager(new LinearLayoutManager(getApplicationContext(),RecyclerView.VERTICAL,false));
                        review_recy.setAdapter(adapter);

                    }

                } catch (JSONException e) {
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

    void delete_api(String id){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url +"index.php?p=deleteRating", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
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
            protected Map<String, String> getParams(){
                Map<String,String> params = new HashMap<>();
                params.put("id",id);
                return params;
            }
        };

        queue.add(request);

    }

    void delete_dialog(int position, String id){
        AlertDialog.Builder builder = new AlertDialog.Builder(Review_Activity.this);
        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.logout_dialog_lyt,null);

        builder.setView(view);

        AlertDialog dialog = builder.create();

        no_btn = view.findViewById(R.id.no_button);
        yes_btn = view.findViewById(R.id.yes_btn);


        no_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              dialog.dismiss();
            }
        });

        yes_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                delete_api(id);
                reviews_modals.remove(position);
                adapter.notifyDataSetChanged();
                dialog.dismiss();
            }
        });

        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        dialog.show();

    }
}