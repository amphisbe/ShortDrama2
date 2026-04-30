package i11lLl;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {
    public static p1901II1L.IL1Iii IL1Iii(List list, int i) {
        p1901II1L.IL1Iii iL1Iii;
        if (i >= 0 && i <= list.size() - 1) {
            return (p1901II1L.IL1Iii) list.get(i);
        }
        p1901II1L.IL1Iii iL1Iii2 = new p1901II1L.IL1Iii();
        if (i < 0) {
            iL1Iii = (p1901II1L.IL1Iii) list.get(0);
        } else {
            i = (i - list.size()) + 1;
            iL1Iii = (p1901II1L.IL1Iii) list.get(list.size() - 1);
        }
        iL1Iii2.f33013IL1Iii = iL1Iii.f33013IL1Iii + (iL1Iii.ILil() * i);
        iL1Iii2.f33014ILil = iL1Iii.f33014ILil;
        iL1Iii2.f33012I1I = iL1Iii.f33012I1I + (iL1Iii.ILil() * i);
        iL1Iii2.f19175IL = iL1Iii.f19175IL;
        iL1Iii2.f33015Ilil = iL1Iii.f33015Ilil + (iL1Iii.ILil() * i);
        iL1Iii2.f19178lLi1LL = iL1Iii.f19178lLi1LL;
        iL1Iii2.f19177iILLL1 = iL1Iii.f19177iILLL1 + (i * iL1Iii.ILil());
        iL1Iii2.f19176IiL = iL1Iii.f19176IiL;
        return iL1Iii2;
    }
}
