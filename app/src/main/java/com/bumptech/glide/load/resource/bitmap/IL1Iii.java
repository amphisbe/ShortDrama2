package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.ILil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import p039L11.AbstractC1227LLlI1;
import p039L11.iILLL1;
import p039L11.llliI;
import p048LIl.ILL;
import p048LIl.Ll1;
import p143l1IIi1.lL;
import p266.IL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Set f24912ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static final Queue f4548ILl;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static final ILil f4550Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final IL f4551L11I;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static final Set f4553lIiI;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final IL f4555il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final p073L1l.ILil f24913I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p073L1l.IL f24914IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final DisplayMetrics f24915ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final llliI f24916Ilil = llliI.ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final List f4556IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final IL f4554lLi1LL = IL.m17006lLi1LL("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", DecodeFormat.DEFAULT);

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL f4552iILLL1 = IL.Ilil("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final IL f4549IiL = DownsampleStrategy.f4544IiL;

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0178IL1Iii implements ILil {
        @Override // com.bumptech.glide.load.resource.bitmap.IL1Iii.ILil
        public void IL1Iii() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.IL1Iii.ILil
        public void ILil(p073L1l.IL il2, Bitmap bitmap) {
        }
    }

    public interface ILil {
        void IL1Iii();

        void ILil(p073L1l.IL il2, Bitmap bitmap) throws IOException;
    }

    public static void I11L(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static void I1I(ImageHeaderParser.ImageType imageType, com.bumptech.glide.load.resource.bitmap.ILil iLil, ILil iLil2, p073L1l.IL il2, DownsampleStrategy downsampleStrategy, int i, int i2, int i3, int i4, int i5, BitmapFactory.Options options) {
        int i6;
        int i7;
        int i8;
        int iFloor;
        double dFloor;
        int iRound;
        if (i2 <= 0 || i3 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(imageType);
                return;
            }
            return;
        }
        if (m4265lIlii(i)) {
            i7 = i2;
            i6 = i3;
        } else {
            i6 = i2;
            i7 = i3;
        }
        float fILil = downsampleStrategy.ILil(i6, i7, i4, i5);
        if (fILil <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fILil + " from: " + downsampleStrategy + ", source: [" + i2 + "x" + i3 + "], target: [" + i4 + "x" + i5 + "]");
        }
        DownsampleStrategy.SampleSizeRounding sampleSizeRoundingIL1Iii = downsampleStrategy.IL1Iii(i6, i7, i4, i5);
        if (sampleSizeRoundingIL1Iii == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f = i6;
        float f2 = i7;
        int iLlliI = i6 / llliI(fILil * f);
        int iLlliI2 = i7 / llliI(fILil * f2);
        DownsampleStrategy.SampleSizeRounding sampleSizeRounding = DownsampleStrategy.SampleSizeRounding.MEMORY;
        int iMax = sampleSizeRoundingIL1Iii == sampleSizeRounding ? Math.max(iLlliI, iLlliI2) : Math.min(iLlliI, iLlliI2);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 > 23 || !f24912ILL.contains(options.outMimeType)) {
            int iMax2 = Math.max(1, Integer.highestOneBit(iMax));
            i8 = (sampleSizeRoundingIL1Iii != sampleSizeRounding || ((float) iMax2) >= 1.0f / fILil) ? iMax2 : iMax2 << 1;
        } else {
            i8 = 1;
        }
        options.inSampleSize = i8;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(i8, 8);
            iFloor = (int) Math.ceil(f / fMin);
            iRound = (int) Math.ceil(f2 / fMin);
            int i10 = i8 / 8;
            if (i10 > 0) {
                iFloor /= i10;
                iRound /= i10;
            }
        } else {
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f3 = i8;
                iFloor = (int) Math.floor(f / f3);
                dFloor = Math.floor(f2 / f3);
            } else if (imageType.isWebp()) {
                if (i9 >= 24) {
                    float f4 = i8;
                    iFloor = Math.round(f / f4);
                    iRound = Math.round(f2 / f4);
                } else {
                    float f5 = i8;
                    iFloor = (int) Math.floor(f / f5);
                    dFloor = Math.floor(f2 / f5);
                }
            } else if (i6 % i8 == 0 && i7 % i8 == 0) {
                iFloor = i6 / i8;
                iRound = i7 / i8;
            } else {
                int[] iArrM4264lIiI = m4264lIiI(iLil, options, iLil2, il2);
                iFloor = iArrM4264lIiI[0];
                iRound = iArrM4264lIiI[1];
            }
            iRound = (int) dFloor;
        }
        double dILil = downsampleStrategy.ILil(iFloor, iRound, i4, i5);
        options.inTargetDensity = IL1Iii(dILil);
        options.inDensity = m4262Ll1(dILil);
        if (iIi1(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        Log.isLoggable("Downsampler", 2);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int[] m4264lIiI(com.bumptech.glide.load.resource.bitmap.ILil iLil, BitmapFactory.Options options, ILil iLil2, p073L1l.IL il2) {
        options.inJustDecodeBounds = true;
        m4263L11I(iLil, options, iLil2, il2);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m4265lIlii(int i) {
        return i == 90 || i == 270;
    }

    public static int llliI(double d) {
        return (int) (d + 0.5d);
    }

    public boolean LlLI1(InputStream inputStream) {
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m4272llL1ii(ByteBuffer byteBuffer) {
        return true;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final boolean m42741(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    static {
        Boolean bool = Boolean.FALSE;
        f4551L11I = IL.m17006lLi1LL("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f4555il = IL.m17006lLi1LL("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f24912ILL = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f4550Ll1 = new C0178IL1Iii();
        f4553lIiI = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f4548ILl = Ll1.m2071lLi1LL(0);
    }

    public static IOException I11li1(IllegalArgumentException illegalArgumentException, int i, int i2, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i + ", outHeight: " + i2 + ", outMimeType: " + str + ", inBitmap: " + m4261ILl(options), illegalArgumentException);
    }

    public static synchronized BitmapFactory.Options ILL() {
        BitmapFactory.Options options;
        Queue queue = f4548ILl;
        synchronized (queue) {
            options = (BitmapFactory.Options) queue.poll();
        }
        if (options == null) {
            options = new BitmapFactory.Options();
            I11L(options);
        }
        return options;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String m4261ILl(BitmapFactory.Options options) {
        return m4266il(options.inBitmap);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m4262Ll1(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        throw r0;
     */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m4263L11I(com.bumptech.glide.load.resource.bitmap.ILil r4, android.graphics.BitmapFactory.Options r5, com.bumptech.glide.load.resource.bitmap.IL1Iii.ILil r6, p073L1l.IL r7) {
        /*
            boolean r0 = r5.inJustDecodeBounds
            if (r0 != 0) goto La
            r6.IL1Iii()
            r4.IL1Iii()
        La:
            int r0 = r5.outWidth
            int r1 = r5.outHeight
            java.lang.String r2 = r5.outMimeType
            java.util.concurrent.locks.Lock r3 = p039L11.AbstractC1227LLlI1.m1312L11I()
            r3.lock()
            android.graphics.Bitmap r4 = r4.I1I(r5)     // Catch: java.lang.IllegalArgumentException -> L23 java.lang.Throwable -> L3f
        L1b:
            java.util.concurrent.locks.Lock r5 = p039L11.AbstractC1227LLlI1.m1312L11I()
            r5.unlock()
            return r4
        L23:
            r3 = move-exception
            java.io.IOException r0 = I11li1(r3, r0, r1, r2, r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "Downsampler"
            r2 = 3
            android.util.Log.isLoggable(r1, r2)     // Catch: java.lang.Throwable -> L3f
            android.graphics.Bitmap r1 = r5.inBitmap     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L3e
            r7.I1I(r1)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            r1 = 0
            r5.inBitmap = r1     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            android.graphics.Bitmap r4 = m4263L11I(r4, r5, r6, r7)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L3f
            goto L1b
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3e:
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r4 = move-exception
            java.util.concurrent.locks.Lock r5 = p039L11.AbstractC1227LLlI1.m1312L11I()
            r5.unlock()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.IL1Iii.m4263L11I(com.bumptech.glide.load.resource.bitmap.ILil, android.graphics.BitmapFactory$Options, com.bumptech.glide.load.resource.bitmap.IL1Iii$ILil, L丨1l.I丨L):android.graphics.Bitmap");
    }

    public static boolean iIi1(BitmapFactory.Options options) {
        int i;
        int i2 = options.inTargetDensity;
        return i2 > 0 && (i = options.inDensity) > 0 && i2 != i;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m4266il(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m4268l(BitmapFactory.Options options, p073L1l.IL il2, int i, int i2) {
        Bitmap.Config config;
        if (Build.VERSION.SDK_INT < 26) {
            config = null;
        } else if (options.inPreferredConfig == Bitmap.Config.HARDWARE) {
            return;
        } else {
            config = options.outConfig;
        }
        if (config == null) {
            config = options.inPreferredConfig;
        }
        options.inBitmap = il2.Ilil(i, i2, config);
    }

    public final void ILil(com.bumptech.glide.load.resource.bitmap.ILil iLil, DecodeFormat decodeFormat, boolean z, boolean z2, BitmapFactory.Options options, int i, int i2) {
        boolean zHasAlpha;
        if (this.f24916Ilil.m1302iILLL1(i, i2, options, z, z2)) {
            return;
        }
        if (decodeFormat == DecodeFormat.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = iLil.mo4275IL().hasAlpha();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                Objects.toString(decodeFormat);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    public final lL Ilil(com.bumptech.glide.load.resource.bitmap.ILil iLil, int i, int i2, lLi1LL lli1ll, ILil iLil2) {
        byte[] bArr = (byte[]) this.f24913I1I.I1I(65536, byte[].class);
        BitmapFactory.Options optionsILL = ILL();
        optionsILL.inTempStorage = bArr;
        DecodeFormat decodeFormat = (DecodeFormat) lli1ll.I1I(f4554lLi1LL);
        PreferredColorSpace preferredColorSpace = (PreferredColorSpace) lli1ll.I1I(f4552iILLL1);
        DownsampleStrategy downsampleStrategy = (DownsampleStrategy) lli1ll.I1I(DownsampleStrategy.f4544IiL);
        boolean zBooleanValue = ((Boolean) lli1ll.I1I(f4551L11I)).booleanValue();
        IL il2 = f4555il;
        try {
            return iILLL1.I1I(m4270IiL(iLil, optionsILL, downsampleStrategy, decodeFormat, preferredColorSpace, lli1ll.I1I(il2) != null && ((Boolean) lli1ll.I1I(il2)).booleanValue(), i, i2, zBooleanValue, iLil2), this.f24914IL1Iii);
        } finally {
            m4267lL(optionsILL);
            this.f24913I1I.put(bArr);
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lL m4269IL(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, lLi1LL lli1ll) {
        return Ilil(new ILil.I1I(parcelFileDescriptor, this.f4556IL, this.f24913I1I), i, i2, lli1ll, f4550Ll1);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Bitmap m4270IiL(com.bumptech.glide.load.resource.bitmap.ILil iLil, BitmapFactory.Options options, DownsampleStrategy downsampleStrategy, DecodeFormat decodeFormat, PreferredColorSpace preferredColorSpace, boolean z, int i, int i2, boolean z2, ILil iLil2) throws IOException {
        int i3;
        String str;
        int iRound;
        long jILil = p048LIl.iILLL1.ILil();
        int[] iArrM4264lIiI = m4264lIiI(iLil, options, iLil2, this.f24914IL1Iii);
        int i4 = iArrM4264lIiI[0];
        int i5 = iArrM4264lIiI[1];
        String str2 = options.outMimeType;
        boolean z3 = (i4 == -1 || i5 == -1) ? false : z;
        int iILil = iLil.ILil();
        int iM1317il = AbstractC1227LLlI1.m1317il(iILil);
        boolean zM1314lIiI = AbstractC1227LLlI1.m1314lIiI(iILil);
        int i6 = i;
        if (i6 != Integer.MIN_VALUE) {
            i3 = i2;
        } else if (m4265lIlii(iM1317il)) {
            i3 = i2;
            i6 = i5;
        } else {
            i3 = i2;
            i6 = i4;
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = m4265lIlii(iM1317il) ? i4 : i5;
        }
        ImageHeaderParser.ImageType imageTypeMo4275IL = iLil.mo4275IL();
        I1I(imageTypeMo4275IL, iLil, iLil2, this.f24914IL1Iii, downsampleStrategy, iM1317il, i4, i5, i6, i3, options);
        int i7 = i6;
        int i8 = i3;
        ILil(iLil, decodeFormat, z3, zM1314lIiI, options, i7, i8);
        int i9 = Build.VERSION.SDK_INT;
        if (m42741(imageTypeMo4275IL)) {
            if (i4 < 0 || i5 < 0 || !z2) {
                float f = iIi1(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                float f2 = options.inSampleSize;
                int iCeil = (int) Math.ceil(i4 / f2);
                int iCeil2 = (int) Math.ceil(i5 / f2);
                iRound = Math.round(iCeil * f);
                int iRound2 = Math.round(iCeil2 * f);
                str = "Downsampler";
                Log.isLoggable(str, 2);
                i8 = iRound2;
            } else {
                iRound = i7;
                str = "Downsampler";
            }
            if (iRound > 0 && i8 > 0) {
                m4268l(options, this.f24914IL1Iii, iRound, i8);
            }
        } else {
            str = "Downsampler";
        }
        if (preferredColorSpace != null) {
            if (i9 >= 28) {
                options.inPreferredColorSpace = ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && options.outColorSpace != null && options.outColorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
            } else if (i9 >= 26) {
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
        }
        Bitmap bitmapM4263L11I = m4263L11I(iLil, options, iLil2, this.f24914IL1Iii);
        iLil2.ILil(this.f24914IL1Iii, bitmapM4263L11I);
        if (Log.isLoggable(str, 2)) {
            iIlLiL(i4, i5, str2, options, bitmapM4263L11I, i, i2, jILil);
        }
        if (bitmapM4263L11I == null) {
            return null;
        }
        bitmapM4263L11I.setDensity(this.f24915ILil.densityDpi);
        Bitmap bitmapM1308ILl = AbstractC1227LLlI1.m1308ILl(this.f24914IL1Iii, bitmapM4263L11I, iILil);
        if (!bitmapM4263L11I.equals(bitmapM1308ILl)) {
            this.f24914IL1Iii.I1I(bitmapM4263L11I);
        }
        return bitmapM1308ILl;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lL m4271iILLL1(ByteBuffer byteBuffer, int i, int i2, lLi1LL lli1ll) {
        return Ilil(new ILil.IL1Iii(byteBuffer, this.f4556IL, this.f24913I1I), i, i2, lli1ll, f4550Ll1);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public lL m4273lLi1LL(InputStream inputStream, int i, int i2, lLi1LL lli1ll, ILil iLil) {
        return Ilil(new ILil.C0179ILil(inputStream, this.f4556IL, this.f24913I1I), i, i2, lli1ll, iLil);
    }

    public IL1Iii(List list, DisplayMetrics displayMetrics, p073L1l.IL il2, p073L1l.ILil iLil) {
        this.f4556IL = list;
        this.f24915ILil = (DisplayMetrics) ILL.m2054IL(displayMetrics);
        this.f24914IL1Iii = (p073L1l.IL) ILL.m2054IL(il2);
        this.f24913I1I = (p073L1l.ILil) ILL.m2054IL(iLil);
    }

    public static int IL1Iii(double d) {
        int iM4262Ll1 = m4262Ll1(d);
        int iLlliI = llliI(((double) iM4262Ll1) * d);
        return llliI((d / ((double) (iLlliI / iM4262Ll1))) * ((double) iLlliI));
    }

    public static void iIlLiL(int i, int i2, String str, BitmapFactory.Options options, Bitmap bitmap, int i3, int i4, long j) {
        m4266il(bitmap);
        m4261ILl(options);
        int i5 = options.inSampleSize;
        Thread.currentThread().getName();
        p048LIl.iILLL1.IL1Iii(j);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m4267lL(BitmapFactory.Options options) {
        I11L(options);
        Queue queue = f4548ILl;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    public boolean Lil(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.I1I();
    }
}
