package p234LI;

import L1IIlli.ILL;
import LlIII.I1I;
import LlIII.llI;
import androidx.mediarouter.media.MediaRouter;
import java.util.Enumeration;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import p046LIIi.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil implements ILL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static I1I f33459I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public I1I f33461IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Locale f33462ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f19724IL = "''".toCharArray();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final char[] f33460Ilil = "'".toCharArray();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final char[] f19725lLi1LL = "{0}".toCharArray();

    public ILil() {
        this(Locale.getDefault());
    }

    @Override // L1IIlli.ILL
    public IL1Iii ILil(char[] cArr, int i, String[] strArr, int i2, String[] strArr2, int i3, int i4, int i5, int i6, int i7) {
        return new IL1Iii(cArr, I1I(i, i2, strArr2), i, strArr, i3, i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String m15858IL(int i, String[] strArr) {
        return I1I(i, 0, strArr);
    }

    public ILil(Locale locale) {
        m15859iILLL1(locale);
    }

    public static final int Ilil(int i) {
        return i + 1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I1I m15857lLi1LL(Locale locale) {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("org.greenrobot.eclipse.jdt.internal.compiler.problem.messages", locale);
            I1I i1i = new I1I(700);
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String strNextElement = keys.nextElement();
                try {
                    i1i.ILil(Ilil(Integer.parseInt(strNextElement)), bundle.getString(strNextElement));
                } catch (NumberFormatException | MissingResourceException unused) {
                }
            }
            return i1i;
        } catch (MissingResourceException e) {
            System.out.println("Missing resource : " + "org.greenrobot.eclipse.jdt.internal.compiler.problem.messages".replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + ".properties for locale " + locale);
            throw e;
        }
    }

    public final String I1I(int i, int i2, String[] strArr) {
        StringBuffer stringBuffer;
        int i3 = 2097151 & i;
        String str = (String) this.f33461IL1Iii.IL1Iii(Ilil(i3));
        if (str == null) {
            return "Unable to retrieve the error message for problem id: " + i3 + ". Check compiler resources.";
        }
        char[] charArray = str.toCharArray();
        if (i2 != 0) {
            String str2 = (String) this.f33461IL1Iii.IL1Iii(Ilil(i2));
            if (str2 == null) {
                return "Unable to retrieve the error message elaboration for elaboration id: " + i2 + ". Check compiler resources.";
            }
            charArray = p046LIIi.ILil.m1971li11(charArray, f19725lLi1LL, str2.toCharArray());
        }
        char[] cArrM1971li11 = p046LIIi.ILil.m1971li11(charArray, f19724IL, f33460Ilil);
        if (strArr == null) {
            return new String(cArrM1971li11);
        }
        int length = cArrM1971li11.length;
        int i4 = 0;
        if ((i & Integer.MIN_VALUE) != 0) {
            stringBuffer = new StringBuffer(length + 10 + (strArr.length * 20));
            stringBuffer.append((String) this.f33461IL1Iii.IL1Iii(Ilil(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED)));
        } else {
            stringBuffer = null;
        }
        while (true) {
            int iM1949L111 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.BEGIN_OBJ, cArrM1971li11, i4);
            if (iM1949L111 > -1) {
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer((strArr.length * 20) + length);
                }
                stringBuffer.append(cArrM1971li11, i4, iM1949L111 - i4);
                int i5 = iM1949L111 + 1;
                int iM1949L1112 = p046LIIi.ILil.m1949L111(AbstractJsonLexerKt.END_OBJ, cArrM1971li11, i5);
                if (iM1949L1112 <= -1) {
                    stringBuffer.append(cArrM1971li11, iM1949L111, length);
                    break;
                }
                int i6 = iM1949L1112 - iM1949L111;
                try {
                    stringBuffer.append(strArr[p046LIIi.ILil.m1948L11(cArrM1971li11, i5, i6 - 1)]);
                } catch (ArrayIndexOutOfBoundsException unused) {
                    return "Cannot bind message for problem (id: " + i3 + ") \"" + new String(cArrM1971li11) + "\" with arguments: {" + llI.m2503IIi(strArr) + "}";
                } catch (NumberFormatException unused2) {
                    stringBuffer.append(cArrM1971li11, i5, i6);
                }
                i4 = iM1949L1112 + 1;
            } else {
                if (stringBuffer == null) {
                    return new String(cArrM1971li11);
                }
                stringBuffer.append(cArrM1971li11, i4, length - i4);
            }
        }
        return stringBuffer.toString();
    }

    @Override // L1IIlli.ILL
    public IL1Iii IL1Iii(char[] cArr, int i, String[] strArr, String[] strArr2, int i2, int i3, int i4, int i5, int i6) {
        return new IL1Iii(cArr, m15858IL(i, strArr2), i, strArr, i2, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15859iILLL1(Locale locale) {
        if (locale == this.f33462ILil) {
            return;
        }
        this.f33462ILil = locale;
        if (!Locale.getDefault().equals(locale)) {
            this.f33461IL1Iii = m15857lLi1LL(locale);
            return;
        }
        if (f33459I1I == null) {
            f33459I1I = m15857lLi1LL(locale);
        }
        this.f33461IL1Iii = f33459I1I;
    }
}
