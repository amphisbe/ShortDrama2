package LLL;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: renamed from: LLL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class L11I implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p073L1l.ILil f22718I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f22719IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f22720ILil;

    public static byte[] Ilil(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException unused) {
            Log.isLoggable("StreamGifDecoder", 5);
            return null;
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(InputStream inputStream, lLi1LL lli1ll) {
        return !((Boolean) lli1ll.I1I(IiL.f22717ILil)).booleanValue() && com.bumptech.glide.load.IL1Iii.m4230lLi1LL(this.f22719IL1Iii, inputStream, this.f22718I1I) == ImageHeaderParser.ImageType.GIF;
    }

    public L11I(List list, iILLL1 iilll1, p073L1l.ILil iLil) {
        this.f22719IL1Iii = list;
        this.f22720ILil = iilll1;
        this.f22718I1I = iLil;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(InputStream inputStream, int i, int i2, lLi1LL lli1ll) {
        byte[] bArrIlil = Ilil(inputStream);
        if (bArrIlil == null) {
            return null;
        }
        return this.f22720ILil.IL1Iii(ByteBuffer.wrap(bArrIlil), i, i2, lli1ll);
    }
}
