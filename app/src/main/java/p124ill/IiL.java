package p124ill;

import java.io.InputStream;
import java.net.URL;
import p049LIll.L11I;
import p049LIll.Lil;
import p049LIll.LlLI1;
import p049LIll.iIi1;
import p266.lLi1LL;

/* JADX INFO: renamed from: il丨l丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IiL implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f30461IL1Iii;

    /* JADX INFO: renamed from: il丨l丨.I丨iL$IL1Iii */
    public static class IL1Iii implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new IiL(iii1.m2094IL(L11I.class, InputStream.class));
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(URL url) {
        return true;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(URL url, int i, int i2, lLi1LL lli1ll) {
        return this.f30461IL1Iii.IL1Iii(new L11I(url), i, i2, lli1ll);
    }

    public IiL(Lil lil) {
        this.f30461IL1Iii = lil;
    }
}
