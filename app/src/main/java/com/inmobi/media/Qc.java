package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Qc extends V1 {
    public final WeakReference b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qc(View adView, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        Intrinsics.checkNotNullParameter(adView, "adView");
        Intrinsics.checkNotNullParameter(adQualityConfig, "adQualityConfig");
        this.b = new WeakReference(adView);
    }

    @Override // com.inmobi.media.InterfaceC2349p0
    public final Object a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        View adView = (View) this.b.get();
        if (adView != null) {
            Intrinsics.checkNotNullParameter(adView, "adView");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(adView.getMeasuredWidth(), adView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable background = adView.getBackground();
            if (background != null) {
                background.draw(canvas);
            } else {
                canvas.drawColor(-1);
            }
            adView.draw(canvas);
            if (bitmapCreateBitmap != null) {
                String message = "success - time taken - " + (System.currentTimeMillis() - jCurrentTimeMillis);
                Intrinsics.checkNotNullParameter("ScreenShotProcess", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter(message, "message");
                return a(bitmapCreateBitmap);
            }
            return null;
        }
        Intrinsics.checkNotNullParameter("ScreenShotProcess", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter("view reference lost. aborting...", "message");
        String message2 = "fail - time taken - " + (System.currentTimeMillis() - jCurrentTimeMillis);
        Intrinsics.checkNotNullParameter("ScreenShotProcess", ViewHierarchyConstants.TAG_KEY);
        Intrinsics.checkNotNullParameter(message2, "message");
        return null;
    }
}
