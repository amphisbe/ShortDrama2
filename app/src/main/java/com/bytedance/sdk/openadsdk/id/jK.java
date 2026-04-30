package com.bytedance.sdk.openadsdk.id;

import com.bytedance.sdk.component.jK.BPf;
import com.bytedance.sdk.component.jK.id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class jK implements BPf {
    private static int gb;
    private long ax;
    private boolean gq;
    private final String jK;
    private long pFY = 0;

    private String ax(String str, id idVar) {
        return str;
    }

    @Override // com.bytedance.sdk.component.jK.BPf
    public void gb(String str, id idVar) {
        if (!this.gq) {
            idVar.gb();
            idVar.pFY();
            idVar.ax();
            this.gq = true;
        }
        this.pFY = System.currentTimeMillis();
        ax(str, idVar);
    }

    public jK() {
        gb++;
        this.jK = "image_request_" + gb;
    }

    @Override // com.bytedance.sdk.component.jK.BPf
    public void pFY(String str, id idVar) {
        this.ax += System.currentTimeMillis() - this.pFY;
        ax(str, idVar);
    }
}
