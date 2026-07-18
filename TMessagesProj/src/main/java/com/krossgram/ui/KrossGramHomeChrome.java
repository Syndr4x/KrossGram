package com.krossgram.ui;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

import androidx.core.graphics.ColorUtils;

import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.Theme;

/** Brand chrome shared by the KrossGram home surface. */
public final class KrossGramHomeChrome {

    public static final int ACCENT = Color.rgb(255, 122, 0);
    public static final int ACCENT_DEEP = Color.rgb(226, 72, 0);
    public static final int SURFACE = Color.rgb(10, 10, 12);

    private KrossGramHomeChrome() {
    }

    public static void styleActionBar(ActionBar actionBar, Theme.ResourcesProvider resourcesProvider) {
        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.rgb(5, 5, 7), Color.rgb(19, 12, 8), Color.rgb(8, 8, 10)}
        );
        actionBar.setBackground(background);
        actionBar.setTitleColor(Color.WHITE);
        actionBar.setSubtitleColor(ColorUtils.setAlphaComponent(ACCENT, 220));
        actionBar.setItemsColor(ACCENT, false);
        actionBar.setItemsBackgroundColor(ColorUtils.setAlphaComponent(ACCENT, 35), false);
        actionBar.setCastShadows(false);
    }
}
