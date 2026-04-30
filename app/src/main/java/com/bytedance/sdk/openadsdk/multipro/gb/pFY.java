package com.bytedance.sdk.openadsdk.multipro.gb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.jK;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY implements com.bytedance.sdk.openadsdk.multipro.gb {
    private static final Object pFY = new Object();
    private Context gb;

    private boolean pFY(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    @NonNull
    public String gb() {
        return "t_db";
    }

    private Context pFY() {
        Context context = this.gb;
        return context == null ? ZMn.gb() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Cursor gb(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        synchronized (pFY) {
            try {
                if (pFY(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str3 = strArrSplit[2];
                    String str4 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str3)) {
                        return null;
                    }
                    return jK.gb(pFY()).gb().gb(str4, strArr, str, strArr2, null, null, str2);
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public String gb(@NonNull Uri uri) {
        synchronized (pFY) {
            try {
                if (pFY(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 5) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[4];
                    if ("ttopensdk.db".equals(str)) {
                        if ("execSQL".equals(str2)) {
                            String queryParameter = uri.getQueryParameter("sql");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                jK.gb(pFY()).gb().gb(Uri.decode(queryParameter));
                            }
                        } else if ("transactionBegin".equals(str2)) {
                            jK.gb(pFY()).gb().pFY();
                        } else if ("transactionSetSuccess".equals(str2)) {
                            jK.gb(pFY()).gb().ax();
                        } else if ("transactionEnd".equals(str2)) {
                            jK.gb(pFY()).gb().gq();
                        }
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Uri gb(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (pFY) {
            try {
                if (pFY(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[3];
                    if ("ttopensdk.db".equals(str)) {
                        jK.gb(pFY()).gb().gb(str2, (String) null, contentValues);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        synchronized (pFY) {
            try {
                if (pFY(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return jK.gb(pFY()).gb().gb(str3, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        synchronized (pFY) {
            try {
                if (pFY(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return jK.gb(pFY()).gb().gb(str3, contentValues, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }
}
