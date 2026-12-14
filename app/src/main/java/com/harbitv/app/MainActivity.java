package com.harbitv.app;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.zxing.WriterException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final long PAIRING_CODE_TTL_MS = 5 * 60 * 1000L;

    private LinearLayout pairingPanel;
    private ImageView qrCodeImageView;
    private TextView pairingDetailsTextView;
    private TextView clockTextView;
    private final Handler clockHandler = new Handler(Looper.getMainLooper());
    private final Runnable clockTick = new Runnable() {
        @Override
        public void run() {
            updateClockAndNetwork();
            clockHandler.postDelayed(this, 30_000L);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        clockTextView = findViewById(R.id.tv_clock);
        pairingPanel = findViewById(R.id.panel_phone_pairing);
        qrCodeImageView = findViewById(R.id.iv_qr_code);
        pairingDetailsTextView = findViewById(R.id.tv_pairing_details);

        List<MediaItem> catalog = SampleMediaRepository.loadAll();
        List<MediaItem> movies = MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_MOVIE);
        List<MediaItem> series = MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_SERIES);
        List<MediaItem> anime = MediaCatalog.byCategoryNewestFirst(catalog, MediaCatalog.CATEGORY_ANIME);

        MediaAdapter moviesAdapter = new MediaAdapter(this::openDetail);
        MediaAdapter seriesAdapter = new MediaAdapter(this::openDetail);
        MediaAdapter animeAdapter = new MediaAdapter(this::openDetail);
        setupRow(R.id.rv_latest_movies, moviesAdapter);
        setupRow(R.id.rv_latest_series, seriesAdapter);
        setupRow(R.id.rv_latest_anime, animeAdapter);
        moviesAdapter.submitList(movies);
        seriesAdapter.submitList(series);
        animeAdapter.submitList(anime);

        setupHero(movies.isEmpty() ? null : movies.get(0));
        setupMenu();
        setupShowAllButtons();
    }

    @Override
    protected void onResume() {
        super.onResume();
        clockHandler.post(clockTick);
    }

    @Override
    protected void onPause() {
        clockHandler.removeCallbacks(clockTick);
        super.onPause();
    }

    private void setupHero(MediaItem featured) {
        if (featured == null) {
            return;
        }
        TextView tvTitle = findViewById(R.id.tv_hero_title);
        TextView tvMeta = findViewById(R.id.tv_hero_meta);
        TextView tvDescription = findViewById(R.id.tv_hero_description);
        Button btnWatch = findViewById(R.id.btn_hero_watch);
        Button btnLibrary = findViewById(R.id.btn_hero_library);

        tvTitle.setText(featured.title);
        tvMeta.setText(getString(R.string.hero_meta_format,
                featured.rating != null ? featured.rating : "-",
                featured.duration != null ? featured.duration : "-",
                featured.genre != null ? featured.genre : "-"));
        tvDescription.setText(featured.description != null
                ? featured.description
                : getString(R.string.sample_description));
        btnWatch.setOnClickListener(v -> openDetail(featured));
        btnLibrary.setOnClickListener(v ->
                Toast.makeText(this, R.string.added_to_library, Toast.LENGTH_SHORT).show());
    }

    private void setupMenu() {
        ScrollView scrollHome = findViewById(R.id.scroll_home);
        findViewById(R.id.btn_menu_home).setSelected(true);
        findViewById(R.id.btn_menu_home).setOnClickListener(v ->
                scrollHome.smoothScrollTo(0, 0));
        findViewById(R.id.btn_menu_movies).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_MOVIE, getString(R.string.menu_movies).substring(3).trim()));
        findViewById(R.id.btn_menu_series).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_SERIES, getString(R.string.menu_series).substring(3).trim()));
        findViewById(R.id.btn_menu_anime).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_ANIME, getString(R.string.menu_anime).substring(3).trim()));
        findViewById(R.id.btn_menu_library).setOnClickListener(v ->
                Toast.makeText(this, R.string.library_empty, Toast.LENGTH_LONG).show());
        findViewById(R.id.btn_menu_settings).setOnClickListener(v ->
                Toast.makeText(this, R.string.settings_soon, Toast.LENGTH_LONG).show());
        findViewById(R.id.btn_menu_search).setOnClickListener(v -> showSearchDialog());
        findViewById(R.id.btn_pair_phone).setOnClickListener(v -> togglePhonePairing());
    }

    private void setupShowAllButtons() {
        findViewById(R.id.btn_all_movies).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_MOVIE, getString(R.string.latest_movies)));
        findViewById(R.id.btn_all_series).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_SERIES, getString(R.string.latest_series)));
        findViewById(R.id.btn_all_anime).setOnClickListener(v -> openCategory(
                MediaCatalog.CATEGORY_ANIME, getString(R.string.latest_anime)));
    }

    private void showSearchDialog() {
        EditText input = new EditText(this);
        input.setHint(R.string.search_hint);
        new AlertDialog.Builder(this)
                .setTitle(R.string.menu_search)
                .setView(input)
                .setPositiveButton(android.R.string.search_go, (dialog, which) -> {
                    String query = input.getText().toString().trim();
                    if (!query.isEmpty()) {
                        Intent intent = new Intent(this, CategoryActivity.class);
                        intent.putExtra(CategoryActivity.EXTRA_QUERY, query);
                        intent.putExtra(CategoryActivity.EXTRA_TITLE,
                                getString(R.string.search_title_format, query));
                        startActivity(intent);
                    }
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    private void updateClockAndNetwork() {
        if (clockTextView != null) {
            clockTextView.setText("🕐 " + new SimpleDateFormat("HH:mm", Locale.US).format(new Date()));
        }
        TextView tvNetwork = findViewById(R.id.tv_network);
        if (tvNetwork != null) {
            tvNetwork.setText(isNetworkConnected()
                    ? "📶 " + getString(R.string.wifi_connected)
                    : "📶 " + getString(R.string.wifi_disconnected));
        }
    }

    private boolean isNetworkConnected() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) {
            return false;
        }
        Network network = cm.getActiveNetwork();
        if (network == null) {
            return false;
        }
        NetworkCapabilities caps = cm.getNetworkCapabilities(network);
        return caps != null && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
    }

    private void setupRow(int recyclerViewId, MediaAdapter adapter) {
        RecyclerView rv = findViewById(recyclerViewId);
        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rv.setAdapter(adapter);
        rv.setHasFixedSize(true);
    }

    private void openCategory(String category, String title) {
        Intent intent = new Intent(this, CategoryActivity.class);
        intent.putExtra(CategoryActivity.EXTRA_CATEGORY, category);
        intent.putExtra(CategoryActivity.EXTRA_TITLE, title);
        startActivity(intent);
    }

    private void openDetail(MediaItem item) {
        Intent intent = new Intent(this, MediaDetailActivity.class);
        intent.putExtra(MediaDetailActivity.EXTRA_MEDIA_ID, item.id);
        startActivity(intent);
    }

    private void togglePhonePairing() {
        if (pairingPanel.getVisibility() == View.VISIBLE) {
            pairingPanel.setVisibility(View.GONE);
            return;
        }
        // Fresh, short-lived code every time the panel opens.
        // NOTE: completing the pairing still needs a backend (or a local-network
        // service) that accepts this code from the phone app and links the devices.
        String pairCode = String.format(Locale.US, "%06d", new SecureRandom().nextInt(1_000_000));
        long expiresAt = System.currentTimeMillis() + PAIRING_CODE_TTL_MS;
        String payload = "harbitv://pair?code=" + pairCode + "&expires=" + expiresAt;
        try {
            int sizePx = Math.round(440 * getResources().getDisplayMetrics().density / 2f);
            Bitmap qrBitmap = QrCodeGenerator.generateQrBitmap(payload, sizePx);
            qrCodeImageView.setImageBitmap(qrBitmap);
            pairingDetailsTextView.setText(getString(R.string.pairing_code_format, pairCode));
            pairingPanel.setVisibility(View.VISIBLE);
            pairingPanel.requestFocus();
        } catch (WriterException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}