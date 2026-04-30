package p181ll1iI;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.iILLL1;

/* JADX INFO: renamed from: l丨l1iI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f31928IL1Iii = "0123456789ABCDEF".toCharArray();

    public static StringBuilder I1I(StringBuilder sb, String str, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            ILil(sb, str, strArr[i]);
            if (i < length - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        return sb;
    }

    public static StringBuilder Ilil(StringBuilder sb, String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            ILil(sb, str, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static StringBuilder m13954IL(StringBuilder sb, String[] strArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            sb.append('\"');
            sb.append(strArr[i]);
            sb.append('\"');
            if (i < length - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static StringBuilder m13958iILLL1(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < i - 1) {
                sb.append("?,");
            } else {
                sb.append('?');
            }
        }
        return sb;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static StringBuilder m13960lLi1LL(StringBuilder sb, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            IL1Iii(sb, strArr[i]).append("=?");
            if (i < strArr.length - 1) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
        }
        return sb;
    }

    public static StringBuilder IL1Iii(StringBuilder sb, String str) {
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb;
    }

    public static String ILL(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder(str);
        sb.append('\"');
        sb.append(str2);
        sb.append('\"');
        sb.append(" (");
        m13954IL(sb, strArr);
        sb.append(") VALUES (");
        m13958iILLL1(sb, strArr.length);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static StringBuilder m13955IiL(StringBuilder sb, String str, iILLL1 iilll1) {
        if (str != null) {
            sb.append(str);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        }
        sb.append('\"');
        sb.append(iilll1.f32837Ilil);
        sb.append('\"');
        return sb;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m13956Ll1(String str, String str2, String[] strArr, boolean z) {
        if (str2 == null || str2.length() < 0) {
            throw new DaoException("Table alias required");
        }
        StringBuilder sb = new StringBuilder(z ? "SELECT DISTINCT " : "SELECT ");
        I1I(sb, str2, strArr).append(" FROM ");
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        return sb.toString();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String m13957L11I(String str) {
        return "SELECT COUNT(*) FROM \"" + str + '\"';
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m13959lIiI(String str, String[] strArr, String[] strArr2) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(str2);
        sb.append(" SET ");
        m13960lLi1LL(sb, strArr);
        sb.append(" WHERE ");
        Ilil(sb, str2, strArr2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m13961il(String str, String[] strArr) {
        String str2 = '\"' + str + '\"';
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str2);
        if (strArr != null && strArr.length > 0) {
            sb.append(" WHERE ");
            Ilil(sb, str2, strArr);
        }
        return sb.toString();
    }

    public static StringBuilder ILil(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(".\"");
        sb.append(str2);
        sb.append('\"');
        return sb;
    }
}
