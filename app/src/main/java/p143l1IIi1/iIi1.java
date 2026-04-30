package p143l1IIi1;

import java.util.HashMap;
import java.util.Map;
import p266.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f30975IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f30976ILil = new HashMap();

    public final Map ILil(boolean z) {
        return z ? this.f30976ILil : this.f30975IL1Iii;
    }

    public void I1I(ILil iLil, lIiI liii) {
        ILil(liii.LlLI1()).put(iLil, liii);
    }

    public lIiI IL1Iii(ILil iLil, boolean z) {
        return (lIiI) ILil(z).get(iLil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m12825IL(ILil iLil, lIiI liii) {
        Map mapILil = ILil(liii.LlLI1());
        if (liii.equals(mapILil.get(iLil))) {
            mapILil.remove(iLil);
        }
    }
}
