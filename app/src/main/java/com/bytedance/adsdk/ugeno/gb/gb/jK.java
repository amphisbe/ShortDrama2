package com.bytedance.adsdk.ugeno.gb.gb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class jK extends gb {
    private String Czi;
    private PorterDuffXfermode Db;
    private Path Is;
    private Path LQ;
    private boolean Ofk;
    private Path Rct;
    private float ax;
    private float cHk;
    private float gq;
    private boolean id;
    private Paint jK;

    private void ax(Canvas canvas) {
        int iBn;
        int iBn2;
        if (this.pFY.Bn() <= 0.0f) {
            this.jK.setXfermode(this.Db);
            canvas.drawRect(0.0f, 0.0f, this.ax, this.gq, this.jK);
            return;
        }
        iBn = (int) (this.ax * this.pFY.Bn());
        iBn2 = (int) (this.gq * this.pFY.Bn());
        this.jK.setXfermode(this.Db);
        String str = this.Czi;
        str.getClass();
        switch (str) {
            case "bottom":
                canvas.drawRect(0.0f, iBn2, this.ax, this.gq, this.jK);
                break;
            case "center":
                this.LQ.reset();
                this.Is.reset();
                this.Rct.reset();
                Path.Direction direction = Path.Direction.CW;
                this.LQ.addCircle(this.ax / 2.0f, this.gq / 2.0f, iBn, direction);
                Path path = this.Is;
                float f = this.ax;
                path.addRect(f / 2.0f, 0.0f, f, this.gq, direction);
                Path path2 = this.Is;
                Path path3 = this.LQ;
                Path.Op op = Path.Op.DIFFERENCE;
                path2.op(path3, op);
                this.Rct.addRect(0.0f, 0.0f, this.ax / 2.0f, this.gq, direction);
                this.Rct.op(this.LQ, op);
                canvas.drawPath(this.Is, this.jK);
                canvas.drawPath(this.Rct, this.jK);
                break;
            case "top":
                canvas.drawRect(0.0f, 0.0f, this.ax, this.gq - iBn2, this.jK);
                break;
            case "left":
                canvas.drawRect(0.0f, 0.0f, this.ax - iBn, this.gq, this.jK);
                break;
            case "right":
                canvas.drawRect(iBn, 0.0f, this.ax, this.gq, this.jK);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY() {
        this.cHk = (float) this.gb.optDouble("start", 0.0d);
        this.Czi = this.gb.optString("direction", "center");
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(int i, int i2) {
        if (i > 0 && this.Ofk) {
            this.ax = i;
            this.Ofk = false;
        }
        if (i2 <= 0 || !this.id) {
            return;
        }
        this.gq = i2;
        this.id = false;
    }

    public jK(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        super(axVar, jSONObject);
        this.Ofk = true;
        this.id = true;
        Paint paint = new Paint();
        this.jK = paint;
        paint.setAntiAlias(true);
        this.pFY.Is().setLayerType(2, null);
        this.Db = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.LQ = new Path();
        this.Is = new Path();
        this.Rct = new Path();
        this.jK.setXfermode(this.Db);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public List<PropertyValuesHolder> ax() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(gq(), this.cHk, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
