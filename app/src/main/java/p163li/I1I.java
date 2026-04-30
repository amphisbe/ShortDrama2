package p163li;

import I1LilL.L11I;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import java.util.Iterator;
import java.util.Set;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I implements InterfaceC3670il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f31323IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL f31324ILil;

    public static String I1I(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            iILLL1 iilll1 = (iILLL1) it.next();
            sb.append(iilll1.ILil());
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(iilll1.I1I());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ InterfaceC3670il IL1Iii(lLi1LL lli1ll) {
        return new I1I(lli1ll.Ilil(iILLL1.class), IL.IL1Iii());
    }

    public static I1LilL.I1I ILil() {
        return I1LilL.I1I.Ilil(InterfaceC3670il.class).ILil(iIi1.Lil(iILLL1.class)).m146lLi1LL(new L11I() { // from class: li丨.ILil
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return I1I.IL1Iii(lli1ll);
            }
        }).m142IL();
    }

    @Override // p163li.InterfaceC3670il
    public String getUserAgent() {
        if (this.f31324ILil.ILil().isEmpty()) {
            return this.f31323IL1Iii;
        }
        return this.f31323IL1Iii + ' ' + I1I(this.f31324ILil.ILil());
    }

    public I1I(Set set, IL il2) {
        this.f31323IL1Iii = I1I(set);
        this.f31324ILil = il2;
    }
}
