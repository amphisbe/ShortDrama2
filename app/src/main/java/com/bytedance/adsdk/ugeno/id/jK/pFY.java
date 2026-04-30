package com.bytedance.adsdk.ugeno.id.jK;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.pFY.ax;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY extends ax<gb> {
    private int Irz;
    private float eE;
    private int gb;
    private float xw;
    private float xz;
    private static final int hZZ = Color.parseColor("#FFC642");
    private static final int Bt = Color.parseColor("#e3e3e4");

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    /* JADX INFO: renamed from: ax, reason: merged with bridge method [inline-methods] */
    public gb gb() {
        gb gbVar = new gb(this.pFY);
        gbVar.gb(this);
        return gbVar;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void gb(String str, String str2) {
        super.gb(str, str2);
        str.getClass();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.gb = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.Irz = com.bytedance.adsdk.ugeno.Czi.gb.gb(str2, Bt);
                break;
            case "gap":
                this.xz = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 0.0f);
                break;
            case "size":
                this.eE = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 20.0f);
                break;
            case "score":
                this.xw = com.bytedance.adsdk.ugeno.Czi.ax.gb(str2, 4.0f);
                break;
        }
    }

    public pFY(Context context) {
        super(context);
        this.gb = hZZ;
        this.Irz = Bt;
        this.xw = 4.0f;
        this.eE = 20.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
        if (oD()) {
            ((gb) this.jK).gb(this.xw, this.gb, this.Irz, this.eE, (int) this.xz);
        } else {
            ((gb) this.jK).gb(this.xw, this.gb, this.Irz, this.eE, 5);
        }
    }
}
