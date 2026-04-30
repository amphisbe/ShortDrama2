package p039L11;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.iILLL1;
import p286.ILL;

/* JADX INFO: renamed from: L11丨.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class lLi1LL implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f22056IL1Iii = new p073L1l.lLi1LL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m1304IL(ImageDecoder.Source source, p266.lLi1LL lli1ll) {
        return true;
    }

    public lL I1I(ImageDecoder.Source source, int i, int i2, p266.lLi1LL lli1ll) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ILL(i, i2, lli1ll));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new iILLL1(bitmapDecodeBitmap, this.f22056IL1Iii);
    }

    @Override // p266.iILLL1
    public /* bridge */ /* synthetic */ lL IL1Iii(Object obj, int i, int i2, p266.lLi1LL lli1ll) {
        return I1I(IL.IL1Iii(obj), i, i2, lli1ll);
    }

    @Override // p266.iILLL1
    public /* bridge */ /* synthetic */ boolean ILil(Object obj, p266.lLi1LL lli1ll) {
        return m1304IL(IL.IL1Iii(obj), lli1ll);
    }
}
