package com.bytedance.adsdk.ugeno.gq;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.gq.cHk;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Rct {
    public static cHk.gb gb(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        cHk.gb gbVar = new cHk.gb();
        String strGb = com.bytedance.adsdk.ugeno.ax.pFY.gb(str, jSONObject);
        Uri uri = Uri.parse(strGb);
        if (uri == null) {
            return null;
        }
        gbVar.ax(strGb);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            gbVar.gb(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        gbVar.pFY(authority);
        gbVar.gq(gbVar.gb() + "://" + gbVar.pFY());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, com.bytedance.adsdk.ugeno.ax.pFY.gb(uri.getQueryParameter(str2), jSONObject));
            }
        }
        gbVar.gb(map);
        return gbVar;
    }
}
