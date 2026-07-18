package com.krossgram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;

import org.telegram.ui.ActionBar.Theme;

/** Layered fox-inspired background for the dialogs surface. */
public final class KrossGramDialogsBackground extends Drawable {

    private final Theme.ResourcesProvider resourcesProvider;
    private final Paint basePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint glowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint patternPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint orbitPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF orbitBounds = new RectF();
    private int lastBaseColor;
    private int alpha = 255;

    public KrossGramDialogsBackground(Theme.ResourcesProvider resourcesProvider) {
        this.resourcesProvider = resourcesProvider;
        patternPaint.setStrokeWidth(dp(1));
        orbitPaint.setStyle(Paint.Style.STROKE);
        orbitPaint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    protected void onBoundsChange(@NonNull Rect bounds) {
        super.onBoundsChange(bounds);
        rebuildShaders(true);
    }

    private void rebuildShaders(boolean force) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        int themeBase = Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider);
        if (!force && themeBase == lastBaseColor) {
            return;
        }
        lastBaseColor = themeBase;

        int darkBase = ColorUtils.blendARGB(themeBase, Color.BLACK, 0.72f);
        int warmBase = ColorUtils.blendARGB(darkBase, KrossGramHomeChrome.ACCENT_DEEP, 0.075f);
        basePaint.setShader(new LinearGradient(
                bounds.left,
                bounds.top,
                bounds.right,
                bounds.bottom,
                new int[]{darkBase, warmBase, ColorUtils.blendARGB(darkBase, Color.BLACK, 0.18f)},
                new float[]{0f, 0.48f, 1f},
                Shader.TileMode.CLAMP
        ));
        glowPaint.setShader(new RadialGradient(
                bounds.right - bounds.width() * 0.12f,
                bounds.top + bounds.width() * 0.06f,
                bounds.width() * 0.88f,
                new int[]{ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 72), Color.TRANSPARENT},
                null,
                Shader.TileMode.CLAMP
        ));
        patternPaint.setColor(ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 17));
        orbitPaint.setColor(ColorUtils.setAlphaComponent(KrossGramHomeChrome.ACCENT, 42));
    }

    @Override
    public void draw(@NonNull Canvas canvas) {
        rebuildShaders(false);
        Rect bounds = getBounds();
        basePaint.setAlpha(alpha);
        glowPaint.setAlpha(alpha);
        canvas.drawRect(bounds, basePaint);
        canvas.drawRect(bounds, glowPaint);

        patternPaint.setAlpha((17 * alpha) / 255);
        int step = dp(42);
        for (int x = bounds.left - bounds.height(); x < bounds.right + bounds.height(); x += step) {
            canvas.drawLine(x, bounds.top, x + bounds.height(), bounds.bottom, patternPaint);
        }

        orbitPaint.setAlpha((42 * alpha) / 255);
        orbitPaint.setStrokeWidth(dp(2));
        float size = Math.min(bounds.width() * 0.72f, dp(320));
        orbitBounds.set(bounds.right - size * 0.70f, bounds.top - size * 0.46f, bounds.right + size * 0.30f, bounds.top + size * 0.54f);
        canvas.drawArc(orbitBounds, 24, 128, false, orbitPaint);
        orbitPaint.setStrokeWidth(dp(5));
        orbitBounds.inset(dp(18), dp(18));
        canvas.drawArc(orbitBounds, 36, 82, false, orbitPaint);
    }

    @Override
    public void setAlpha(int alpha) {
        this.alpha = alpha;
        invalidateSelf();
    }

    @Override
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        basePaint.setColorFilter(colorFilter);
        glowPaint.setColorFilter(colorFilter);
    }

    @Override
    public int getOpacity() {
        return PixelFormat.OPAQUE;
    }
}
