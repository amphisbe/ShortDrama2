package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class DownsampleStrategy {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final DownsampleStrategy f24907Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final p266.IL f4544IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final boolean f4545L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final DownsampleStrategy f4546iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final DownsampleStrategy f4547lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final DownsampleStrategy f24905IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final DownsampleStrategy f24906ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final DownsampleStrategy f24904I1I = new lLi1LL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final DownsampleStrategy f4543IL = new I1I();

    public static class I1I extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, DownsampleStrategy.f24904I1I.ILil(i, i2, i3, i4));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            if (ILil(i, i2, i3, i4) == 1.0f) {
                return SampleSizeRounding.QUALITY;
            }
            return DownsampleStrategy.f24904I1I.IL1Iii(i, i2, i3, i4);
        }
    }

    public static class IL1Iii extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            if (Math.min(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    public static class ILil extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
            return 1.0f / (r2 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.MEMORY;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$I丨L, reason: invalid class name */
    public static class IL extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    public enum SampleSizeRounding {
        MEMORY,
        QUALITY
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$iI丨LLL1, reason: invalid class name */
    public static class iILLL1 extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            return 1.0f;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            return SampleSizeRounding.QUALITY;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL extends DownsampleStrategy {
        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4) {
            return DownsampleStrategy.f4545L11I ? SampleSizeRounding.QUALITY : SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float ILil(int i, int i2, int i3, int i4) {
            if (DownsampleStrategy.f4545L11I) {
                return Math.min(i3 / i, i4 / i2);
            }
            if (Math.max(i2 / i4, i / i3) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    public abstract SampleSizeRounding IL1Iii(int i, int i2, int i3, int i4);

    public abstract float ILil(int i, int i2, int i3, int i4);

    static {
        IL il2 = new IL();
        f24907Ilil = il2;
        f4547lLi1LL = new iILLL1();
        f4546iILLL1 = il2;
        f4544IiL = p266.IL.m17006lLi1LL("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", il2);
        f4545L11I = true;
    }
}
