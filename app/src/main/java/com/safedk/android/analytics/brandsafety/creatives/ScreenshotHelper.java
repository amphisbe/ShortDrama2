package com.safedk.android.analytics.brandsafety.creatives;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.PixelCopy;
import android.view.PixelCopy$OnPixelCopyFinishedListener;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ScreenshotHelper {
    private static final String a = "ScreenshotHelper";
    private static final ScheduledExecutorService b = Executors.newScheduledThreadPool(1);

    public static class DefaultOnPixelCopyFinishedListener implements PixelCopy$OnPixelCopyFinishedListener {
        final Activity activity;
        com.safedk.android.analytics.brandsafety.c adInfo;
        Bitmap bitmap;

        private DefaultOnPixelCopyFinishedListener(Bitmap bitmap, com.safedk.android.analytics.brandsafety.c adInfo, Activity activity) {
            this.bitmap = bitmap;
            this.adInfo = adInfo;
            this.activity = activity;
        }

        public void onPixelCopyFinished(int copyResult) {
            if (copyResult == 0 && this.adInfo != null) {
                com.safedk.android.analytics.brandsafety.a aVarA = SafeDK.getInstance().a(this.adInfo.p);
                if (aVarA != null) {
                    Logger.d(ScreenshotHelper.a, "PC finished - Calling ", this.adInfo.p, " finder handleScreenshotCompleted");
                    aVarA.a(this.bitmap, this.adInfo);
                    return;
                }
                return;
            }
            Logger.d(ScreenshotHelper.a, "PC finished NOT successfully. result= ", Integer.valueOf(copyResult));
        }
    }

    public static class ImprovedOnPixelCopyFinishedListener implements PixelCopy$OnPixelCopyFinishedListener {
        private static int surfaceViewCount;
        private final com.safedk.android.analytics.brandsafety.c adInfo;
        private Bitmap bitmap;
        private final Object onPixelCopyFinishedLock;
        private final float scalingFactor;
        private final Bitmap topViewBitmap;
        private final View view;

        private ImprovedOnPixelCopyFinishedListener(Bitmap bitmap, com.safedk.android.analytics.brandsafety.c adInfo, View view, float scalingFactor, Bitmap topViewBitmap) {
            this.onPixelCopyFinishedLock = new Object();
            this.bitmap = bitmap;
            this.adInfo = adInfo;
            this.view = view;
            this.scalingFactor = scalingFactor;
            this.topViewBitmap = topViewBitmap;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00d1 A[Catch: all -> 0x00d3, DONT_GENERATE, TryCatch #0 {, blocks: (B:24:0x00d1, B:23:0x00c4, B:9:0x0012, B:12:0x0022, B:14:0x0026, B:16:0x0044, B:18:0x009d, B:20:0x00a1, B:15:0x0033, B:17:0x007b), top: B:31:0x0012, inners: #1 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onPixelCopyFinished(int r11) {
            /*
                Method dump skipped, instruction units count: 238
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper.ImprovedOnPixelCopyFinishedListener.onPixelCopyFinished(int):void");
        }

        private int handleSurfaceViews(View topView, Bitmap topViewBitmap, com.safedk.android.analytics.brandsafety.c adInfo) {
            if (!(topView instanceof ViewGroup)) {
                return 0;
            }
            ViewGroup viewGroup = (ViewGroup) topView;
            int iHandleSurfaceViews = 0;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof SurfaceView) {
                    Logger.d(ScreenshotHelper.a, "handle SV - found: ", childAt);
                    iHandleSurfaceViews++;
                    ScreenshotHelper.a(adInfo, (SurfaceView) childAt, this.scalingFactor, topViewBitmap);
                } else if (childAt instanceof ViewGroup) {
                    iHandleSurfaceViews += handleSurfaceViews(childAt, topViewBitmap, adInfo);
                }
            }
            return iHandleSurfaceViews;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void combineSurfaceViewAndTopViewBitmaps() {
            Logger.d(ScreenshotHelper.a, "process screenshot, combine bitmap (", Integer.valueOf(this.bitmap.getWidth()), "x", Integer.valueOf(this.bitmap.getHeight()), ") with bitmap (", Integer.valueOf(this.topViewBitmap.getWidth()), "x", Integer.valueOf(this.topViewBitmap.getHeight()), ")");
            Canvas canvas = new Canvas(this.topViewBitmap);
            int[] iArr = new int[2];
            this.view.getLocationInWindow(iArr);
            canvas.drawBitmap(this.bitmap, (Rect) null, new Rect(iArr[0], iArr[1], iArr[0] + this.view.getWidth(), iArr[1] + this.view.getHeight()), (Paint) null);
        }

        private void scaleBitmap() {
            Bitmap bitmap = this.topViewBitmap;
            if (bitmap == null) {
                bitmap = this.bitmap;
            }
            Pair<Bitmap, Float> pairA = ScreenshotHelper.a(bitmap.getWidth(), bitmap.getHeight(), this.scalingFactor);
            this.bitmap = (Bitmap) pairA.first;
            float fFloatValue = ((Float) pairA.second).floatValue();
            Canvas canvas = new Canvas(this.bitmap);
            float f = 1.0f / fFloatValue;
            canvas.scale(f, f);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    public static Bitmap a(View view, int i, com.safedk.android.analytics.brandsafety.c cVar) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Logger.d(a, "Cannot save view to bitmap! view: ", view);
            return null;
        }
        Pair<Bitmap, Float> pairA = a(view, i);
        Bitmap bitmap = (Bitmap) pairA.first;
        float fFloatValue = ((Float) pairA.second).floatValue();
        if (bitmap != null) {
            Canvas canvas = new Canvas(bitmap);
            float f = 1.0f / fFloatValue;
            canvas.scale(f, f);
            try {
                view.draw(canvas);
            } catch (IllegalArgumentException e) {
                if (cVar != null) {
                    Logger.d(a, "take screenshot - could not draw bit map. ad has hardware rendered view: ", cVar);
                    cVar.d("image=no,husrd");
                    return null;
                }
            }
        }
        return bitmap;
    }

    public static Pair<Bitmap, Float> a(float f, float f2, float f3) {
        if (f3 > 0.0f) {
            f /= f3;
            f2 /= f3;
            Logger.d(a, "create bitmap for portrait view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        } else {
            Logger.d(a, "create bitmap: ", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), ", scale: ", Float.valueOf(1.0f));
            f3 = 1.0f;
        }
        return new Pair<>(Bitmap.createBitmap((int) f, (int) f2, Bitmap.Config.ARGB_8888), Float.valueOf(f3));
    }

    public static Pair<Bitmap, Float> a(float f, float f2, int i) {
        float f3 = 1.0f;
        if (i <= 0) {
            Logger.d(a, "create bitmap: ", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), ", scale: ", Float.valueOf(1.0f));
        } else if (f > f2) {
            float f4 = i;
            if (f > f4) {
                f3 = f / f4;
                f2 = (f2 * f4) / f;
                f = f4;
            }
            Logger.d(a, "create bitmap for landscape view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        } else {
            float f5 = i;
            if (f2 > f5) {
                f3 = f2 / f5;
                f = (f * f5) / f2;
                f2 = f5;
            }
            Logger.d(a, "create bitmap for portrait view: (", Integer.valueOf((int) f), "x", Integer.valueOf((int) f2), "), scale: ", Float.valueOf(f3));
        }
        return new Pair<>(Bitmap.createBitmap((int) f, (int) f2, Bitmap.Config.ARGB_8888), Float.valueOf(f3));
    }

    private static Pair<Bitmap, Float> a(View view, int i) {
        Logger.d(a, "create bitmap of view ", view);
        return a(view.getWidth(), view.getHeight(), i);
    }

    public static boolean a(com.safedk.android.analytics.brandsafety.c cVar) {
        if (Build.VERSION.SDK_INT < 26) {
            Logger.d(a, "canTakeScreenshotWithPixelCopy - OS API version too low: ", Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (com.safedk.android.internal.b.getInstance().isInBackground()) {
            Logger.d(a, "canTakeScreenshotWithPixelCopy - app is in background, skipping");
            return false;
        }
        Activity activityA = o.a((com.safedk.android.analytics.brandsafety.o) cVar);
        if (activityA == null && CreativeInfoManager.a(cVar.c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
            Logger.d(a, "canTakeScreenshotWithPixelCopy - ad not in an activity, skipping activity checks.");
        } else {
            if (activityA == null || activityA.isFinishing() || activityA.isDestroyed()) {
                Logger.d(a, "canTakeScreenshotWithPixelCopy - activity is null, finishing, or destroyed, skipping");
                return false;
            }
            View viewPeekDecorView = activityA.getWindow() != null ? activityA.getWindow().peekDecorView() : null;
            if (viewPeekDecorView == null || viewPeekDecorView.getWindowToken() == null) {
                Logger.d(a, "canTakeScreenshotWithPixelCopy - window has no valid surface (decor view: ", viewPeekDecorView, "), skipping");
                return false;
            }
            if (!viewPeekDecorView.isAttachedToWindow() || viewPeekDecorView.getWidth() <= 0 || viewPeekDecorView.getHeight() <= 0) {
                Logger.d(a, "canTakeScreenshotWithPixelCopy - decor view not attached or has no size (attached: ", Boolean.valueOf(viewPeekDecorView.isAttachedToWindow()), ", width: ", Integer.valueOf(viewPeekDecorView.getWidth()), ", height: ", Integer.valueOf(viewPeekDecorView.getHeight()), "), skipping");
                return false;
            }
            if ((viewPeekDecorView instanceof ViewGroup) && !a((ViewGroup) viewPeekDecorView)) {
                Logger.d(a, "canTakeScreenshotWithPixelCopy - decor view has no child views, skipping");
                return false;
            }
            if (!a(viewPeekDecorView)) {
                Logger.d(a, "canTakeScreenshotWithPixelCopy - window surface is not valid, skipping");
                return false;
            }
        }
        return true;
    }

    private static boolean a(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() == 0) {
            return false;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && childAt.getWidth() > 0 && childAt.getHeight() > 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(View view) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(view, new Object[0]);
            if (objInvoke == null) {
                Logger.d(a, "isWindowSurfaceValid - ViewRootImpl is null");
                return false;
            }
            Field declaredField = objInvoke.getClass().getDeclaredField("mSurface");
            declaredField.setAccessible(true);
            Surface surface = (Surface) declaredField.get(objInvoke);
            if (surface != null && surface.isValid()) {
                return true;
            }
            Logger.d(a, "isWindowSurfaceValid - surface is null or invalid");
            return false;
        } catch (Throwable th) {
            Logger.d(a, "isWindowSurfaceValid - reflection failed: ", th.getMessage());
            return true;
        }
    }

    public static void a(Activity activity, com.safedk.android.analytics.brandsafety.c cVar, View view, float f) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Logger.d(a, "Cannot save view to bitmap! view: ", view);
            return;
        }
        try {
            boolean z = CreativeInfoManager.a(cVar.c(), AdNetworkConfiguration.SHOULD_CAPTURE_SURFACE_VIEW_WHEN_USING_PIXELCOPY, false) && SafeDK.getInstance().O();
            Bitmap bitmap = (Bitmap) a(view.getWidth(), view.getHeight(), z ? -1.0f : f).first;
            if (activity != null && bitmap != null) {
                PixelCopy$OnPixelCopyFinishedListener defaultOnPixelCopyFinishedListener = new DefaultOnPixelCopyFinishedListener(bitmap, cVar, activity);
                if (z) {
                    Logger.d(a, "take screenshot using PC - support improved capturing");
                    defaultOnPixelCopyFinishedListener = new ImprovedOnPixelCopyFinishedListener(bitmap, cVar, view, f, null);
                }
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                Rect rect = new Rect(iArr[0], iArr[1], iArr[0] + view.getWidth(), iArr[1] + view.getHeight());
                Object[] objArr = new Object[8];
                objArr[0] = "take screenshot using PC - window attributes : ";
                objArr[1] = activity.getWindow() != null ? activity.getWindow().getAttributes() : "";
                objArr[2] = ", Decor View : ";
                objArr[3] = activity.getWindow() != null ? activity.getWindow().getDecorView() : "";
                objArr[4] = ", rect : ";
                objArr[5] = rect;
                objArr[6] = ", bitmap : ";
                objArr[7] = Integer.valueOf(bitmap.getHeight());
                Logger.d(a, objArr);
                PixelCopy.request(activity.getWindow(), rect, bitmap, defaultOnPixelCopyFinishedListener, new Handler(Looper.getMainLooper()));
                return;
            }
            Logger.d(a, "take screenshot using PC - activity or bitmap is null, exiting");
        } catch (Throwable th) {
            Logger.d(a, "take screenshot using PC - throwable on request: ", th);
        }
    }

    public static void a(com.safedk.android.analytics.brandsafety.c cVar, SurfaceView surfaceView, float f, Bitmap bitmap) {
        if (surfaceView == null || surfaceView.getWidth() <= 0 || surfaceView.getHeight() <= 0) {
            Logger.d(a, "Cannot save view to bitmap! view: ", surfaceView);
            return;
        }
        try {
            Bitmap bitmap2 = (Bitmap) a(surfaceView, 0).first;
            if (bitmap2 != null) {
                if (a(cVar)) {
                    Logger.d(a, "take screenshot using PC - surface view : ", surfaceView, ", bitmap : ", Integer.valueOf(bitmap2.getHeight()));
                    PixelCopy.request(surfaceView, bitmap2, new ImprovedOnPixelCopyFinishedListener(bitmap2, cVar, surfaceView, f, bitmap), new Handler(Looper.getMainLooper()));
                } else {
                    Logger.d(a, "take screenshot using PC - cannot take screenshot, exiting");
                }
            }
        } catch (Throwable th) {
            Logger.d(a, "take screenshot using PC - throwable on PC request: ", th);
        }
    }
}
