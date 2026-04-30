package com.bytedance.sdk.openadsdk.core.Ofk.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.jK.ax.gb;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb implements com.bytedance.sdk.openadsdk.mediation.jK.ax.gb {
    private final ConcurrentHashMap<String, Object> gb = new ConcurrentHashMap<>();

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.ax.gb
    public int gb(String str, int i) {
        return com.bytedance.sdk.openadsdk.eo.gb.gb(str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.jK.ax.gb
    public <T> T gb(String str, T t, gb.InterfaceC0346gb<T> interfaceC0346gb) {
        T tGb;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (this.gb.containsKey(str)) {
                    return (T) this.gb.get(str);
                }
                String strGb = com.bytedance.sdk.openadsdk.eo.gb.gb(str, (String) null);
                if (!TextUtils.isEmpty(strGb) && interfaceC0346gb != null && (tGb = interfaceC0346gb.gb(strGb)) != null) {
                    this.gb.put(str, tGb);
                    return tGb;
                }
            }
        } catch (Throwable unused) {
        }
        return t;
    }
}
