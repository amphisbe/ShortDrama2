package com.bytedance.adsdk.pFY;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.adsdk.pFY.jK.ED;
import com.thinkup.core.common.n.mo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class id extends Drawable implements Animatable, Drawable.Callback {
    private boolean BPf;
    private com.bytedance.adsdk.pFY.ax.ax.pFY CJb;
    private boolean Czi;
    private String Db;
    private View Dy;
    private boolean ED;
    private boolean HzY;
    private final ValueAnimator.AnimatorUpdateListener Is;
    private final ArrayList<gb> LQ;
    private Matrix Lb;
    private Paint MW;
    private Canvas OR;
    private boolean Ofk;
    private com.bytedance.adsdk.pFY.pFY.pFY Rct;
    private RectF UF;
    private boolean Wm;
    private RectF Xia;
    private Map<String, Typeface> YM;
    private boolean ZMn;
    CJb ax;
    private boolean bwT;
    private boolean cHk;
    private int eo;
    private boolean fw;
    String gb;
    private Czi gq;
    private pFY id;
    private Matrix iwK;
    private Bitmap ixo;
    private final com.bytedance.adsdk.pFY.cHk.ax jK;
    private com.bytedance.adsdk.pFY.pFY.gb kf;
    private boolean lK;
    private BPf lw;
    private Rect nU;
    private RectF oD;
    ax pFY;
    private gq pn;
    private Rect pst;
    private final Matrix rpe;
    private Rect vA;

    public interface gb {
        void gb(Czi czi);
    }

    public enum pFY {
        NONE,
        PLAY,
        RESUME
    }

    public boolean Czi() {
        return this.lK;
    }

    public fw Ofk() {
        Czi czi = this.gq;
        if (czi != null) {
            return czi.ax();
        }
        return null;
    }

    public boolean ax() {
        return this.BPf;
    }

    public BPf cHk() {
        return this.lK ? BPf.SOFTWARE : BPf.HARDWARE;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public String gq() {
        return this.Db;
    }

    public boolean jK() {
        return this.fw;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    private boolean MW() {
        return this.cHk || this.Czi;
    }

    private void Xia() {
        if (this.OR != null) {
            return;
        }
        this.OR = new Canvas();
        this.Xia = new RectF();
        this.iwK = new Matrix();
        this.Lb = new Matrix();
        this.pst = new Rect();
        this.oD = new RectF();
        this.MW = new com.bytedance.adsdk.pFY.gb.gb();
        this.nU = new Rect();
        this.vA = new Rect();
        this.UF = new RectF();
    }

    private com.bytedance.adsdk.pFY.pFY.pFY nU() {
        com.bytedance.adsdk.pFY.pFY.pFY pfy = this.Rct;
        if (pfy != null && !pfy.gb(UF())) {
            this.Rct = null;
        }
        if (this.Rct == null) {
            this.Rct = new com.bytedance.adsdk.pFY.pFY.pFY(getCallback(), this.Db, this.pn, this.gq.YM());
        }
        return this.Rct;
    }

    private void oD() {
        Czi czi = this.gq;
        if (czi == null) {
            return;
        }
        this.lK = this.lw.gb(Build.VERSION.SDK_INT, czi.gb(), czi.pFY());
    }

    public int BPf() {
        return (int) this.jK.Czi();
    }

    public int CJb() {
        return this.jK.getRepeatMode();
    }

    public void Czi(boolean z) {
        this.Czi = z;
    }

    public void Db() {
        if (this.CJb == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.7
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.Db();
                }
            });
            return;
        }
        oD();
        if (MW() || eo() == 0) {
            if (isVisible()) {
                this.jK.pn();
                this.id = pFY.NONE;
            } else {
                this.id = pFY.RESUME;
            }
        }
        if (MW()) {
            return;
        }
        ax((int) (YM() < 0.0f ? pn() : kf()));
        this.jK.Rct();
        if (isVisible()) {
            return;
        }
        this.id = pFY.NONE;
    }

    public boolean ED() {
        com.bytedance.adsdk.pFY.cHk.ax axVar = this.jK;
        if (axVar == null) {
            return false;
        }
        return axVar.isRunning();
    }

    public void Is() {
        if (this.CJb == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.6
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.Is();
                }
            });
            return;
        }
        oD();
        if (MW() || eo() == 0) {
            if (isVisible()) {
                this.jK.Is();
                this.id = pFY.NONE;
            } else {
                this.id = pFY.PLAY;
            }
        }
        if (MW()) {
            return;
        }
        ax((int) (YM() < 0.0f ? pn() : kf()));
        this.jK.Rct();
        if (isVisible()) {
            return;
        }
        this.id = pFY.NONE;
    }

    public void LQ() {
        if (this.jK.isRunning()) {
            this.jK.cancel();
            if (!isVisible()) {
                this.id = pFY.NONE;
            }
        }
        this.gq = null;
        this.CJb = null;
        this.Rct = null;
        this.jK.Ofk();
        invalidateSelf();
    }

    public float OR() {
        return this.jK.cHk();
    }

    public void Rct() {
        this.LQ.clear();
        this.jK.Rct();
        if (isVisible()) {
            return;
        }
        this.id = pFY.NONE;
    }

    public CJb Wm() {
        return this.ax;
    }

    public float YM() {
        return this.jK.LQ();
    }

    public void ZMn() {
        this.jK.removeAllUpdateListeners();
        this.jK.addUpdateListener(this.Is);
    }

    public void ax(boolean z) {
        this.ED = z;
        Czi czi = this.gq;
        if (czi != null) {
            czi.pFY(z);
        }
    }

    public void cHk(boolean z) {
        this.Ofk = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        jK.gb("Drawable#draw");
        try {
            if (this.lK) {
                gb(canvas, this.CJb);
            } else {
                gb(canvas);
            }
        } catch (Throwable unused) {
        }
        this.HzY = false;
        jK.pFY("Drawable#draw");
    }

    public int eo() {
        return this.jK.getRepeatCount();
    }

    public void fw() {
        this.jK.removeAllListeners();
    }

    public void gb(View view) {
        this.Dy = view;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.eo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Czi czi = this.gq;
        if (czi == null) {
            return -1;
        }
        return czi.gq().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Czi czi = this.gq;
        if (czi == null) {
            return -1;
        }
        return czi.gq().width();
    }

    public void gq(boolean z) {
        if (this.bwT == z) {
            return;
        }
        this.bwT = z;
        com.bytedance.adsdk.pFY.ax.ax.pFY pfy = this.CJb;
        if (pfy != null) {
            pfy.gb(z);
        }
    }

    public boolean id() {
        return this.Wm;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.HzY) {
            return;
        }
        this.HzY = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public void ixo() {
        this.LQ.clear();
        this.jK.Db();
        if (isVisible()) {
            return;
        }
        this.id = pFY.NONE;
    }

    public void jK(boolean z) {
        this.Wm = z;
    }

    public float kf() {
        return this.jK.YM();
    }

    public Czi lK() {
        return this.gq;
    }

    public boolean lw() {
        return this.YM == null && this.ax == null && this.gq.pn().size() > 0;
    }

    public com.bytedance.adsdk.pFY.ax.ax.pFY pFY() {
        return this.CJb;
    }

    public float pn() {
        return this.jK.kf();
    }

    public RectF pst() {
        return this.Xia;
    }

    public void rpe() {
        this.LQ.clear();
        this.jK.cancel();
        if (isVisible()) {
            return;
        }
        this.id = pFY.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.eo = i;
        invalidateSelf();
    }

    public id() {
        com.bytedance.adsdk.pFY.cHk.ax axVar = new com.bytedance.adsdk.pFY.cHk.ax();
        this.jK = axVar;
        this.cHk = true;
        this.Czi = false;
        this.Ofk = false;
        this.id = pFY.NONE;
        this.LQ = new ArrayList<>();
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.adsdk.pFY.id.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (id.this.CJb != null) {
                    id.this.CJb.gb(id.this.jK.cHk());
                }
            }
        };
        this.Is = animatorUpdateListener;
        this.fw = false;
        this.BPf = true;
        this.eo = 255;
        this.lw = BPf.AUTOMATIC;
        this.lK = false;
        this.rpe = new Matrix();
        this.HzY = false;
        axVar.addUpdateListener(animatorUpdateListener);
    }

    private Context UF() {
        Drawable.Callback callback = getCallback();
        if (callback == null || !(callback instanceof View)) {
            return null;
        }
        return ((View) callback).getContext();
    }

    private boolean iwK() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (!(parent instanceof ViewGroup) || ((ViewGroup) parent).getClipChildren()) {
            return false;
        }
        return true;
    }

    private com.bytedance.adsdk.pFY.pFY.gb vA() {
        if (getCallback() == null) {
            return null;
        }
        if (this.kf == null) {
            com.bytedance.adsdk.pFY.pFY.gb gbVar = new com.bytedance.adsdk.pFY.pFY.gb(getCallback(), this.pFY);
            this.kf = gbVar;
            String str = this.gb;
            if (str != null) {
                gbVar.gb(str);
            }
        }
        return this.kf;
    }

    public void Czi(String str) {
        this.gb = str;
        com.bytedance.adsdk.pFY.pFY.gb gbVarVA = vA();
        if (gbVarVA != null) {
            gbVarVA.gb(str);
        }
    }

    public void Ofk(boolean z) {
        this.jK.ax(z);
    }

    public boolean bwT() {
        if (isVisible()) {
            return this.jK.isRunning();
        }
        pFY pfy = this.id;
        if (pfy != pFY.PLAY && pfy != pFY.RESUME) {
            return false;
        }
        return true;
    }

    public LQ cHk(String str) {
        Czi czi = this.gq;
        if (czi == null) {
            return null;
        }
        return czi.YM().get(str);
    }

    public View gb() {
        return this.Dy;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return ED();
    }

    public void jK(int i) {
        this.jK.setRepeatCount(i);
    }

    public void pFY(boolean z) {
        this.fw = z;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            pFY pfy = this.id;
            if (pfy == pFY.PLAY) {
                Is();
                return visible;
            }
            if (pfy == pFY.RESUME) {
                Db();
                return visible;
            }
        } else {
            if (this.jK.isRunning()) {
                ixo();
                this.id = pFY.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.id = pFY.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        Is();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Rct();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public void gb(boolean z, Context context) {
        if (this.ZMn == z) {
            return;
        }
        this.ZMn = z;
        if (this.gq != null) {
            gb(context);
        }
    }

    public Bitmap jK(String str) {
        com.bytedance.adsdk.pFY.pFY.pFY pfyNU = nU();
        if (pfyNU != null) {
            return pfyNU.gb(str);
        }
        return null;
    }

    public void pFY(final int i) {
        if (this.gq == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.10
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.pFY(i);
                }
            });
        } else {
            this.jK.pFY(i + 0.99f);
        }
    }

    public void ax(final String str) {
        Czi czi = this.gq;
        if (czi == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.13
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi2) {
                    id.this.ax(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.pFY.ax.cHk chkAx = czi.ax(str);
        if (chkAx != null) {
            pFY((int) (chkAx.gb + chkAx.pFY));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
    }

    public void gq(final String str) {
        Czi czi = this.gq;
        if (czi == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.2
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi2) {
                    id.this.gq(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.pFY.ax.cHk chkAx = czi.ax(str);
        if (chkAx != null) {
            int i = (int) chkAx.gb;
            gb(i, ((int) chkAx.pFY) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
        }
    }

    public void pFY(final float f) {
        Czi czi = this.gq;
        if (czi == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.11
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi2) {
                    id.this.pFY(f);
                }
            });
        } else {
            this.jK.pFY(com.bytedance.adsdk.pFY.cHk.jK.gb(czi.cHk(), this.gq.Czi(), f));
        }
    }

    public void gb(boolean z) {
        if (z != this.BPf) {
            this.BPf = z;
            com.bytedance.adsdk.pFY.ax.ax.pFY pfy = this.CJb;
            if (pfy != null) {
                pfy.pFY(z);
            }
            invalidateSelf();
        }
    }

    public void ax(float f) {
        this.jK.ax(f);
    }

    public void pFY(final String str) {
        Czi czi = this.gq;
        if (czi == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.12
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi2) {
                    id.this.pFY(str);
                }
            });
            return;
        }
        com.bytedance.adsdk.pFY.ax.cHk chkAx = czi.ax(str);
        if (chkAx != null) {
            gb((int) chkAx.gb);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + mo.ono);
    }

    public void ax(final int i) {
        if (this.gq == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.4
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.ax(i);
                }
            });
        } else {
            this.jK.gb(i);
        }
    }

    public void gq(final float f) {
        if (this.gq == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.5
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.gq(f);
                }
            });
            return;
        }
        jK.gb("Drawable#setProgress");
        this.jK.gb(this.gq.gb(f));
        jK.pFY("Drawable#setProgress");
    }

    public void gb(String str) {
        this.Db = str;
    }

    public boolean gb(Czi czi, Context context) {
        if (this.gq == czi) {
            return false;
        }
        this.HzY = true;
        LQ();
        this.gq = czi;
        gb(context);
        this.jK.gb(czi);
        gq(this.jK.getAnimatedFraction());
        Iterator it = new ArrayList(this.LQ).iterator();
        while (it.hasNext()) {
            gb gbVar = (gb) it.next();
            if (gbVar != null) {
                gbVar.gb(czi);
            }
            it.remove();
        }
        this.LQ.clear();
        czi.pFY(this.ED);
        oD();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void pFY(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.jK.removeUpdateListener(animatorUpdateListener);
    }

    public void pFY(Animator.AnimatorListener animatorListener) {
        this.jK.removeListener(animatorListener);
    }

    private void pFY(int i, int i2) {
        Bitmap bitmap = this.ixo;
        if (bitmap != null && bitmap.getWidth() >= i && this.ixo.getHeight() >= i2) {
            if (this.ixo.getWidth() > i || this.ixo.getHeight() > i2) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.ixo, 0, 0, i, i2);
                this.ixo = bitmapCreateBitmap;
                this.OR.setBitmap(bitmapCreateBitmap);
                this.HzY = true;
                return;
            }
            return;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.ixo = bitmapCreateBitmap2;
        this.OR.setBitmap(bitmapCreateBitmap2);
        this.HzY = true;
    }

    public void gq(int i) {
        this.jK.setRepeatMode(i);
    }

    public void gb(BPf bPf) {
        this.lw = bPf;
        oD();
    }

    private void gb(Context context) {
        Czi czi = this.gq;
        if (czi == null) {
            return;
        }
        com.bytedance.adsdk.pFY.ax.ax.pFY pfy = new com.bytedance.adsdk.pFY.ax.ax.pFY(this, ED.gb(czi), czi.Db(), czi, context);
        this.CJb = pfy;
        if (this.bwT) {
            pfy.gb(true);
        }
        this.CJb.pFY(this.BPf);
    }

    public void gb(final int i) {
        if (this.gq == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.8
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.gb(i);
                }
            });
        } else {
            this.jK.gb(i);
        }
    }

    public void gb(final float f) {
        Czi czi = this.gq;
        if (czi == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.9
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi2) {
                    id.this.gb(f);
                }
            });
        } else {
            gb((int) com.bytedance.adsdk.pFY.cHk.jK.gb(czi.cHk(), this.gq.Czi(), f));
        }
    }

    public void gb(final int i, final int i2) {
        if (this.gq == null) {
            this.LQ.add(new gb() { // from class: com.bytedance.adsdk.pFY.id.3
                @Override // com.bytedance.adsdk.pFY.id.gb
                public void gb(Czi czi) {
                    id.this.gb(i, i2);
                }
            });
        } else {
            this.jK.gb(i, i2 + 0.99f);
        }
    }

    public void gb(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.jK.addUpdateListener(animatorUpdateListener);
    }

    public void gb(Animator.AnimatorListener animatorListener) {
        this.jK.addListener(animatorListener);
    }

    public void gb(Boolean bool) {
        this.cHk = bool.booleanValue();
    }

    public void gb(gq gqVar) {
        this.pn = gqVar;
        com.bytedance.adsdk.pFY.pFY.pFY pfy = this.Rct;
        if (pfy != null) {
            pfy.gb(gqVar);
        }
    }

    public void gb(ax axVar) {
        this.pFY = axVar;
        com.bytedance.adsdk.pFY.pFY.gb gbVar = this.kf;
        if (gbVar != null) {
            gbVar.gb(axVar);
        }
    }

    public void gb(Map<String, Typeface> map) {
        if (map == this.YM) {
            return;
        }
        this.YM = map;
        invalidateSelf();
    }

    public void gb(CJb cJb) {
        this.ax = cJb;
    }

    public Bitmap gb(String str, Bitmap bitmap) {
        com.bytedance.adsdk.pFY.pFY.pFY pfyNU = nU();
        if (pfyNU == null) {
            return null;
        }
        Bitmap bitmapGb = pfyNU.gb(str, bitmap);
        invalidateSelf();
        return bitmapGb;
    }

    public Typeface gb(com.bytedance.adsdk.pFY.ax.ax axVar) {
        Map<String, Typeface> map = this.YM;
        if (map != null) {
            String strGb = axVar.gb();
            if (map.containsKey(strGb)) {
                return map.get(strGb);
            }
            String strPFY = axVar.pFY();
            if (map.containsKey(strPFY)) {
                return map.get(strPFY);
            }
            String str = axVar.gb() + "-" + axVar.ax();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        com.bytedance.adsdk.pFY.pFY.gb gbVarVA = vA();
        if (gbVarVA != null) {
            return gbVarVA.gb(axVar);
        }
        return null;
    }

    private void gb(Canvas canvas) {
        com.bytedance.adsdk.pFY.ax.ax.pFY pfy = this.CJb;
        Czi czi = this.gq;
        if (pfy == null || czi == null) {
            return;
        }
        this.rpe.reset();
        if (!getBounds().isEmpty()) {
            this.rpe.preScale(r2.width() / czi.gq().width(), r2.height() / czi.gq().height());
            this.rpe.preTranslate(r2.left, r2.top);
        }
        pfy.gb(canvas, this.rpe, this.eo);
    }

    private void gb(Canvas canvas, com.bytedance.adsdk.pFY.ax.ax.pFY pfy) {
        if (this.gq == null || pfy == null) {
            return;
        }
        Xia();
        canvas.getMatrix(this.iwK);
        canvas.getClipBounds(this.pst);
        gb(this.pst, this.oD);
        this.iwK.mapRect(this.oD);
        gb(this.oD, this.pst);
        if (this.BPf) {
            this.Xia.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            pfy.gb(this.Xia, (Matrix) null, false);
        }
        this.iwK.mapRect(this.Xia);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        gb(this.Xia, fWidth, fHeight);
        if (!iwK()) {
            RectF rectF = this.Xia;
            Rect rect = this.pst;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.Xia.width());
        int iCeil2 = (int) Math.ceil(this.Xia.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        pFY(iCeil, iCeil2);
        if (this.HzY) {
            this.rpe.set(this.iwK);
            this.rpe.preScale(fWidth, fHeight);
            Matrix matrix = this.rpe;
            RectF rectF2 = this.Xia;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.ixo.eraseColor(0);
            pfy.gb(this.OR, this.rpe, this.eo);
            this.iwK.invert(this.Lb);
            this.Lb.mapRect(this.UF, this.Xia);
            gb(this.UF, this.vA);
        }
        this.nU.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.ixo, this.nU, this.vA, this.MW);
    }

    private void gb(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void gb(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    private void gb(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }
}
