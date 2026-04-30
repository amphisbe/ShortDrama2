package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.Lb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class vA {
    private static int ax(View view, int i) {
        if (i == 3) {
            return Lb.jK(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    private static boolean gb(View view, int i) {
        float fGb = gb(view);
        return fGb > 0.0f && fGb >= ((float) i) / 100.0f;
    }

    private static boolean pFY(View view) {
        return view != null && view.isShown();
    }

    public static float gb(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable unused) {
            }
        }
        return -1.0f;
    }

    private static int pFY(View view, int i) {
        if (i == 3) {
            return (int) (((double) Lb.ax(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static int pFY(View view, int i, int i2, boolean z) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!pFY(view)) {
            return 1;
        }
        if (gb(view, i2, z)) {
            return !gb(view, i) ? 3 : 0;
        }
        return 6;
    }

    private static boolean gb(View view, int i, boolean z) {
        return (i == 1 && z) ? view.getWidth() > 0 && view.getHeight() > 0 : view.getWidth() >= pFY(view, i) && view.getHeight() >= ax(view, i);
    }

    public static boolean gb(View view, int i, int i2, boolean z) {
        if (i2 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof com.bytedance.sdk.openadsdk.core.id.CJb) || (view instanceof com.bytedance.sdk.openadsdk.core.ax.gq)) {
                        break;
                    }
                    view = (View) view.getParent();
                } catch (Throwable unused) {
                }
            }
            if (z) {
                i = 0;
            }
        }
        return pFY(view, i, i2, z) == 0;
    }
}
