package com.bytedance.sdk.openadsdk.mediation.adr.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ofk {
    private Bitmap gb = null;
    private gb pFY = null;
    private final AtomicInteger ax = new AtomicInteger();
    private boolean gq = false;
    private final int[] jK = new int[2];

    public interface gb {
        void gb(Bitmap bitmap);
    }

    @RequiresApi(api = 24)
    private void ax(final View view) {
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_4444);
        PixelCopy$OnPixelCopyFinishedListener pixelCopy$OnPixelCopyFinishedListener = new PixelCopy$OnPixelCopyFinishedListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adr.utils.Ofk.1
            public void onPixelCopyFinished(int i) {
                Ofk.this.ax.decrementAndGet();
                if (i == 0) {
                    try {
                        int[] iArr = new int[2];
                        view.getLocationInWindow(iArr);
                        float f = iArr[0] - Ofk.this.jK[0];
                        float f2 = iArr[1] - Ofk.this.jK[1];
                        Canvas canvas = new Canvas(Ofk.this.gb);
                        canvas.translate(f, f2);
                        Paint paint = new Paint(1);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
                        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
                    } catch (Throwable unused) {
                    }
                }
                bitmapCreateBitmap.recycle();
                if (Ofk.this.ax.get() > 0 || Ofk.this.pFY == null) {
                    return;
                }
                Ofk.this.pFY.gb(Ofk.this.gb);
            }
        };
        if (view instanceof SurfaceView) {
            PixelCopy.request((SurfaceView) view, bitmapCreateBitmap, pixelCopy$OnPixelCopyFinishedListener, new Handler(Looper.getMainLooper()));
            return;
        }
        if (view instanceof WebView) {
            try {
                Window window = ((Activity) view.getContext()).getWindow();
                if (Build.VERSION.SDK_INT < 26) {
                    pixelCopy$OnPixelCopyFinishedListener.onPixelCopyFinished(3);
                    return;
                }
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int i = iArr[0];
                PixelCopy.request(window, new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()), bitmapCreateBitmap, pixelCopy$OnPixelCopyFinishedListener, new Handler(Looper.getMainLooper()));
            } catch (Exception unused) {
                pixelCopy$OnPixelCopyFinishedListener.onPixelCopyFinished(3);
            }
        }
    }

    public static Ofk gb() {
        return new Ofk();
    }

    private void gq(View view) {
        if (view == null) {
            return;
        }
        try {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i = iArr[0];
            int[] iArr2 = this.jK;
            float f = i - iArr2[0];
            float f2 = iArr[1] - iArr2[1];
            Canvas canvas = new Canvas(this.gb);
            canvas.translate(f, f2);
            boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
            if (!zIsDrawingCacheEnabled) {
                view.setDrawingCacheEnabled(true);
            }
            view.buildDrawingCache();
            view.draw(canvas);
            view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        } catch (Throwable unused) {
        }
    }

    private boolean pFY(View view) {
        try {
            this.gb = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_4444);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Ofk() {
    }

    public void gb(Activity activity) {
        this.gq = true;
        gb(id.gb(activity));
    }

    public void gb(View view) {
        if (view == null) {
            gb gbVar = this.pFY;
            if (gbVar != null) {
                gbVar.gb(null);
                return;
            }
            return;
        }
        view.getLocationInWindow(this.jK);
        if (!pFY(view)) {
            gb gbVar2 = this.pFY;
            if (gbVar2 != null) {
                gbVar2.gb(null);
                return;
            }
            return;
        }
        gb(id.gb(view));
    }

    private void gb(List<View> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (View view : list) {
                if (view.getVisibility() == 0) {
                    if (view instanceof SurfaceView) {
                        arrayList.add((SurfaceView) view);
                    } else if (view instanceof TextureView) {
                        gb((TextureView) view);
                    } else if (view instanceof WebView) {
                        arrayList.add((WebView) view);
                    } else {
                        gq(view);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                gb gbVar = this.pFY;
                if (gbVar != null) {
                    gbVar.gb(this.gb);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 24) {
                gb gbVar2 = this.pFY;
                if (gbVar2 != null) {
                    gbVar2.gb(this.gb);
                    return;
                }
                return;
            }
            this.ax.set(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ax((View) it.next());
            }
            return;
        }
        gb gbVar3 = this.pFY;
        if (gbVar3 != null) {
            gbVar3.gb(null);
        }
    }

    private void gb(TextureView textureView) {
        if (textureView == null) {
            return;
        }
        try {
            int[] iArr = new int[2];
            textureView.getLocationInWindow(iArr);
            int i = iArr[0];
            int[] iArr2 = this.jK;
            float f = i - iArr2[0];
            float f2 = iArr[1] - iArr2[1];
            Canvas canvas = new Canvas(this.gb);
            canvas.translate(f, f2);
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint(1);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                bitmap.recycle();
            }
        } catch (Throwable unused) {
        }
    }

    public Ofk gb(gb gbVar) {
        this.pFY = gbVar;
        return this;
    }
}
