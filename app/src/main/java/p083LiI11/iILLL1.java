package p083LiI11;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.IL1Iii;
import p083LiI11.IiL;

/* JADX INFO: renamed from: L丨丨iI11.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f23531I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL1Iii f23532IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f23533ILil = new ArrayList();

    public void I1I(IiL iiL) {
        if (iiL instanceof IiL.ILil) {
            m2871IL(((IiL.ILil) iiL).f2435IL);
        }
    }

    public void ILil(StringBuilder sb, String str, List list) {
        ListIterator listIterator = this.f23533ILil.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            IiL iiL = (IiL) listIterator.next();
            iiL.IL1Iii(sb, str);
            iiL.ILil(list);
        }
    }

    public boolean Ilil() {
        return this.f23533ILil.isEmpty();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2871IL(org.greenrobot.greendao.iILLL1 iilll1) {
        IL1Iii iL1Iii = this.f23532IL1Iii;
        if (iL1Iii != null) {
            for (org.greenrobot.greendao.iILLL1 iilll12 : iL1Iii.getProperties()) {
                if (iilll1 == iilll12) {
                    return;
                }
            }
            throw new DaoException("Property '" + iilll1.f32834I1I + "' is not part of " + this.f23532IL1Iii);
        }
    }

    public iILLL1(IL1Iii iL1Iii, String str) {
        this.f23532IL1Iii = iL1Iii;
        this.f23531I1I = str;
    }

    public void IL1Iii(IiL iiL, IiL... iiLArr) {
        I1I(iiL);
        this.f23533ILil.add(iiL);
        for (IiL iiL2 : iiLArr) {
            I1I(iiL2);
            this.f23533ILil.add(iiL2);
        }
    }
}
