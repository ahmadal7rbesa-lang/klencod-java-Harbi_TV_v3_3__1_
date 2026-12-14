package com.harbitv.app;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;
import org.junit.Test;

public class MediaCatalogTest {

    private final List<MediaItem> items = Arrays.asList(
            new MediaItem("m1", "Old movie", "movie", "2024", 100L),
            new MediaItem("s1", "Series", "series", "2026", 300L),
            new MediaItem("m2", "New movie", "movie", "2026", 200L));

    @Test
    public void filterAndSortNewestFirst() {
        List<MediaItem> movies =
                MediaCatalog.byCategoryNewestFirst(items, MediaCatalog.CATEGORY_MOVIE);
        assertEquals(2, movies.size());
        assertEquals("m2", movies.get(0).id);
        assertEquals("m1", movies.get(1).id);
    }

    @Test
    public void nullInputsAreSafe() {
        assertTrue(MediaCatalog.byCategoryNewestFirst(null, "movie").isEmpty());
        assertTrue(MediaCatalog.byCategoryNewestFirst(items, null).isEmpty());
        assertNull(MediaCatalog.findById(items, "missing"));
    }
}
