package p049LIll;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class I11L implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f22573IL1Iii;

    public static class I1I implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Lil mo2076IL(iIi1 iii1) {
            return new I11L(iii1.m2094IL(Uri.class, InputStream.class));
        }
    }

    public static final class IL1Iii implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new I11L(iii1.m2094IL(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class ILil implements LlLI1 {
        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new I11L(iii1.m2094IL(Uri.class, ParcelFileDescriptor.class));
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(String str) {
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Uri m2074lLi1LL(String str) {
        return Uri.fromFile(new File(str));
    }

    public I11L(Lil lil) {
        this.f22573IL1Iii = lil;
    }

    public static Uri Ilil(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m2074lLi1LL(str);
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return m2074lLi1LL(str);
        }
        return uri;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(String str, int i, int i2, lLi1LL lli1ll) {
        Uri uriIlil = Ilil(str);
        if (uriIlil != null && this.f22573IL1Iii.ILil(uriIlil)) {
            return this.f22573IL1Iii.IL1Iii(uriIlil, i, i2, lli1ll);
        }
        return null;
    }
}
