package p124ill;

import android.content.Context;
import android.net.Uri;
import llI.I11L;
import llI.llliI;
import p039L11.l1IIi1;
import p049LIll.Lil;
import p049LIll.LlLI1;
import p049LIll.iIi1;
import p121ili11.IL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class I1I implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30448IL1Iii;

    public static class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f30449IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new I1I(this.f30449IL1Iii);
        }

        public IL1Iii(Context context) {
            this.f30449IL1Iii = context;
        }
    }

    public final boolean Ilil(lLi1LL lli1ll) {
        Long l = (Long) lli1ll.I1I(l1IIi1.f940IL);
        return l != null && l.longValue() == -1;
    }

    public I1I(Context context) {
        this.f30448IL1Iii = context.getApplicationContext();
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        if (I11L.Ilil(i, i2) && Ilil(lli1ll)) {
            return new Lil.IL1Iii(new IL(uri), llliI.m13457iILLL1(this.f30448IL1Iii, uri));
        }
        return null;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        return I11L.m13455IL(uri);
    }
}
