package com.bytedance.adsdk.pFY.pFY;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.pFY.LQ;
import com.bytedance.adsdk.pFY.cHk.cHk;
import com.bytedance.adsdk.pFY.gq;
import java.io.IOException;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY {
    private static final Object gb = new Object();
    private final String ax;
    private gq gq;
    private final Map<String, LQ> jK;
    private final Context pFY;

    public void gb(gq gqVar) {
        this.gq = gqVar;
    }

    private Bitmap pFY(String str, Bitmap bitmap) {
        synchronized (gb) {
            this.jK.get(str).gb(bitmap);
        }
        return bitmap;
    }

    public Bitmap gb(String str, Bitmap bitmap) {
        if (bitmap != null) {
            Bitmap bitmapIs = this.jK.get(str).Is();
            pFY(str, bitmap);
            return bitmapIs;
        }
        LQ lq = this.jK.get(str);
        Bitmap bitmapIs2 = lq.Is();
        lq.gb(null);
        return bitmapIs2;
    }

    public pFY(Drawable.Callback callback, String str, gq gqVar, Map<String, LQ> map) {
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.ax = str + IOUtils.DIR_SEPARATOR_UNIX;
        } else {
            this.ax = str;
        }
        this.jK = map;
        gb(gqVar);
        if (!(callback instanceof View)) {
            this.pFY = null;
        } else {
            this.pFY = ((View) callback).getContext().getApplicationContext();
        }
    }

    public Bitmap gb(String str) {
        LQ lq = this.jK.get(str);
        if (lq == null) {
            return null;
        }
        Bitmap bitmapIs = lq.Is();
        if (bitmapIs != null) {
            return bitmapIs;
        }
        gq gqVar = this.gq;
        if (gqVar != null) {
            return gqVar.gb(lq);
        }
        Context context = this.pFY;
        if (context == null) {
            return null;
        }
        String strId = lq.id();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strId.startsWith("data:") && strId.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strId.substring(strId.indexOf(44) + 1), 0);
                return pFY(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.ax)) {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.ax + strId), null, options);
                    if (bitmapDecodeStream == null) {
                        return null;
                    }
                    return pFY(str, cHk.gb(bitmapDecodeStream, lq.gb(), lq.pFY()));
                } catch (IllegalArgumentException unused2) {
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException unused3) {
            return null;
        }
    }

    public boolean gb(Context context) {
        return (context == null && this.pFY == null) || this.pFY.equals(context);
    }
}
