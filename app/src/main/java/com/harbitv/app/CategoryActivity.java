package com.harbitv.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/** Full grid for one category, or for search results when EXTRA_QUERY is set. */
public class CategoryActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY = "extra_category";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_QUERY = "extra_query";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String category = getIntent().getStringExtra(EXTRA_CATEGORY);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String query = getIntent().getStringExtra(EXTRA_QUERY);

        TextView tvTitle = findViewById(R.id.tv_category_title);
        tvTitle.setText(title != null ? title : getString(R.string.app_name));

        MediaAdapter adapter = new MediaAdapter(item -> {
            Intent intent = new Intent(this, MediaDetailActivity.class);
            intent.putExtra(MediaDetailActivity.EXTRA_MEDIA_ID, item.id);
            startActivity(intent);
        });

        RecyclerView rv = findViewById(R.id.rv_category);
        rv.setLayoutManager(new GridLayoutManager(this, 5));
        rv.setAdapter(adapter);

        List<MediaItem> catalog = SampleMediaRepository.loadAll();
        List<MediaItem> items;
        if (query != null && !query.trim().isEmpty()) {
            items = new ArrayList<>();
            for (MediaItem item : MediaCatalog.sortNewestFirst(catalog)) {
                if (item.title.contains(query.trim())) {
                    items.add(item);
                }
            }
        } else {
            items = MediaCatalog.byCategoryNewestFirst(catalog, category);
        }
        adapter.submitList(items);
    }
}
