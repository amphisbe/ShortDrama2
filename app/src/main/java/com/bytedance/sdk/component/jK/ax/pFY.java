package com.bytedance.sdk.component.jK.ax;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.jK.Db;
import com.bytedance.sdk.component.jK.LQ;
import com.bytedance.sdk.component.jK.ax.ax;
import com.bytedance.sdk.component.jK.fw;
import com.bytedance.sdk.component.jK.kf;
import com.bytedance.sdk.component.utils.YM;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class pFY implements kf {
    private volatile cHk gb;

    public static kf gb(Context context, Db db) {
        pFY pfy = new pFY();
        pfy.pFY(context, db);
        return pfy;
    }

    private void pFY(Context context, Db db) {
        if (db == null) {
            db = jK.gb(context);
        }
        this.gb = new cHk(context, db);
    }

    private pFY() {
    }

    @Override // com.bytedance.sdk.component.jK.kf
    public LQ gb(String str) {
        return new ax.pFY(this.gb).ax(str);
    }

    @Override // com.bytedance.sdk.component.jK.kf
    public InputStream gb(String str, String str2) {
        if (this.gb != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = YM.gb(str);
            }
            Collection<fw> collectionPFY = this.gb.pFY();
            if (collectionPFY != null) {
                Iterator<fw> it = collectionPFY.iterator();
                while (it.hasNext()) {
                    byte[] bArrGb = it.next().gb(str2);
                    if (bArrGb != null) {
                        return new ByteArrayInputStream(bArrGb);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.jK.ax> collectionAx = this.gb.ax();
            if (collectionAx != null) {
                Iterator<com.bytedance.sdk.component.jK.ax> it2 = collectionAx.iterator();
                while (it2.hasNext()) {
                    InputStream inputStreamGb = it2.next().gb(str2);
                    if (inputStreamGb != null) {
                        return inputStreamGb;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.jK.kf
    public boolean gb(String str, String str2, String str3) {
        if (this.gb == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = YM.gb(str);
        }
        com.bytedance.sdk.component.jK.ax axVarGb = this.gb.gb(str3);
        if (axVarGb != null) {
            return axVarGb.pFY(str2);
        }
        return false;
    }
}
