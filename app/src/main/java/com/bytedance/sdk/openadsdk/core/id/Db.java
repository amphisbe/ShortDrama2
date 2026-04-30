package com.bytedance.sdk.openadsdk.core.id;

import com.bytedance.sdk.openadsdk.utils.UF;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Db implements com.bytedance.adsdk.ugeno.core.fw, com.bytedance.sdk.component.adexpress.pFY.id {
    private final com.bytedance.sdk.openadsdk.core.model.bwT ax;
    private final com.bytedance.sdk.openadsdk.gq.gq.jK gb;
    private final String gq;
    private long jK;
    private final String pFY;

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void ax(int i) {
        if (i == 3) {
            this.gb.gq("dynamic_sub_analysis2_end");
        } else {
            this.gb.gq("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void cHk(int i) {
        final String str;
        System.currentTimeMillis();
        if (i == 3) {
            this.gb.Czi("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.gb.Czi("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.gb.gb(true);
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.id.Db.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.gq.ax.pFY(Db.this.ax, Db.this.pFY, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gq() {
        this.gb.gb();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void jK() {
        this.gb.pFY();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void Czi() {
        this.gb.gb(true);
        this.gb.Db();
        UF.pFY(new com.bytedance.sdk.component.Ofk.Ofk("native_success") { // from class: com.bytedance.sdk.openadsdk.core.id.Db.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.gq.ax.pFY(Db.this.ax, Db.this.pFY, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    public void Is() {
        this.gb.Is();
        this.gb.Rct();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void LQ() {
        this.gb.pFY();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void Ofk() {
        this.gb.pn();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gb(boolean z) {
        this.gb.gb(z ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gq(int i) {
        if (i == 3) {
            this.gb.gq("dynamic_sub_render2_start");
        } else {
            this.gb.gq("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void id() {
        this.gb.kf();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void jK(int i) {
        if (i == 3) {
            this.gb.gq("dynamic_sub_render2_end");
        } else {
            this.gb.gq("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void pFY(int i) {
        if (i == 3) {
            this.gb.gq("dynamic_sub_analysis2_start");
        } else {
            this.gb.gq("dynamic_sub_analysis_start");
        }
    }

    public Db(com.bytedance.sdk.openadsdk.gq.gq.jK jKVar, String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str2) {
        this.gb = jKVar;
        this.pFY = str;
        this.gq = str2;
        this.ax = bwt;
    }

    @Override // com.bytedance.adsdk.ugeno.core.fw
    public void ax() {
        this.gb.jK("ugen_sub_render_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gb(int i, String str) {
        this.gb.gb(i, str);
        Is.gb("Web", i, str, this.pFY, this.gq, this.ax);
    }

    @Override // com.bytedance.adsdk.ugeno.core.fw
    public void pFY() {
        this.gb.jK("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gb(int i) {
        this.jK = System.currentTimeMillis();
        if (i == 3) {
            this.gb.ax("dynamic_render2_start");
        } else {
            this.gb.ax("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void cHk() {
        this.gb.ax();
    }

    @Override // com.bytedance.sdk.component.adexpress.pFY.id
    public void gb(int i, int i2, String str, boolean z) {
        if (!z) {
            this.gb.gb(true);
        }
        if (i == 3) {
            this.gb.pFY(i2, "dynamic_render2_error");
        } else {
            this.gb.pFY(i2, "dynamic_render_error");
        }
        Is.gb("NDR", i2, str, this.pFY, this.gq, this.ax);
    }

    @Override // com.bytedance.adsdk.ugeno.core.fw
    public void gb() {
        this.gb.jK("ugen_render_start");
        this.gb.jK("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.fw
    public void gb(com.bytedance.adsdk.ugeno.core.ZMn zMn) {
        if (zMn.gb() == 0) {
            this.gb.jK("ugen_sub_render_end");
            this.gb.cHk("ugen_render_success");
        } else {
            this.gb.ax(zMn.gb(), "ugen_render_error");
            Is.gb("UGen", zMn.gb(), zMn.pFY(), this.pFY, this.gq, this.ax);
        }
        this.gb.gb(true);
    }
}
