package com.krossgram.settings;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/**
 * Local configuration owned by KrossGram.
 *
 * <p>This preference file is intentionally separate from Telegram and NagramX
 * preferences so KrossGram features can be reset or migrated independently.</p>
 */
public final class KrossGramConfig {

    private static final String PREFERENCES_NAME = "krossgram_config";

    private KrossGramConfig() {
    }

    public static SharedPreferences preferences() {
        return ApplicationLoader.applicationContext.getSharedPreferences(
                PREFERENCES_NAME,
                Context.MODE_PRIVATE
        );
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        return preferences().getBoolean(key, defaultValue);
    }

    public static void putBoolean(String key, boolean value) {
        preferences().edit().putBoolean(key, value).apply();
    }

    public static int getInt(String key, int defaultValue) {
        return preferences().getInt(key, defaultValue);
    }

    public static void putInt(String key, int value) {
        preferences().edit().putInt(key, value).apply();
    }

    public static String getString(String key, String defaultValue) {
        return preferences().getString(key, defaultValue);
    }

    public static void putString(String key, String value) {
        preferences().edit().putString(key, value).apply();
    }
}
