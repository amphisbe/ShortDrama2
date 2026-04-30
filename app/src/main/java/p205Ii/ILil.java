package p205Ii;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import top.zibin.luban.Checker;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f33101I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL f33102IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public File f33103ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f33104Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f19250IL;

    public final Bitmap I1I(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public File IL1Iii() throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = ILil();
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.f33102IL1Iii.open(), null, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Checker checker = Checker.SINGLE;
        if (checker.isJPG(this.f33102IL1Iii.open())) {
            bitmapDecodeStream = I1I(bitmapDecodeStream, checker.getOrientation(this.f33102IL1Iii.open()));
        }
        bitmapDecodeStream.compress((this.f33104Ilil || bitmapDecodeStream.hasAlpha()) ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 60, byteArrayOutputStream);
        bitmapDecodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.f33103ILil);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.f33103ILil;
    }

    public final int ILil() {
        int i = this.f33101I1I;
        if (i % 2 == 1) {
            i++;
        }
        this.f33101I1I = i;
        int i2 = this.f19250IL;
        if (i2 % 2 == 1) {
            i2++;
        }
        this.f19250IL = i2;
        int iMax = Math.max(i, i2);
        float fMin = Math.min(this.f33101I1I, this.f19250IL) / iMax;
        if (fMin > 1.0f || fMin <= 0.5625d) {
            double d = fMin;
            if (d > 0.5625d || d <= 0.5d) {
                return (int) Math.ceil(((double) iMax) / (1280.0d / d));
            }
            int i3 = iMax / 1280;
            if (i3 == 0) {
                return 1;
            }
            return i3;
        }
        if (iMax < 1664) {
            return 1;
        }
        if (iMax < 4990) {
            return 2;
        }
        if (iMax <= 4990 || iMax >= 10240) {
            return iMax / 1280;
        }
        return 4;
    }

    public ILil(IL il2, File file, boolean z) {
        this.f33103ILil = file;
        this.f33102IL1Iii = il2;
        this.f33104Ilil = z;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(il2.open(), null, options);
        this.f33101I1I = options.outWidth;
        this.f19250IL = options.outHeight;
    }
}
