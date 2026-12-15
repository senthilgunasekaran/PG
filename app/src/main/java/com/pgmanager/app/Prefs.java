package com.pgmanager.app;

import android.content.Context;
import android.net.Uri;

/** Stores the address of the PG Manager website the app opens. */
final class Prefs {
    private static final String FILE = "pg_manager";
    private static final String KEY_URL = "site_url";

    private Prefs() {}

    static String getUrl(Context c) {
        String saved = c.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString(KEY_URL, "");
        if (saved.isEmpty() && !BuildConfig.DEFAULT_URL.isEmpty()) return normalize(BuildConfig.DEFAULT_URL);
        return saved;
    }

    static void setUrl(Context c, String url) {
        c.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString(KEY_URL, url).apply();
    }

    /** Adds http:// when missing and removes spaces and a trailing slash. */
    static String normalize(String input) {
        String u = input.trim().replace(" ", "");
        if (u.isEmpty()) return "";
        if (!u.startsWith("http://") && !u.startsWith("https://")) u = "http://" + u;
        while (u.endsWith("/")) u = u.substring(0, u.length() - 1);
        return u;
    }

    static boolean isValid(String url) {
        Uri u = Uri.parse(url);
        return u.getHost() != null && !u.getHost().isEmpty();
    }

    static boolean isLocalhost(String url) {
        String h = Uri.parse(url).getHost();
        return h != null && (h.equals("localhost") || h.startsWith("127."));
    }
}
