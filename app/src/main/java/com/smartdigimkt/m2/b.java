package com.smartdigimkt.m2;

import android.graphics.Bitmap;
import android.graphics.Color;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class b {
    private static volatile b a;

    public static b a() {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        a = new b();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap a(android.graphics.Bitmap r6, int r7) {
        /*
            r5 = this;
            r7 = 0
            int r0 = r6.getWidth()     // Catch: java.lang.Throwable -> L53
            int r1 = r6.getHeight()     // Catch: java.lang.Throwable -> L53
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_4444     // Catch: java.lang.Throwable -> L53
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2)     // Catch: java.lang.Throwable -> L53
            com.smartdigimkt.m6.b r1 = com.smartdigimkt.m6.b.p()     // Catch: java.lang.Throwable -> L53
            android.content.Context r1 = r1.k()     // Catch: java.lang.Throwable -> L53
            android.renderscript.RenderScript r1 = android.renderscript.RenderScript.create(r1)     // Catch: java.lang.Throwable -> L53
            android.renderscript.Element r2 = android.renderscript.Element.U8_4(r1)     // Catch: java.lang.Throwable -> L4f
            android.renderscript.ScriptIntrinsicBlur r2 = android.renderscript.ScriptIntrinsicBlur.create(r1, r2)     // Catch: java.lang.Throwable -> L4f
            android.renderscript.Allocation r6 = android.renderscript.Allocation.createFromBitmap(r1, r6)     // Catch: java.lang.Throwable -> L4c
            android.renderscript.Allocation r3 = android.renderscript.Allocation.createFromBitmap(r1, r0)     // Catch: java.lang.Throwable -> L4a
            r4 = 1099956224(0x41900000, float:18.0)
            r2.setRadius(r4)     // Catch: java.lang.Throwable -> L57
            r2.setInput(r6)     // Catch: java.lang.Throwable -> L57
            r2.forEach(r3)     // Catch: java.lang.Throwable -> L57
            r3.copyTo(r0)     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L3e
            r1.destroy()     // Catch: java.lang.Throwable -> L3e
        L3e:
            r2.destroy()     // Catch: java.lang.Throwable -> L41
        L41:
            if (r6 == 0) goto L46
            r6.destroy()     // Catch: java.lang.Throwable -> L46
        L46:
            r3.destroy()     // Catch: java.lang.Throwable -> L49
        L49:
            return r0
        L4a:
            r3 = r7
            goto L57
        L4c:
            r6 = r7
            r3 = r6
            goto L57
        L4f:
            r6 = r7
            r2 = r6
        L51:
            r3 = r2
            goto L57
        L53:
            r6 = r7
            r1 = r6
            r2 = r1
            goto L51
        L57:
            if (r1 == 0) goto L5c
            r1.destroy()     // Catch: java.lang.Throwable -> L5c
        L5c:
            if (r2 == 0) goto L61
            r2.destroy()     // Catch: java.lang.Throwable -> L61
        L61:
            if (r6 == 0) goto L66
            r6.destroy()     // Catch: java.lang.Throwable -> L66
        L66:
            if (r3 == 0) goto L6b
            r3.destroy()     // Catch: java.lang.Throwable -> L6b
        L6b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.m2.b.a(android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    private static Bitmap a(int i) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_4444);
            if (i == 1) {
                bitmapCreateBitmap.eraseColor(Color.parseColor("#FF0000"));
                return bitmapCreateBitmap;
            }
            bitmapCreateBitmap.eraseColor(Color.parseColor("#FFFFFF"));
            return bitmapCreateBitmap;
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
            return null;
        }
    }
}
