package com.lxj.xpopup.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.provider.Settings;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BubbleAttachPopupView;
import com.lxj.xpopup.core.PositionPopupView;
import com.lxj.xpopup.impl.FullScreenPopupView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import p131iI1II.iILLL1;

/* JADX INFO: renamed from: com.lxj.xpopup.util.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static int f27738IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static int f27739ILil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f27737I1I = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char[] f8257IL = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: com.lxj.xpopup.util.l丨Li1LL$IL1Iii */
    public static class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ BasePopupView f8258ill;

        public IL1Iii(BasePopupView basePopupView) {
            this.f8258ill = basePopupView;
        }

        @Override // java.lang.Runnable
        public void run() {
            lLi1LL.m73901(lLi1LL.f27739ILil, this.f8258ill);
        }
    }

    /* JADX INFO: renamed from: com.lxj.xpopup.util.l丨Li1LL$ILil */
    public static class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Context f8259ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Object f8260;

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }

        public ILil(iILLL1 iilll1, Context context, Object obj) {
            this.f8259ill = context;
            this.f8260 = obj;
        }
    }

    public static boolean I11L(Window window) {
        ViewGroup viewGroup;
        boolean z;
        if (window == null || (viewGroup = (ViewGroup) window.getDecorView()) == null) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            int id = childAt.getId();
            if (id != -1) {
                try {
                    if ("navigationBarBackground".equals(window.getContext().getResources().getResourceEntryName(id)) && childAt.getVisibility() == 0) {
                        z = true;
                        break;
                    }
                } catch (Resources.NotFoundException unused) {
                    z = false;
                }
            }
        }
        z = false;
        if (!z) {
            return z;
        }
        if (com.lxj.xpopup.util.IL1Iii.m7352il() && Build.VERSION.SDK_INT < 29) {
            try {
                return Settings.Global.getInt(window.getContext().getContentResolver(), "navigationbar_hide_bar_enabled") == 0;
            } catch (Exception unused2) {
            }
        }
        return (viewGroup.getSystemUiVisibility() & 2) == 0;
    }

    public static void LL1IL(EditText editText, int i) {
    }

    public static int Lil(Window window) {
        View decorView;
        if (window == null || (decorView = window.getDecorView()) == null) {
            return 0;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iAbs = Math.abs(decorView.getBottom() - rect.bottom);
        if (iAbs > LlLI1(window)) {
            return iAbs - f27738IL1Iii;
        }
        f27738IL1Iii = iAbs;
        return 0;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m7376Ll1(ArrayList arrayList, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof EditText) && childAt.getVisibility() == 0) {
                arrayList.add((EditText) childAt);
            } else if (childAt instanceof ViewGroup) {
                m7376Ll1(arrayList, (ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static Bitmap m7378LlLLL(Context context, Bitmap bitmap, float f, boolean z) throws Throwable {
        RenderScript renderScriptCreate;
        if (!z) {
            bitmap = bitmap.copy(bitmap.getConfig(), true);
        }
        try {
            renderScriptCreate = RenderScript.create(context);
            try {
                renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.setRadius(f);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                allocationCreateTyped.copyTo(bitmap);
                renderScriptCreate.destroy();
                return bitmap;
            } catch (Throwable th) {
                th = th;
                if (renderScriptCreate != null) {
                    renderScriptCreate.destroy();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            renderScriptCreate = null;
        }
    }

    public static boolean iIlLiL(View view) {
        Object objInvoke;
        Field declaredField;
        try {
            Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getListenerInfo", null);
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            objInvoke = declaredMethod.invoke(view, null);
            declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnKeyListener");
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
        } catch (Exception unused) {
        }
        return declaredField.get(objInvoke) != null;
    }

    public static boolean I11li1(float f, float f2, Rect rect) {
        return f >= ((float) rect.left) && f <= ((float) rect.right) && f2 >= ((float) rect.top) && f2 <= ((float) rect.bottom);
    }

    public static /* synthetic */ void IL1Iii(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m7372ILl(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }

    public static void Ilil(final ViewGroup viewGroup, final int i, final int i2, final int i3, final int i4, final Runnable runnable) {
        viewGroup.post(new Runnable() { // from class: com.lxj.xpopup.util.I1I
            @Override // java.lang.Runnable
            public final void run() {
                lLi1LL.ILil(viewGroup, i, i3, i2, i4, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static Drawable m7374IiL(int i, float f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public static void m7375L111(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Drawable m7377L11I(int i, float f, float f2, float f3, float f4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadii(new float[]{f, f, f2, f2, f3, f3, f4, f4});
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static BitmapDrawable m7379iILLL1(Context context, int i, int i2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, ILL(context, 1.5f), Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(i2);
        canvas.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setGravity(80);
        return bitmapDrawable;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m7380lIiI(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.y;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static int m7382lIlii(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.x;
    }

    public static void llliI(BasePopupView basePopupView) {
        if ((basePopupView instanceof PositionPopupView) || (basePopupView instanceof AttachPopupView) || (basePopupView instanceof BubbleAttachPopupView)) {
            return;
        }
        if ((basePopupView instanceof FullScreenPopupView) && basePopupView.getPopupContentView().hasTransientState()) {
            return;
        }
        basePopupView.getPopupContentView().animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(100L).start();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static int m7383llL1ii(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return point.y;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static Activity m7384lLi1LL(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static StateListDrawable m7385il(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m7386lL(Context context) {
        return TextUtils.getLayoutDirectionFromLocale(Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale) == 1;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static void m7387l(int i, BasePopupView basePopupView) {
        f27739ILil = i;
        basePopupView.post(new IL1Iii(basePopupView));
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public static Bitmap m7388(View view, int i, int i2) {
        Bitmap bitmapCreateBitmap;
        if (view == null) {
            return null;
        }
        boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
        boolean zWillNotCacheDrawing = view.willNotCacheDrawing();
        view.setDrawingCacheEnabled(true);
        view.setWillNotCacheDrawing(false);
        Bitmap drawingCache = view.getDrawingCache();
        if (drawingCache == null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            Bitmap drawingCache2 = view.getDrawingCache();
            if (drawingCache2 != null) {
                int width = drawingCache2.getWidth();
                if (i <= 0) {
                    i = drawingCache2.getHeight();
                }
                bitmapCreateBitmap = Bitmap.createBitmap(drawingCache2, 0, 0, width, i);
            } else {
                int measuredWidth = view.getMeasuredWidth();
                if (i <= 0) {
                    i = view.getMeasuredHeight();
                }
                bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, i, Bitmap.Config.ARGB_8888);
                view.draw(new Canvas(bitmapCreateBitmap));
            }
        } else {
            int width2 = drawingCache.getWidth();
            if (i <= 0) {
                i = drawingCache.getHeight();
            }
            bitmapCreateBitmap = Bitmap.createBitmap(drawingCache, 0, 0, width2, i);
        }
        view.destroyDrawingCache();
        view.setWillNotCacheDrawing(zWillNotCacheDrawing);
        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, view.getMeasuredWidth() / i2, view.getMeasuredHeight() / i2, true);
        if (!bitmapCreateBitmap.isRecycled() && bitmapCreateBitmap != bitmapCreateScaledBitmap) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public static void m7389LLlI1(View view, int i, int i2) {
        if (i > 0 || i2 > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i > 0) {
                layoutParams.width = i;
            }
            if (i2 > 0) {
                layoutParams.height = i2;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b0  */
    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m73901(int r7, com.lxj.xpopup.core.BasePopupView r8) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lxj.xpopup.util.lLi1LL.m73901(int, com.lxj.xpopup.core.BasePopupView):void");
    }

    public static int ILL(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static /* synthetic */ void ILil(ViewGroup viewGroup, int i, int i2, int i3, int i4, final Runnable runnable) {
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
        int measuredWidth = viewGroup.getMeasuredWidth();
        if (i > 0) {
            if (measuredWidth > i) {
                layoutParams.width = Math.min(measuredWidth, i);
            }
            if (layoutParams2.width == -1) {
                int iMin = Math.min(measuredWidth, i);
                layoutParams2.width = iMin;
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    layoutParams2.width = (iMin - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                }
            }
            if (i2 > 0) {
                layoutParams.width = Math.min(i2, i);
                layoutParams2.width = Math.min(i2, i);
            }
        } else if (i2 > 0) {
            layoutParams.width = i2;
            layoutParams2.width = i2;
        }
        if (i3 > 0) {
            int measuredHeight = viewGroup.getMeasuredHeight();
            if (measuredHeight > i3) {
                layoutParams.height = Math.min(measuredHeight, i3);
            }
            if (i4 > 0) {
                layoutParams.height = Math.min(i4, i3);
                layoutParams2.height = Math.min(i4, i3);
            }
        } else if (i4 > 0) {
            layoutParams.height = i4;
            layoutParams2.height = i4;
        }
        childAt.setLayoutParams(layoutParams2);
        viewGroup.setLayoutParams(layoutParams);
        viewGroup.post(new Runnable() { // from class: com.lxj.xpopup.util.I丨L
            @Override // java.lang.Runnable
            public final void run() {
                lLi1LL.IL1Iii(runnable);
            }
        });
    }

    public static int LlLI1(Window window) {
        if (!I11L(window)) {
            return 0;
        }
        if (window != null) {
            View viewFindViewById = window.findViewById(R.id.navigationBarBackground);
            if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                return 0;
            }
            return viewFindViewById.getHeight();
        }
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier == 0) {
            return 0;
        }
        return system.getDimensionPixelSize(identifier);
    }

    public static int iIi1(Window window) {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static void m7381lIII(Context context, iILLL1 iilll1, Object obj) {
        Executors.newSingleThreadExecutor().execute(new ILil(iilll1, context, obj));
    }
}
