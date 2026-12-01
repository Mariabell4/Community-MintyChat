package com.example.mintychat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PesanChannelAdapter extends RecyclerView.Adapter<PesanChannelAdapter.PesanViewHolder> {

    private final List<PesanChannelItem> pesanList;

    public PesanChannelAdapter(List<PesanChannelItem> pesanList) {
        this.pesanList = pesanList;
    }

    @NonNull
    @Override
    public PesanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pesan_channel, parent, false);
        return new PesanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PesanViewHolder holder, int position) {
        PesanChannelItem item = pesanList.get(position);
        String pengirim = item.getNamaPengirim() != null ? item.getNamaPengirim().trim() : "";
        String isi = (item.getIsiPesan() == null || item.getIsiPesan().trim().isEmpty())
                ? " "
                : item.getIsiPesan();

        boolean adalahPesanSaya = pengirim.equalsIgnoreCase("Kamu") || pengirim.equalsIgnoreCase("Saya");

        if (adalahPesanSaya) {
            holder.layoutPesanOrang.setVisibility(View.GONE);
            holder.layoutPesanSaya.setVisibility(View.VISIBLE);
            holder.tvBubblePesanSaya.setText(isi);
        } else {
            holder.layoutPesanSaya.setVisibility(View.GONE);
            holder.layoutPesanOrang.setVisibility(View.VISIBLE);
            holder.tvNamaMember.setText(pengirim);
            holder.dotOnline.setVisibility(item.isOnline() ? View.VISIBLE : View.INVISIBLE);
            holder.tvBubblePesan.setText(isi);
        }
    }

    @Override
    public int getItemCount() {
        return pesanList.size();
    }

    static class PesanViewHolder extends RecyclerView.ViewHolder {
        LinearLayout layoutPesanOrang, layoutPesanSaya;
        View avatarMember, dotOnline;
        TextView tvNamaMember, tvBubblePesan, tvBubblePesanSaya;

        PesanViewHolder(@NonNull View itemView) {
            super(itemView);
            layoutPesanOrang = itemView.findViewById(R.id.layoutPesanOrang);
            layoutPesanSaya = itemView.findViewById(R.id.layoutPesanSaya);
            avatarMember = itemView.findViewById(R.id.avatarMember);
            dotOnline = itemView.findViewById(R.id.dotOnline);
            tvNamaMember = itemView.findViewById(R.id.tvNamaMember);
            tvBubblePesan = itemView.findViewById(R.id.tvBubblePesan);
            tvBubblePesanSaya = itemView.findViewById(R.id.tvBubblePesanSaya);
        }
    }
}
