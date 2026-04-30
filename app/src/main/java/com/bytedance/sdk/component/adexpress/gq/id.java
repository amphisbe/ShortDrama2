package com.bytedance.sdk.component.adexpress.gq;

import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class id {

    public enum gb {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");

        private String jK;

        public String gb() {
            return this.jK;
        }

        gb(String str) {
            this.jK = str;
        }
    }

    public static gb gb(String str) {
        gb gbVar = gb.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        return gb.CSS;
                    }
                    if (path.endsWith(".js")) {
                        return gb.JS;
                    }
                    if (!path.endsWith(BrandSafetyUtils.a) && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        return gb.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return gbVar;
    }

    public static boolean pFY(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
