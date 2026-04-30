package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Rct extends View {
    private int Czi;
    private PorterDuff.Mode Db;
    private Paint Is;
    private Bitmap LQ;
    private int Ofk;
    private Xfermode Rct;
    private int ax;
    private int cHk;
    Rect gb;
    private int gq;
    private int[] id;
    private int jK;
    private final List<gb> kf;
    Rect pFY;
    private LinearGradient pn;

    public static class gb {
        private final int gb;
        private int pFY = 0;

        public void gb() {
            this.pFY += this.gb;
        }

        public gb(int i) {
            this.gb = i;
        }
    }

    private void gb() {
        this.ax = com.bytedance.sdk.component.utils.bwT.gq(getContext(), "tt_splash_unlock_image_arrow");
        this.gq = Color.parseColor("#00ffffff");
        this.jK = Color.parseColor("#ffffffff");
        int color = Color.parseColor("#00ffffff");
        this.cHk = color;
        this.Czi = 10;
        this.Ofk = 40;
        this.id = new int[]{this.gq, this.jK, color};
        setLayerType(1, null);
        this.Is = new Paint(1);
        this.LQ = BitmapFactory.decodeResource(getResources(), this.ax);
        this.Rct = new PorterDuffXfermode(this.Db);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public Rct(Context context) {
        super(context);
        this.Db = PorterDuff.Mode.DST_IN;
        this.kf = new ArrayList();
        gb();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.LQ, this.gb, this.pFY, this.Is);
        canvas.save();
        Iterator<gb> it = this.kf.iterator();
        while (it.hasNext()) {
            gb next = it.next();
            this.pn = new LinearGradient(next.pFY, 0.0f, next.pFY + this.Ofk, this.Czi, this.id, (float[]) null, Shader.TileMode.CLAMP);
            this.Is.setColor(-1);
            this.Is.setShader(this.pn);
            Canvas canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.Is);
            this.Is.setShader(null);
            next.gb();
            if (next.pFY > getWidth()) {
                it.remove();
            }
            canvas = canvas2;
        }
        Canvas canvas3 = canvas;
        this.Is.setXfermode(this.Rct);
        canvas3.drawBitmap(this.LQ, this.gb, this.pFY, this.Is);
        this.Is.setXfermode(null);
        canvas3.restore();
        invalidate();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.LQ == null) {
            return;
        }
        this.gb = new Rect(0, 0, this.LQ.getWidth(), this.LQ.getHeight());
        this.pFY = new Rect(0, 0, getWidth(), getHeight());
    }

    public void gb(int i) {
        this.kf.add(new gb(i));
        postInvalidate();
    }
}
