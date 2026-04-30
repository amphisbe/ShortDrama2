package com.bytedance.sdk.component.jK.ax.pFY;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb {
    public static final ImageView.ScaleType gb = ImageView.ScaleType.CENTER_INSIDE;
    public static final Bitmap.Config pFY = Bitmap.Config.ARGB_4444;
    private final int Czi;
    private final ImageView.ScaleType Ofk;
    private final Bitmap.Config ax;
    private final int cHk;
    private int gq;
    private int jK;
    private final int id = 3840;
    private final int LQ = 104857600;

    public static int gb(int i, int i2, int i3, int i4, int i5, int i6) {
        double dMin = Math.min(((double) i) / ((double) i3), ((double) i2) / ((double) i4));
        if (i5 > 0 && i6 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i, i2)) / ((double) Math.max(i5, i6)), ((double) Math.min(i, i2)) / ((double) Math.min(i5, i6))));
        }
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > dMin) {
                return (int) f;
            }
            f = f2;
        }
    }

    public gb(int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, int i3, int i4) {
        this.ax = config;
        this.gq = i;
        this.jK = i2;
        this.Ofk = scaleType;
        this.cHk = i3;
        this.Czi = i4;
        gb(i, i2);
    }

    private static int gb(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i != 0 || i2 != 0) {
            if (scaleType != ImageView.ScaleType.FIT_XY) {
                if (i == 0) {
                    return (int) (((double) i3) * (((double) i2) / ((double) i4)));
                }
                if (i2 == 0) {
                    return i;
                }
                double d = ((double) i4) / ((double) i3);
                if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                    double d2 = i2;
                    return ((double) i) * d < d2 ? (int) (d2 / d) : i;
                }
                double d3 = i2;
                return ((double) i) * d > d3 ? (int) (d3 / d) : i;
            }
            if (i != 0) {
                return i;
            }
        }
        return i3;
    }

    public Bitmap gb(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.gq == 0 && this.jK == 0) {
            options.inPreferredConfig = this.ax;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int iGb = gb(this.gq, this.jK, i, i2, this.Ofk);
            int iGb2 = gb(this.jK, this.gq, i2, i, this.Ofk);
            options.inJustDecodeBounds = false;
            options.inSampleSize = gb(i, i2, iGb, iGb2, this.cHk, this.Czi);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iGb || bitmapDecodeByteArray.getHeight() > iGb2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iGb, iGb2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }

    private void gb(int i, int i2) {
        if (i > 3840 && i2 > 3840) {
            if (i > i2) {
                this.gq = 3840;
                this.jK = (i2 * 3840) / i;
                return;
            } else {
                this.gq = (i * 3840) / i2;
                this.jK = 3840;
                return;
            }
        }
        if (i > 3840) {
            this.gq = 3840;
            this.jK = (i2 * 3840) / i;
        } else if (i2 > 3840) {
            this.gq = (i * 3840) / i2;
            this.jK = 3840;
        }
    }
}
