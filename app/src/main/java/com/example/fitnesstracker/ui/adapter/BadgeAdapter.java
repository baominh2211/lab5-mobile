package com.example.fitnesstracker.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnesstracker.data.model.AchievementBadge;
import com.example.fitnesstracker.databinding.ItemBadgeBinding;

import java.util.ArrayList;
import java.util.List;

public class BadgeAdapter extends RecyclerView.Adapter<BadgeAdapter.BadgeViewHolder> {

    private final List<AchievementBadge> badges = new ArrayList<>();

    public void submitList(List<AchievementBadge> newBadges) {
        badges.clear();
        badges.addAll(newBadges);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BadgeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemBadgeBinding binding = ItemBadgeBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new BadgeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull BadgeViewHolder holder, int position) {
        holder.bind(badges.get(position));
    }

    @Override
    public int getItemCount() {
        return badges.size();
    }

    static class BadgeViewHolder extends RecyclerView.ViewHolder {

        private final ItemBadgeBinding binding;

        BadgeViewHolder(ItemBadgeBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(AchievementBadge badge) {
            binding.badgeTitle.setText(badge.getTitle());
            binding.badgeDescription.setText(badge.getDescription());
            binding.badgeStatus.setText(badge.isUnlocked() ? "Unlocked" : "Locked");
            binding.badgeStatus.setAlpha(badge.isUnlocked() ? 1.0f : 0.55f);
        }
    }
}
