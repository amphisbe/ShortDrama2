package Il1iLLi;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.compiler.lookup.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class llliI extends iIlL1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final List f21656Ilil = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final llliI[] f457lLi1LL = new C1190l[0];

    public boolean I1I(llL1ii lll1ii, LIll[] lIllArr) {
        for (LIll lIll : lIllArr) {
            org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lilLL1IL = lll1ii.LL1IL(lIll, null);
            if (lilLL1IL == null) {
                return false;
            }
            this.f21626IL1Iii = this.f21626IL1Iii.mo571IliLL1i(lIll, lilLL1IL);
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract Object mo474lLi1LL(IiL iiL);

    public void ILil(StringBuffer stringBuffer, org.greenrobot.eclipse.jdt.internal.compiler.lookup.Lil lil) {
        if (lil instanceof lIlii) {
            stringBuffer.append(lil.toString());
        } else {
            stringBuffer.append(lil.iIi1());
        }
    }

    public Collection Ilil(IiL iiL) {
        HashSet hashSet = new HashSet();
        this.f21626IL1Iii.mo584l1IIi1(hashSet);
        if (!hashSet.isEmpty()) {
            hashSet.removeAll(mo473IL(iiL));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: I丨L */
    public Collection mo473IL(IiL iiL) {
        return f21656Ilil;
    }
}
