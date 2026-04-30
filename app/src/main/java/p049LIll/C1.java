package p049LIll;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: renamed from: LI丨丨l丨l.丨丨丨1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C1 implements Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Set f22644ILil = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f22645IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.丨丨丨1丨$IL1Iii */
    public static class IL1Iii implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new C1(iii1.m2094IL(L11I.class, InputStream.class));
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        return this.f22645IL1Iii.IL1Iii(new L11I(uri.toString()), i, i2, lli1ll);
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        return f22644ILil.contains(uri.getScheme());
    }

    public C1(Lil lil) {
        this.f22645IL1Iii = lil;
    }
}
