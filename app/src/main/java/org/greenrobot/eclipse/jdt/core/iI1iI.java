package org.greenrobot.eclipse.jdt.core;

import com.thinkup.core.common.n.mo;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import org.greenrobot.eclipse.jdt.core.compiler.InvalidInputException;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.TypeConstants;
import p165lil.L1l;
import p165lil.li11;
import p172ll1lLI.L11I;
import p18811.IL;
import p259llii.L111;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.core.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class iI1iI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Pattern f32197IL1Iii = Pattern.compile("(\\.)(\\1)+");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f32198ILil = Pattern.compile("java$");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final L111 f32196I1I = new L111(false, true, false, 3080192, null, null, true);

    public static L1l I1I(String str, String str2, String str3) {
        if (str == null) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f31647LiL1, null);
        }
        if (!p172ll1lLI.LlLI1.m13642LlLLL(str)) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f31648Liil1L1l, null);
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f31648Liil1L1l, null);
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        if (!p046LIIi.ILil.I11li1(strSubstring.toCharArray(), TypeConstants.f32527LiiLIiIL) && !p046LIIi.ILil.I11li1(strSubstring.toCharArray(), TypeConstants.f32535LliLiLl)) {
            L1l l1lM14484IL = m14484IL(strSubstring, str2, str3);
            if (!l1lM14484IL.I1I()) {
                return l1lM14484IL;
            }
        }
        iI1Lll.Lil.I1I();
        throw null;
    }

    public static synchronized char[] IL1Iii(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        L111 l111 = f32196I1I;
        long jM15572llL1ii = 3080192;
        l111.f33806IL1Iii = str2 == null ? 3080192L : IL.m15572llL1ii(str2);
        if (str3 != null) {
            jM15572llL1ii = IL.m15572llL1ii(str3);
        }
        l111.f33808ILil = jM15572llL1ii;
        try {
            l111.m16580i1I1I1l(str.toCharArray());
            if (l111.m16594i11LL() != 22) {
                return null;
            }
            if (l111.f20104il != l111.f20084Ll1) {
                return null;
            }
            try {
                return l111.mo16584lIiI();
            } catch (ArrayIndexOutOfBoundsException unused) {
                return null;
            }
        } catch (InvalidInputException unused2) {
            return null;
        }
    }

    public static L1l ILil(String str, String str2, String str3) {
        if (str == null) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f31644LL, null);
        }
        if (!LlIII.llI.m2516lIlii(str)) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f17486i1I1I1l, null);
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f17486i1I1I1l, null);
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        if (!p046LIIi.ILil.I11li1(strSubstring.toCharArray(), TypeConstants.f32527LiiLIiIL) && !p046LIIi.ILil.I11li1(strSubstring.toCharArray(), TypeConstants.f32535LliLiLl)) {
            L1l l1lM14484IL = m14484IL(strSubstring, str2, str3);
            if (!l1lM14484IL.I1I()) {
                return l1lM14484IL;
            }
        }
        iI1Lll.Lil.I1I();
        throw null;
    }

    public static L1l Ilil(String str, String str2, String str3) {
        if (str == null) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f174981, null);
        }
        int length = str.length();
        if (length == 0) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f17487iILiiLl, null);
        }
        if (str.charAt(0) == '.' || str.charAt(length - 1) == '.') {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f31637ILI1Ll, null);
        }
        if (p046LIIi.ILil.m1955L1l(str.charAt(0)) || p046LIIi.ILil.m1955L1l(str.charAt(str.length() - 1))) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f17494l, null);
        }
        if (f32197IL1Iii.matcher(str).find()) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.f174991iIl, null);
        }
        iI1Lll.Lil.I1I();
        StringTokenizer stringTokenizer = new StringTokenizer(str, mo.ono);
        if (!stringTokenizer.hasMoreTokens()) {
            return iiiL.iI1iI.f15617ILl;
        }
        String strTrim = stringTokenizer.nextToken().trim();
        char[] cArrIL1Iii = IL1Iii(strTrim, str2, str3);
        if (cArrIL1Iii == null) {
            return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.IL1Iii(L11I.f17479iI1LI, strTrim), null);
        }
        new String(cArrIL1Iii);
        throw null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static L1l m14484IL(String str, String str2, String str3) {
        if (IL1Iii(str, str2, str3) != null) {
            return iiiL.iI1iI.f15617ILl;
        }
        return new li11(4, "org.greenrobot.eclipse.jdt.core", -1, L11I.IL1Iii(L11I.f17479iI1LI, str), null);
    }
}
