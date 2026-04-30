package Ii;

import I1LilL.I1I;
import I1LilL.ILL;
import I1LilL.L11I;
import I1LilL.lLi1LL;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Ii.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IiL implements ILL {
    @Override // I1LilL.ILL
    public List IL1Iii(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final I1I i1iM140lIlii : componentRegistrar.getComponents()) {
            final String strM138L11I = i1iM140lIlii.m138L11I();
            if (strM138L11I != null) {
                i1iM140lIlii = i1iM140lIlii.m140lIlii(new L11I() { // from class: Ii.iI丨LLL1
                    @Override // I1LilL.L11I
                    public final Object create(lLi1LL lli1ll) {
                        return IiL.ILil(strM138L11I, i1iM140lIlii, lli1ll);
                    }
                });
            }
            arrayList.add(i1iM140lIlii);
        }
        return arrayList;
    }

    public static /* synthetic */ Object ILil(String str, I1I i1i, lLi1LL lli1ll) {
        try {
            L11I.ILil(str);
            return i1i.m137IiL().create(lli1ll);
        } finally {
            L11I.IL1Iii();
        }
    }
}
