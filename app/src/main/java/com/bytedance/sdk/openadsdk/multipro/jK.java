package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK implements gb {
    private static final List<gb> ax;
    private static volatile jK gb;
    private static WeakReference<Context> pFY;

    private boolean ax(Uri uri) {
        return true;
    }

    public static jK gb(Context context) {
        if (context != null) {
            pFY = new WeakReference<>(context.getApplicationContext());
        }
        if (gb == null) {
            synchronized (jK.class) {
                try {
                    if (gb == null) {
                        gb = new jK();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private gb pFY(Uri uri) {
        if (uri == null || !ax(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (gb gbVar : ax) {
            if (str.equals(gbVar.gb())) {
                return gbVar;
            }
        }
        return null;
    }

    static {
        List<gb> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        ax = listSynchronizedList;
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.gq.ax());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.gb.pFY());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.ax.gb());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.gq.gb.jK(new com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY()));
        Iterator<gb> it = listSynchronizedList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private jK() {
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    @NonNull
    public String gb() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Cursor gb(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        try {
            gb gbVarPFY = pFY(uri);
            if (gbVarPFY != null) {
                return gbVarPFY.gb(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public String gb(@NonNull Uri uri) {
        try {
            gb gbVarPFY = pFY(uri);
            if (gbVarPFY != null) {
                return gbVarPFY.gb(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Uri gb(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        try {
            gb gbVarPFY = pFY(uri);
            if (gbVarPFY != null) {
                return gbVarPFY.gb(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        try {
            gb gbVarPFY = pFY(uri);
            if (gbVarPFY != null) {
                return gbVarPFY.gb(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        try {
            gb gbVarPFY = pFY(uri);
            if (gbVarPFY != null) {
                return gbVarPFY.gb(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
