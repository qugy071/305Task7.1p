package com.example.lostfoundapp.ui;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lostfoundapp.R;
import com.example.lostfoundapp.data.Advert;
import com.example.lostfoundapp.data.DatabaseHelper;
import com.example.lostfoundapp.databinding.ActivityAdvertDetailBinding;

public class AdvertDetailActivity extends AppCompatActivity {
    private ActivityAdvertDetailBinding binding;
    private DatabaseHelper databaseHelper;
    private int advertId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdvertDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);
        advertId = getIntent().getIntExtra("advert_id", -1);

        setupToolbar();
        loadAdvert();
        binding.buttonRemoveAdvert.setOnClickListener(v -> removeAdvert());
    }

    private void setupToolbar() {
        binding.topAppBar.setNavigationOnClickListener(v -> finish());
    }

    private void loadAdvert() {
        Advert advert = databaseHelper.getAdvertById(advertId);
        if (advert == null) {
            Toast.makeText(this, "Advert not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        binding.textType.setText(advert.getPostType());
        binding.textName.setText(advert.getName());
        binding.textPhone.setText(advert.getPhone());
        binding.textDescription.setText(advert.getDescription());
        binding.textDate.setText(advert.getAdvertDate());
        binding.textLocation.setText(advert.getLocation());
        binding.textCategory.setText(advert.getCategory());
        binding.textCreatedAt.setText(advert.getCreatedAt());

        try {
            binding.imageAdvert.setImageURI(Uri.parse(advert.getImageUri()));
        } catch (Exception ignored) {
            binding.imageAdvert.setImageResource(android.R.drawable.ic_menu_report_image);
        }
    }

    private void removeAdvert() {
        int rowsDeleted = databaseHelper.deleteAdvert(advertId);
        if (rowsDeleted > 0) {
            Toast.makeText(this, R.string.delete_confirmation, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Unable to remove advert", Toast.LENGTH_SHORT).show();
        }
    }
}
