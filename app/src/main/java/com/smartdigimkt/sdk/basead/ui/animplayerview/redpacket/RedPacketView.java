package com.smartdigimkt.sdk.basead.ui.animplayerview.redpacket;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.p5.a;
import com.smartdigimkt.v0.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class RedPacketView extends View {
    public static final String TAG = "RedPacketView";
    private static final int t0 = 400;
    protected double e0;
    protected double f0;
    private final Matrix g0;
    protected final List<a> h0;
    private final Map<Integer, Float> i0;
    private List<Integer> j0;
    private Paint k0;
    private int l0;
    private int m0;
    private int n0;
    private int o0;
    private int p0;
    private Bitmap q0;
    private boolean r0;
    Random s0;

    public RedPacketView(Context context) {
        this(context, null);
    }

    private void a() {
        Paint paint = new Paint();
        this.k0 = paint;
        paint.setFilterBitmap(true);
        this.k0.setDither(true);
        this.k0.setAntiAlias(true);
        setLayerType(2, null);
        this.s0 = new Random(System.currentTimeMillis());
    }

    private a b(Bitmap bitmap) {
        return new a(getContext(), bitmap, 400.0f, this.e0, this.f0, this.o0);
    }

    public void release() {
        this.r0 = false;
        try {
            Bitmap bitmap = this.q0;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.q0.recycle();
            }
            Iterator<a> it = this.h0.iterator();
            while (it.hasNext()) {
                it.next().f();
            }
            this.h0.clear();
            Map<Integer, Float> map = this.i0;
            if (map != null) {
                map.clear();
            }
            List<Integer> list = this.j0;
            if (list != null) {
                list.clear();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public RedPacketView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int b(int i) {
        int i2 = i % 4;
        return i2 == 0 ? (i / 4) * 9 : i2 == 1 ? ((i / 4) * 9) + 2 : i2 == 2 ? ((i / 4) * 9) + 4 : i2 == 3 ? ((i / 4) * 9) + 8 : i2;
    }

    public void initRedPacketList(Bitmap bitmap) {
        this.q0 = bitmap;
        if (this.r0) {
            return;
        }
        this.r0 = true;
        if (bitmap == null) {
            try {
                this.q0 = BitmapFactory.decodeResource(getResources(), h.a(getContext(), "myoffer_icon_red_packet", k.d));
            } catch (Exception e) {
                e.getMessage();
            }
        }
        Bitmap bitmap2 = this.q0;
        if (bitmap2 == null) {
            return;
        }
        a(bitmap2);
        if (this.l0 > 0 && this.n0 > 0 && this.m0 > 0) {
            this.h0.clear();
            for (int i = 0; i < this.l0; i++) {
                a aVarB = b(this.q0);
                a(aVarB, i);
                this.h0.add(aVarB);
            }
            List<Integer> list = this.j0;
            if (list != null && list.size() > 0) {
                Iterator<Integer> it = this.j0.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    if (iIntValue >= 0 && iIntValue < this.h0.size()) {
                        a aVar = this.h0.get(iIntValue);
                        if (aVar != null) {
                            aVar.f();
                        }
                        this.h0.remove(iIntValue);
                    }
                }
            }
            invalidate();
        }
    }

    public RedPacketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e0 = 0.15d;
        this.f0 = 0.2d;
        this.g0 = new Matrix();
        this.h0 = new ArrayList();
        this.i0 = new HashMap();
        a();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o0 = getMeasuredWidth();
        this.p0 = getMeasuredHeight();
    }

    private void a(Canvas canvas) {
        a next;
        Bitmap bitmapA;
        Iterator<a> it = this.h0.iterator();
        while (it.hasNext() && (bitmapA = (next = it.next()).a()) != null) {
            this.g0.setTranslate((-next.e()) >> 1, (-next.b()) >> 1);
            this.g0.postRotate(next.c());
            this.g0.postTranslate((next.e() >> 1) + next.f, (next.b() >> 1) + next.g);
            canvas.drawBitmap(bitmapA, this.g0, this.k0);
        }
    }

    private void a(Bitmap bitmap) {
        int height = (int) (((double) this.p0) / (((((double) this.o0) * this.f0) * ((double) bitmap.getHeight())) / ((double) bitmap.getWidth())));
        this.n0 = height;
        this.m0 = 3;
        this.l0 = (height * 12) / 9;
    }

    private void a(a aVar, int i) {
        Float f;
        if (aVar.e() <= 0 || aVar.b() <= 0) {
            return;
        }
        int iB = b(i);
        int i2 = this.m0;
        int i3 = iB / i2;
        int i4 = iB % i2;
        int i5 = this.o0 / i2;
        int i6 = this.p0 / this.n0;
        int iE = aVar.e();
        int iB2 = aVar.b();
        aVar.f = (i4 * i5) + ((i5 - iE) >> 1);
        int iNextInt = this.s0.nextInt(21) - 10;
        int i7 = iB2 / 3;
        int iNextInt2 = this.s0.nextInt(i7) + i7;
        if (i3 > 0 && (f = this.i0.get(Integer.valueOf(iB - this.m0))) != null) {
            float fFloatValue = f.floatValue() + iNextInt2 + iNextInt;
            aVar.g = fFloatValue;
            if ((this.p0 - fFloatValue) - a(5) < iB2) {
                if (this.j0 == null) {
                    this.j0 = new ArrayList();
                }
                this.j0.add(Integer.valueOf(i));
            }
        }
        if (aVar.g == 0.0f) {
            aVar.g = (i3 * i6) + iNextInt2 + iNextInt;
        }
        float f2 = iB2;
        if (aVar.g + f2 > this.p0) {
            aVar.g = (r2 - iB2) - a(5);
        }
        if (aVar.g < 0.0f) {
            aVar.g = iB2 >> 1;
        }
        this.i0.put(Integer.valueOf(iB), Float.valueOf(aVar.g + f2));
    }

    private int a(int i) {
        return h.a(getContext(), i);
    }
}
