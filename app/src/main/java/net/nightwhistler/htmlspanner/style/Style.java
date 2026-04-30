package net.nightwhistler.htmlspanner.style;

import org.apache.commons.io.IOUtils;
import p081LllI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class Style {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final StyleValue f32172I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f32173IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final StyleValue f32174ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final TextAlignment f32175ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final StyleValue f18105ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final FontStyle f32176Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final FontWeight f18106IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Integer f18107IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final StyleValue f32177Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final StyleValue f32178LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final StyleValue f18108Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final DisplayStyle f18109L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Integer f18110iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final StyleValue f18111lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Integer f18112lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final BorderStyle f18113il;

    public enum BorderStyle {
        SOLID,
        DASHED,
        DOTTED,
        DOUBLE
    }

    public enum DisplayStyle {
        BLOCK,
        INLINE
    }

    public enum FontStyle {
        NORMAL,
        ITALIC
    }

    public enum FontWeight {
        NORMAL,
        BOLD
    }

    public enum TextAlignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public Style() {
        this.f32173IL1Iii = null;
        this.f32175ILil = null;
        this.f32172I1I = null;
        this.f18106IL = null;
        this.f32176Ilil = null;
        this.f18112lLi1LL = null;
        this.f18110iILLL1 = null;
        this.f18109L11I = null;
        this.f18105ILl = null;
        this.f18108Ll1 = null;
        this.f18111lIiI = null;
        this.f32177Lil = null;
        this.f32178LlLI1 = null;
        this.f18107IiL = null;
        this.f18113il = null;
        this.f32174ILL = null;
    }

    public Style I11L(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, styleValue, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public Style I11li1(DisplayStyle displayStyle) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, displayStyle, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public BorderStyle I1I() {
        return this.f18113il;
    }

    public Integer IL1Iii() {
        return this.f18110iILLL1;
    }

    public StyleValue ILL() {
        return this.f18105ILl;
    }

    public Integer ILil() {
        return this.f18107IiL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TextAlignment m14235ILl() {
        return this.f32175ILil;
    }

    public Integer Ilil() {
        return this.f18112lLi1LL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public StyleValue m14236IL() {
        return this.f32174ILL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public StyleValue m14237IiL() {
        return this.f32172I1I;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public Style m14238L111(TextAlignment textAlignment) {
        return new Style(this.f32173IL1Iii, textAlignment, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public Style LL1IL(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, styleValue, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public StyleValue Lil() {
        return this.f18108Ll1;
    }

    public Style LlLI1(Integer num) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, num, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public StyleValue m14239Ll1() {
        return this.f32177Lil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public FontStyle m14240L11I() {
        return this.f32176Ilil;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public Style m14241LlLLL(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, styleValue, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public Style iIi1(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, styleValue);
    }

    public Style iIlLiL(Integer num) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, num, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ILil m14242iILLL1() {
        return this.f32173IL1Iii;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public StyleValue m14243lIiI() {
        return this.f18111lIiI;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public Style m14244lIII(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, styleValue, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public Style m14245lIlii(BorderStyle borderStyle) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, borderStyle, this.f32174ILL);
    }

    public Style llliI(FontStyle fontStyle) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, fontStyle, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public Style m14246llL1ii(Integer num) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, num, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public DisplayStyle m14247lLi1LL() {
        return this.f18109L11I;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (this.f32173IL1Iii != null) {
            sb.append("  font-family: " + this.f32173IL1Iii.Ilil() + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32175ILil != null) {
            sb.append("  text-alignment: " + this.f32175ILil + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32172I1I != null) {
            sb.append("  font-size: " + this.f32172I1I + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18106IL != null) {
            sb.append("  font-weight: " + this.f18106IL + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32176Ilil != null) {
            sb.append("  font-style: " + this.f32176Ilil + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18112lLi1LL != null) {
            sb.append("  color: " + this.f18112lLi1LL + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18110iILLL1 != null) {
            sb.append("  background-color: " + this.f18110iILLL1 + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18109L11I != null) {
            sb.append("  display: " + this.f18109L11I + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18111lIiI != null) {
            sb.append("  margin-top: " + this.f18111lIiI + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18105ILl != null) {
            sb.append("  margin-bottom: " + this.f18105ILl + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32177Lil != null) {
            sb.append("  margin-left: " + this.f32177Lil + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32178LlLI1 != null) {
            sb.append("  margin-right: " + this.f32178LlLI1 + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18108Ll1 != null) {
            sb.append("  text-indent: " + this.f18108Ll1 + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18113il != null) {
            sb.append("  border-style: " + this.f18113il + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f18107IiL != null) {
            sb.append("  border-color: " + this.f18107IiL + IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (this.f32174ILL != null) {
            sb.append("  border-style: " + this.f32174ILL + IOUtils.LINE_SEPARATOR_UNIX);
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public FontWeight m14248il() {
        return this.f18106IL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public Style m14249lL(ILil iLil) {
        return new Style(iLil, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public Style m14250l(FontWeight fontWeight) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, fontWeight, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public Style m14251LLlI1(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, this.f18105ILl, this.f32177Lil, this.f32178LlLI1, styleValue, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public Style m142521(StyleValue styleValue) {
        return new Style(this.f32173IL1Iii, this.f32175ILil, this.f32172I1I, this.f18106IL, this.f32176Ilil, this.f18112lLi1LL, this.f18110iILLL1, this.f18109L11I, this.f18111lIiI, styleValue, this.f32177Lil, this.f32178LlLI1, this.f18108Ll1, this.f18107IiL, this.f18113il, this.f32174ILL);
    }

    public Style(ILil iLil, TextAlignment textAlignment, StyleValue styleValue, FontWeight fontWeight, FontStyle fontStyle, Integer num, Integer num2, DisplayStyle displayStyle, StyleValue styleValue2, StyleValue styleValue3, StyleValue styleValue4, StyleValue styleValue5, StyleValue styleValue6, Integer num3, BorderStyle borderStyle, StyleValue styleValue7) {
        this.f32173IL1Iii = iLil;
        this.f32175ILil = textAlignment;
        this.f32172I1I = styleValue;
        this.f18106IL = fontWeight;
        this.f32176Ilil = fontStyle;
        this.f18112lLi1LL = num;
        this.f18110iILLL1 = num2;
        this.f18109L11I = displayStyle;
        this.f18105ILl = styleValue3;
        this.f18108Ll1 = styleValue6;
        this.f18111lIiI = styleValue2;
        this.f32177Lil = styleValue4;
        this.f32178LlLI1 = styleValue5;
        this.f18107IiL = num3;
        this.f32174ILL = styleValue7;
        this.f18113il = borderStyle;
    }
}
