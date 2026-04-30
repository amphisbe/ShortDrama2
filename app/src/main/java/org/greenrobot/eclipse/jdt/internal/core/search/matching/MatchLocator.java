package org.greenrobot.eclipse.jdt.internal.core.search.matching;

import org.greenrobot.eclipse.core.runtime.CoreException;
import org.greenrobot.eclipse.jdt.core.I11L;
import org.greenrobot.eclipse.jdt.core.LlLLL;
import org.greenrobot.eclipse.jdt.internal.core.Lil;
import p055LLiII.lLi1LL;
import p165lil.llI;
import p167liiLIL.IL;
import p18811.ILL;
import p274Il1.ILil;
import p274Il1.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class MatchLocator implements ILL {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final int f18816ill;

    public static class WrappedCoreException extends RuntimeException {
        private static final long serialVersionUID = 8354329870126121212L;
        public CoreException coreException;

        public WrappedCoreException(CoreException coreException) {
            this.coreException = coreException;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static I11L m15196iILLL1(iILLL1 iilll1) {
        I11L i11l;
        if (iilll1 == null || (i11l = iilll1.f20402) == null) {
            return null;
        }
        return m15197lLi1LL(i11l);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I11L m15197lLi1LL(I11L i11l) {
        while (!(i11l instanceof LlLLL) && !(i11l instanceof Lil)) {
            i11l = i11l.getParent();
        }
        return i11l;
    }

    static {
        int iRound = (int) Math.round(Runtime.getRuntime().maxMemory() / 6.7108864E7d);
        if (iRound != 0 && iRound != 1) {
            if (iRound != 2) {
                if (iRound != 3) {
                    f18816ill = 400;
                    return;
                } else {
                    f18816ill = 300;
                    return;
                }
            }
            f18816ill = 200;
            return;
        }
        f18816ill = 100;
    }

    public static void Ilil(iILLL1 iilll1, IL il2, lLi1LL lli1ll, p274Il1.lLi1LL lli1ll2, ILil iLil, llI lli2) {
        iilll1.m17120IL(il2, lli1ll, lli1ll2, iLil, lli2);
    }
}
