package com.harbitv.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Filtering / sorting helpers, kept out of the activities so they can be unit-tested. */
public final class MediaCatalog {

    public static final String CATEGORY_MOVIE = "movie";
    public static final String CATEGORY_SERIES = "series";
    public static final String CATEGORY_ANIME = "anime";

    private MediaCatalog() {}

    @NonNull
    public static List<MediaItem> filterByCategory(@Nullable List<MediaItem> source,
                                                   @Nullable String category) {
        List<MediaItem> filtered = new ArrayList<>();
        if (source == null || category == null) {
            return filtered;
        }
        for (MediaItem item : source) {
            if (item != null && category.equalsIgnoreCase(item.category)) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    @NonNull
    public static List<MediaItem> sortNewestFirst(@Nullable List<MediaItem> items) {
        List<MediaItem> sorted = items == null ? new ArrayList<>() : new ArrayList<>(items);
        Collections.sort(sorted, (a, b) -> Long.compare(b.sortTimestamp, a.sortTimestamp));
        return sorted;
    }

    @NonNull
    public static List<MediaItem> byCategoryNewestFirst(@Nullable List<MediaItem> source,
                                                        @Nullable String category) {
        return sortNewestFirst(filterByCategory(source, category));
    }

    @Nullable
    public static MediaItem findById(@Nullable List<MediaItem> source, @Nullable String id) {
        if (source == null || id == null) {
            return null;
        }
        for (MediaItem item : source) {
            if (item != null && id.equals(item.id)) {
                return item;
            }
        }
        return null;
    }
}
