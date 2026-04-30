package com.bytedance.adsdk.ugeno.gb.gb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax extends gb {
    private Paint Czi;
    private Matrix Is;
    private LinearGradient LQ;
    private Paint Ofk;
    private String ax;
    private View cHk;
    private float gq;
    private PorterDuffXfermode id;
    private float jK;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ax(android.graphics.Canvas r23) {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.gb.gb.ax.ax(android.graphics.Canvas):void");
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY() {
        this.ax = this.gb.optString("direction", "left");
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(int i, int i2) {
        this.gq = i;
        this.jK = i2;
        String str = this.ax;
        str.getClass();
        switch (str) {
            case "bottom":
                this.LQ = new LinearGradient(0.0f, -this.jK, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.LQ = new LinearGradient(0.0f, this.jK, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.LQ = new LinearGradient(this.gq, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.LQ = new LinearGradient(-this.gq, 0.0f, 0.0f, this.jK, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY(Canvas canvas) {
        ax(canvas);
    }

    public ax(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        super(axVar, jSONObject);
        this.cHk = this.pFY.Is();
        Paint paint = new Paint();
        this.Czi = paint;
        paint.setAntiAlias(true);
        this.cHk.setLayerType(2, null);
        this.id = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.Ofk = new Paint();
        this.Is = new Matrix();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public List<PropertyValuesHolder> ax() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.gb.jK.ALPHA.pFY(), 0.0f, 1.0f));
        return arrayList;
    }
}
