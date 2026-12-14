package com.harbitv.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MediaAdapter extends RecyclerView.Adapter<MediaAdapter.MediaViewHolder> {

    public interface OnMediaClickListener {
        void onMediaClick(@NonNull MediaItem item);
    }

    private final List<MediaItem> items = new ArrayList<>();
    @Nullable private final OnMediaClickListener listener;

    public MediaAdapter(@Nullable OnMediaClickListener listener) {
        this.listener = listener;
    }

    public void submitList(@Nullable List<MediaItem> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MediaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_media_card, parent, false);
        return new MediaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MediaViewHolder holder, int position) {
        MediaItem item = items.get(position);
        holder.tvTitle.setText(item.title);
        // Production date under every title, as requested.
        holder.tvDate.setText(holder.itemView.getContext()
                .getString(R.string.release_date_format, item.releaseLabel));
        if (item.posterResId != 0) {
            holder.ivPoster.setImageResource(item.posterResId);
            holder.ivPoster.setVisibility(View.VISIBLE);
            holder.tvPosterFallback.setVisibility(View.GONE);
        } else {
            holder.ivPoster.setVisibility(View.GONE);
            holder.tvPosterFallback.setVisibility(View.VISIBLE);
            holder.tvPosterFallback.setText(item.title.isEmpty() ? "?" : item.title.substring(0, 1));
        }
        holder.itemView.setContentDescription(item.title + "، " + item.releaseLabel);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMediaClick(item);
            }
        });
        // Visible focus feedback for TV remote (D-pad) navigation.
        holder.itemView.setOnFocusChangeListener((v, hasFocus) -> {
            float scale = hasFocus ? 1.06f : 1.0f;
            v.animate().scaleX(scale).scaleY(scale).setDuration(120).start();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class MediaViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivPoster;
        final TextView tvPosterFallback;
        final TextView tvTitle;
        final TextView tvDate;

        MediaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster = itemView.findViewById(R.id.iv_media_poster);
            tvPosterFallback = itemView.findViewById(R.id.tv_media_poster_fallback);
            tvTitle = itemView.findViewById(R.id.tv_media_title);
            tvDate = itemView.findViewById(R.id.tv_media_date);
        }
    }
}
