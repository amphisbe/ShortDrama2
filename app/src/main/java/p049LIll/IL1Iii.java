package p049LIll;

import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.C1840ILl;
import com.bumptech.glide.load.data.IL;
import com.bumptech.glide.load.data.L11I;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii implements Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final int f22578I1I = 22;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AssetManager f22579IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final InterfaceC0048IL1Iii f22580ILil;

    public static class I1I implements LlLI1, InterfaceC0048IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AssetManager f22581IL1Iii;

        @Override // p049LIll.IL1Iii.InterfaceC0048IL1Iii
        public IL IL1Iii(AssetManager assetManager, String str) {
            return new C1840ILl(assetManager, str);
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new IL1Iii(this.f22581IL1Iii, this);
        }

        public I1I(AssetManager assetManager) {
            this.f22581IL1Iii = assetManager;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0048IL1Iii {
        IL IL1Iii(AssetManager assetManager, String str);
    }

    public static class ILil implements LlLI1, InterfaceC0048IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AssetManager f22582IL1Iii;

        @Override // p049LIll.IL1Iii.InterfaceC0048IL1Iii
        public IL IL1Iii(AssetManager assetManager, String str) {
            return new L11I(assetManager, str);
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new IL1Iii(this.f22582IL1Iii, this);
        }

        public ILil(AssetManager assetManager) {
            this.f22582IL1Iii = assetManager;
        }
    }

    public IL1Iii(AssetManager assetManager, InterfaceC0048IL1Iii interfaceC0048IL1Iii) {
        this.f22579IL1Iii = assetManager;
        this.f22580ILil = interfaceC0048IL1Iii;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(uri), this.f22580ILil.IL1Iii(this.f22579IL1Iii, uri.toString().substring(f22578I1I)));
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }
}
