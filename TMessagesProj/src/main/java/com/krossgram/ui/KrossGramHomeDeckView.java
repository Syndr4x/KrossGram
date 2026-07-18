package com.krossgram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

/** Interactive command deck displayed above the chat cards. */
public final class KrossGramHomeDeckView extends FrameLayout {

    public interface Listener {
        void onSearch();

        void onSavedMessages();

        void onSettings();
    }

    private final Theme.ResourcesProvider resourcesProvider;
    private final TextView eyebrowView;
    private final TextView greetingView;
    private final TextView liveView;
    private final TextView monogramView;
    private final ImageView savedButton;
    private final ImageView searchButton;
    private final ImageView settingsButton;

    public KrossGramHomeDeckView(
            @NonNull Context context,
            Theme.ResourcesProvider resourcesProvider,
            CharSequence greeting,
            @NonNull Listener listener
    ) {
        super(context);
        this.resourcesProvider = resourcesProvider;
        setClipChildren(false);
        setClipToPadding(false);

        monogramView = createTextView(15, true);
        monogramView.setText("KG");
        monogramView.setGravity(Gravity.CENTER);
        addView(monogramView, LayoutHelper.createFrame(48, 48, Gravity.LEFT | Gravity.CENTER_VERTICAL, 12, 0, 0, 0));

        eyebrowView = createTextView(9, true);
        eyebrowView.setText(R.string.KrossGramHomeDeckEyebrow);
        eyebrowView.setLetterSpacing(0.12f);
        addView(eyebrowView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 20, Gravity.LEFT | Gravity.TOP, 72, 13, 142, 0));

        greetingView = createTextView(15, true);
        greetingView.setText(greeting);
        greetingView.setSingleLine(true);
        greetingView.setEllipsize(TextUtils.TruncateAt.END);
        addView(greetingView, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, 28, Gravity.LEFT | Gravity.TOP, 72, 31, 142, 0));

        liveView = createTextView(9, true);
        liveView.setText(R.string.KrossGramHomeDeckLive);
        liveView.setGravity(Gravity.CENTER);
        liveView.setLetterSpacing(0.08f);
        addView(liveView, LayoutHelper.createFrame(48, 18, Gravity.LEFT | Gravity.TOP, 72, 59, 0, 0));

        savedButton = createActionButton(R.drawable.msg_saved, context.getString(R.string.SavedMessages), v -> listener.onSavedMessages());
        searchButton = createActionButton(R.drawable.outline_header_search, context.getString(R.string.Search), v -> listener.onSearch());
        settingsButton = createActionButton(R.drawable.msg_settings, context.getString(R.string.KrossGramSettings), v -> listener.onSettings());
        addView(savedButton, LayoutHelper.createFrame(38, 38, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 92, 0));
        addView(searchButton, LayoutHelper.createFrame(38, 38, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 50, 0));
        addView(settingsButton, LayoutHelper.createFrame(38, 38, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 8, 0));

        updateColors();
    }

    private TextView createTextView(int size, boolean medium) {
        TextView view = new TextView(getContext());
        view.setTextSize(TypedValue.COMPLEX_UNIT_DIP, size);
        view.setGravity(Gravity.CENTER_VERTICAL);
        view.setIncludeFontPadding(false);
        if (medium) {
            view.setTypeface(AndroidUtilities.bold());
        }
        return view;
    }

    private ImageView createActionButton(@DrawableRes int icon, CharSequence description, OnClickListener listener) {
        ImageView button = new ImageView(getContext());
        button.setScaleType(ImageView.ScaleType.CENTER);
        button.setImageResource(icon);
        button.setContentDescription(description);
        button.setOnClickListener(listener);
        button.setFocusable(true);
        button.setClickable(true);
        return button;
    }

    public void updateColors() {
        int foreground = Color.WHITE;
        int muted = ColorUtils.setAlphaComponent(Color.WHITE, 150);
        eyebrowView.setTextColor(KrossGramHomeChrome.ACCENT);
        greetingView.setTextColor(foreground);
        liveView.setTextColor(KrossGramHomeChrome.ACCENT);

        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.rgb(9, 9, 11), Color.rgb(28, 15, 8), Color.rgb(12, 12, 14)}
        );
        background.setCornerRadius(dp(23));
        background.setStroke(dp(1), ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 72));
        setBackground(background);

        GradientDrawable monogram = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{KrossGramHomeChrome.ACCENT, KrossGramHomeChrome.ACCENT_DEEP}
        );
        monogram.setCornerRadius(dp(16));
        monogram.setStroke(dp(1), 0x88FFFFFF);
        monogramView.setTextColor(Color.WHITE);
        monogramView.setBackground(monogram);

        GradientDrawable live = new GradientDrawable();
        live.setColor(ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 22));
        live.setCornerRadius(dp(9));
        live.setStroke(dp(1), ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 100));
        liveView.setBackground(live);

        applyButtonColors(savedButton, muted);
        applyButtonColors(searchButton, foreground);
        applyButtonColors(settingsButton, muted);
    }

    private void applyButtonColors(ImageView button, int iconColor) {
        button.setColorFilter(iconColor, PorterDuff.Mode.SRC_IN);
        StateListDrawable selector = new StateListDrawable();
        selector.addState(
                new int[]{android.R.attr.state_pressed},
                circle(ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 88))
        );
        selector.addState(
                new int[0],
                circle(ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 28))
        );
        button.setBackground(selector);
    }

    private GradientDrawable circle(int color) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setShape(GradientDrawable.OVAL);
        drawable.setColor(color);
        drawable.setStroke(dp(1), ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 60));
        return drawable;
    }
}
