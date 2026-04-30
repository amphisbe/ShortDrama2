package com.bytedance.adsdk.ugeno.gb.gb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class pFY extends gb {
    private int ax;
    private Paint cHk;
    private int gq;
    private int jK;

    private void ax(Canvas canvas) {
        try {
            if (this.pFY.we() > 0.0f) {
                this.cHk.setColor(this.ax);
                this.cHk.setAlpha((int) ((1.0f - this.pFY.we()) * 255.0f));
                ((ViewGroup) this.pFY.Is().getParent()).setClipChildren(true);
                canvas.drawCircle(this.gq, this.jK, Math.min(r0, r2) * 2 * this.pFY.we(), this.cHk);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY() {
        this.ax = com.bytedance.adsdk.ugeno.Czi.gb.gb(this.gb.optString("backgroundColor"), -1);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(int i, int i2) {
        this.gq = i / 2;
        this.jK = i2 / 2;
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY(Canvas canvas) {
        ax(canvas);
    }

    public pFY(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        super(axVar, jSONObject);
        Paint paint = new Paint();
        this.cHk = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public List<PropertyValuesHolder> ax() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(gq(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
