package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class Lb {
    private static WindowManager Czi = null;
    private static boolean Db = true;
    private static Boolean Is = null;
    private static float LQ = -1.0f;
    private static ViewConfiguration Ofk = null;
    private static final Object Rct = new Object();
    private static float ax = -1.0f;
    private static int cHk = -1;
    private static float gb = -1.0f;
    private static int gq = -1;
    private static int id = -1;
    private static int jK = -1;
    private static int pFY = -1;

    public static int Czi(Context context) {
        gb(context);
        return ax(context, jK);
    }

    public static float Ofk(Context context) {
        gb(context, true);
        return gb;
    }

    public static boolean ZMn(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            if (string != null) {
                if (!TextUtils.isEmpty(string)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private static boolean ax() {
        return gb < 0.0f || pFY < 0 || ax < 0.0f || gq < 0 || jK < 0;
    }

    public static int cHk(Context context) {
        if (context == null) {
            com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
        if (context == null) {
            return cHk;
        }
        if (context.getResources() != null && context.getResources().getConfiguration() != null) {
            cHk = context.getResources().getConfiguration().smallestScreenWidthDp;
        }
        return cHk;
    }

    private static boolean gb(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static int gq(Context context) {
        gb(context);
        return ax(context, gq);
    }

    public static int jK(Context context) {
        gb(context);
        return jK;
    }

    public static boolean kf(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static Pair<Integer, Integer> Is(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.ZMn.gb();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static boolean YM(Context context) {
        String str = Build.MODEL;
        return str.equals("IN2010") || str.equals("IN2020") || str.equals("KB2000") || str.startsWith("ONEPLUS");
    }

    public static int ax(Context context, float f) {
        gb(context, true);
        float fOfk = Ofk(context);
        if (fOfk <= 0.0f) {
            fOfk = 1.0f;
        }
        return (int) ((f / fOfk) + 0.5f);
    }

    public static void gb(Context context) {
        gb(context, false);
    }

    public static int pFY(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return Float.valueOf(gb(context, f, true)).intValue();
    }

    public static void Czi(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static int Db(Context context) {
        return ((Integer) Is(context).first).intValue();
    }

    public static int LQ(Context context) {
        gb(context);
        return pFY;
    }

    public static int Rct(Context context) {
        return ((Integer) Is(context).second).intValue();
    }

    public static boolean fw(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static void gb(Context context, boolean z) {
        Context contextGb = context == null ? com.bytedance.sdk.openadsdk.core.ZMn.gb() : context;
        if (contextGb == null) {
            return;
        }
        Czi = (WindowManager) contextGb.getSystemService("window");
        if (ax() || z) {
            DisplayMetrics displayMetrics = contextGb.getResources().getDisplayMetrics();
            gb = displayMetrics.density;
            pFY = displayMetrics.densityDpi;
            ax = displayMetrics.scaledDensity;
            gq = displayMetrics.widthPixels;
            jK = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.orientation == 1) {
            int i = gq;
            int i2 = jK;
            if (i > i2) {
                gq = i2;
                jK = i;
            }
        } else {
            int i3 = gq;
            int i4 = jK;
            if (i3 < i4) {
                gq = i4;
                jK = i3;
            }
        }
        cHk = configuration.smallestScreenWidthDp;
    }

    public static boolean gq(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static float id(Context context) {
        gb(context);
        return ax;
    }

    public static void jK(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.Lb.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    Lb.gb(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }

    public static int[] pFY(Context context) {
        if (context == null) {
            return null;
        }
        if (Czi == null) {
            Czi = (WindowManager) com.bytedance.sdk.openadsdk.core.ZMn.gb().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = Czi;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i = point.x;
                i2 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static boolean pn(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int ax(Context context) {
        gb(context);
        return gq;
    }

    public static boolean gq(Activity activity) {
        DisplayCutout displayCutout;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    displayCutout = rootWindowInsets.getDisplayCutout();
                    Db = false;
                } else {
                    displayCutout = null;
                }
                if (displayCutout != null) {
                    return true;
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e.getMessage());
            }
        }
        return false;
    }

    @Nullable
    public static int[] ax(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static void cHk(View view) {
        if (view == null) {
            return;
        }
        gb(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.Lb.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static boolean ax(Activity activity) {
        if (Is == null) {
            synchronized (Rct) {
                try {
                    if (Is == null) {
                        String strGb = com.bytedance.sdk.openadsdk.eo.gb.gb("cutout_devices", "");
                        String str = Build.MODEL;
                        if (!TextUtils.isEmpty(strGb) && !TextUtils.isEmpty(str)) {
                            try {
                                JSONArray jSONArray = new JSONArray(strGb);
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    if (str.equals(jSONArray.getString(i))) {
                                        Is = Boolean.TRUE;
                                        return true;
                                    }
                                }
                            } catch (Exception e) {
                                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e.getMessage());
                            }
                        }
                        Is = Boolean.valueOf(gq(activity) || gb("ro.miui.notch", activity) == 1 || pn(activity) || fw(activity) || kf(activity) || YM(activity) || ZMn(activity));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is.booleanValue();
    }

    public static float gb(Context context, float f) {
        gb(context);
        return f * id(context);
    }

    public static int[] pFY(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static float gb(Context context, float f, boolean z) {
        gb(context);
        return (f * Ofk(context)) + (z ? 0.5f : 0.0f);
    }

    public static void pFY(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    @Nullable
    public static int[] gb(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static boolean pFY() {
        return Db && Build.VERSION.SDK_INT >= 28;
    }

    private static Bitmap pFY(com.bytedance.sdk.component.id.cHk chk) {
        if (chk == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(chk.getWidth(), chk.getHeight(), Bitmap.Config.RGB_565);
            chk.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void gb(View view, int i) {
        if (view == null || view.getVisibility() == i || !gb(i)) {
            return;
        }
        view.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax(final com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, String str2, final Bitmap bitmap, final String str3, final long j) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, str, str2, new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.utils.Lb.4
                        @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
                        public JSONObject gb() {
                            try {
                                int iGb = Lb.gb(bitmap);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("url", str3);
                                long j2 = j;
                                if (j2 != -1) {
                                    jSONObject.put("page_id", j2);
                                }
                                jSONObject.put("render_type", "h5");
                                jSONObject.put("render_type_2", 0);
                                jSONObject.put("is_blank", iGb == 100 ? 1 : 0);
                                jSONObject.put("is_playable", com.bytedance.sdk.openadsdk.core.model.ixo.pFY(bwt) ? 1 : 0);
                                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().gb(bwt) ? 1 : 0);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                    return jSONObject2;
                                } catch (JSONException unused) {
                                    return jSONObject2;
                                }
                            } catch (JSONException unused2) {
                                return null;
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    public static void gb(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void gb(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        gb(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    private static ArrayList<Integer> pFY(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = iArr[i2];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i3) >> 16, (65280 & i3) >> 8, i3 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void gb(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void pFY(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.Lb.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    private static Bitmap gb(WebView webView) {
        Bitmap bitmapCreateBitmap = null;
        try {
            Picture pictureCapturePicture = webView.capturePicture();
            bitmapCreateBitmap = Bitmap.createBitmap(pictureCapturePicture.getWidth(), pictureCapturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            pictureCapturePicture.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("UIUtils", th.getMessage());
            return bitmapCreateBitmap;
        }
    }

    public static float gb() {
        float f = LQ;
        if (f > 0.0f) {
            return f;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.ZMn.gb().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        LQ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void gb(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e.getMessage());
        }
    }

    public static int gb(String str, Activity activity) {
        if (rpe.jK()) {
            try {
                Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
                return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), 0)).intValue();
            } catch (ClassNotFoundException e) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e.getMessage());
            } catch (IllegalAccessException e2) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e2.getMessage());
            } catch (IllegalArgumentException e3) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e3.getMessage());
            } catch (NoSuchMethodException e4) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e4.getMessage());
            } catch (InvocationTargetException e5) {
                com.bytedance.sdk.component.utils.CJb.ax("UIUtils", e5.getMessage());
            }
        }
        return 0;
    }

    public static void gb(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.CJb.ax("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void gb(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.CJb.ax("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void gb(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
    }

    public static void gb(TextView textView, com.bytedance.sdk.openadsdk.core.widget.YM ym, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        gb(textView, ym, bwt, 14);
    }

    public static void gb(TextView textView, com.bytedance.sdk.openadsdk.core.widget.YM ym, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i) {
        gb(textView, ym, (bwt == null || bwt.pqc() == null) ? -1.0d : bwt.pqc().gq(), i);
    }

    public static void gb(TextView textView, com.bytedance.sdk.openadsdk.core.widget.YM ym, double d, int i) {
        if (d == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            ym.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d)));
            }
            gb(ym, d, i);
        }
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.widget.YM ym, double d, int i) {
        if (d < 0.0d) {
            ym.setVisibility(8);
        } else {
            ym.setVisibility(0);
            ym.gb(d, i);
        }
    }

    public static Bitmap gb(com.bytedance.sdk.component.id.cHk chk) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        WebView webView = chk.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap bitmapPFY = pFY(chk);
        if (bitmapPFY == null) {
            bitmapPFY = gb(webView);
        }
        webView.setLayerType(layerType, null);
        if (bitmapPFY == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.gq.gb(bitmapPFY, bitmapPFY.getWidth() / 6, bitmapPFY.getHeight() / 6);
    }

    public static void gb(final com.bytedance.sdk.openadsdk.core.model.bwT bwt, final String str, final String str2, final Bitmap bitmap, final String str3, final long j) {
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.Lb.3
            @Override // java.lang.Runnable
            public void run() {
                Lb.ax(bwt, str, str2, bitmap, str3, j);
            }
        }, 10);
    }

    public static int gb(Bitmap bitmap) {
        try {
            ArrayList<Integer> arrayListPFY = pFY(bitmap);
            if (arrayListPFY == null) {
                return -1;
            }
            HashMap map = new HashMap();
            for (Integer num : arrayListPFY) {
                if (map.containsKey(num)) {
                    Integer numValueOf = Integer.valueOf(((Integer) map.get(num)).intValue() + 1);
                    map.remove(num);
                    map.put(num, numValueOf);
                } else {
                    map.put(num, 1);
                }
            }
            int iIntValue = 0;
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (i < iIntValue2) {
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    i = iIntValue2;
                }
            }
            if (iIntValue == 0) {
                return -1;
            }
            return (int) ((i / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean gb(float f, float f2, Context context) {
        if (f != -1.0f && f2 != -1.0f) {
            if (Ofk == null) {
                Ofk = ViewConfiguration.get(context);
            }
            if (id == -1) {
                id = Ofk.getScaledTouchSlop();
            }
            if (f - f2 > id) {
                return true;
            }
        }
        return false;
    }

    public static void gb(boolean z) {
        Is = Boolean.valueOf(z);
    }
}
