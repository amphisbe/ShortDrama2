package p142iLl;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Uri f30886I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f30887IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f30888ILil;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.common.collect.ImmutableList IL1Iii(java.lang.String r20, android.net.Uri r21) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p142iLl.iIi1.IL1Iii(java.lang.String, android.net.Uri):com.google.common.collect.ImmutableList");
    }

    public iIi1(long j, int i, Uri uri) {
        this.f30887IL1Iii = j;
        this.f30888ILil = i;
        this.f30886I1I = uri;
    }

    public static Uri ILil(String str, Uri uri) {
        String str2;
        Assertions.checkArgument(((String) Assertions.checkNotNull(uri.getScheme())).equals("rtsp"));
        Uri uri2 = Uri.parse(str);
        if (uri2.isAbsolute()) {
            return uri2;
        }
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = "rtsp://".concat(strValueOf);
        } else {
            str2 = new String("rtsp://");
        }
        Uri uri3 = Uri.parse(str2);
        String string = uri.toString();
        if (((String) Assertions.checkNotNull(uri3.getHost())).equals(uri.getHost())) {
            return uri3;
        }
        if (string.endsWith("/")) {
            return UriUtil.resolveToUri(string, str);
        }
        return UriUtil.resolveToUri(string.concat("/"), str);
    }
}
