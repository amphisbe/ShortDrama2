package com.novelah.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class EasyBlur {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static volatile EasyBlur f13075lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Bitmap f28856IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Context f13076IL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f28857ILil = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public float f28855I1I = 0.125f;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public BlurPolicy f28858Ilil = BlurPolicy.RS_BLUR;

    public enum BlurPolicy {
        RS_BLUR,
        FAST_BLUR
    }

    public static Bitmap I1I(Bitmap bitmap, float f, int i) {
        int i2;
        int i3 = i;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * f), Math.round(bitmap.getHeight() * f), false);
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(bitmapCreateScaledBitmap.getConfig(), true);
        if (i3 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i4 = width * height;
        int[] iArr = new int[i4];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i5 = width - 1;
        int i6 = height - 1;
        int i7 = i3 + i3;
        int i8 = i7 + 1;
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[Math.max(width, height)];
        int i9 = (i7 + 2) >> 1;
        int i10 = i9 * i9;
        int i11 = i10 * 256;
        int i12 = 0;
        int[] iArr6 = new int[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iArr6[i13] = i13 / i10;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i8, 3);
        int i14 = i3 + 1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < height) {
            int[] iArr8 = iArr4;
            int i18 = -i3;
            int i19 = i12;
            int i20 = i19;
            int i21 = i20;
            int i22 = i21;
            int i23 = i22;
            int i24 = i23;
            int i25 = i24;
            int i26 = i25;
            int i27 = i26;
            while (i18 <= i3) {
                int[] iArr9 = iArr6;
                int[][] iArr10 = iArr7;
                int i28 = i12;
                int i29 = iArr[i16 + Math.min(i5, Math.max(i18, i28))];
                int[] iArr11 = iArr10[i18 + i3];
                iArr11[i28] = (i29 & 16711680) >> 16;
                iArr11[1] = (i29 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr11[2] = i29 & 255;
                int iAbs = i14 - Math.abs(i18);
                int i30 = iArr11[i28];
                i27 += i30 * iAbs;
                int i31 = iArr11[1];
                i19 += i31 * iAbs;
                int i32 = iArr11[2];
                i20 += iAbs * i32;
                if (i18 > 0) {
                    i24 += i30;
                    i25 += i31;
                    i26 += i32;
                } else {
                    i21 += i30;
                    i22 += i31;
                    i23 += i32;
                }
                i18++;
                iArr6 = iArr9;
                iArr7 = iArr10;
                i12 = 0;
            }
            int[] iArr12 = iArr6;
            int[][] iArr13 = iArr7;
            int i33 = i3;
            int i34 = 0;
            while (i34 < width) {
                iArr2[i16] = iArr12[i27];
                iArr3[i16] = iArr12[i19];
                iArr8[i16] = iArr12[i20];
                int i35 = i27 - i21;
                int i36 = i19 - i22;
                int i37 = i20 - i23;
                int[] iArr14 = iArr13[((i33 - i3) + i8) % i8];
                int i38 = i21 - iArr14[0];
                int i39 = i22 - iArr14[1];
                int i40 = i23 - iArr14[2];
                if (i15 == 0) {
                    i2 = i34;
                    iArr5[i2] = Math.min(i34 + i3 + 1, i5);
                } else {
                    i2 = i34;
                }
                int i41 = iArr[i17 + iArr5[i2]];
                int i42 = (i41 & 16711680) >> 16;
                iArr14[0] = i42;
                int i43 = (i41 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr14[1] = i43;
                int i44 = i41 & 255;
                iArr14[2] = i44;
                int i45 = i24 + i42;
                int i46 = i25 + i43;
                int i47 = i26 + i44;
                i27 = i35 + i45;
                i19 = i36 + i46;
                i20 = i37 + i47;
                i33 = (i33 + 1) % i8;
                int[] iArr15 = iArr13[i33 % i8];
                int i48 = iArr15[0];
                i21 = i38 + i48;
                int i49 = iArr15[1];
                i22 = i39 + i49;
                int i50 = iArr15[2];
                i23 = i40 + i50;
                i24 = i45 - i48;
                i25 = i46 - i49;
                i26 = i47 - i50;
                i16++;
                i34 = i2 + 1;
            }
            i17 += width;
            i15++;
            iArr4 = iArr8;
            iArr6 = iArr12;
            iArr7 = iArr13;
            i12 = 0;
        }
        int[] iArr16 = iArr4;
        int[] iArr17 = iArr6;
        int[][] iArr18 = iArr7;
        int i51 = 0;
        while (i51 < width) {
            int i52 = -i3;
            int i53 = i52 * width;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            int i57 = 0;
            int i58 = 0;
            int i59 = 0;
            int i60 = 0;
            int i61 = 0;
            int i62 = 0;
            while (i52 <= i3) {
                int iMax = Math.max(0, i53) + i51;
                int[] iArr19 = iArr18[i52 + i];
                iArr19[0] = iArr2[iMax];
                iArr19[1] = iArr3[iMax];
                iArr19[2] = iArr16[iMax];
                int iAbs2 = i14 - Math.abs(i52);
                i61 += iArr2[iMax] * iAbs2;
                i62 += iArr3[iMax] * iAbs2;
                i54 += iArr16[iMax] * iAbs2;
                if (i52 > 0) {
                    i58 += iArr19[0];
                    i59 += iArr19[1];
                    i60 += iArr19[2];
                } else {
                    i55 += iArr19[0];
                    i56 += iArr19[1];
                    i57 += iArr19[2];
                }
                if (i52 < i6) {
                    i53 += width;
                }
                i52++;
                i3 = i;
            }
            int i63 = i61;
            int i64 = i62;
            int i65 = 0;
            int i66 = i;
            int i67 = i51;
            while (i65 < height) {
                iArr[i67] = (iArr[i67] & ViewCompat.MEASURED_STATE_MASK) | (iArr17[i63] << 16) | (iArr17[i64] << 8) | iArr17[i54];
                int i68 = i63 - i55;
                int i69 = i64 - i56;
                int i70 = i54 - i57;
                int[] iArr20 = iArr18[((i66 - i) + i8) % i8];
                int i71 = i55 - iArr20[0];
                int i72 = i56 - iArr20[1];
                int i73 = i57 - iArr20[2];
                int i74 = i65;
                if (i51 == 0) {
                    iArr5[i74] = Math.min(i74 + i14, i6) * width;
                }
                int i75 = iArr5[i74] + i51;
                int i76 = iArr2[i75];
                iArr20[0] = i76;
                int i77 = iArr3[i75];
                iArr20[1] = i77;
                int i78 = iArr16[i75];
                iArr20[2] = i78;
                int i79 = i58 + i76;
                int i80 = i59 + i77;
                int i81 = i60 + i78;
                i63 = i68 + i79;
                i64 = i69 + i80;
                i54 = i70 + i81;
                i66 = (i66 + 1) % i8;
                int[] iArr21 = iArr18[i66];
                int i82 = iArr21[0];
                i55 = i71 + i82;
                int i83 = iArr21[1];
                i56 = i72 + i83;
                int i84 = iArr21[2];
                i57 = i73 + i84;
                i58 = i79 - i82;
                i59 = i80 - i83;
                i60 = i81 - i84;
                i67 += width;
                i65 = i74 + 1;
            }
            i51++;
            i3 = i;
        }
        bitmapCopy.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCopy;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static EasyBlur m8514IiL(Context context) {
        if (f13075lLi1LL == null) {
            synchronized (EasyBlur.class) {
                try {
                    if (f13075lLi1LL == null) {
                        f13075lLi1LL = new EasyBlur(context);
                    }
                } finally {
                }
            }
        }
        return f13075lLi1LL;
    }

    public EasyBlur IL1Iii(Bitmap bitmap) {
        this.f28856IL1Iii = bitmap;
        return this;
    }

    public Bitmap ILil() {
        Bitmap bitmap = this.f28856IL1Iii;
        if (bitmap == null) {
            throw new RuntimeException("Bitmap can not be null");
        }
        int i = this.f28857ILil;
        if (i == 0) {
            throw new RuntimeException("radius must > 0");
        }
        if (this.f28858Ilil == BlurPolicy.FAST_BLUR) {
            return I1I(bitmap, this.f28855I1I, i);
        }
        try {
            return m8515lLi1LL(this.f13076IL, bitmap, i, this.f28855I1I);
        } catch (Exception unused) {
            return I1I(this.f28856IL1Iii, this.f28855I1I, this.f28857ILil);
        }
    }

    public EasyBlur Ilil(int i) {
        this.f28857ILil = i;
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public EasyBlur m8516IL(BlurPolicy blurPolicy) {
        this.f28858Ilil = blurPolicy;
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public EasyBlur m8517iILLL1(int i) {
        this.f28855I1I = 1.0f / i;
        return this;
    }

    public EasyBlur(Context context) {
        this.f13076IL = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Bitmap m8515lLi1LL(Context context, Bitmap bitmap, int i, float f) {
        bitmap.getWidth();
        bitmap.getHeight();
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * f), Math.round(bitmap.getHeight() * f), false);
        RenderScript renderScriptCreate = RenderScript.create(context);
        bitmapCreateScaledBitmap.getWidth();
        bitmapCreateScaledBitmap.getHeight();
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(i);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCreateScaledBitmap);
        renderScriptCreate.destroy();
        return bitmapCreateScaledBitmap;
    }
}
