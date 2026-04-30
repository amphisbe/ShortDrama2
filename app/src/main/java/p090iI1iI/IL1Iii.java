package p090iI1iI;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p066LlIl.ILil;
import p143l1IIi1.lL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Bitmap.CompressFormat f29938IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29939ILil;

    public IL1Iii() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public IL1Iii(Bitmap.CompressFormat compressFormat, int i) {
        this.f29938IL1Iii = compressFormat;
        this.f29939ILil = i;
    }

    @Override // p090iI1iI.lLi1LL
    public lL IL1Iii(lL lLVar, lLi1LL lli1ll) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) lLVar.get()).compress(this.f29938IL1Iii, this.f29939ILil, byteArrayOutputStream);
        lLVar.recycle();
        return new ILil(byteArrayOutputStream.toByteArray());
    }
}
