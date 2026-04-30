package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.core.content.ContextCompat;
import com.inmobi.ads.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2271k2 implements Application.ActivityLifecycleCallbacks {
    public final String a;
    public final C2239i2 b;
    public final R6 c;
    public final String d;
    public final C2447v3 e;
    public final Context f;
    public final C2463w3 g;
    public boolean h;
    public final WeakReference i;
    public final WeakReference j;

    public final void a() {
        String strA;
        C2447v3 c2447v3 = this.e;
        Context context = this.f;
        if (c2447v3.a != null || context == null || (strA = AbstractC2479x3.a(context)) == null) {
            return;
        }
        C2415t3 c2415t3 = new C2415t3(c2447v3);
        c2447v3.b = c2415t3;
        CustomTabsClient.bindCustomTabsService(context, strA, c2415t3);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public C2271k2(String urlToLoad, C2239i2 c2239i2, Context context, InterfaceC2175e2 interfaceC2175e2, InterfaceC2503yb redirectionValidator, R6 r6, String api) {
        Intrinsics.checkNotNullParameter(urlToLoad, "urlToLoad");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redirectionValidator, "redirectionValidator");
        Intrinsics.checkNotNullParameter(api, "api");
        this.a = urlToLoad;
        this.b = c2239i2;
        this.c = r6;
        this.d = api;
        C2447v3 c2447v3 = new C2447v3();
        this.e = c2447v3;
        this.g = new C2463w3(interfaceC2175e2, r6);
        this.i = new WeakReference(interfaceC2175e2);
        this.j = new WeakReference(redirectionValidator);
        Intrinsics.checkNotNullParameter(this, "connectionCallback");
        c2447v3.c = this;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.f = applicationContext;
        Uc.a(context, this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2447v3 c2447v3 = this.e;
        Context context = this.f;
        c2447v3.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C2415t3 c2415t3 = c2447v3.b;
        if (c2415t3 != null) {
            context.unbindService(c2415t3);
            c2447v3.a = null;
        }
        c2447v3.b = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    public final void a(Uri uri) {
        CustomTabsIntent.Builder builder;
        CustomTabsSession customTabsSessionNewSession;
        C2239i2 c2239i2 = this.b;
        if (c2239i2 != null) {
            try {
                builder = a(c2239i2);
            } catch (Error unused) {
                C2447v3 c2447v3 = this.e;
                CustomTabsSession customTabsSession = c2447v3.d;
                if (customTabsSession == null) {
                    CustomTabsClient customTabsClient = c2447v3.a;
                    customTabsSessionNewSession = customTabsClient != null ? customTabsClient.newSession(new C2431u3(c2447v3)) : null;
                    c2447v3.d = customTabsSessionNewSession;
                    customTabsSession = customTabsSessionNewSession;
                }
                builder = new CustomTabsIntent.Builder(customTabsSession);
                builder.setUrlBarHidingEnabled(true);
            }
        } else {
            C2447v3 c2447v32 = this.e;
            CustomTabsSession customTabsSession2 = c2447v32.d;
            if (customTabsSession2 == null) {
                CustomTabsClient customTabsClient2 = c2447v32.a;
                customTabsSessionNewSession = customTabsClient2 != null ? customTabsClient2.newSession(new C2431u3(c2447v32)) : null;
                c2447v32.d = customTabsSessionNewSession;
                customTabsSession2 = customTabsSessionNewSession;
            }
            builder = new CustomTabsIntent.Builder(customTabsSession2);
            builder.setUrlBarHidingEnabled(true);
        }
        Context context = this.f;
        CustomTabsIntent customTabsIntentBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "build(...)");
        AbstractC2399s3.a(context, customTabsIntentBuild, uri, (InterfaceC2175e2) this.i.get(), this.c, (InterfaceC2503yb) this.j.get(), this.d);
    }

    public final CustomTabsIntent.Builder a(C2239i2 c2239i2) {
        Bitmap bitmap;
        C2447v3 c2447v3 = this.e;
        CustomTabsSession customTabsSessionNewSession = c2447v3.d;
        if (customTabsSessionNewSession == null) {
            CustomTabsClient customTabsClient = c2447v3.a;
            customTabsSessionNewSession = customTabsClient != null ? customTabsClient.newSession(new C2431u3(c2447v3)) : null;
            c2447v3.d = customTabsSessionNewSession;
        }
        CustomTabsIntent.Builder closeButtonPosition = new CustomTabsIntent.Builder(customTabsSessionNewSession).setCloseButtonPosition(2);
        Intrinsics.checkNotNullExpressionValue(closeButtonPosition, "setCloseButtonPosition(...)");
        try {
            closeButtonPosition.setShareState(2);
            closeButtonPosition.setShowTitle(false);
            closeButtonPosition.setDownloadButtonEnabled(false);
            closeButtonPosition.setBookmarksButtonEnabled(false);
        } catch (Error unused) {
        }
        if (c2239i2.b) {
            Context context = this.f;
            int i = R.drawable.im_close_transparent;
            Intrinsics.checkNotNullParameter(context, "<this>");
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable != null ? drawable.getIntrinsicWidth() : 24, drawable != null ? drawable.getIntrinsicHeight() : 24, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (drawable != null) {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                bitmap = bitmapCreateBitmap;
            }
            closeButtonPosition.setCloseButtonIcon(bitmap);
        }
        V3 v3H = U3.h();
        EnumC2359pa enumC2359paA = AbstractC2375qa.a(U3.g());
        if (enumC2359paA != EnumC2359pa.b && enumC2359paA != EnumC2359pa.d) {
            closeButtonPosition.setInitialActivityHeightPx((int) (((int) (v3H.b * c2239i2.a)) * v3H.c), 2);
        } else {
            int i2 = (int) (v3H.a * c2239i2.a);
            closeButtonPosition.setInitialActivityWidthPx((int) (i2 * v3H.c));
            closeButtonPosition.setActivitySideSheetBreakpointDp(i2);
        }
        closeButtonPosition.setUrlBarHidingEnabled(true);
        return closeButtonPosition;
    }
}
