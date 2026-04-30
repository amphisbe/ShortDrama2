package p039L11;

import android.content.res.Resources;
import java.io.IOException;
import p048LIl.ILL;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iILLL1 f22031IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Resources f22032ILil;

    @Override // p266.iILLL1
    public lL IL1Iii(Object obj, int i, int i2, lLi1LL lli1ll) throws IOException {
        return C1.I1I(this.f22032ILil, this.f22031IL1Iii.IL1Iii(obj, i, i2, lli1ll));
    }

    @Override // p266.iILLL1
    public boolean ILil(Object obj, lLi1LL lli1ll) {
        return this.f22031IL1Iii.ILil(obj, lli1ll);
    }

    public IL1Iii(Resources resources, iILLL1 iilll1) {
        this.f22032ILil = (Resources) ILL.m2054IL(resources);
        this.f22031IL1Iii = (iILLL1) ILL.m2054IL(iilll1);
    }
}
