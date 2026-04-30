package com.bytedance.sdk.openadsdk.core.Rct.ax;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.media3.common.MimeTypes;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gb {
    public static final Set<String> gb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gb.1
        {
            add("image/jpeg");
            add(MimeTypes.IMAGE_PNG);
            add(MimeTypes.IMAGE_BMP);
            add("image/gif");
            add("image/jpg");
        }
    };
    public static Set<String> pFY = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gb.2
        {
            add("application/x-javascript");
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Rct.ax.gb$gb, reason: collision with other inner class name */
    public enum EnumC0263gb {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    public enum pFY {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    @NonNull
    public static Point gb(Context context, int i, int i2, pFY pfy) {
        if (context == null) {
            context = ZMn.gb();
        }
        Point point = new Point(i, i2);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int iPFY = Lb.pFY(context, i);
        int iPFY2 = Lb.pFY(context, i2);
        if (iPFY > width || iPFY2 > height) {
            Point point2 = new Point();
            if (pFY.HTML_RESOURCE == pfy) {
                point2.x = Math.min(width, iPFY);
                point2.y = Math.min(height, iPFY2);
            } else {
                float f = iPFY;
                float f2 = f / width;
                float f3 = iPFY2;
                float f4 = f3 / height;
                if (f2 >= f4) {
                    point2.x = width;
                    point2.y = (int) (f3 / f2);
                } else {
                    point2.x = (int) (f / f4);
                    point2.y = height;
                }
            }
            int i3 = point2.x;
            if (i3 >= 0 && point2.y >= 0) {
                point2.x = Lb.ax(context, i3);
                point2.y = Lb.ax(context, point2.y);
                return point2;
            }
        }
        return point;
    }
}
