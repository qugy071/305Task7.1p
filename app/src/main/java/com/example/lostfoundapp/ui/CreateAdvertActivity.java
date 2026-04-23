package com.example.lostfoundapp.ui;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lostfoundapp.R;
import com.example.lostfoundapp.data.Advert;
import com.example.lostfoundapp.data.DatabaseHelper;
import com.example.lostfoundapp.databinding.ActivityCreateAdvertBinding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class CreateAdvertActivity extends AppCompatActivity {
    private ActivityCreateAdvertBinding binding;
    private DatabaseHelper databaseHelper;
    private Uri selectedImageUri;
    private final Calendar selectedDate = Calendar.getInstance();

    private final ActivityResultLauncher<String[]> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) {
                    try {
                        getContentResolver().takePersistableUriPermission(
                                uri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                        );
                    } catch (SecurityException ignored) {
                        // The image can still be used in the current session.
                    }
                    selectedImageUri = uri;
                    binding.imagePreview.setImageURI(uri);
                    binding.textImageStatus.setText(getString(R.string.selected_image));
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateAdvertBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new DatabaseHelper(this);
        setupToolbar();
        setupSpinners();
        setupActions();
    }

    private void setupToolbar() {
        binding.topAppBar.setNavigationOnClickListener(v -> finish());
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> typeAdapter = ArrayAdapter.createFromResource(this,
                R.array.post_types, android.R.layout.simple_spinner_item);
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerPostType.setAdapter(typeAdapter);

        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.spinnerCategory.setAdapter(categoryAdapter);
    }

    private void setupActions() {
        binding.editDate.setOnClickListener(v -> showDatePicker());
        binding.buttonChooseImage.setOnClickListener(v -> imagePickerLauncher.launch(new String[]{"image/*"}));
        binding.buttonSaveAdvert.setOnClickListener(v -> saveAdvert());
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate.set(Calendar.YEAR, year);
                    selectedDate.set(Calendar.MONTH, month);
                    selectedDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    String formattedDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            .format(selectedDate.getTime());
                    binding.editDate.setText(formattedDate);
                },
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void saveAdvert() {
        String postType = binding.spinnerPostType.getSelectedItem().toString();
        String name = binding.editName.getText().toString().trim();
        String phone = binding.editPhone.getText().toString().trim();
        String description = binding.editDescription.getText().toString().trim();
        String advertDate = binding.editDate.getText().toString().trim();
        String location = binding.editLocation.getText().toString().trim();
        String category = binding.spinnerCategory.getSelectedItem().toString();

        clearErrors();

        boolean isValid = true;

        if (TextUtils.isEmpty(name)) {
            binding.layoutName.setError("Name is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(phone)) {
            binding.layoutPhone.setError("Phone is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(description)) {
            binding.layoutDescription.setError("Description is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(advertDate)) {
            binding.layoutDate.setError("Date is required");
            isValid = false;
        }
        if (TextUtils.isEmpty(location)) {
            binding.layoutLocation.setError("Location is required");
            isValid = false;
        }
        if (selectedImageUri == null) {
            Toast.makeText(this, R.string.image_required, Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        String createdAt = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(Calendar.getInstance().getTime());

        Advert advert = new Advert();
        advert.setPostType(postType);
        advert.setName(name);
        advert.setPhone(phone);
        advert.setDescription(description);
        advert.setAdvertDate(advertDate);
        advert.setLocation(location);
        advert.setCategory(category);
        advert.setImageUri(selectedImageUri.toString());
        advert.setCreatedAt(createdAt);

        long result = databaseHelper.insertAdvert(advert);
        if (result > 0) {
            Toast.makeText(this, "Advert saved successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to save advert", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearErrors() {
        binding.layoutName.setError(null);
        binding.layoutPhone.setError(null);
        binding.layoutDescription.setError(null);
        binding.layoutDate.setError(null);
        binding.layoutLocation.setError(null);
    }
}
