package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class Add_Value_Activity extends AppCompatActivity {

    ImageView back_btn;

    Spinner spinner;

    String selectedItem;

    String[] type = {"Select type","value","percent"};

    Button submit_btn,submit_btns;

    EditText edit_amt,edit_offer_amt;

    String get_id,get_amt,get_off_amt,get_ff_type;

    TextView valueTxt;

    CheckBox checkBox;

    String checked = "";

    String getPopular;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_value);

        back_btn = findViewById(R.id.back_btn);

        spinner = findViewById(R.id.spinner);
        submit_btn = findViewById(R.id.submit_btn);
        edit_amt = findViewById(R.id.edit_amt);
        edit_offer_amt = findViewById(R.id.edit_offer_amt);
        submit_btns = findViewById(R.id.submit_btns);
        valueTxt = findViewById(R.id.valueTxt);
        checkBox = findViewById(R.id.checkBox);

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        get_id = getIntent().getStringExtra("ids");
        get_amt = getIntent().getStringExtra("amt");
        get_off_amt = getIntent().getStringExtra("off_amt");
        get_ff_type = getIntent().getStringExtra("off_type");
        getPopular = getIntent().getStringExtra("popular");

        if (getPopular.equals("1")){
            checkBox.setChecked(true);
            CheckBox();

        }else{
           CheckBox();
        }

        if (get_id==null){
            submit_btns.setVisibility(View.GONE);
            submit_btn.setVisibility(View.VISIBLE);
            submit_btn.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    String get_amt = edit_amt.getText().toString();
                    String get_offer_amt = edit_offer_amt.getText().toString();

                    if (get_amt.isEmpty() || get_offer_amt.isEmpty()){
                        Toast.makeText(Add_Value_Activity.this, "Please Enter Amount", Toast.LENGTH_SHORT).show();
                    }else if (selectedItem.equals("Select type")){
                        Toast.makeText(Add_Value_Activity.this, "Please Select type", Toast.LENGTH_SHORT).show();
                    }else{
                        add_value_api(get_amt,get_offer_amt,selectedItem);
                    }
                }
            });

        }else {
            valueTxt.setText("Update Value");
            edit_amt.setText(get_amt);
            edit_offer_amt.setText(get_off_amt);
            submit_btns.setVisibility(View.VISIBLE);
            submit_btn.setVisibility(View.GONE);
          submit_btns.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View v) {
                  String get_amt = edit_amt.getText().toString();
                  String get_offer_amt = edit_offer_amt.getText().toString();

                  if (get_amt.isEmpty() || get_offer_amt.isEmpty()){
                      Toast.makeText(Add_Value_Activity.this, "Please Enter Amount", Toast.LENGTH_SHORT).show();
                  }else if (selectedItem.equals("Select type")){
                      Toast.makeText(Add_Value_Activity.this, "Please Select type", Toast.LENGTH_SHORT).show();
                  }else{
                      update_value_api(get_amt,get_offer_amt,selectedItem,get_id);
                  }
              }
          });
        }



        Spinner_Code();

    }
    void Spinner_Code(){
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, type);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedItem = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }

    void add_value_api(String get_amt, String get_offer_amt, String selectedItem){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=addValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("slfjsdj",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        onBackPressed();
                        String get_message = jsonObject.getString("data");
                    } else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("data");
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
                params.put("amount",get_amt);
                params.put("offerAmount",get_offer_amt);
                params.put("type",selectedItem);
                params.put("popular",checked);

                return params;
            }
        };
        queue.add(request);
    }

    void update_value_api(String get_amt, String get_offer_amt, String selectedItem, String get_id){
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=editValues", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("slfjsdj",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        onBackPressed();
                        String get_message = jsonObject.getString("data");
                    } else if (get_status.equals("404")){
                        String get_message = jsonObject.getString("data");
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
                params.put("amount",get_amt);
                params.put("offerAmount",get_offer_amt);
                params.put("type",selectedItem);
                params.put("id",get_id);
                params.put("popular",checked);

                return params;
            }
        };
        queue.add(request);
    }

    void CheckBox(){
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b){
                    checked = "1";
                }else{
                    checked = "0";
                }
            }
        });
    }
}