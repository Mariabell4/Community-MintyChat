package com.example.mintychat;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChannelAdapter extends RecyclerView.Adapter<ChannelAdapter.ChannelViewHolder> {

    public interface OnChannelClickListener {
        void onChannelClick(ChannelItem item);
    }

    private final List<ChannelItem> channels;
    private final OnChannelClickListener listener;
    private String activeChannelName = "# general";

    public ChannelAdapter(List<ChannelItem> channels, OnChannelClickListener listener) {
        this.channels = channels;
        this.listener = listener;
    }

    public void setActiveChannelName(String channelName) {
        this.activeChannelName = channelName;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ChannelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_channel_community, parent, false);
        return new ChannelViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChannelViewHolder holder, int position) {
        ChannelItem item = channels.get(position);
        holder.tvLabelChannel.setText(item.getTeks());

        if (item.isAdalahHeader()) {
            holder.itemChannelContainer.setBackgroundResource(0);
            holder.tvLabelChannel.setTypeface(null, Typeface.BOLD);
            holder.tvLabelChannel.setTextColor(Color.parseColor("#222222"));
            holder.tvLabelChannel.setTextSize(12f);
            holder.itemView.setOnClickListener(null);
        } else {
            boolean isSelected = item.getNamaChannel().equals(activeChannelName);
            holder.itemChannelContainer.setBackgroundResource(isSelected ? R.drawable.bg_channel_aktif : 0);
            holder.tvLabelChannel.setTypeface(null, isSelected ? Typeface.BOLD : Typeface.NORMAL);
            holder.tvLabelChannel.setTextColor(Color.parseColor(isSelected ? "#00838F" : "#444444"));
            holder.tvLabelChannel.setTextSize(12f);

            holder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onChannelClick(item);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return channels.size();
    }

    static class ChannelViewHolder extends RecyclerView.ViewHolder {
        LinearLayout itemChannelContainer;
        TextView tvLabelChannel;

        ChannelViewHolder(@NonNull View itemView) {
            super(itemView);
            itemChannelContainer = itemView.findViewById(R.id.itemChannelContainer);
            tvLabelChannel = itemView.findViewById(R.id.tvLabelChannel);
        }
    }
}
