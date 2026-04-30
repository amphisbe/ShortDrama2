package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.IDefaultEncrypt;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Wm implements IDefaultEncrypt {
    private final PangleEncryptConstant.CryptDataScene gb;

    @Override // com.bytedance.sdk.component.embedapplog.IDefaultEncrypt
    public JSONObject encrypt(JSONObject jSONObject, int i) {
        lw.gb(1, this.gb, i);
        return com.bytedance.sdk.component.utils.gb.gb(jSONObject);
    }

    public Wm(PangleEncryptConstant.CryptDataScene cryptDataScene) {
        this.gb = cryptDataScene;
    }
}
