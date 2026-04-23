package com.example.lostfoundapp.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lostfoundapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.buttonCreateAdvert.setOnClickListener(v ->
                startActivity(new Intent(this, CreateAdvertActivity.class)));

        binding.buttonShowItems.setOnClickListener(v ->
                startActivity(new Intent(this, AdvertListActivity.class)));
    }
}
