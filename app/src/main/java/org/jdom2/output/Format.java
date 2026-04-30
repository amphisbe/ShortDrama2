package org.jdom2.output;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import org.jdom2.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class Format implements Cloneable {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final I1IiLiI.IL1Iii f32932i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final I1IiLiI.IL1Iii f32933iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final I1IiLiI.IL1Iii f19049li11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final I1IiLiI.IL1Iii f19048ili11 = new IL1Iii();

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final String f19047LIl = LineSeparator.DEFAULT.value();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f19056ill = null;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f19058 = f19047LIl;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f19053L11 = "UTF-8";

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f19054LlIl = false;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f19051IIiI = false;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public boolean f19057lliiI1 = false;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f32934LLL = false;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f19055iI1iI = false;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public TextMode f19050I1L11L = TextMode.PRESERVE;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public I1IiLiI.IL1Iii f19052ILLIi = f19048ili11;

    public static final class I1I implements I1IiLiI.IL1Iii {
        public I1I() {
        }

        public /* synthetic */ I1I(IL1Iii iL1Iii) {
            this();
        }
    }

    public static class IL1Iii implements I1IiLiI.IL1Iii {
    }

    /* JADX INFO: renamed from: org.jdom2.output.Format$I丨L, reason: invalid class name */
    public static final class IL implements I1IiLiI.IL1Iii {
        public IL() {
        }

        public /* synthetic */ IL(IL1Iii iL1Iii) {
            this();
        }
    }

    public enum TextMode {
        PRESERVE,
        TRIM,
        NORMALIZE,
        TRIM_FULL_WHITE
    }

    /* JADX INFO: renamed from: org.jdom2.output.Format$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements I1IiLiI.IL1Iii {
        public lLi1LL() {
        }

        public /* synthetic */ lLi1LL(IL1Iii iL1Iii) {
            this();
        }
    }

    public static final class ILil implements I1IiLiI.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final CharsetEncoder f32935IL1Iii;

        public ILil(CharsetEncoder charsetEncoder) {
            this.f32935IL1Iii = charsetEncoder;
        }
    }

    static {
        IL1Iii iL1Iii = null;
        f19049li11 = new lLi1LL(iL1Iii);
        f32933iIilII1 = new IL(iL1Iii);
        f32932i1 = new I1I(iL1Iii);
    }

    public static final I1IiLiI.IL1Iii IL1Iii(String str) {
        if ("UTF-8".equalsIgnoreCase(str) || "UTF-16".equalsIgnoreCase(str)) {
            return f19049li11;
        }
        if (str.toUpperCase().startsWith("ISO-8859-") || "Latin1".equalsIgnoreCase(str)) {
            return f32933iIilII1;
        }
        if ("US-ASCII".equalsIgnoreCase(str) || "ASCII".equalsIgnoreCase(str)) {
            return f32932i1;
        }
        try {
            return new ILil(Charset.forName(str).newEncoder());
        } catch (Exception unused) {
            return f19048ili11;
        }
    }

    public static Format iIi1() {
        return new Format();
    }

    public Format I11L(String str) {
        this.f19053L11 = str;
        this.f19052ILLIi = IL1Iii(str);
        return this;
    }

    public TextMode I11li1() {
        return this.f19050I1L11L;
    }

    public I1IiLiI.IL1Iii Ilil() {
        return this.f19052ILLIi;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m15530IL() {
        return this.f19053L11;
    }

    public boolean Lil() {
        return this.f19054LlIl;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m15531L11I() {
        return this.f19055iI1iI;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public String m15532lIiI() {
        return this.f19058;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m15533llL1ii() {
        return this.f19051IIiI;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m15534lLi1LL() {
        return this.f32934LLL;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m15535il() {
        return this.f19056ill;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public boolean m15536lL() {
        return this.f19057lliiI1;
    }

    public Format() {
        I11L("UTF-8");
    }

    public static final String I1I(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (i <= length && IiL.m15516L111(str.charAt(i))) {
            i++;
        }
        while (length > i && IiL.m15516L111(str.charAt(length))) {
            length--;
        }
        if (i > length) {
            return "";
        }
        StringBuilder sb = new StringBuilder((length - i) + 1);
        boolean z = true;
        while (i <= length) {
            char cCharAt = str.charAt(i);
            if (IiL.m15516L111(cCharAt)) {
                if (z) {
                    sb.append(' ');
                    z = false;
                }
            } else {
                sb.append(cCharAt);
                z = true;
            }
            i++;
        }
        return sb.toString();
    }

    public static final String llliI(String str) {
        int length = str.length() - 1;
        while (length > 0 && IiL.m15516L111(str.charAt(length))) {
            length--;
        }
        int i = 0;
        while (i <= length && IiL.m15516L111(str.charAt(i))) {
            i++;
        }
        if (i > length) {
            return "";
        }
        return str.substring(i, length + 1);
    }

    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public Format clone() {
        try {
            return (Format) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
