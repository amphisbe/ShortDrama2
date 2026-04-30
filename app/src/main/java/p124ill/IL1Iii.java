package p124ill;

import com.bumptech.glide.load.data.ILL;
import p049LIll.C1259ILl;
import p049LIll.L11I;
import p049LIll.Lil;
import p049LIll.LlLI1;
import p049LIll.iIi1;
import p266.IL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii implements Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL f30450ILil = IL.m17006lLi1LL("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1259ILl f30451IL1Iii;

    /* JADX INFO: renamed from: il丨l丨.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C1064IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final C1259ILl f30452IL1Iii = new C1259ILl(500);

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new IL1Iii(this.f30452IL1Iii);
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(L11I l11i) {
        return true;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(L11I l11i, int i, int i2, lLi1LL lli1ll) {
        C1259ILl c1259ILl = this.f30451IL1Iii;
        if (c1259ILl != null) {
            L11I l11i2 = (L11I) c1259ILl.IL1Iii(l11i, 0, 0);
            if (l11i2 == null) {
                this.f30451IL1Iii.ILil(l11i, 0, 0, l11i);
            } else {
                l11i = l11i2;
            }
        }
        return new Lil.IL1Iii(l11i, new ILL(l11i, ((Integer) lli1ll.I1I(f30450ILil)).intValue()));
    }

    public IL1Iii(C1259ILl c1259ILl) {
        this.f30451IL1Iii = c1259ILl;
    }
}
