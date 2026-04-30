package com.bytedance.sdk.openadsdk.gq.gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class jK implements com.bytedance.sdk.openadsdk.multipro.gb {
    private final com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY gb;

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public String gb() {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.ax();
        }
        return null;
    }

    public jK(com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy) {
        this.gb = pfy;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public String gb(Uri uri) {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Cursor gb(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public Uri gb(Uri uri, ContentValues contentValues) {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(Uri uri, String str, String[] strArr) {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.gb
    public int gb(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        com.bytedance.sdk.component.cHk.gb.pFY.pFY.pFY pfy = this.gb;
        if (pfy != null) {
            return pfy.gb(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
