package com.bytedance.adsdk.ugeno.gb.gb;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import com.bytedance.adsdk.ugeno.Czi.gb;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gq extends gb {
    private static final float YM;
    private static final float ZMn;
    private static final float kf;
    private static final float pn;
    private int Czi;
    private Path Db;
    private int Is;
    private int LQ;
    private int Ofk;
    private boolean Rct;
    private int ax;
    private gb.C0193gb cHk;
    private float fw;
    private Paint gq;
    private float id;
    private Path jK;

    private void ax(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.pFY.td() > 0.0f) {
                int i = this.LQ;
                float f = kf;
                float fTd = (i + (i * f)) * this.pFY.td();
                this.Db.reset();
                this.Db.moveTo(fTd, 0.0f);
                int i2 = this.Is;
                float f2 = fTd - (i2 * f);
                this.Db.lineTo(f2, i2);
                this.Db.lineTo(f2 + this.ax, this.Is);
                this.Db.lineTo(this.ax + fTd, 0.0f);
                this.Db.close();
                float f3 = this.fw;
                float f4 = YM * f3;
                float f5 = f3 * ZMn;
                if (!this.Rct || this.cHk == null) {
                    int i3 = this.Ofk;
                    linearGradient = new LinearGradient(fTd, 0.0f, fTd + f4, f5, new int[]{i3, this.Czi, i3}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(fTd, 0.0f, fTd + f4, f5, this.cHk.pFY, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.gq.setShader(linearGradient);
                Path path = this.jK;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.Db, this.gq);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY() {
        this.ax = (int) Ofk.gb(this.pFY.Is().getContext(), this.gb.optInt("shineWidth", 30));
        String strOptString = this.gb.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.cHk = com.bytedance.adsdk.ugeno.Czi.gb.pFY(str);
        } else {
            int iGb = com.bytedance.adsdk.ugeno.Czi.gb.gb(str);
            this.Czi = iGb;
            this.Ofk = com.bytedance.adsdk.ugeno.Czi.gb.gb(iGb, 32);
            this.Rct = false;
        }
        this.fw = YM * this.ax;
    }

    static {
        float radians = (float) Math.toRadians(30.0d);
        pn = radians;
        kf = (float) Math.tan(radians);
        YM = (float) Math.cos(radians);
        ZMn = (float) Math.sin(radians);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void gb(int i, int i2) {
        this.LQ = i;
        this.Is = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.jK;
            float f = this.id;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }

    public gq(com.bytedance.adsdk.ugeno.pFY.ax axVar, JSONObject jSONObject) {
        super(axVar, jSONObject);
        this.Rct = true;
        Paint paint = new Paint();
        this.gq = paint;
        paint.setAntiAlias(true);
        this.jK = new Path();
        this.id = this.pFY.bwT();
        this.Db = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public void pFY(Canvas canvas) {
        ax(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.gb.gb.gb
    public List<PropertyValuesHolder> ax() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(gq(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
