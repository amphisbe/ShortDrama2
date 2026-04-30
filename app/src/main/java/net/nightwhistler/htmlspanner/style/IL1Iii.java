package net.nightwhistler.htmlspanner.style;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.RelativeSizeSpan;
import java.util.Objects;
import net.nightwhistler.htmlspanner.spans.FontFamilySpan;
import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;
import p081LllI.IL;
import p081LllI.ILil;
import p081LllI.lLi1LL;
import p126i1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILil f32168I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f32169IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f32170ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Style f18104IL;

    /* JADX INFO: renamed from: net.nightwhistler.htmlspanner.style.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static /* synthetic */ class C1112IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f32171IL1Iii;

        static {
            int[] iArr = new int[Style.TextAlignment.values().length];
            f32171IL1Iii = iArr;
            try {
                iArr[Style.TextAlignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32171IL1Iii[Style.TextAlignment.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32171IL1Iii[Style.TextAlignment.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p081LllI.lLi1LL
    public void IL1Iii(IL il2, SpannableStringBuilder spannableStringBuilder) {
        if (this.f18104IL.m14242iILLL1() != null || this.f18104IL.m14240L11I() != null || this.f18104IL.m14248il() != null) {
            FontFamilySpan fontFamilySpanILil = ILil(spannableStringBuilder, this.f32169IL1Iii, this.f32170ILil);
            FontFamilySpan fontFamilySpan = (this.f18104IL.m14242iILLL1() == null && fontFamilySpanILil == null) ? new FontFamilySpan(this.f32168I1I) : this.f18104IL.m14242iILLL1() != null ? new FontFamilySpan(this.f18104IL.m14242iILLL1()) : new FontFamilySpan(fontFamilySpanILil.I1I());
            if (this.f18104IL.m14248il() != null) {
                fontFamilySpan.m14232IiL(this.f18104IL.m14248il() == Style.FontWeight.BOLD);
            } else if (fontFamilySpanILil != null) {
                fontFamilySpan.m14232IiL(fontFamilySpanILil.Ilil());
            }
            if (this.f18104IL.m14240L11I() != null) {
                fontFamilySpan.m14233L11I(this.f18104IL.m14240L11I() == Style.FontStyle.ITALIC);
            } else if (fontFamilySpanILil != null) {
                fontFamilySpan.m14233L11I(fontFamilySpanILil.m14234iILLL1());
            }
            spannableStringBuilder.setSpan(fontFamilySpan, this.f32169IL1Iii, this.f32170ILil, 33);
        }
        if (il2.ILL() && this.f18104IL.IL1Iii() != null && this.f18104IL.I1I() == null) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f18104IL.IL1Iii().intValue()), this.f32169IL1Iii, this.f32170ILil, 33);
        }
        if (this.f18104IL.I1I() != null) {
            spannableStringBuilder.setSpan(new I1I(this.f18104IL, this.f32169IL1Iii, this.f32170ILil, il2.ILL()), this.f32169IL1Iii, this.f32170ILil, 33);
        }
        if (this.f18104IL.m14237IiL() != null) {
            StyleValue styleValueM14237IiL = this.f18104IL.m14237IiL();
            if (styleValueM14237IiL.I1I() == StyleValue.Unit.PX) {
                if (styleValueM14237IiL.ILil() > 0) {
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(styleValueM14237IiL.ILil()), this.f32169IL1Iii, this.f32170ILil, 33);
                }
            } else if (styleValueM14237IiL.IL1Iii() > 0.0f) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(styleValueM14237IiL.IL1Iii()), this.f32169IL1Iii, this.f32170ILil, 33);
            }
        }
        if (il2.ILL() && this.f18104IL.Ilil() != null) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f18104IL.Ilil().intValue()), this.f32169IL1Iii, this.f32170ILil, 33);
        }
        if (this.f18104IL.m14235ILl() != null) {
            int i = C1112IL1Iii.f32171IL1Iii[this.f18104IL.m14235ILl().ordinal()];
            spannableStringBuilder.setSpan(i != 1 ? i != 2 ? i != 3 ? null : new p126i1.ILil() : new p126i1.IL() : new p126i1.IL1Iii(), this.f32169IL1Iii, this.f32170ILil, 33);
        }
        if (this.f18104IL.Lil() != null) {
            StyleValue styleValueLil = this.f18104IL.Lil();
            int i2 = this.f32169IL1Iii;
            while (i2 < this.f32170ILil && spannableStringBuilder.charAt(i2) == '\n') {
                i2++;
            }
            int iMin = Math.min(this.f32170ILil, i2 + 1);
            Objects.toString(spannableStringBuilder.subSequence(i2, iMin));
            if (styleValueLil.I1I() == StyleValue.Unit.PX) {
                if (styleValueLil.ILil() > 0) {
                    spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(styleValueLil.ILil(), 0), i2, iMin, 33);
                }
            } else if (styleValueLil.IL1Iii() > 0.0f) {
                spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard((int) (styleValueLil.IL1Iii() * 10.0f), 0), i2, iMin, 33);
            }
        }
        if (this.f18104IL.m14239Ll1() != null) {
            StyleValue styleValueM14239Ll1 = this.f18104IL.m14239Ll1();
            if (styleValueM14239Ll1.I1I() == StyleValue.Unit.PX) {
                if (styleValueM14239Ll1.ILil() > 0) {
                    spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(styleValueM14239Ll1.ILil()), this.f32169IL1Iii, this.f32170ILil, 33);
                }
            } else if (styleValueM14239Ll1.IL1Iii() > 0.0f) {
                spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard((int) (styleValueM14239Ll1.IL1Iii() * 10.0f)), this.f32169IL1Iii, this.f32170ILil, 33);
            }
        }
    }

    public final FontFamilySpan ILil(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        FontFamilySpan[] fontFamilySpanArr = (FontFamilySpan[]) spannableStringBuilder.getSpans(i, i2, FontFamilySpan.class);
        if (fontFamilySpanArr == null || fontFamilySpanArr.length <= 0) {
            return null;
        }
        return fontFamilySpanArr[fontFamilySpanArr.length - 1];
    }

    public IL1Iii(ILil iLil, Style style, int i, int i2) {
        this.f32168I1I = iLil;
        this.f18104IL = style;
        this.f32169IL1Iii = i;
        this.f32170ILil = i2;
    }
}
