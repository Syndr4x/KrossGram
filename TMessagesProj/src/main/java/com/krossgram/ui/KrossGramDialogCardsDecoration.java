package com.krossgram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.DialogCell;

/** Gives dialog rows a floating card hierarchy without changing Telegram data binding. */
public final class KrossGramDialogCardsDecoration extends RecyclerView.ItemDecoration {

    private final Theme.ResourcesProvider resourcesProvider;
    private final Paint cardPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint railPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF card = new RectF();

    public KrossGramDialogCardsDecoration(Theme.ResourcesProvider resourcesProvider) {
        this.resourcesProvider = resourcesProvider;
        strokePaint.setStyle(Paint.Style.STROKE);
        strokePaint.setStrokeWidth(dp(1));
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        if (view instanceof DialogCell) {
            outRect.set(dp(8), dp(3), dp(8), dp(3));
        } else {
            outRect.setEmpty();
        }
    }

    @Override
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        int base = Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider);
        int text = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        int darkSurface = ColorUtils.blendARGB(base, Color.BLACK, 0.60f);

        for (int i = 0; i < parent.getChildCount(); i++) {
            View child = parent.getChildAt(i);
            if (!(child instanceof DialogCell dialogCell) || child.getAlpha() <= 0f) {
                continue;
            }

            boolean unread = dialogCell.getHasUnread();
            boolean pinned = dialogCell.getIsPinned();
            int fill = darkSurface;
            if (pinned) {
                fill = ColorUtils.blendARGB(fill, KrossGramHomeChrome.ACCENT, 0.045f);
            }
            if (unread) {
                fill = ColorUtils.blendARGB(fill, KrossGramHomeChrome.ACCENT, 0.105f);
            }

            float childAlpha = child.getAlpha();
            float translationX = child.getTranslationX();
            float translationY = child.getTranslationY();
            card.set(
                    child.getLeft() + translationX,
                    child.getTop() + translationY,
                    child.getRight() + translationX,
                    child.getBottom() + translationY
            );

            cardPaint.setColor(fill);
            cardPaint.setAlpha((int) (242 * childAlpha));
            canvas.drawRoundRect(card, dp(19), dp(19), cardPaint);

            strokePaint.setColor(ColorUtils.setAlphaComponent(
                    unread ? KrossGramHomeChrome.ACCENT : text,
                    unread ? 78 : 24
            ));
            strokePaint.setAlpha((int) (strokePaint.getAlpha() * childAlpha));
            card.inset(dp(0.5f), dp(0.5f));
            canvas.drawRoundRect(card, dp(18.5f), dp(18.5f), strokePaint);

            if (unread) {
                railPaint.setColor(KrossGramHomeChrome.ACCENT);
                railPaint.setAlpha((int) (210 * childAlpha));
                canvas.drawRoundRect(
                        card.left + dp(3),
                        card.top + dp(15),
                        card.left + dp(6),
                        card.bottom - dp(15),
                        dp(2),
                        dp(2),
                        railPaint
                );
            }
        }
    }
}
