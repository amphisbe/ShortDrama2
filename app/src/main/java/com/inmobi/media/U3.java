package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.inmobi.media.U3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class U3 {
    public static String c;
    public static JSONObject f;
    public static Integer g;
    public static Float h;
    public static final V3 a = new V3(0, 2.0f, 0);
    public static final T3 b = new T3(0, 0);
    public static float d = -1.0f;
    public static boolean e = true;
    public static final boolean i = L3.a.F();

    public static String a() {
        Display displayA;
        Context contextD = Uc.d();
        if (contextD == null || (displayA = a(contextD)) == null) {
            return "0x0";
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append('x');
        sb.append(i3);
        return sb.toString();
    }

    public static float b() {
        Display displayA;
        if (d == -1.0f) {
            Context contextD = Uc.d();
            if (contextD == null || (displayA = a(contextD)) == null) {
                return 2.0f;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayA.getMetrics(displayMetrics);
            float f2 = displayMetrics.density;
            if (f2 == 0.0f) {
                return 2.0f;
            }
            d = f2;
        }
        return d;
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        try {
            map.put("d-device-screen-density", String.valueOf(b()));
            V3 v3D = d();
            StringBuilder sb = new StringBuilder();
            sb.append(v3D.a);
            sb.append('X');
            sb.append(v3D.b);
            map.put("d-device-screen-size", sb.toString());
            map.put("d-density-dependent-screen-size", a());
            map.put("d-orientation", String.valueOf((int) g()));
            Float f2 = h;
            map.put("d-textsize", String.valueOf(f2 != null ? f2.floatValue() : 37.0f));
            return map;
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("U3", "TAG");
            return map;
        }
    }

    public static String e() {
        String string = null;
        if (e) {
            return null;
        }
        String str = c;
        if (str != null) {
            return str;
        }
        Context contextD = Uc.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = C6.b;
            C6 c6A = B6.a(contextD, "display_info_store");
            Intrinsics.checkNotNullParameter("gesture_margin", "key");
            string = c6A.a.getString("gesture_margin", null);
        }
        c = string;
        return string;
    }

    public static V3 d() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return a;
        }
        Display displayA = a(contextD);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new V3((int) (displayMetrics.widthPixels / f2), f2, (int) (displayMetrics.heightPixels / f2));
    }

    public static Integer f() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return null;
        }
        int i2 = Settings.Secure.getInt(contextD.getContentResolver(), "navigation_mode", -1);
        if (i2 != 0 && i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            return 1;
        }
        return 0;
    }

    public static byte g() {
        Display displayA;
        int rotation;
        Context contextD = Uc.d();
        if (contextD == null || (displayA = a(contextD)) == null || (rotation = displayA.getRotation()) == 0) {
            return (byte) 1;
        }
        if (rotation == 1) {
            return (byte) 3;
        }
        if (rotation == 2) {
            return (byte) 2;
        }
        if (rotation != 3) {
            Intrinsics.checkNotNullExpressionValue("U3", "TAG");
            return (byte) 1;
        }
        return (byte) 4;
    }

    public static V3 h() {
        Context contextD = Uc.d();
        if (contextD == null) {
            return a;
        }
        Display displayA = a(contextD);
        if (displayA == null) {
            return a;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayA.getRealMetrics(displayMetrics);
        float f2 = displayMetrics.density;
        return new V3((int) (displayMetrics.widthPixels / f2), f2, (int) (displayMetrics.heightPixels / f2));
    }

    public static final void b(Context context) {
        Window window;
        WindowInsets rootWindowInsets;
        if (e || !(context instanceof Activity) || (window = ((Activity) context).getWindow()) == null || (rootWindowInsets = window.getDecorView().getRootWindowInsets()) == null) {
            return;
        }
        a(rootWindowInsets, context);
    }

    public static void a(final WindowInsets insets, final Context context) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (e) {
            return;
        }
        Uc.a(new Runnable() { // from class: i丨l.llIl
            @Override // java.lang.Runnable
            public final void run() {
                U3.b(insets, context);
            }
        });
    }

    public static Display a(Context context) {
        if (L3.a.E()) {
            Object systemService = context.getSystemService("display");
            DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
            if (displayManager != null) {
                return displayManager.getDisplay(0);
            }
        } else {
            Object systemService2 = context.getSystemService("window");
            WindowManager windowManager = systemService2 instanceof WindowManager ? (WindowManager) systemService2 : null;
            if (windowManager != null) {
                return windowManager.getDefaultDisplay();
            }
        }
        return null;
    }

    public static final void b(WindowInsets insets, Context context) {
        Intrinsics.checkNotNullParameter(insets, "$insets");
        try {
            String string = insets.getSystemGestureInsets().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String[] strArr = (String[]) new Regex("Insets").split(string, 0).toArray(new String[0]);
            StringBuffer stringBuffer = new StringBuffer();
            if (strArr.length > 1) {
                String[] strArr2 = (String[]) new Regex(",").split(new Regex("[^0-9,=a-zA-Z]*").replace(strArr[1], ""), 0).toArray(new String[0]);
                stringBuffer.append("{");
                int length = strArr2.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String[] strArr3 = (String[]) new Regex(com.safedk.android.analytics.brandsafety.m.ae).split(strArr2[i2], 0).toArray(new String[0]);
                    if (strArr3.length == 2) {
                        stringBuffer.append('\"' + strArr3[0] + '\"');
                        stringBuffer.append(":");
                        stringBuffer.append(B2.b(((float) Integer.parseInt(strArr3[1])) / b()));
                        if (i2 < strArr2.length - 1) {
                            stringBuffer.append(", ");
                        }
                    }
                }
                stringBuffer.append("}");
            }
            if (stringBuffer.length() > 0) {
                c = stringBuffer.toString();
                ConcurrentHashMap concurrentHashMap = C6.b;
                Intrinsics.checkNotNull(context);
                C6.a(B6.a(context, "display_info_store"), "gesture_margin", stringBuffer.toString(), false, 4, (Object) null);
            }
        } catch (Exception unused) {
            Intrinsics.checkNotNullExpressionValue("U3", "TAG");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int a(android.view.WindowInsets r3) {
        /*
            java.lang.String r0 = "insets"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.inmobi.media.L3 r0 = com.inmobi.media.L3.a
            boolean r0 = r0.z()
            if (r0 == 0) goto L5d
            byte r0 = g()
            com.inmobi.media.pa r0 = com.inmobi.media.AbstractC2375qa.a(r0)
            int r1 = androidx.core.view.WindowInsetsCompat.Type.systemGestures()
            android.graphics.Insets r3 = androidx.core.view.L1li1.IL1Iii(r3, r1)
            java.lang.String r1 = "getInsets(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L51
            if (r0 == r1) goto L44
            r2 = 2
            if (r0 == r2) goto L51
            r2 = 3
            if (r0 != r2) goto L3e
            int r0 = androidx.appcompat.widget.lLi1LL.IL1Iii(r3)
            if (r0 != 0) goto L5e
            int r3 = androidx.appcompat.widget.iILLL1.IL1Iii(r3)
            if (r3 != 0) goto L5e
            goto L5d
        L3e:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L44:
            int r0 = androidx.appcompat.widget.I1I.IL1Iii(r3)
            if (r0 != 0) goto L5e
            int r3 = androidx.appcompat.widget.iILLL1.IL1Iii(r3)
            if (r3 != 0) goto L5e
            goto L5d
        L51:
            int r0 = androidx.appcompat.widget.I1I.IL1Iii(r3)
            if (r0 != 0) goto L5e
            int r3 = androidx.appcompat.widget.lLi1LL.IL1Iii(r3)
            if (r3 != 0) goto L5e
        L5d:
            r1 = 0
        L5e:
            java.lang.String r3 = "U3"
            java.lang.String r0 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.U3.a(android.view.WindowInsets):int");
    }

    public static void a(final LinkedHashMap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        final Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        Uc.a(new Runnable() { // from class: i丨l.li丨
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                U3.a(value, contextD);
            }
        });
    }

    public static final void a(Map value, Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(value, "$value");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullExpressionValue("U3", "TAG");
        Objects.toString(value);
        if (f == null) {
            f = new JSONObject();
        }
        Iterator it = value.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            JSONObject jSONObject = f;
            if (jSONObject != null) {
                jSONObject.put(String.valueOf(iIntValue), value.get(Integer.valueOf(iIntValue)));
            }
        }
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6 c6A = B6.a(context, "display_info_store");
        JSONObject jSONObject2 = f;
        C6.a(c6A, "safe_area", jSONObject2 != null ? jSONObject2.toString() : null, false, 4, (Object) null);
    }

    public static void a(final Integer num) {
        final Context contextD = Uc.d();
        if (contextD == null) {
            return;
        }
        Uc.a(new Runnable() { // from class: i丨l.iiLl
            @Override // java.lang.Runnable
            public final void run() {
                U3.a(num, contextD);
            }
        });
    }

    public static final void a(Integer num, Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullExpressionValue("U3", "TAG");
        g = num;
        ConcurrentHashMap concurrentHashMap = C6.b;
        C6.a(B6.a(context, "display_info_store"), "nav_bar_type", num != null ? num.intValue() : -1, false, 4, (Object) null);
    }
}
