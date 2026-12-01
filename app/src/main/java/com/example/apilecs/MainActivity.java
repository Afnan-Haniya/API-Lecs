package com.example.apilecs;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.apilecs.databinding.ActivityMainBinding;

import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements onQuackItemClickListener{
ActivityMainBinding binding;
ArrayList<Quake>quakes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RequestQueue queue = Volley.newRequestQueue(this);
        String url="https://earthquake.usgs.gov/fdsnws/event/1/query?format=geojson&limit=10&minmagnitude=5";
//        StringRequest stringRequest = new StringRequest(Request.Method.GET, url
//                , new Response.Listener<String>() {
//            @Override
//            public void onResponse(String response) {
//             quakes=Utils.getDataFromJson(response);
//                QuakeAdapter adapter=new QuakeAdapter(quakes,MainActivity.this);
//                binding.quakeRV.setAdapter(adapter);
//         binding.quakeRV.setLayoutManager(new LinearLayoutManager(MainActivity.this));
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError error) {
//
//            }
//        });
//queue.add(stringRequest);
//
//
//      ArrayList<Quake> quakeData=Utils.getDataFromJson(Utils.JSON_QUAKE_RESPONCE);
        JsonObjectRequest request=new JsonObjectRequest(Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject response) {
                quakes=Utils.getDataFromJsonObject(response);
                QuakeAdapter adapter=new QuakeAdapter(quakes,MainActivity.this);
                binding.quakeRV.setAdapter(adapter);
         binding.quakeRV.setLayoutManager(new LinearLayoutManager(MainActivity.this));
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {

            }
        });
queue.add(request);

    }

    @Override
    public void onItemClick(Uri uri) {
        Intent intent=new Intent(Intent.ACTION_VIEW,uri);
        startActivity(intent);
    }
}