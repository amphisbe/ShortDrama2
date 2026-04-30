package p049LIll;

import android.content.ContentResolver;
import android.net.Uri;
import com.bumptech.glide.load.data.C1841il;
import com.bumptech.glide.load.data.Lil;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: renamed from: LI丨丨l丨l.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l implements Lil {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Set f22639ILil = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f22640IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.丨l丨$I1I */
    public interface I1I {
        com.bumptech.glide.load.data.IL IL1Iii(Uri uri);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.丨l丨$IL1Iii */
    public static final class IL1Iii implements LlLI1, I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ContentResolver f22641IL1Iii;

        @Override // p049LIll.l.I1I
        public com.bumptech.glide.load.data.IL IL1Iii(Uri uri) {
            return new com.bumptech.glide.load.data.IL1Iii(this.f22641IL1Iii, uri);
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new l(this);
        }

        public IL1Iii(ContentResolver contentResolver) {
            this.f22641IL1Iii = contentResolver;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.丨l丨$ILil */
    public static class ILil implements LlLI1, I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ContentResolver f22642IL1Iii;

        @Override // p049LIll.l.I1I
        public com.bumptech.glide.load.data.IL IL1Iii(Uri uri) {
            return new C1841il(this.f22642IL1Iii, uri);
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new l(this);
        }

        public ILil(ContentResolver contentResolver) {
            this.f22642IL1Iii = contentResolver;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.丨l丨$I丨L, reason: invalid class name */
    public static class IL implements LlLI1, I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ContentResolver f22643IL1Iii;

        @Override // p049LIll.l.I1I
        public com.bumptech.glide.load.data.IL IL1Iii(Uri uri) {
            return new Lil(this.f22643IL1Iii, uri);
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new l(this);
        }

        public IL(ContentResolver contentResolver) {
            this.f22643IL1Iii = contentResolver;
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(uri), this.f22640IL1Iii.IL1Iii(uri));
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        return f22639ILil.contains(uri.getScheme());
    }

    public l(I1I i1i) {
        this.f22640IL1Iii = i1i;
    }
}
