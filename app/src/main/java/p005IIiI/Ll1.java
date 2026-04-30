package p005IIiI;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
import p048LIl.ILL;
import p143l1IIi1.lL;
import p266.IL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: renamed from: IIi丨丨I.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Ll1 implements iILLL1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL f21224ILil = IL.Ilil("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21225IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Context m243IL(Uri uri, String str) {
        if (str.equals(this.f21225IL1Iii.getPackageName())) {
            return this.f21225IL1Iii;
        }
        try {
            return this.f21225IL1Iii.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.f21225IL1Iii.getPackageName())) {
                return this.f21225IL1Iii;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    public Ll1(Context context) {
        this.f21225IL1Iii = context.getApplicationContext();
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        Resources.Theme theme;
        Drawable drawableIL1Iii;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextM243IL = m243IL(uri, authority);
            int iM245iILLL1 = m245iILLL1(contextM243IL, uri);
            if (((String) ILL.m2054IL(authority)).equals(this.f21225IL1Iii.getPackageName())) {
                theme = (Resources.Theme) lli1ll.I1I(f21224ILil);
            } else {
                theme = null;
            }
            if (theme == null) {
                drawableIL1Iii = L11I.ILil(this.f21225IL1Iii, contextM243IL, iM245iILLL1);
            } else {
                drawableIL1Iii = L11I.IL1Iii(this.f21225IL1Iii, iM245iILLL1, theme);
            }
            return ILL.I1I(drawableIL1Iii);
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    public final int Ilil(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri, lLi1LL lli1ll) {
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals("android.resource")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int m245iILLL1(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m246lLi1LL(context, uri);
        }
        if (pathSegments.size() == 1) {
            return Ilil(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int m246lLi1LL(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }
}
