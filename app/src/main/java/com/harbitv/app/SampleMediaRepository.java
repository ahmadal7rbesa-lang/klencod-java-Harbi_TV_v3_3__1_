package com.harbitv.app;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/**
 * Sample catalog (Arabic titles + production dates + local posters) so the UI
 * matches the design before the backend exists. Replace {@link #loadAll()}
 * with your API call (and add the INTERNET permission) when the server is ready.
 */
public final class SampleMediaRepository {

    private SampleMediaRepository() {}

    @NonNull
    public static List<MediaItem> loadAll() {
        List<MediaItem> list = new ArrayList<>();

        // الأفلام — الأحدث أولًا عند العرض
        list.add(movie("m1", "سجلات أوريون", "2026-12-01", 20261201L, R.drawable.poster_1,
                "8.8", "ساعتان و15 دقيقة", "خيال علمي",
                "رحلة بين النجوم تتجاوز حافة المجرة بحثًا عن مهد البشرية المفقود."));
        list.add(movie("m2", "مطاردة الفجر", "2026-10-18", 20261018L, R.drawable.poster_2,
                "8.4", "ساعة و58 دقيقة", "أكشن", null));
        list.add(movie("m3", "ظل الصحراء", "2026-08-15", 20260815L, R.drawable.poster_3,
                "8.1", "ساعتان و5 دقائق", "إثارة", null));
        list.add(movie("m4", "الشيفرة الأخيرة", "2026-05-02", 20260502L, R.drawable.poster_4,
                "7.9", "ساعة و47 دقيقة", "غموض", null));
        list.add(movie("m5", "مدينة الرماد", "2025-11-10", 20251110L, R.drawable.poster_5,
                "7.7", "ساعتان و20 دقيقة", "دراما", null));
        list.add(movie("m6", "حراس الشفق", "2025-07-21", 20250721L, R.drawable.poster_6,
                "8.0", "ساعة و52 دقيقة", "مغامرات", null));
        list.add(movie("m7", "بوابة الزمن", "2025-03-14", 20250314L, R.drawable.poster_7,
                "7.6", "ساعتان", "خيال علمي", null));
        list.add(movie("m8", "نصل السماء", "2024-12-05", 20241205L, R.drawable.poster_1,
                "7.8", "ساعة و44 دقيقة", "أكشن", null));

        // المسلسلات
        list.add(series("s1", "حافة الليل", "2026-12-12", 20261212L, R.drawable.poster_4, "9.0", "الموسم 2", "إثارة"));
        list.add(series("s2", "ملفات المجهول", "2026-09-07", 20260907L, R.drawable.poster_5, "8.6", "الموسم 1", "غموض"));
        list.add(series("s3", "طريق العودة", "2026-04-19", 20260419L, R.drawable.poster_3, "8.3", "الموسم 3", "دراما"));
        list.add(series("s4", "مملكة الرمال", "2025-10-01", 20251001L, R.drawable.poster_6, "8.7", "الموسم 1", "ملحمي"));
        list.add(series("s5", "أصداء المدينة", "2025-06-11", 20250611L, R.drawable.poster_7, "7.9", "الموسم 2", "جريمة"));
        list.add(series("s6", "الوعد الأخير", "2025-01-25", 20250125L, R.drawable.poster_2, "8.2", "الموسم 1", "رومانسي"));

        // الأنمي
        list.add(anime("a1", "نصل السماء", "2026-12-14", 20261214L, R.drawable.poster_6, "9.1", "الحلقة 9", "أكشن"));
        list.add(anime("a2", "حراس الشفق", "2026-09-22", 20260922L, R.drawable.poster_1, "8.9", "الحلقة 12", "مغامرات"));
        list.add(anime("a3", "بوابة الزمن", "2026-02-08", 20260208L, R.drawable.poster_2, "8.5", "الحلقة 24", "خيال"));
        list.add(anime("a4", "أسطورة التنين", "2025-08-30", 20250830L, R.drawable.poster_7, "8.8", "الحلقة 18", "فانتازيا"));
        list.add(anime("a5", "مدينة النجوم", "2025-04-04", 20250404L, R.drawable.poster_5, "8.4", "الحلقة 13", "خيال علمي"));
        list.add(anime("a6", "ظل الساموراي", "2024-11-17", 20241117L, R.drawable.poster_3, "8.6", "الحلقة 26", "تاريخي"));

        return list;
    }

    private static MediaItem movie(String id, String title, String date, long ts, int poster,
                                   String rating, String duration, String genre, String desc) {
        return new MediaItem(id, title, MediaCatalog.CATEGORY_MOVIE, date, ts,
                desc, null, poster, rating, duration, genre);
    }

    private static MediaItem series(String id, String title, String date, long ts, int poster,
                                    String rating, String duration, String genre) {
        return new MediaItem(id, title, MediaCatalog.CATEGORY_SERIES, date, ts,
                null, null, poster, rating, duration, genre);
    }

    private static MediaItem anime(String id, String title, String date, long ts, int poster,
                                   String rating, String duration, String genre) {
        return new MediaItem(id, title, MediaCatalog.CATEGORY_ANIME, date, ts,
                null, null, poster, rating, duration, genre);
    }
}
