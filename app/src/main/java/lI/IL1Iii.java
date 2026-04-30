package LI;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.nightwhistler.htmlspanner.style.Style;
import net.nightwhistler.htmlspanner.style.StyleValue;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii {

    public interface I11L {
        Style IL1Iii(Style style, p081LllI.IL il2);
    }

    public static class I11li1 implements l {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22319IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f22320ILil;

        public /* synthetic */ I11li1(String str, Ll1 ll1) {
            this(str);
        }

        @Override // LI.IL1Iii.l
        public boolean IL1Iii(org.htmlcleaner.lL lLVar) {
            String strILL;
            if (lLVar == null) {
                return false;
            }
            String str = this.f22319IL1Iii;
            return (str == null || str.length() <= 0 || this.f22319IL1Iii.equals(lLVar.mo15327IL())) && (strILL = lLVar.ILL("class")) != null && strILL.equals(this.f22320ILil);
        }

        public I11li1(String str) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 2) {
                this.f22319IL1Iii = strArrSplit[0];
                this.f22320ILil = strArrSplit[1];
            }
        }
    }

    public class I1I implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22321IL1Iii;

        public I1I(StyleValue styleValue) {
            this.f22321IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14244lIII(this.f22321IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0043IL1Iii implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22322IL1Iii;

        public C0043IL1Iii(StyleValue styleValue) {
            this.f22322IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.LL1IL(this.f22322IL1Iii);
        }
    }

    public class ILL implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22323I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22324IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22325ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ StyleValue f1240IL;

        public ILL(StyleValue styleValue, StyleValue styleValue2, StyleValue styleValue3, StyleValue styleValue4) {
            this.f22324IL1Iii = styleValue;
            this.f22325ILil = styleValue2;
            this.f22323I1I = styleValue3;
            this.f1240IL = styleValue4;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            StyleValue styleValue = this.f22324IL1Iii;
            if (styleValue != null) {
                style = style.m142521(styleValue);
            }
            StyleValue styleValue2 = this.f22325ILil;
            if (styleValue2 != null) {
                style = style.LL1IL(styleValue2);
            }
            StyleValue styleValue3 = this.f22323I1I;
            if (styleValue3 != null) {
                style = style.m14241LlLLL(styleValue3);
            }
            StyleValue styleValue4 = this.f1240IL;
            return styleValue4 != null ? style.m14244lIII(styleValue4) : style;
        }
    }

    public class ILil implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22326IL1Iii;

        public ILil(StyleValue styleValue) {
            this.f22326IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14241LlLLL(this.f22326IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public class C1244ILl implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Style.TextAlignment f22327I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22328IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22329ILil;

        public C1244ILl(String str, String str2, Style.TextAlignment textAlignment) {
            this.f22328IL1Iii = str;
            this.f22329ILil = str2;
            this.f22327I1I = textAlignment;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14238L111(this.f22327I1I);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$I丨L, reason: invalid class name */
    public class IL implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22330IL1Iii;

        public IL(StyleValue styleValue) {
            this.f22330IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14251LLlI1(this.f22330IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$I丨iL, reason: invalid class name */
    public class IiL implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Integer f22331IL1Iii;

        public IiL(Integer num) {
            this.f22331IL1Iii = num;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14246llL1ii(this.f22331IL1Iii);
        }
    }

    public class Lil implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Style.FontWeight f22332I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22333IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22334ILil;

        public Lil(String str, String str2, Style.FontWeight fontWeight) {
            this.f22333IL1Iii = str;
            this.f22334ILil = str2;
            this.f22332I1I = fontWeight;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14250l(this.f22332I1I);
        }
    }

    public class LlLI1 implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Style.FontStyle f22335I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22336IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22337ILil;

        public LlLI1(String str, String str2, Style.FontStyle fontStyle) {
            this.f22336IL1Iii = str;
            this.f22337ILil = str2;
            this.f22335I1I = fontStyle;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.llliI(this.f22335I1I);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$Ll丨1, reason: invalid class name */
    public class Ll1 implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Integer f22338I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22339IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22340ILil;

        public Ll1(String str, String str2, Integer num) {
            this.f22339IL1Iii = str;
            this.f22340ILil = str2;
            this.f22338I1I = num;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.iIlLiL(this.f22338I1I);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22341IL1Iii;

        public L11I(StyleValue styleValue) {
            this.f22341IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.iIi1(this.f22341IL1Iii);
        }
    }

    public class iIi1 implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Float f22342I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22343IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22344ILil;

        public iIi1(String str, String str2, Float f) {
            this.f22343IL1Iii = str;
            this.f22344ILil = str2;
            this.f22342I1I = f;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.I11L(new StyleValue(this.f22342I1I.floatValue(), StyleValue.Unit.EM));
        }
    }

    public class iIlLiL implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22345IL1Iii;

        public iIlLiL(StyleValue styleValue) {
            this.f22345IL1Iii = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m142521(this.f22345IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Style.BorderStyle f22346IL1Iii;

        public iILLL1(Style.BorderStyle borderStyle) {
            this.f22346IL1Iii = borderStyle;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.m14245lIlii(this.f22346IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$lIi丨I, reason: invalid class name */
    public class lIiI implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Integer f22347I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22348IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22349ILil;

        public lIiI(String str, String str2, Integer num) {
            this.f22348IL1Iii = str;
            this.f22349ILil = str2;
            this.f22347I1I = num;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.LlLI1(this.f22347I1I);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$lI丨lii, reason: invalid class name */
    public class lIlii implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22350I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22351IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22352ILil;

        public lIlii(String str, String str2, StyleValue styleValue) {
            this.f22351IL1Iii = str;
            this.f22352ILil = str2;
            this.f22350I1I = styleValue;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.I11L(this.f22350I1I);
        }
    }

    public static class llliI implements l {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22353IL1Iii;

        public /* synthetic */ llliI(String str, Ll1 ll1) {
            this(str);
        }

        public llliI(String str) {
            this.f22353IL1Iii = str.trim();
        }

        @Override // LI.IL1Iii.l
        public boolean IL1Iii(org.htmlcleaner.lL lLVar) {
            return lLVar != null && this.f22353IL1Iii.equalsIgnoreCase(lLVar.mo15327IL());
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$ll丨L1ii, reason: invalid class name */
    public class llL1ii implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22354IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f22355ILil;

        public llL1ii(String str, String str2) {
            this.f22354IL1Iii = str;
            this.f22355ILil = str2;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            p081LllI.ILil iLilM2859lLi1LL = il2.m2859lLi1LL(this.f22355ILil);
            Objects.toString(iLilM2859lLi1LL);
            return style.m14249lL(iLilM2859lLi1LL);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements I11L {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Style.DisplayStyle f22356IL1Iii;

        public lLi1LL(Style.DisplayStyle displayStyle) {
            this.f22356IL1Iii = displayStyle;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            return style.I11li1(this.f22356IL1Iii);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$丨il, reason: invalid class name and case insensitive filesystem */
    public class C1245il implements I11L {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ Style.BorderStyle f22357I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Integer f22358IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ StyleValue f22359ILil;

        public C1245il(Integer num, StyleValue styleValue, Style.BorderStyle borderStyle) {
            this.f22358IL1Iii = num;
            this.f22359ILil = styleValue;
            this.f22357I1I = borderStyle;
        }

        @Override // LI.IL1Iii.I11L
        public Style IL1Iii(Style style, p081LllI.IL il2) {
            Integer num = this.f22358IL1Iii;
            if (num != null) {
                style = style.m14246llL1ii(num);
            }
            StyleValue styleValue = this.f22359ILil;
            if (styleValue != null) {
                style = style.iIi1(styleValue);
            }
            Style.BorderStyle borderStyle = this.f22357I1I;
            return borderStyle != null ? style.m14245lIlii(borderStyle) : style;
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$丨lL, reason: invalid class name */
    public static class lL implements l {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22360IL1Iii;

        public /* synthetic */ lL(String str, Ll1 ll1) {
            this(str);
        }

        @Override // LI.IL1Iii.l
        public boolean IL1Iii(org.htmlcleaner.lL lLVar) {
            String strILL;
            return (lLVar == null || (strILL = lLVar.ILL("id")) == null || !strILL.equals(this.f22360IL1Iii)) ? false : true;
        }

        public lL(String str) {
            this.f22360IL1Iii = str.substring(1);
        }
    }

    /* JADX INFO: renamed from: LI.IL1Iii$丨l丨, reason: invalid class name */
    public interface l {
        boolean IL1Iii(org.htmlcleaner.lL lLVar);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static float m1803IiL(int i) {
        if (i == 1) {
            return 0.6f;
        }
        if (i == 2) {
            return 0.8f;
        }
        if (i == 4) {
            return 1.2f;
        }
        if (i == 5) {
            return 1.4f;
        }
        if (i != 6) {
            return i != 7 ? 1.0f : 1.8f;
        }
        return 1.6f;
    }

    public static List I1I(I1I1LL1.IL il2) {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = il2.toString().split("\\s");
        for (int length = strArrSplit.length - 1; length >= 0; length--) {
            arrayList.add(ILil(strArrSplit[length]));
        }
        return arrayList;
    }

    public static l ILil(String str) {
        Ll1 ll1 = null;
        return str.indexOf(46) != -1 ? new I11li1(str, ll1) : str.startsWith("#") ? new lL(str, ll1) : new llliI(str, ll1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static LI.IL1Iii.I11L Ilil(java.lang.String r6) {
        /*
            java.lang.String r0 = "\\s"
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r6.length
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
            r2 = r3
        Lc:
            if (r4 >= r0) goto L2d
            r5 = r6[r4]
            if (r1 != 0) goto L19
            net.nightwhistler.htmlspanner.style.StyleValue r1 = net.nightwhistler.htmlspanner.style.StyleValue.m14253IL(r5)
            if (r1 == 0) goto L19
            goto L2a
        L19:
            if (r2 != 0) goto L20
            java.lang.Integer r2 = m1805lLi1LL(r5)     // Catch: java.lang.IllegalArgumentException -> L20
            goto L2a
        L20:
            if (r3 != 0) goto L2a
            java.lang.String r5 = r5.toUpperCase()     // Catch: java.lang.IllegalArgumentException -> L2a
            net.nightwhistler.htmlspanner.style.Style$BorderStyle r3 = net.nightwhistler.htmlspanner.style.Style.BorderStyle.valueOf(r5)     // Catch: java.lang.IllegalArgumentException -> L2a
        L2a:
            int r4 = r4 + 1
            goto Lc
        L2d:
            LI.IL1Iii$丨il r6 = new LI.IL1Iii$丨il
            r6.<init>(r2, r1, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: LI.IL1Iii.Ilil(java.lang.String):LI.IL1Iii$I11L");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static I11L m1802IL(String str, String str2) {
        StyleValue styleValueM14253IL;
        StyleValue styleValueM14253IL2;
        StyleValue styleValueM14253IL3;
        StyleValue styleValueM14253IL4;
        StyleValue styleValueM14253IL5;
        if ("color".equals(str)) {
            try {
                return new Ll1(str, str2, m1805lLi1LL(str2));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if ("background-color".equals(str)) {
            try {
                return new lIiI(str, str2, m1805lLi1LL(str2));
            } catch (IllegalArgumentException unused2) {
                return null;
            }
        }
        if ("align".equals(str) || "text-align".equals(str)) {
            try {
                return new C1244ILl(str, str2, Style.TextAlignment.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused3) {
                return null;
            }
        }
        if ("font-weight".equals(str)) {
            try {
                return new Lil(str, str2, Style.FontWeight.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused4) {
                return null;
            }
        }
        if ("font-style".equals(str)) {
            try {
                return new LlLI1(str, str2, Style.FontStyle.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused5) {
                return null;
            }
        }
        if ("font-family".equals(str)) {
            return new llL1ii(str, str2);
        }
        if ("font-size".equals(str)) {
            StyleValue styleValueM14253IL6 = StyleValue.m14253IL(str2);
            if (styleValueM14253IL6 != null) {
                return new lIlii(str, str2, styleValueM14253IL6);
            }
            try {
                return new iIi1(str, str2, Float.valueOf(m1803IiL(Integer.parseInt(str2))));
            } catch (NumberFormatException unused6) {
                return null;
            }
        }
        if ("margin-bottom".equals(str) && (styleValueM14253IL5 = StyleValue.m14253IL(str2)) != null) {
            return new iIlLiL(styleValueM14253IL5);
        }
        if ("margin-top".equals(str) && (styleValueM14253IL4 = StyleValue.m14253IL(str2)) != null) {
            return new C0043IL1Iii(styleValueM14253IL4);
        }
        if ("margin-left".equals(str) && (styleValueM14253IL3 = StyleValue.m14253IL(str2)) != null) {
            return new ILil(styleValueM14253IL3);
        }
        if ("margin-right".equals(str) && (styleValueM14253IL2 = StyleValue.m14253IL(str2)) != null) {
            return new I1I(styleValueM14253IL2);
        }
        if ("margin".equals(str)) {
            return m1804iILLL1(str2);
        }
        if ("text-indent".equals(str) && (styleValueM14253IL = StyleValue.m14253IL(str2)) != null) {
            return new IL(styleValueM14253IL);
        }
        if ("display".equals(str)) {
            try {
                return new lLi1LL(Style.DisplayStyle.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused7) {
                return null;
            }
        }
        if ("border-style".equals(str)) {
            try {
                return new iILLL1(Style.BorderStyle.valueOf(str2.toUpperCase()));
            } catch (IllegalArgumentException unused8) {
                return null;
            }
        }
        if ("border-color".equals(str)) {
            try {
                return new IiL(m1805lLi1LL(str2));
            } catch (IllegalArgumentException unused9) {
                return null;
            }
        }
        if (!"border-width".equals(str)) {
            if ("border".equals(str)) {
                return Ilil(str2);
            }
            return null;
        }
        StyleValue styleValueM14253IL7 = StyleValue.m14253IL(str2);
        if (styleValueM14253IL7 != null) {
            return new L11I(styleValueM14253IL7);
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static I11L m1804iILLL1(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String[] strArrSplit = str.split("\\s");
        if (strArrSplit.length != 1) {
            if (strArrSplit.length == 2) {
                str3 = strArrSplit[0];
                str4 = strArrSplit[1];
                str5 = str4;
                str2 = str3;
            } else if (strArrSplit.length == 3) {
                str3 = strArrSplit[0];
                str4 = strArrSplit[1];
                str2 = strArrSplit[2];
                str5 = str4;
            } else if (strArrSplit.length == 4) {
                str3 = strArrSplit[0];
                String str6 = strArrSplit[1];
                String str7 = strArrSplit[2];
                str4 = strArrSplit[3];
                str2 = str7;
                str5 = str6;
            } else {
                str2 = "";
            }
            return new ILL(StyleValue.m14253IL(str2), StyleValue.m14253IL(str3), StyleValue.m14253IL(str4), StyleValue.m14253IL(str5));
        }
        str2 = strArrSplit[0];
        str3 = str2;
        str4 = str3;
        str5 = str4;
        return new ILL(StyleValue.m14253IL(str2), StyleValue.m14253IL(str3), StyleValue.m14253IL(str4), StyleValue.m14253IL(str5));
    }

    public static LI.ILil IL1Iii(I1I1LL1.I1I i1i, p081LllI.IL il2) {
        Objects.toString(i1i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = i1i.m58IL().iterator();
        while (it.hasNext()) {
            arrayList.add(I1I((I1I1LL1.IL) it.next()));
        }
        Style style = new Style();
        for (I1I1LL1.ILil iLil : i1i.I1I()) {
            I11L i11lM1802IL = m1802IL(iLil.IL1Iii(), iLil.ILil());
            if (i11lM1802IL != null) {
                arrayList2.add(i11lM1802IL);
                style = i11lM1802IL.IL1Iii(style, il2);
            }
        }
        Objects.toString(style);
        return new LI.ILil(il2, arrayList, arrayList2, i1i.toString());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Integer m1805lLi1LL(String str) {
        if (str.length() == 4 && str.startsWith("#")) {
            StringBuilder sb = new StringBuilder("#");
            for (int i = 1; i < str.length(); i++) {
                sb.append(str.charAt(i));
                sb.append(str.charAt(i));
            }
            str = sb.toString();
        }
        if (str.startsWith("rgb")) {
            str = p081LllI.IL1Iii.IL1Iii(str);
        }
        return Integer.valueOf(Color.parseColor(str));
    }
}
