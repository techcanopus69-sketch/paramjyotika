package com.astro.paramjyotika;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.astro.paramjyotika.Helper.Contains;
import com.astro.paramjyotika.Helper.Image_picker;
import com.github.dhaval2404.imagepicker.ImagePicker;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import de.hdodenhof.circleimageview.CircleImageView;

public class Update_Gift_Activity extends AppCompatActivity {

    CircleImageView gift_image;

    EditText edit_gift_name,edit_gift_amt;

    Button submit_btn;

    Uri selectedImage;

    String img_base64,img_id,get_img;

    ImageView back_btn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_gift);

        gift_image = findViewById(R.id.gift_images);
        edit_gift_name = findViewById(R.id.edit_gift_name);
        edit_gift_amt = findViewById(R.id.edit_gift_amt);
        submit_btn = findViewById(R.id.submit_btn);
        back_btn = findViewById(R.id.back_btn);


        img_id = getIntent().getStringExtra("ids");
        get_img = getIntent().getStringExtra("img");
        String get_name = getIntent().getStringExtra("name");
        String get_price = getIntent().getStringExtra("price");

        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        gift_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImagePicker.with(Update_Gift_Activity.this)
                        .maxResultSize(1080,1080)
                        .compress(1024)
                        .crop()
                        .galleryOnly()
                        .start(100);
            }
        });

        edit_gift_name.setText(get_name);
        edit_gift_amt.setText(get_price);

//        String path = Contains.img_path+get_img;
//
//        Glide.with(getApplicationContext()).load(path).into(gift_image);

        submit_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {

                String get_gift_name = edit_gift_name.getText().toString();
                String get_gift_amt = edit_gift_amt.getText().toString();

                if (get_gift_name.isEmpty() || get_gift_amt.isEmpty()){
                    Toast.makeText(Update_Gift_Activity.this, "All Field Required", Toast.LENGTH_SHORT).show();
                }else if (img_base64==null){
                    Toast.makeText(Update_Gift_Activity.this, "Select Image", Toast.LENGTH_SHORT).show();

                }else {
                    update_gift_api(get_gift_name,get_gift_amt);
                }
            }
        });
    }

    private void update_gift_api(String get_gift_name, String get_gift_amt) {
        RequestQueue queue = Volley.newRequestQueue(getApplicationContext());
        StringRequest request = new StringRequest(Request.Method.POST, Contains.main_url + "index.php?p=addGift", new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {

                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Log.d("sdfh",response);

                    String get_status = jsonObject.getString("status");

                    if (get_status.equals("200")){
                        String get_message = jsonObject.getString("message");
                        onBackPressed();
                        Toast.makeText(Update_Gift_Activity.this, get_message+"", Toast.LENGTH_SHORT).show();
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

                    params.put("name",get_gift_name);
                    params.put("price",get_gift_amt);
                    params.put("act","edit");
                    params.put("id",img_id);
                    params.put("file",img_base64);

                return params;
            }
        };
        queue.add(request);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode==RESULT_OK){
            selectedImage = data.getData();

            if (!selectedImage.equals("")){
                gift_image.setImageURI(selectedImage);
            }
            img_base64 = Image_picker.convertImageToBase64(gift_image,selectedImage);
        }
    }
}