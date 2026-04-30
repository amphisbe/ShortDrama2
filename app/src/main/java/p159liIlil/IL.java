package p159liIlil;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: liIl丨il.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL implements MediaScannerConnection.MediaScannerConnectionClient {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MediaScannerConnection f31285IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f31286ILil;

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        if (TextUtils.isEmpty(this.f31286ILil)) {
            return;
        }
        this.f31285IL1Iii.scanFile(this.f31286ILil, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f31285IL1Iii.disconnect();
    }

    public IL(Context context, String str) {
        this.f31286ILil = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context.getApplicationContext(), this);
        this.f31285IL1Iii = mediaScannerConnection;
        mediaScannerConnection.connect();
    }
}
