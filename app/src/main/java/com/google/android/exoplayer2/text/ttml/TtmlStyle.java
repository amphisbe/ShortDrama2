package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class TtmlStyle {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f26209I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f26210IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f26211ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f26212ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f26213Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f5976IL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public Layout.Alignment f26214Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public Layout.Alignment f26215LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String f5978Ll1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public TextEmphasis f5982lIlii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f5984lLi1LL = -1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f5980iILLL1 = -1;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f5977IiL = -1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int f5979L11I = -1;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f5985il = -1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f5981lIiI = -1;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f5975ILl = -1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f5983llL1ii = -1;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public float f26216iIi1 = Float.MAX_VALUE;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FontSizeUnit {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RubyType {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface StyleFlags {
    }

    public TtmlStyle IL1Iii(TtmlStyle ttmlStyle) {
        return m5362lIlii(ttmlStyle, true);
    }

    public TtmlStyle I11L(int i) {
        this.f26212ILil = i;
        this.f26209I1I = true;
        return this;
    }

    public TtmlStyle I11li1(int i) {
        this.f5976IL = i;
        this.f26213Ilil = true;
        return this;
    }

    public int I1I() {
        if (this.f26209I1I) {
            return this.f26212ILil;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public float ILL() {
        return this.f26216iIi1;
    }

    public int ILil() {
        if (this.f26213Ilil) {
            return this.f5976IL;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m5349ILl() {
        return this.f5983llL1ii == 1;
    }

    public float Ilil() {
        return this.f26211ILL;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public TtmlStyle m5350IIi(boolean z) {
        this.f5980iILLL1 = z ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m5351IL() {
        return this.f26210IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Layout.Alignment m5352IiL() {
        return this.f26215LlLI1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public TtmlStyle m5353L111(Layout.Alignment alignment) {
        this.f26215LlLI1 = alignment;
        return this;
    }

    public TtmlStyle LL1IL(boolean z) {
        this.f5984lLi1LL = z ? 1 : 0;
        return this;
    }

    public TextEmphasis Lil() {
        return this.f5982lIlii;
    }

    public boolean LlLI1() {
        return this.f26213Ilil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m5354Ll1() {
        int i = this.f5977IiL;
        if (i == -1 && this.f5979L11I == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.f5979L11I == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public TtmlStyle m5355L1l(boolean z) {
        this.f5983llL1ii = z ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m5356L11I() {
        return this.f5975ILl;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public TtmlStyle m5357LlLLL(String str) {
        this.f5978Ll1 = str;
        return this;
    }

    public boolean iIi1() {
        return this.f5984lLi1LL == 1;
    }

    public boolean iIlLiL() {
        return this.f5980iILLL1 == 1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m5358iILLL1() {
        return this.f5978Ll1;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public TtmlStyle m5359l1IIi1(Layout.Alignment alignment) {
        this.f26214Lil = alignment;
        return this;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Layout.Alignment m5360lIiI() {
        return this.f26214Lil;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public TtmlStyle m5361lIII(boolean z) {
        this.f5979L11I = z ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final TtmlStyle m5362lIlii(TtmlStyle ttmlStyle, boolean z) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (ttmlStyle != null) {
            if (!this.f26209I1I && ttmlStyle.f26209I1I) {
                I11L(ttmlStyle.f26212ILil);
            }
            if (this.f5977IiL == -1) {
                this.f5977IiL = ttmlStyle.f5977IiL;
            }
            if (this.f5979L11I == -1) {
                this.f5979L11I = ttmlStyle.f5979L11I;
            }
            if (this.f26210IL1Iii == null && (str = ttmlStyle.f26210IL1Iii) != null) {
                this.f26210IL1Iii = str;
            }
            if (this.f5984lLi1LL == -1) {
                this.f5984lLi1LL = ttmlStyle.f5984lLi1LL;
            }
            if (this.f5980iILLL1 == -1) {
                this.f5980iILLL1 = ttmlStyle.f5980iILLL1;
            }
            if (this.f5975ILl == -1) {
                this.f5975ILl = ttmlStyle.f5975ILl;
            }
            if (this.f26214Lil == null && (alignment2 = ttmlStyle.f26214Lil) != null) {
                this.f26214Lil = alignment2;
            }
            if (this.f26215LlLI1 == null && (alignment = ttmlStyle.f26215LlLI1) != null) {
                this.f26215LlLI1 = alignment;
            }
            if (this.f5983llL1ii == -1) {
                this.f5983llL1ii = ttmlStyle.f5983llL1ii;
            }
            if (this.f5985il == -1) {
                this.f5985il = ttmlStyle.f5985il;
                this.f26211ILL = ttmlStyle.f26211ILL;
            }
            if (this.f5982lIlii == null) {
                this.f5982lIlii = ttmlStyle.f5982lIlii;
            }
            if (this.f26216iIi1 == Float.MAX_VALUE) {
                this.f26216iIi1 = ttmlStyle.f26216iIi1;
            }
            if (z && !this.f26213Ilil && ttmlStyle.f26213Ilil) {
                I11li1(ttmlStyle.f5976IL);
            }
            if (z && this.f5981lIiI == -1 && (i = ttmlStyle.f5981lIiI) != -1) {
                this.f5981lIiI = i;
            }
        }
        return this;
    }

    public TtmlStyle llI(float f) {
        this.f26216iIi1 = f;
        return this;
    }

    public TtmlStyle llliI(String str) {
        this.f26210IL1Iii = str;
        return this;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m5363llL1ii() {
        return this.f26209I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m5364lLi1LL() {
        return this.f5985il;
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public TtmlStyle m5365iILLl(TextEmphasis textEmphasis) {
        this.f5982lIlii = textEmphasis;
        return this;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m5366il() {
        return this.f5981lIiI;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public TtmlStyle m5367lL(boolean z) {
        this.f5977IiL = z ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public TtmlStyle m5368l(float f) {
        this.f26211ILL = f;
        return this;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public TtmlStyle m5369(int i) {
        this.f5981lIiI = i;
        return this;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public TtmlStyle m5370LLlI1(int i) {
        this.f5975ILl = i;
        return this;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public TtmlStyle m53711(int i) {
        this.f5985il = i;
        return this;
    }
}
