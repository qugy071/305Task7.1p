package com.example.lostfoundapp.ui;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lostfoundapp.data.Advert;
import com.example.lostfoundapp.databinding.ItemAdvertBinding;

import java.util.ArrayList;
import java.util.List;

public class AdvertAdapter extends RecyclerView.Adapter<AdvertAdapter.AdvertViewHolder> {
    public interface OnAdvertClickListener {
        void onAdvertClick(Advert advert);
    }

    private final List<Advert> adverts = new ArrayList<>();
    private final OnAdvertClickListener listener;

    public AdvertAdapter(OnAdvertClickListener listener) {
        this.listener = listener;
    }

    public void submitList(List<Advert> advertList) {
        adverts.clear();
        adverts.addAll(advertList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AdvertViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        ItemAdvertBinding binding = ItemAdvertBinding.inflate(inflater, parent, false);
        return new AdvertViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AdvertViewHolder holder, int position) {
        holder.bind(adverts.get(position));
    }

    @Override
    public int getItemCount() {
        return adverts.size();
    }

    class AdvertViewHolder extends RecyclerView.ViewHolder {
        private final ItemAdvertBinding binding;

        AdvertViewHolder(ItemAdvertBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Advert advert) {
            binding.textType.setText(advert.getPostType());
            binding.textName.setText(advert.getName());
            binding.textDescription.setText("Description: " + advert.getDescription());
            binding.textCategory.setText("Category: " + advert.getCategory());
            binding.textLocation.setText("Location: " + advert.getLocation());
            binding.textDate.setText("Date: " + advert.getAdvertDate());
            binding.textCreatedAt.setText("Posted: " + advert.getCreatedAt());

            try {
                binding.imageAdvert.setImageURI(Uri.parse(advert.getImageUri()));
            } catch (Exception ignored) {
                binding.imageAdvert.setImageResource(android.R.drawable.ic_menu_report_image);
            }

            binding.getRoot().setOnClickListener(view -> listener.onAdvertClick(advert));
        }
    }
}
