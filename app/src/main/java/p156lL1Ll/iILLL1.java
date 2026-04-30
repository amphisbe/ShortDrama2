package p156lL1Ll;

import IL1lIiiI.C1163ILl;
import IL1lIiiI.llliI;
import Liil.I11L;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;

/* JADX INFO: renamed from: lL1丨Ll.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1163ILl f31117IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f31118ILil = new ArrayList();

    public iILLL1 ILil(String str, long j, int i) {
        this.f31118ILil.add(new llliI(str, j, i, this.f31117IL1Iii.m303llL1ii().m323iILLL1(j, i)));
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m12937IL(IndexException indexException) {
        Iterator it = this.f31118ILil.iterator();
        while (it.hasNext()) {
            indexException.addRelatedAddress((llliI) it.next());
        }
    }

    public iILLL1(C1163ILl c1163ILl) {
        this.f31117IL1Iii = c1163ILl;
    }

    public iILLL1 I1I(String str, I11L i11l, long j) {
        return ILil(str, j + ((long) i11l.getOffset()), i11l.IL1Iii());
    }

    public iILLL1 IL1Iii(I11L i11l, long j) {
        return I1I(i11l.ILil(), i11l, j);
    }
}
