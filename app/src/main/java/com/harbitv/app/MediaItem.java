package com.harbitv.app;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MediaItem {
    public final String id;
    public final String title;
    public final String category;
    /** Production/release date label shown under the title, e.g. "2026-12-01". */
    public final String releaseLabel;
    public final long sortTimestamp;
    @Nullable public final String description;
    /** Stream URL from your API. Null while the catalog is still sample data. */
    @Nullable public final String streamUrl;
    /** Local poster drawable (sample data). Replace with a poster URL from your API. */
    @DrawableRes public final int posterResId;
    @Nullable public final String rating;
    @Nullable public final String duration;
    @Nullable public final String genre;

    public MediaItem(@NonNull String id, @NonNull String title, @NonNull String category,
                     @NonNull String releaseLabel, long sortTimestamp) {
        this(id, title, category, releaseLabel, sortTimestamp, null, null, 0, null, null, null);
    }

    public MediaItem(@NonNull String id, @NonNull String title, @NonNull String category,
                     @NonNull String releaseLabel, long sortTimestamp,
                     @Nullable String description, @Nullable String streamUrl,
                     @DrawableRes int posterResId,
                     @Nullable String rating, @Nullable String duration, @Nullable String genre) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.releaseLabel = releaseLabel;
        this.sortTimestamp = sortTimestamp;
        this.description = description;
        this.streamUrl = streamUrl;
        this.posterResId = posterResId;
        this.rating = rating;
        this.duration = duration;
        this.genre = genre;
    }
}
