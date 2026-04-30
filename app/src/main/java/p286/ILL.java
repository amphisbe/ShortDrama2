package p286;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p039L11.llliI;
import p266.IL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class ILL implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f34498I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llliI f34499IL1Iii = llliI.ILil();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f34500ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final DownsampleStrategy f34501Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final DecodeFormat f20990IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final PreferredColorSpace f20991iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f20992lLi1LL;

    public class IL1Iii implements ImageDecoder$OnPartialImageListener {
        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }

        public IL1Iii() {
        }
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f34499IL1Iii.m1303lLi1LL(this.f34500ILil, this.f34498I1I, this.f20992lLi1LL, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f20990IL == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new IL1Iii());
        Size size = imageInfo.getSize();
        int width = this.f34500ILil;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f34498I1I;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fILil = this.f34501Ilil.ILil(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fILil);
        int iRound2 = Math.round(fILil * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f20991iILLL1;
        if (preferredColorSpace != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    public ILL(int i, int i2, lLi1LL lli1ll) {
        boolean z;
        this.f34500ILil = i;
        this.f34498I1I = i2;
        this.f20990IL = (DecodeFormat) lli1ll.I1I(com.bumptech.glide.load.resource.bitmap.IL1Iii.f4554lLi1LL);
        this.f34501Ilil = (DownsampleStrategy) lli1ll.I1I(DownsampleStrategy.f4544IiL);
        IL il2 = com.bumptech.glide.load.resource.bitmap.IL1Iii.f4555il;
        if (lli1ll.I1I(il2) != null && ((Boolean) lli1ll.I1I(il2)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        this.f20992lLi1LL = z;
        this.f20991iILLL1 = (PreferredColorSpace) lli1ll.I1I(com.bumptech.glide.load.resource.bitmap.IL1Iii.f4552iILLL1);
    }
}
