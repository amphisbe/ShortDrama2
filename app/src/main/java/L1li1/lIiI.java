package L1li1;

import com.google.android.datatransport.Priority;
import p123iliiL.L11I;

/* JADX INFO: renamed from: L1li1.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class lIiI {
    public static void IL1Iii(L11I l11i, Priority priority) {
        if (!(l11i instanceof iIlLiL)) {
            p260llI11I.IL1Iii.m16946iILLL1("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", l11i);
        } else {
            lL.I1I().Ilil().m15620Ll1(((iIlLiL) l11i).m1669IL().m1670lLi1LL(priority), 1);
        }
    }
}
