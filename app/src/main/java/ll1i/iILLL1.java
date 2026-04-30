package ll1i;

/* JADX INFO: renamed from: ll1i.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iILLL1 implements IiL {
    public static void Ilil(L11I l11i, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z = true;
            if (length == 1) {
                l11i.LlLI1();
                int iIL1Iii = l11i.m13429iILLL1().IL1Iii() - l11i.IL1Iii();
                int iM13433lLi1LL = l11i.m13433lLi1LL();
                if (iM13433lLi1LL > iIL1Iii) {
                    l11i.m13432llL1ii(l11i.IL1Iii() + 1);
                    iIL1Iii = l11i.m13429iILLL1().IL1Iii() - l11i.IL1Iii();
                }
                if (iM13433lLi1LL <= iIL1Iii && iIL1Iii <= 2) {
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i = length - 1;
            String strI1I = I1I(charSequence, 0);
            if (l11i.m13428L11I() || i > 2) {
                z = false;
            }
            if (i <= 2) {
                l11i.m13432llL1ii(l11i.IL1Iii() + i);
                if (l11i.m13429iILLL1().IL1Iii() - l11i.IL1Iii() >= 3) {
                    l11i.m13432llL1ii(l11i.IL1Iii() + strI1I.length());
                    z = false;
                }
            }
            if (z) {
                l11i.ILL();
                l11i.f17326IL -= i;
            } else {
                l11i.iIi1(strI1I);
            }
        } finally {
            l11i.Lil(0);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m13435IL() {
        return 4;
    }

    public static void ILil(char c, StringBuilder sb) {
        if (c >= ' ' && c <= '?') {
            sb.append(c);
        } else if (c < '@' || c > '^') {
            ILL.Ilil(c);
        } else {
            sb.append((char) (c - '@'));
        }
    }

    @Override // ll1i.IiL
    public void IL1Iii(L11I l11i) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!l11i.m13428L11I()) {
                break;
            }
            ILil(l11i.I1I(), sb);
            l11i.f17326IL++;
            if (sb.length() >= 4) {
                l11i.iIi1(I1I(sb, 0));
                sb.delete(0, 4);
                if (ILL.m13408ILl(l11i.m13425IL(), l11i.f17326IL, m13435IL()) != m13435IL()) {
                    l11i.Lil(0);
                    break;
                }
            }
        }
        sb.append((char) 31);
        Ilil(l11i, sb);
    }

    private static String I1I(CharSequence charSequence, int i) {
        char cCharAt;
        char cCharAt2;
        int length = charSequence.length() - i;
        if (length != 0) {
            char cCharAt3 = charSequence.charAt(i);
            char cCharAt4 = 0;
            if (length >= 2) {
                cCharAt = charSequence.charAt(i + 1);
            } else {
                cCharAt = 0;
            }
            if (length >= 3) {
                cCharAt2 = charSequence.charAt(i + 2);
            } else {
                cCharAt2 = 0;
            }
            if (length >= 4) {
                cCharAt4 = charSequence.charAt(i + 3);
            }
            int i2 = (cCharAt3 << 18) + (cCharAt << '\f') + (cCharAt2 << 6) + cCharAt4;
            char c = (char) ((i2 >> 16) & 255);
            char c2 = (char) ((i2 >> 8) & 255);
            char c3 = (char) (i2 & 255);
            StringBuilder sb = new StringBuilder(3);
            sb.append(c);
            if (length >= 2) {
                sb.append(c2);
            }
            if (length >= 3) {
                sb.append(c3);
            }
            return sb.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
