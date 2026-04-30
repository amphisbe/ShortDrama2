package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.common.collect.ImmutableSet;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class TextEmphasis {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f26199I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f26200IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f26201ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f5971IL = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final ImmutableSet f26198Ilil = ImmutableSet.of("auto", "none");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final ImmutableSet f5974lLi1LL = ImmutableSet.of(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final ImmutableSet f5973iILLL1 = ImmutableSet.of(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, "open");

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final ImmutableSet f5972IiL = ImmutableSet.of(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    public static TextEmphasis IL1Iii(String str) {
        if (str == null) {
            return null;
        }
        String strIlil = p016IiL.I1I.Ilil(str.trim());
        if (strIlil.isEmpty()) {
            return null;
        }
        return ILil(ImmutableSet.copyOf(TextUtils.split(strIlil, f5971IL)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.text.ttml.TextEmphasis ILil(com.google.common.collect.ImmutableSet r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.TextEmphasis.ILil(com.google.common.collect.ImmutableSet):com.google.android.exoplayer2.text.ttml.TextEmphasis");
    }

    public TextEmphasis(int i, int i2, int i3) {
        this.f26200IL1Iii = i;
        this.f26201ILil = i2;
        this.f26199I1I = i3;
    }
}
