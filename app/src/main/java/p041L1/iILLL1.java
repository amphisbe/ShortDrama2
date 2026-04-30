package p041L1;

import androidx.privacysandbox.ads.adservices.topics.IL1Iii;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p165lil.IIi;
import p165lil.IIiI;
import p165lil.L1l;
import p165lil.li11;
import p165lil.llI;

/* JADX INFO: renamed from: L1丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iILLL1 extends ili.iILLL1 {

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final iILLL1 f1122i11i = new iILLL1();

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final IIi f22244I1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final HashMap f1123iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final ArrayList f1124iiIIi11;

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public final void m1683IlLLl(IIiI iIiI, String str, long j) {
    }

    @Override // p272IiI1l.IL
    /* JADX INFO: renamed from: 丨丨l丨1L, reason: contains not printable characters */
    public L1l mo1684l1L(llI lli2) {
        IIiI[] iIiIArr;
        IIiI[] iIiIArr2;
        Long[] lArr;
        synchronized (this) {
            ArrayList arrayList = this.f1124iiIIi11;
            iIiIArr = (IIiI[]) arrayList.toArray(new IIiI[arrayList.size()]);
            this.f1124iiIIi11.clear();
            iIiIArr2 = (IIiI[]) this.f1123iILilI.keySet().toArray(new IIiI[this.f1123iILilI.size()]);
            lArr = (Long[]) this.f1123iILilI.values().toArray(new Long[this.f1123iILilI.size()]);
            this.f1123iILilI.clear();
        }
        Iterator it = this.f22244I1.iterator();
        while (it.hasNext()) {
            IL1Iii.IL1Iii(it.next());
            if (iIiIArr.length > 0) {
                throw null;
            }
            if (iIiIArr2.length > 0) {
                IIiI iIiI = iIiIArr2[0];
                lArr[0].longValue();
                throw null;
            }
        }
        mo10686LLil(2000L);
        return li11.f17220lLi1LL;
    }

    public iILLL1() {
        super("Performance Stats");
        this.f1124iiIIi11 = new ArrayList();
        this.f1123iILilI = new HashMap();
        this.f22244I1 = new IIi();
        mo10691ii1(true);
        mo10685LIIlL(50);
        IiL.IL1Iii();
        StringBuilder sb = new StringBuilder("(performance=");
        sb.append(Boolean.TRUE);
        sb.append(')');
        try {
            throw null;
        } catch (Exception e) {
            AbstractC1234il.I1I(new li11(4, "org.greenrobot.eclipse.core.runtime", 1, "Error loading performance log", e));
            I1I.Ilil().m1681lLi1LL();
        }
    }

    public static void IlILI(IIiI iIiI) {
        iILLL1 iilll1 = f1122i11i;
        synchronized (iilll1) {
            iilll1.f1124iiIIi11.add(iIiI);
        }
        iilll1.mo10686LLil(2000L);
    }

    public static void i1iL1(IIiI iIiI, String str, long j) {
        iILLL1 iilll1 = f1122i11i;
        synchronized (iilll1) {
            iilll1.f1123iILilI.put(iIiI, Long.valueOf(j));
        }
        iilll1.mo10686LLil(2000L);
        iilll1.m1683IlLLl(iIiI, str, j);
    }

    @Override // ili.iILLL1
    public boolean l11() {
        return (this.f1124iiIIi11.isEmpty() && this.f1123iILilI.isEmpty()) ? false : true;
    }
}
