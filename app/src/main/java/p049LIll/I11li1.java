package p049LIll;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class I11li1 implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22574IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil f22575ILil;

    public static final class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22576IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new I11li1(this.f22576IL1Iii, iii1.m2094IL(Integer.class, AssetFileDescriptor.class));
        }

        public IL1Iii(Context context) {
            this.f22576IL1Iii = context;
        }
    }

    public static final class ILil implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22577IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new I11li1(this.f22577IL1Iii, iii1.m2094IL(Integer.class, InputStream.class));
        }

        public ILil(Context context) {
            this.f22577IL1Iii = context;
        }
    }

    public static LlLI1 Ilil(Context context) {
        return new IL1Iii(context);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static LlLI1 m2077lLi1LL(Context context) {
        return new ILil(context);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Lil.IL1Iii m2080iILLL1(Uri uri, int i, int i2, lLi1LL lli1ll) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.f22575ILil.IL1Iii(Integer.valueOf(i3), i, i2, lli1ll);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                uri.toString();
            }
            return null;
        } catch (NumberFormatException unused) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Objects.toString(uri);
            }
            return null;
        }
    }

    public I11li1(Context context, Lil lil) {
        this.f22574IL1Iii = context.getApplicationContext();
        this.f22575ILil = lil;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return m2080iILLL1(uri, i, i2, lli1ll);
        }
        if (pathSegments.size() == 2) {
            return m2079IiL(uri, i, i2, lli1ll);
        }
        if (Log.isLoggable("ResourceUriLoader", 5)) {
            uri.toString();
            return null;
        }
        return null;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        if ("android.resource".equals(uri.getScheme()) && this.f22574IL1Iii.getPackageName().equals(uri.getAuthority())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Lil.IL1Iii m2079IiL(Uri uri, int i, int i2, lLi1LL lli1ll) {
        List<String> pathSegments = uri.getPathSegments();
        String str = pathSegments.get(0);
        int identifier = this.f22574IL1Iii.getResources().getIdentifier(pathSegments.get(1), str, this.f22574IL1Iii.getPackageName());
        if (identifier == 0) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                uri.toString();
                return null;
            }
            return null;
        }
        return this.f22575ILil.IL1Iii(Integer.valueOf(identifier), i, i2, lli1ll);
    }
}
