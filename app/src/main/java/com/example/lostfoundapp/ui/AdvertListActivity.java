package com.example.lostfoundapp.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.lostfoundapp.R;
import com.example.lostfoundapp.data.DatabaseHelper;
import com.example.lostfoundapp.databinding.ActivityAdvertListBinding;

public class AdvertListActivity extends AppCompatActivity {
    private ActivityAdvertListBinding binding;
    private DatabaseHelper databaseHelper;
    private AdvertAdapter advertAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdvertListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);
        setupToolbar();
        setupRecyclerView();
        setupFilter();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadAdverts();
    }

    private void setupToolbar() {
        binding.topAppBar.setNavigationOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        advertAdapter = new AdvertAdapter(advert -> {
            Intent intent = new Intent(this, AdvertDetailActivity.class);
            intent.putExtra("advert_id", advert.getId());
            startActivity(intent);
        });
        binding.recyclerAdverts.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerAdverts.setAdapter(advertAdapter);
    }

    private void setupFilter() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categories_with_all, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerFilterCategory.setAdapter(adapter);
        binding.spinnerFilterCategory.setOnItemSelectedListener(new SimpleItemSelectedListener() {
            @Override
            public void onItemSelected(int position) {
                loadAdverts();
            }
        });
    }

    private void loadAdverts() {
        String selectedCategory = binding.spinnerFilterCategory.getSelectedItem().toString();
        advertAdapter.submitList(databaseHelper.getAdvertsByCategory(selectedCategory));

        boolean isEmpty = advertAdapter.getItemCount() == 0;
        binding.textEmpty.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        binding.recyclerAdverts.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
    }
}
