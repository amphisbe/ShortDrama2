package com.bytedance.sdk.openadsdk.multipro.aidl.gb;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.cHk.gb.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.settings.id;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends cHk.gb {
    private static volatile cHk gb;

    @Override // com.bytedance.sdk.component.cHk.gb.cHk
    public Map gb(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!id.gb()) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(com.bytedance.sdk.openadsdk.multipro.jK.gb(ZMn.gb()).gb(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static cHk pFY() {
        if (gb == null) {
            synchronized (cHk.class) {
                try {
                    if (gb == null) {
                        gb = new cHk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk
    public String gb(Uri uri) {
        if (id.gb()) {
            return com.bytedance.sdk.openadsdk.multipro.jK.gb(ZMn.gb()).gb(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk
    public String gb(Uri uri, ContentValues contentValues) {
        Uri uriGb;
        if (id.gb() && (uriGb = com.bytedance.sdk.openadsdk.multipro.jK.gb(ZMn.gb()).gb(uri, contentValues)) != null) {
            return uriGb.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk
    public int gb(Uri uri, String str, String[] strArr) {
        if (id.gb()) {
            return com.bytedance.sdk.openadsdk.multipro.jK.gb(ZMn.gb()).gb(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.cHk.gb.cHk
    public int gb(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (id.gb()) {
            return com.bytedance.sdk.openadsdk.multipro.jK.gb(ZMn.gb()).gb(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
