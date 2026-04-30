package LLL;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p048LIl.Ll1;
import p266.iILLL1;
import p278LLlI1.IL;
import p278LLlI1.IL1Iii;
import p278LLlI1.lLi1LL;
import p286.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class IL1Iii implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f22709I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22710IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f22711ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final LLL.ILil f22712Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final C0055IL1Iii f1538IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final C0055IL1Iii f1537lLi1LL = new C0055IL1Iii();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final ILil f1536iILLL1 = new ILil();

    /* JADX INFO: renamed from: LLL.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0055IL1Iii {
        public p278LLlI1.IL1Iii IL1Iii(IL1Iii.InterfaceC1148IL1Iii interfaceC1148IL1Iii, p278LLlI1.I1I i1i, ByteBuffer byteBuffer, int i) {
            return new lLi1LL(interfaceC1148IL1Iii, i1i, byteBuffer, i);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Queue f22713IL1Iii = Ll1.m2071lLi1LL(0);

        public synchronized IL IL1Iii(ByteBuffer byteBuffer) {
            IL il2;
            try {
                il2 = (IL) this.f22713IL1Iii.poll();
                if (il2 == null) {
                    il2 = new IL();
                }
            } catch (Throwable th) {
                throw th;
            }
            return il2.LlLI1(byteBuffer);
        }

        public synchronized void ILil(IL il2) {
            il2.IL1Iii();
            this.f22713IL1Iii.offer(il2);
        }
    }

    public IL1Iii(Context context, List list, p073L1l.IL il2, p073L1l.ILil iLil) {
        this(context, list, il2, iLil, f1536iILLL1, f1537lLi1LL);
    }

    public IL1Iii(Context context, List list, p073L1l.IL il2, p073L1l.ILil iLil, ILil iLil2, C0055IL1Iii c0055IL1Iii) {
        this.f22710IL1Iii = context.getApplicationContext();
        this.f22711ILil = list;
        this.f1538IL = c0055IL1Iii;
        this.f22712Ilil = new LLL.ILil(il2, iLil);
        this.f22709I1I = iLil2;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public IL IL1Iii(ByteBuffer byteBuffer, int i, int i2, p266.lLi1LL lli1ll) {
        IL ilIL1Iii = this.f22709I1I.IL1Iii(byteBuffer);
        try {
            return m2217IL(byteBuffer, i, i2, ilIL1Iii, lli1ll);
        } finally {
            this.f22709I1I.ILil(ilIL1Iii);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL m2217IL(ByteBuffer byteBuffer, int i, int i2, IL il2, p266.lLi1LL lli1ll) {
        long jILil = p048LIl.iILLL1.ILil();
        try {
            p278LLlI1.I1I I1I2 = il2.I1I();
            if (I1I2.ILil() > 0 && I1I2.I1I() == 0) {
                Bitmap.Config config = lli1ll.I1I(IiL.f22716IL1Iii) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                p278LLlI1.IL1Iii IL1Iii2 = this.f1538IL.IL1Iii(this.f22712Ilil, I1I2, byteBuffer, Ilil(I1I2, i, i2));
                IL1Iii2.IL1Iii(config);
                IL1Iii2.mo17150lLi1LL();
                Bitmap bitmapIlil = IL1Iii2.Ilil();
                if (bitmapIlil == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        p048LIl.iILLL1.IL1Iii(jILil);
                    }
                    return null;
                }
                IL il3 = new IL(new GifDrawable(this.f22710IL1Iii, IL1Iii2, lIiI.I1I(), i, i2, bitmapIlil));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    p048LIl.iILLL1.IL1Iii(jILil);
                }
                return il3;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                p048LIl.iILLL1.IL1Iii(jILil);
            }
            return null;
        } finally {
        }
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(ByteBuffer byteBuffer, p266.lLi1LL lli1ll) {
        return !((Boolean) lli1ll.I1I(IiL.f22717ILil)).booleanValue() && com.bumptech.glide.load.IL1Iii.m4229iILLL1(this.f22711ILil, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public static int Ilil(p278LLlI1.I1I i1i, int i, int i2) {
        int iHighestOneBit;
        int iMin = Math.min(i1i.IL1Iii() / i2, i1i.m17146IL() / i);
        if (iMin == 0) {
            iHighestOneBit = 0;
        } else {
            iHighestOneBit = Integer.highestOneBit(iMin);
        }
        int iMax = Math.max(1, iHighestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            i1i.m17146IL();
            i1i.IL1Iii();
        }
        return iMax;
    }
}
