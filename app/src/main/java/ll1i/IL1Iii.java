package ll1i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii implements IiL {
    public int I1I() {
        return 0;
    }

    public static char ILil(char c, char c2) {
        if (ILL.m13415lLi1LL(c) && ILL.m13415lLi1LL(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }

    @Override // ll1i.IiL
    public void IL1Iii(L11I l11i) {
        if (ILL.IL1Iii(l11i.m13425IL(), l11i.f17326IL) >= 2) {
            l11i.m13431lIlii(ILil(l11i.m13425IL().charAt(l11i.f17326IL), l11i.m13425IL().charAt(l11i.f17326IL + 1)));
            l11i.f17326IL += 2;
            return;
        }
        char cI1I = l11i.I1I();
        int iM13408ILl = ILL.m13408ILl(l11i.m13425IL(), l11i.f17326IL, I1I());
        if (iM13408ILl != I1I()) {
            if (iM13408ILl != 1) {
                if (iM13408ILl != 2) {
                    if (iM13408ILl != 3) {
                        if (iM13408ILl != 4) {
                            if (iM13408ILl == 5) {
                                l11i.m13431lIlii((char) 231);
                                l11i.Lil(5);
                                return;
                            }
                            throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iM13408ILl)));
                        }
                        l11i.m13431lIlii((char) 240);
                        l11i.Lil(4);
                        return;
                    }
                    l11i.m13431lIlii((char) 238);
                    l11i.Lil(3);
                    return;
                }
                l11i.m13431lIlii((char) 239);
                l11i.Lil(2);
                return;
            }
            l11i.m13431lIlii((char) 230);
            l11i.Lil(1);
            return;
        }
        if (ILL.m13413iILLL1(cI1I)) {
            l11i.m13431lIlii((char) 235);
            l11i.m13431lIlii((char) (cI1I - 127));
            l11i.f17326IL++;
        } else {
            l11i.m13431lIlii((char) (cI1I + 1));
            l11i.f17326IL++;
        }
    }
}
