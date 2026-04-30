package com.bytedance.sdk.openadsdk.component.Czi;

import android.content.Context;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.cHk;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.id;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.multipro.pFY;
import com.smartdigimkt.x.t;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class gb {
    public static File gb(String str) {
        return new File(CacheDirFactory.getICacheDir(0).pFY() + File.separator + str);
    }

    public static File gb(Context context, String str, String str2) {
        return Czi.gb(context, pFY.ax(), str, str2);
    }

    public static void gb(File file) {
        if (file == null) {
            return;
        }
        try {
            Czi.pFY(file);
        } catch (Throwable unused) {
        }
    }

    public static File pFY(String str) {
        return gb(ZMn.gb(), cHk.gb(ZMn.gb()).pFY(), str);
    }

    public static void gb(Context context) {
        try {
            cHk.gb(context).gb();
        } catch (Throwable unused) {
        }
    }

    public static String gb() {
        return Czi.gb(ZMn.gb(), pFY.ax(), cHk.gb(ZMn.gb()).pFY()).getAbsolutePath();
    }

    public static void gb(JSONObject jSONObject, int i, boolean z) {
        try {
            String strId = id.pFY().id();
            int iLQ = id.pFY().LQ();
            JSONObject jSONObject2 = jSONObject.getJSONObject(t.o1);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", strId);
            if (!z) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iLQ)));
            } else if (id.pFY().LQ() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", ZMn.gq().ED(String.valueOf(i)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e) {
            CJb.ax("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int gb(bwT bwt, int i) {
        return i - bwt.Re();
    }
}
