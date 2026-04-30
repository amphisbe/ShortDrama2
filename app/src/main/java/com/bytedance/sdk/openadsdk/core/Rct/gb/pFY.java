package com.bytedance.sdk.openadsdk.core.Rct.gb;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.facebook.internal.NativeProtocol;
import com.smartdigimkt.x.g;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class pFY {
    protected int ax;
    public gb cHk;
    public int gb;
    protected double gq;
    public int jK;
    protected final Context pFY;

    public static class gb {
        public boolean ax;
        public int gb;
        public int pFY;
    }

    public abstract com.bytedance.sdk.openadsdk.core.Rct.gb gb(String str, File file, List<ax> list);

    public void gb(Exception exc, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(g.A, exc.getMessage());
            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
            com.bytedance.sdk.openadsdk.kf.ax.gb().gb("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public pFY(Context context, int i, int i2) {
        this.ax = 0;
        this.gq = 0.0d;
        if (i2 > 0 && i > 0) {
            this.gq = ((double) i) / ((double) i2);
        }
        float fOfk = Lb.Ofk(context);
        if (fOfk != 0.0f && i > 0) {
            this.ax = (int) (i / fOfk);
        }
        this.pFY = context.getApplicationContext();
    }

    public boolean gb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }

    public String gb(String str, List<ax> list) {
        int i = this.gb;
        String strGq = null;
        if (i >= 5) {
            return null;
        }
        this.gb = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
            pfyAx.pFY(str);
            com.bytedance.sdk.component.Czi.pFY pfyGb = pfyAx.gb();
            strGq = pfyGb.gq();
            pfyGb.gb();
            return strGq;
        } catch (Exception e) {
            gb(e, 0);
            if (!list.isEmpty()) {
                ax.pFY((bwT) null, list, com.bytedance.sdk.openadsdk.core.Rct.gb.gb.WRAPPER_TIMEOUT, -1L, (String) null, (String) null);
            }
            return strGq;
        }
    }
}
