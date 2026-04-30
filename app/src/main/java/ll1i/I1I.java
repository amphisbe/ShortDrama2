package ll1i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I implements IiL {
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m13406iILLL1(L11I l11i, StringBuilder sb) {
        l11i.iIi1(m13405IL(sb, 0));
        sb.delete(0, 3);
    }

    public int I1I(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c < '`' || c > 127) {
            sb.append("\u0001\u001e");
            return I1I((char) (c - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c - '`'));
        return 2;
    }

    public int Ilil() {
        return 1;
    }

    @Override // ll1i.IiL
    public void IL1Iii(L11I l11i) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!l11i.m13428L11I()) {
                break;
            }
            char cI1I = l11i.I1I();
            l11i.f17326IL++;
            int iI1I = I1I(cI1I, sb);
            int iIL1Iii = l11i.IL1Iii() + ((sb.length() / 3) << 1);
            l11i.m13432llL1ii(iIL1Iii);
            int iIL1Iii2 = l11i.m13429iILLL1().IL1Iii() - iIL1Iii;
            if (!l11i.m13428L11I()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (iIL1Iii2 < 2 || iIL1Iii2 > 2)) {
                    iI1I = ILil(l11i, sb, sb2, iI1I);
                }
                while (sb.length() % 3 == 1 && ((iI1I <= 3 && iIL1Iii2 != 1) || iI1I > 3)) {
                    iI1I = ILil(l11i, sb, sb2, iI1I);
                }
            } else if (sb.length() % 3 == 0 && ILL.m13408ILl(l11i.m13425IL(), l11i.f17326IL, Ilil()) != Ilil()) {
                l11i.Lil(0);
                break;
            }
        }
        mo13407lLi1LL(l11i, sb);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m13405IL(CharSequence charSequence, int i) {
        int iCharAt = (charSequence.charAt(i) * 1600) + (charSequence.charAt(i + 1) * '(') + charSequence.charAt(i + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    public final int ILil(L11I l11i, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        l11i.f17326IL--;
        int iI1I = I1I(l11i.I1I(), sb2);
        l11i.ILL();
        return iI1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo13407lLi1LL(L11I l11i, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int iIL1Iii = l11i.IL1Iii() + length;
        l11i.m13432llL1ii(iIL1Iii);
        int iIL1Iii2 = l11i.m13429iILLL1().IL1Iii() - iIL1Iii;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                m13406iILLL1(l11i, sb);
            }
            if (l11i.m13428L11I()) {
                l11i.m13431lIlii((char) 254);
            }
        } else if (iIL1Iii2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                m13406iILLL1(l11i, sb);
            }
            if (l11i.m13428L11I()) {
                l11i.m13431lIlii((char) 254);
            }
            l11i.f17326IL--;
        } else if (length2 == 0) {
            while (sb.length() >= 3) {
                m13406iILLL1(l11i, sb);
            }
            if (iIL1Iii2 > 0 || l11i.m13428L11I()) {
                l11i.m13431lIlii((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        l11i.Lil(0);
    }
}
