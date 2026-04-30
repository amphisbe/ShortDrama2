package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.LanguageFeatureSpan;
import com.google.android.exoplayer2.util.Assertions;
import p016IiL.llL1ii;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class AbstractC0376 {
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static float m5447lLi1LL(int i, float f, int i2, int i3) {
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

    public static void I1I(Cue.Builder builder) {
        builder.clearWindowColor();
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            Ilil((Spannable) Assertions.checkNotNull(builder.getText()), new llL1ii() { // from class: com.google.android.exoplayer2.ui.LI丨丨l丨l
                @Override // p016IiL.llL1ii
                public final boolean apply(Object obj) {
                    return AbstractC0376.ILil(obj);
                }
            });
        }
        m5446IL(builder);
    }

    public static void Ilil(Spannable spannable, llL1ii lll1ii) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (lll1ii.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m5446IL(Cue.Builder builder) {
        builder.setTextSize(-3.4028235E38f, Integer.MIN_VALUE);
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            Ilil((Spannable) Assertions.checkNotNull(builder.getText()), new llL1ii() { // from class: com.google.android.exoplayer2.ui.il丨l丨
                @Override // p016IiL.llL1ii
                public final boolean apply(Object obj) {
                    return AbstractC0376.IL1Iii(obj);
                }
            });
        }
    }
}
