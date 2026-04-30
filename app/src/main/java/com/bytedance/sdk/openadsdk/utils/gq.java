package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class gq {
    public static void gb(ViewGroup viewGroup, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (viewGroup == null || bwt == null || TextUtils.isEmpty(bwt.Wm())) {
            return;
        }
        try {
            int i = YM.cTe;
            if (viewGroup.getTag(i) != null) {
                return;
            }
            viewGroup.setTag(i, Integer.valueOf(i));
            Drawable drawableGb = gb(viewGroup.getResources(), bwt);
            if (drawableGb == null) {
                return;
            }
            viewGroup.setForeground(drawableGb);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("add overlay fail", th.getMessage());
        }
    }

    public static class gb implements View.OnLayoutChangeListener {
        private int ax;
        private final Drawable gb;
        private int pFY;

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            int i10 = i4 - i2;
            if (i9 == this.pFY && i10 == this.ax) {
                return;
            }
            this.pFY = i9;
            this.ax = i10;
            this.gb.setBounds(0, 0, i9, i10);
        }

        public gb(Drawable drawable) {
            this.gb = drawable;
        }
    }

    public static void gb(Activity activity, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (activity == null || bwt == null || TextUtils.isEmpty(bwt.Wm())) {
            return;
        }
        try {
            View decorView = activity.getWindow().getDecorView();
            int i = YM.cTe;
            if (decorView.getTag(i) != null) {
                return;
            }
            activity.getWindow().getDecorView().setTag(i, Integer.valueOf(i));
            Drawable drawableGb = gb(activity.getResources(), bwt);
            if (drawableGb == null) {
                return;
            }
            activity.getWindow().getDecorView().setForeground(drawableGb);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.CJb.ax("add overlay fail", th.getMessage());
        }
    }

    @Nullable
    private static Drawable gb(Resources resources, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        try {
            String strWm = bwt.Wm();
            if (TextUtils.isEmpty(strWm)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(strWm, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
