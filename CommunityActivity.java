package com.example.mintychat;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommunityActivity extends AppCompatActivity {

    private final List<ChannelItem> semuaChannel = new ArrayList<>();
    private final List<ChannelItem> channelTampil = new ArrayList<>();
    private final Map<String, List<PesanChannelItem>> riwayatPerChannel = new HashMap<>();

    private String channelAktif = "# general";
    private boolean panelKiriTersembunyi = false;
    private ServerAdapter serverAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_community);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout panelKiri = findViewById(R.id.panelKiriCommunity);
        TextView tvNamaKomunitas = findViewById(R.id.tvNamaKomunitas);
        TextView tvJumlahMember = findViewById(R.id.tvJumlahMember);
        TextView tvNamaChannelAktif = findViewById(R.id.tvNamaChannelAktif);
        ImageView imgBanner = findViewById(R.id.imgBannerKomunitas);
        imgBanner.setImageResource(R.drawable.bg_kartu_story_vertikal);


        List<ServerItem> servers = new ArrayList<>();
        servers.add(new ServerItem("Artist Club", "2,091 Members", "🎨", 15, false));
        servers.add(new ServerItem("Dev & Code Hub", "1,480 Members", "💻", 233, false));
        servers.add(new ServerItem("Music & Chill", "940 Members", "🎧", 90, false));
        servers.add(new ServerItem("Buat Komunitas", "0 Members", "+", 0, true));


        semuaChannel.add(new ChannelItem("Welcome  v", true, ""));
        semuaChannel.add(new ChannelItem("Welcome-and-rules", false, "Welcome-and-rules"));
        semuaChannel.add(new ChannelItem("announcements", false, "announcements"));
        semuaChannel.add(new ChannelItem("# new friends", false, "# new friends"));
        semuaChannel.add(new ChannelItem("# introduce yourself", false, "# introduce yourself"));

        semuaChannel.add(new ChannelItem("Hang Out  v", true, ""));
        semuaChannel.add(new ChannelItem("# general", false, "# general"));
        semuaChannel.add(new ChannelItem("# hobbies", false, "# hobbies"));
        semuaChannel.add(new ChannelItem("# memes", false, "# memes"));
        semuaChannel.add(new ChannelItem("# photos", false, "# photos"));
        semuaChannel.add(new ChannelItem("# story", false, "# story"));

        semuaChannel.add(new ChannelItem("Art  v", true, ""));
        semuaChannel.add(new ChannelItem("# artwork-sharing", false, "# artwork-sharing"));
        semuaChannel.add(new ChannelItem("# work-in-progress", false, "# work-in-progress"));
        semuaChannel.add(new ChannelItem("# art-help", false, "# art-help"));
        semuaChannel.add(new ChannelItem("# mini-art-challenge", false, "# mini-art-challenge"));
        semuaChannel.add(new ChannelItem("# art-study", false, "# art-study"));
        semuaChannel.add(new ChannelItem("portofolios", false, "portofolios"));
        semuaChannel.add(new ChannelItem("commisions", false, "commisions"));

        channelTampil.addAll(semuaChannel);


        List<PesanChannelItem> pesanGeneral = new ArrayList<>();
        pesanGeneral.add(new PesanChannelItem("Winky", "Halo semua, ada yang lagi ngerjain art baru hari ini?", true));
        pesanGeneral.add(new PesanChannelItem("Budi", "Aku lagi sketsa karakter buat challenge minggu ini.", true));
        pesanGeneral.add(new PesanChannelItem("Febrisa", "Keren banget, nanti share WIP-nya di channel art ya!", true));
        pesanGeneral.add(new PesanChannelItem("Ananta", "Ada yang mau ikut diskusi warna dan lighting malam ini?", true));
        pesanGeneral.add(new PesanChannelItem("Ilo", "Ikut dong, sekalian minta saran buat komposisi.", true));
        riwayatPerChannel.put("# general", pesanGeneral);

        PesanChannelAdapter pesanAdapter = new PesanChannelAdapter(pesanGeneral);
        RecyclerView rvPesanChannel = findViewById(R.id.rvPesanChannel);
        rvPesanChannel.setLayoutManager(new LinearLayoutManager(this));
        rvPesanChannel.setAdapter(pesanAdapter);

        ChannelAdapter channelAdapter = new ChannelAdapter(channelTampil, item -> {
            channelAktif = item.getNamaChannel();
            tvNamaChannelAktif.setText(channelAktif);

            List<PesanChannelItem> listChannel = riwayatPerChannel.get(channelAktif);
            if (listChannel == null) {
                listChannel = new ArrayList<>();
                listChannel.add(new PesanChannelItem("Febrisa", "Selamat datang di " + channelAktif + "!", true));
                riwayatPerChannel.put(channelAktif, listChannel);
            }
            pesanAdapter.notifyDataSetChanged();
            rvPesanChannel.setAdapter(new PesanChannelAdapter(listChannel));
        });

        RecyclerView rvChannelList = findViewById(R.id.rvChannelList);
        rvChannelList.setLayoutManager(new LinearLayoutManager(this));
        rvChannelList.setAdapter(channelAdapter);

        serverAdapter = new ServerAdapter(servers, (item, position) -> {
            if (item.isTombolTambah()) {
                Toast.makeText(this, "Buat komunitas baru", Toast.LENGTH_SHORT).show();
                return;
            }
            serverAdapter.setSelectedPosition(position);
            tvNamaKomunitas.setText(item.getNamaKomunitas());
            tvJumlahMember.setText(item.getJumlahMember());
        });

        RecyclerView rvServerList = findViewById(R.id.rvServerList);
        rvServerList.setLayoutManager(new LinearLayoutManager(this));
        rvServerList.setAdapter(serverAdapter);


        EditText etCariChannel = findViewById(R.id.etCariChannel);
        etCariChannel.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String q = s.toString().trim().toLowerCase();
                channelTampil.clear();
                for (ChannelItem c : semuaChannel) {
                    if (q.isEmpty() || c.isAdalahHeader() || c.getTeks().toLowerCase().contains(q)) {
                        channelTampil.add(c);
                    }
                }
                channelAdapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });


        View.OnClickListener toggleListener = v -> {
            panelKiriTersembunyi = !panelKiriTersembunyi;
            panelKiri.setVisibility(panelKiriTersembunyi ? View.GONE : View.VISIBLE);
        };
        findViewById(R.id.btnTogglePanel).setOnClickListener(toggleListener);
        findViewById(R.id.btnExpandChannel).setOnClickListener(toggleListener);


        EditText etPesanChannel = findViewById(R.id.etPesanChannel);
        findViewById(R.id.btnKirimChannel).setOnClickListener(v -> {
            String teks = etPesanChannel.getText().toString().trim();
            if (!teks.isEmpty()) {
                List<PesanChannelItem> listAktif = riwayatPerChannel.get(channelAktif);
                if (listAktif == null) {
                    listAktif = new ArrayList<>();
                    riwayatPerChannel.put(channelAktif, listAktif);
                }
                listAktif.add(new PesanChannelItem("Kamu", teks, true));
                rvPesanChannel.setAdapter(new PesanChannelAdapter(listAktif));
                rvPesanChannel.scrollToPosition(listAktif.size() - 1);
                etPesanChannel.setText("");
            }
        });


        findViewById(R.id.navChat).setOnClickListener(v -> finish());
        findViewById(R.id.navStory).setOnClickListener(v -> {
            startActivity(new Intent(this, StoryActivity.class));
            finish();
        });
        findViewById(R.id.btnUndangMember).setOnClickListener(v ->
                Toast.makeText(this, "Undang anggota ke " + tvNamaKomunitas.getText(), Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnCariCommunity).setOnClickListener(v ->
                Toast.makeText(this, "Cari di Community", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnOpsiCommunity).setOnClickListener(v ->
                Toast.makeText(this, "Opsi Community", Toast.LENGTH_SHORT).show());
    }
}
