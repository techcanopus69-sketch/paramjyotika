package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Adapter.Edit_Gift_Adapter;
import com.astro.paramjyotika.Adapter.Update_Recharge_Adapter;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Modal.Edit_Gift_Modal;
import com.astro.paramjyotika.Modal.Recharge_Modal;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Astro_Setting_Act extends AppCompatActivity {

    RelativeLayout astro_edit,add_about_btn,add_policy_btn,add_terms_btn,add_gift_btn,call_price_btn,up_gift_btn,add_support_btn,add_value_btn,up_value_btn,all_users_btn;

    ImageView back_btn;

    RecyclerView edit_gift_recycler,up_value_recycler;

    ArrayList<Edit_Gift_Modal> edit_gift_modals;

    ArrayList<Recharge_Modal> recharge_modals;

    Button no_button,yes_btn;

    Update_Recharge_Adapter adapter;

    TextView bill_details;

    RelativeLayout ytVideo;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_astro_setting);

        astro_edit = findViewById(R.id.astro_edit);
        add_about_btn = findViewById(R.id.add_about_btn);
        add_policy_btn = findViewById(R.id.add_policy_btn);
        add_terms_btn = findViewById(R.id.add_terms_btn);
        add_gift_btn = findViewById(R.id.add_gift_btn);
        back_btn = findViewById(R.id.back_btn);
        call_price_btn = findViewById(R.id.call_price_btn);
        up_gift_btn = findViewById(R.id.up_gift_btn);
        add_support_btn = findViewById(R.id.add_support_btn);
        add_value_btn = findViewById(R.id.add_value_btn);
        up_value_btn = findViewById(R.id.up_value_btn);
        all_users_btn = findViewById(R.id.all_users_btn);
        ytVideo = findViewById(R.id.ytVideo);

        all_clicks();

    }
    void all_clicks(){

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        astro_edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(),Astro_Edit_Profile.class));
            }
        });

        add_about_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Add_Policy_Activity.class);
                intent.putExtra("data_type","Add About Us");
                startActivity(intent);
            }
        });

        add_policy_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), PolicyActivity.class);
                intent.putExtra("type","policy");
                startActivity(intent);
            }
        });

        add_terms_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), PolicyActivity.class);
                intent.putExtra("type","terms");
                startActivity(intent);
            }
        });

        add_gift_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Add_Gift_Activity.class));
            }
        });

        call_price_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Update_Call_Price.class));
            }
        });

        up_gift_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                edit_gift_dialog();
            }
        });

        add_support_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), Add_Support_Activity.class));
            }
        });

        add_value_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),Add_Value_Activity.class);
                intent.putExtra("popular","0");
                startActivity(intent);

            }
        });

        up_value_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                update_value();
            }
        });

        all_users_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), User_List_Activity.class));
            }
        });

        ytVideo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), YTActivity.class));
            }
        });

    }

    @SuppressLint("MissingInflatedId")
    private void edit_gift_dialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Setting_Act.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.edit_gift_dialog,null);

        builder.setView(view);

        AlertDialog dialog = builder.create();

        edit_gift_recycler = view.findViewById(R.id.edit_gift_recycler);

        gift_api(dialog);

        dialog.show();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    void gift_api(AlertDialog dialog){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getGifts", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dsjjsjs",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        JSONArray jsonArray = new JSONArray(get_data);

                        edit_gift_modals = new ArrayList<>();

                        for (int i=0;i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String gift_id = object.getString("id");
                            String gift_name = object.getString("name");
                            String gift_price = object.getString("price");
                            String gift_image = object.getString("image");

                            Edit_Gift_Modal modal = new Edit_Gift_Modal();
                            modal.setGift_img(gift_image);
                            modal.setGift_name(gift_name);
                            modal.setGift_price(gift_price);
                            modal.setId(gift_id);

                            edit_gift_modals.add(modal);
                        }

                        edit_gift_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),3));
                        Edit_Gift_Adapter adapter = new Edit_Gift_Adapter(edit_gift_modals, getApplicationContext(), new Edit_Gift_Adapter.Edit_Gift() {
                            @Override
                            public void edit_click(String id, String gift_name, String gift_img, String gift_price) {
                                Intent intent = new Intent(getApplicationContext(), Update_Gift_Activity.class);
                                intent.putExtra("ids", id);
                                intent.putExtra("name", gift_name);
                                intent.putExtra("price", gift_price);
                                intent.putExtra("img", gift_img);
                                startActivity(intent);
                                dialog.dismiss();
                            }
                        }, new Edit_Gift_Adapter.Delete() {
                            @Override
                            public void deletes(String id, int position) {
                                String table = "gift";
                                delete_dialog(id,position,table);
                            }
                        });
                        edit_gift_recycler.setAdapter(adapter);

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

    @SuppressLint("MissingInflatedId")
    void update_value(){
        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Setting_Act.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.update_value_dialog,null);

        builder.setView(view);

        AlertDialog dialog = builder.create();

        up_value_recycler = view.findViewById(R.id.up_value_recycler);

        Recharge_data(dialog);
        dialog.show();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
    }

    void Recharge_data(AlertDialog dialog){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.GET, Contains.main_url + "index.php?p=getValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dfksdfj",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_data = jsonObject.getString("data");

                        recharge_modals = new ArrayList<>();

                        JSONArray jsonArray = new JSONArray(get_data);

                        dialog.show();


                        for (int i=0; i<jsonArray.length();i++){
                            JSONObject object = jsonArray.getJSONObject(i);

                            String get_amt = object.getString("amount");
                            String get_offer = object.getString("offerType");
                            String get_off_amt = object.getString("offerAmount");
                            String id = object.getString("id");
                            String popular = object.getString("popular");

                            Recharge_Modal modal = new Recharge_Modal();
                            modal.setId(id);
                            modal.setRecharge_amt(get_amt);
                            modal.setOffer_amt(get_off_amt);
                            modal.setOffer_type(get_offer);
                            modal.setPopular(popular);

                            recharge_modals.add(modal);

                        }

                        up_value_recycler.setLayoutManager(new GridLayoutManager(getApplicationContext(),3));

                         adapter = new Update_Recharge_Adapter(recharge_modals, getApplicationContext(), new Update_Recharge_Adapter.click_int() {
                            @Override
                            public void click(String id, String offer_amt, String recharge_amt, String offer_type, String popular) {
                                Intent intent = new Intent(getApplicationContext(), Add_Value_Activity.class);
                                intent.putExtra("ids", id);
                                intent.putExtra("amt", recharge_amt);
                                intent.putExtra("off_amt", offer_amt);
                                intent.putExtra("off_type", offer_type);
                                intent.putExtra("popular", popular);
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                startActivity(intent);
                                dialog.dismiss();
                            }
                        }, new Update_Recharge_Adapter.Delete_Value() {
                            @Override
                            public void delete_click(String id, int position) {
                                String table = "offerValues";
                                delete_dialog(id,position, table);
                            }
                        });

                        up_value_recycler.setAdapter(adapter);


                    } else if (get_status.equals("404")) {
                        dialog.dismiss();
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

    void delete_dialog(String id, int position, String table){
        AlertDialog.Builder builder = new AlertDialog.Builder(Astro_Setting_Act.this);

        View view = LayoutInflater.from(getApplicationContext()).inflate(R.layout.logout_dialog_lyt,null);
        builder.setView(view);

        AlertDialog dialog = builder.create();

        no_button = view.findViewById(R.id.no_button);
        yes_btn = view.findViewById(R.id.yes_btn);
        bill_details = view.findViewById(R.id.bill_details);


        bill_details.setText("Are you sure you want to delete?");

        yes_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                delete_api(id,table);
                dialog.dismiss();
            }
        });

        no_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));


    }

    private void delete_api(String id, String table) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=deleteValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("dfksjdfj",response);

                    String get_status = jsonObject.getString("status");
                    if (get_status.equals("200")){
                        startActivity(new Intent(getApplicationContext(),Astro_Setting_Act.class));
                        finish();
                        overridePendingTransition(0,0);
                        Toast.makeText(Astro_Setting_Act.this, "Delete", Toast.LENGTH_SHORT).show();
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
                params.put("table",table);
                return params;
            }
        };
        queue.add(request);
    }
}