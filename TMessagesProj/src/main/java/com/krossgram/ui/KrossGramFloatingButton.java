package com.krossgram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;

import androidx.annotation.NonNull;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.FragmentFloatingButton;

/** Squircle compose control used by the redesigned home surface. */
public final class KrossGramFloatingButton extends FragmentFloatingButton {

    public KrossGramFloatingButton(@NonNull Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
    }

    @Override
    public void updateColors() {
        super.updateColors();
        StateListDrawable selector = new StateListDrawable();
        selector.addState(new int[]{android.R.attr.state_pressed}, createShape(KrossGramHomeChrome.ACCENT_DEEP, Color.rgb(180, 45, 0)));
        selector.addState(new int[0], createShape(KrossGramHomeChrome.ACCENT, KrossGramHomeChrome.ACCENT_DEEP));
        setBackground(selector);
        imageView.setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
        progressView.setProgressColor(Color.WHITE);
        setTranslationZ(dp(5));
    }

    private GradientDrawable createShape(int start, int end) {
        GradientDrawable drawable = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{start, end}
        );
        drawable.setCornerRadius(dp(17));
        drawable.setStroke(dp(1), 0x66FFFFFF);
        return drawable;
    }
}
