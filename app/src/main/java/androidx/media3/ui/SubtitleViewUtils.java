package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.LanguageFeatureSpan;
import androidx.media3.common.util.Assertions;
import p016IiL.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
final class SubtitleViewUtils {
    public static float resolveTextSize(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }

    public static /* synthetic */ boolean IL1Iii(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static /* synthetic */ boolean ILil(Object obj) {
        return !(obj instanceof LanguageFeatureSpan);
    }

    private SubtitleViewUtils() {
    }

    public static void removeAllEmbeddedStyling(Cue.Builder builder) {
        builder.clearWindowColor();
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            removeSpansIf((Spannable) Assertions.checkNotNull(builder.getText()), new llL1ii() { // from class: androidx.media3.ui.LLL
                @Override // p016IiL.llL1ii
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.ILil(obj);
                }
            });
        }
        removeEmbeddedFontSizes(builder);
    }

    public static void removeEmbeddedFontSizes(Cue.Builder builder) {
        builder.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            removeSpansIf((Spannable) Assertions.checkNotNull(builder.getText()), new llL1ii() { // from class: androidx.media3.ui.iI1i丨I
                @Override // p016IiL.llL1ii
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.IL1Iii(obj);
                }
            });
        }
    }

    private static void removeSpansIf(Spannable spannable, llL1ii lll1ii) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (lll1ii.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }
}
