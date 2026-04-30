package p039L11;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import iI.ILL;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import p048LIl.Ll1;
import p048LIl.iILLL1;
import p073L1l.ILil;
import p143l1IIi1.lL;
import p266.IL;
import p266.IiL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I1I implements IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILil f22030IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL f22029ILil = IL.m17006lLi1LL("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL f22028I1I = IL.Ilil("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    @Override // p266.IL1Iii
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public boolean ILil(lL lLVar, File file, lLi1LL lli1ll) {
        boolean z;
        Bitmap bitmap = (Bitmap) lLVar.get();
        Bitmap.CompressFormat compressFormatM1283IL = m1283IL(bitmap, lli1ll);
        ILL.m9994IL("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatM1283IL);
        try {
            long jILil = iILLL1.ILil();
            int iIntValue = ((Integer) lli1ll.I1I(f22029ILil)).intValue();
            OutputStream i1i = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        i1i = this.f22030IL1Iii != null ? new com.bumptech.glide.load.data.I1I(fileOutputStream, this.f22030IL1Iii) : fileOutputStream;
                        bitmap.compress(compressFormatM1283IL, iIntValue, i1i);
                        i1i.close();
                        try {
                            i1i.close();
                        } catch (IOException unused) {
                        }
                        z = true;
                    } catch (IOException unused2) {
                        i1i = fileOutputStream;
                        Log.isLoggable("BitmapEncoder", 3);
                        if (i1i != null) {
                            try {
                                i1i.close();
                            } catch (IOException unused3) {
                            }
                        }
                        z = false;
                    } catch (Throwable th) {
                        th = th;
                        i1i = fileOutputStream;
                        if (i1i != null) {
                            try {
                                i1i.close();
                            } catch (IOException unused4) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused5) {
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormatM1283IL);
                Ll1.m2064IiL(bitmap);
                iILLL1.IL1Iii(jILil);
                Objects.toString(lli1ll.I1I(f22028I1I));
                bitmap.hasAlpha();
            }
            return z;
        } finally {
            ILL.Ilil();
        }
    }

    @Override // p266.IiL
    public EncodeStrategy IL1Iii(lLi1LL lli1ll) {
        return EncodeStrategy.TRANSFORMED;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Bitmap.CompressFormat m1283IL(Bitmap bitmap, lLi1LL lli1ll) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) lli1ll.I1I(f22028I1I);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    public I1I(ILil iLil) {
        this.f22030IL1Iii = iLil;
    }
}
