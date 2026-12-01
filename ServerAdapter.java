package com.example.mintychat;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ServerAdapter extends RecyclerView.Adapter<ServerAdapter.ServerViewHolder> {

    public interface OnServerClickListener {
        void onServerClick(ServerItem item, int position);
    }

    private final List<ServerItem> servers;
    private final OnServerClickListener listener;
    private int selectedPosition = 0;

    public ServerAdapter(List<ServerItem> servers, OnServerClickListener listener) {
        this.servers = servers;
        this.listener = listener;
    }

    public void setSelectedPosition(int position) {
        int prev = selectedPosition;
        selectedPosition = position;
        notifyItemChanged(prev);
        notifyItemChanged(selectedPosition);
    }

    @NonNull
    @Override
    public ServerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_server_community, parent, false);
        return new ServerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServerViewHolder holder, int position) {
        ServerItem item = servers.get(position);
        holder.tvIkonServer.setText(item.getIkon());
        holder.indikatorServerAktif.setVisibility(position == selectedPosition ? View.VISIBLE : View.INVISIBLE);

        if (item.getBadgeCount() > 0) {
            holder.tvBadgeNotif.setVisibility(View.VISIBLE);
            holder.tvBadgeNotif.setText(String.valueOf(item.getBadgeCount()));
        } else {
            holder.tvBadgeNotif.setVisibility(View.GONE);
        }

        GradientDrawable circle = new GradientDrawable();
        circle.setShape(GradientDrawable.OVAL);
        if (item.isTombolTambah()) {
            circle.setColor(Color.parseColor("#D5F3F6"));
            holder.tvIkonServer.setTextColor(Color.parseColor("#00ACC1"));
        } else if (position == 0) {
            circle.setColor(Color.parseColor("#FFB74D"));
            holder.tvIkonServer.setTextColor(Color.WHITE);
        } else if (position == 1) {
            circle.setColor(Color.parseColor("#5C6BC0"));
            holder.tvIkonServer.setTextColor(Color.WHITE);
        } else {
            circle.setColor(Color.parseColor("#FF8A65"));
            holder.tvIkonServer.setTextColor(Color.WHITE);
        }
        holder.tvIkonServer.setBackground(circle);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onServerClick(item, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return servers.size();
    }

    static class ServerViewHolder extends RecyclerView.ViewHolder {
        View indikatorServerAktif;
        TextView tvIkonServer, tvBadgeNotif;

        ServerViewHolder(@NonNull View itemView) {
            super(itemView);
            indikatorServerAktif = itemView.findViewById(R.id.indikatorServerAktif);
            tvIkonServer = itemView.findViewById(R.id.tvIkonServer);
            tvBadgeNotif = itemView.findViewById(R.id.tvBadgeNotif);
        }
    }
}
