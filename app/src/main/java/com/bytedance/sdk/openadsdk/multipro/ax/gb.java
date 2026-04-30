package com.bytedance.sdk.openadsdk.multipro.ax;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.cHk.gb.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.multipro.gq;
import com.tapjoy.TJAdUnitConstants;
import java.util.Objects;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gb implements com.bytedance.sdk.openadsdk.multipro.gb {
    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    private static String jK() {
        return gq.pFY + "/t_frequent/";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public static String ax() {
        if (ZMn.gb() == null) {
            return null;
        }
        try {
            cHk chkGq = gq();
            if (chkGq != null) {
                return chkGq.gb(Uri.parse(jK() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static cHk gq() {
        try {
            if (ZMn.gb() != null) {
                return com.bytedance.sdk.openadsdk.multipro.gb.gb.gb(ZMn.gb());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean pFY() {
        if (ZMn.gb() == null) {
            return false;
        }
        try {
            cHk chkGq = gq();
            if (chkGq != null) {
                return "true".equals(chkGq.gb(Uri.parse(jK() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Cursor gb(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Uri gb(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    public static boolean gb(String str) {
        if (ZMn.gb() == null) {
            return false;
        }
        try {
            cHk chkGq = gq();
            if (chkGq != null) {
                return "true".equals(chkGq.gb(Uri.parse(jK() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    @NonNull
    public String gb() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public String gb(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Czi.gb.gb().gb(uri.getQueryParameter("rit")) ? "true" : TJAdUnitConstants.String.FALSE;
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Czi.gb.gb().pFY() ? "true" : TJAdUnitConstants.String.FALSE;
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.Czi.gb.gb().ax();
        }
        return null;
    }
}
