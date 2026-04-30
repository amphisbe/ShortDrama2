package p163li;

import I1LilL.I1I;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import android.content.Context;

/* JADX INFO: renamed from: li丨.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class L11I {

    /* JADX INFO: renamed from: li丨.L丨1丨1丨I$IL1Iii */
    public interface IL1Iii {
        String IL1Iii(Object obj);
    }

    public static I1I I1I(final String str, final IL1Iii iL1Iii) {
        return I1I.m133lIiI(iILLL1.class).ILil(iIi1.m169Ll1(Context.class)).m146lLi1LL(new I1LilL.L11I() { // from class: li丨.I丨iL
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return iILLL1.IL1Iii(str, iL1Iii.IL1Iii((Context) lli1ll.IL1Iii(Context.class)));
            }
        }).m142IL();
    }

    public static I1I ILil(String str, String str2) {
        return I1I.m132Ll1(iILLL1.IL1Iii(str, str2), iILLL1.class);
    }
}
