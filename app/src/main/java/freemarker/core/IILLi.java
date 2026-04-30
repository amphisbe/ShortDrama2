package freemarker.core;

import com.thinkup.core.common.n.mo;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.II丨LLi, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IILLi {
    public static boolean I1I(char c) {
        return c >= 'A' && c <= 'Z';
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m9474lLi1LL(java.lang.String r6) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r6.length()
            r3 = 34
            r4 = 92
            if (r0 >= r2) goto L3a
            char r2 = r6.charAt(r0)
            if (r0 != 0) goto L19
            boolean r5 = li1.IIi.m13039LlLLL(r2)
            if (r5 == 0) goto L1f
            goto L37
        L19:
            boolean r5 = li1.IIi.m130601(r2)
            if (r5 != 0) goto L37
        L1f:
            r5 = 64
            if (r2 == r5) goto L37
            if (r1 == 0) goto L27
            if (r1 != r4) goto L34
        L27:
            r1 = 45
            if (r2 == r1) goto L36
            r1 = 46
            if (r2 == r1) goto L36
            r1 = 58
            if (r2 != r1) goto L34
            goto L36
        L34:
            r1 = r3
            goto L3a
        L36:
            r1 = r4
        L37:
            int r0 = r0 + 1
            goto L2
        L3a:
            if (r1 == 0) goto L4f
            if (r1 == r3) goto L4b
            if (r1 != r4) goto L45
            java.lang.String r6 = IL1Iii(r6)
            return r6
        L45:
            freemarker.core.BugException r6 = new freemarker.core.BugException
            r6.<init>()
            throw r6
        L4b:
            java.lang.String r6 = li1.IIi.llliI(r6)
        L4f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.IILLi.m9474lLi1LL(java.lang.String):java.lang.String");
    }

    public static String IL1Iii(String str) {
        return IIi.m13052lliiI1(IIi.m13052lliiI1(IIi.m13052lliiI1(str, "-", "\\-"), mo.ono, "\\."), ":", "\\:");
    }

    public static int ILil(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '_') {
                return 11;
            }
            if (I1I(cCharAt)) {
                return 12;
            }
        }
        return 10;
    }

    public static String Ilil(String str) {
        return IL1Iii(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m9473IL(String str) {
        return IL1Iii(str);
    }
}
