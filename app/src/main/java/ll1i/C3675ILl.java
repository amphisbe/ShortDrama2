package ll1i;

/* JADX INFO: renamed from: ll1i.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C3675ILl extends I1I {
    @Override // ll1i.I1I
    public int Ilil() {
        return 3;
    }

    @Override // ll1i.I1I
    public int I1I(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
        } else if (c < 'A' || c > 'Z') {
            ILL.Ilil(c);
        } else {
            sb.append((char) (c - '3'));
        }
        return 1;
    }

    @Override // ll1i.I1I, ll1i.IiL
    public void IL1Iii(L11I l11i) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (!l11i.m13428L11I()) {
                break;
            }
            char cI1I = l11i.I1I();
            l11i.f17326IL++;
            I1I(cI1I, sb);
            if (sb.length() % 3 == 0) {
                I1I.m13406iILLL1(l11i, sb);
                if (ILL.m13408ILl(l11i.m13425IL(), l11i.f17326IL, Ilil()) != Ilil()) {
                    l11i.Lil(0);
                    break;
                }
            }
        }
        mo13407lLi1LL(l11i, sb);
    }

    @Override // ll1i.I1I
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo13407lLi1LL(L11I l11i, StringBuilder sb) {
        l11i.LlLI1();
        int iIL1Iii = l11i.m13429iILLL1().IL1Iii() - l11i.IL1Iii();
        l11i.f17326IL -= sb.length();
        if (l11i.m13433lLi1LL() > 1 || iIL1Iii > 1 || l11i.m13433lLi1LL() != iIL1Iii) {
            l11i.m13431lIlii((char) 254);
        }
        if (l11i.Ilil() < 0) {
            l11i.Lil(0);
        }
    }
}
