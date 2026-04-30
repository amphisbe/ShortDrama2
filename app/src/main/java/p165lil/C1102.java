package p165lil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;
import p011ILiiIi.ILil;

/* JADX INFO: renamed from: li丨l.丨丨丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class C1102 extends li11 {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final List f17222L11I;

    public C1102(String str, int i, String str2, Throwable th) {
        super(0, str, i, str2, th);
        this.f17222L11I = new ArrayList();
    }

    @Override // p165lil.li11, p165lil.L1l
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo10430lLi1LL() {
        return true;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m13256ILl(L1l l1l) {
        LlLLL.IL1Iii(l1l != null);
        Lil(l1l.getChildren());
    }

    public void LlLI1(L1l l1l) {
        LlLLL.IL1Iii(l1l != null);
        if (l1l.mo10430lLi1LL()) {
            m13256ILl(l1l);
        } else {
            m13257lIiI(l1l);
        }
    }

    @Override // p165lil.li11, p165lil.L1l
    public L1l[] getChildren() {
        return (L1l[]) this.f17222L11I.toArray(new L1l[0]);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m13257lIiI(L1l l1l) {
        LlLLL.IL1Iii(l1l != null);
        this.f17222L11I.add(l1l);
        int iMo10427IL = l1l.mo10427IL();
        if (iMo10427IL > mo10427IL()) {
            m13253Ll1(iMo10427IL);
        }
    }

    public final void Lil(L1l[] l1lArr) {
        boolean z;
        int iMo10427IL = mo10427IL();
        for (L1l l1l : l1lArr) {
            if (l1l != null) {
                z = true;
            } else {
                z = false;
            }
            LlLLL.IL1Iii(z);
            int iMo10427IL2 = l1l.mo10427IL();
            if (iMo10427IL2 > iMo10427IL) {
                iMo10427IL = iMo10427IL2;
            }
        }
        this.f17222L11I.addAll(Arrays.asList(l1lArr));
        m13253Ll1(iMo10427IL);
    }

    @Override // p165lil.li11
    public String toString() {
        AbstractC3671ill.IL1Iii();
        StringJoiner stringJoinerIL1Iii = ILil.IL1Iii(" ", String.valueOf(super.toString()) + " children=[", "]");
        Iterator it = this.f17222L11I.iterator();
        while (it.hasNext()) {
            stringJoinerIL1Iii.add(((L1l) it.next()).toString());
        }
        return stringJoinerIL1Iii.toString();
    }
}
