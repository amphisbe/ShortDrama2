package com.bytedance.adsdk.ugeno.cHk;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.bytedance.adsdk.ugeno.Ofk.ax;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class gb<T> extends FrameLayout implements ax.gq {
    private static final Interpolator rpe = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.cHk.gb.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private int BPf;
    private int CJb;
    private int Czi;
    private boolean Db;
    private FrameLayout ED;
    private float Is;
    private String LQ;
    private final Runnable OR;
    private int Ofk;
    private boolean Rct;
    private C0196gb Wm;
    private boolean YM;
    private boolean ZMn;
    protected Context ax;
    private com.bytedance.adsdk.ugeno.cHk.gb.gb bwT;
    private int cHk;
    private int eo;
    private int fw;
    protected List<T> gb;
    private int gq;
    private int id;
    private final Runnable ixo;
    private int jK;
    private boolean kf;
    private Scroller lK;
    private com.bytedance.adsdk.ugeno.cHk.ax lw;
    protected com.bytedance.adsdk.ugeno.Ofk.ax pFY;
    private boolean pn;

    public class ax extends com.bytedance.adsdk.ugeno.Ofk.ax {
        public ax(Context context) {
            super(context);
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.ax, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!gb.this.kf) {
                return false;
            }
            try {
                if (gb.this.eo != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(gb(motionEvent));
                gb(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.ax, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!gb.this.kf) {
                return false;
            }
            try {
                return gb.this.eo == 1 ? super.onTouchEvent(gb(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        private MotionEvent gb(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.cHk.gb$gb, reason: collision with other inner class name */
    public class C0196gb extends com.bytedance.adsdk.ugeno.Ofk.pFY {
        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public int gb(Object obj) {
            return -2;
        }

        public C0196gb() {
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public boolean gb(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public int gb() {
            if (gb.this.pn) {
                return 1024;
            }
            return gb.this.gb.size();
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public Object gb(ViewGroup viewGroup, int i) {
            View viewGb = gb.this.gb(i, gq.gb(gb.this.pn, i, gb.this.gb.size()));
            viewGroup.addView(viewGb);
            return viewGb;
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public void gb(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.Ofk.pFY
        public float gb(int i) {
            if (gb.this.Is <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / gb.this.Is;
        }
    }

    public class pFY extends Scroller {
        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            super.startScroll(i, i2, i3, i4, gb.this.cHk);
        }

        public pFY(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, gb.this.cHk);
        }
    }

    public abstract View LQ(int i);

    @Override // com.bytedance.adsdk.ugeno.Ofk.ax.gq
    public void Rct(int i) {
        if (i == 1 && this.YM) {
            cHk();
        }
        com.bytedance.adsdk.ugeno.cHk.ax axVar = this.lw;
        if (axVar != null) {
            axVar.gb(this.pn, i);
        }
    }

    public gb Czi(int i) {
        this.Czi = i;
        gb(this.LQ, i, this.Ofk, this.id, true);
        return this;
    }

    public void Db(int i) {
        gb(this.LQ, this.Czi, this.Ofk, this.id, true);
        if (this.Wm == null) {
            this.Wm = new C0196gb();
            this.pFY.gb((ax.gq) this);
            this.pFY.setAdapter(this.Wm);
        }
        if (this.pn) {
            if (i >= 1024) {
                this.pFY.gb(512, false);
                return;
            } else {
                this.pFY.gb(i, true);
                return;
            }
        }
        if (i < 0 || i >= this.gb.size()) {
            return;
        }
        this.pFY.gb(i, true);
    }

    @Override // com.bytedance.adsdk.ugeno.Ofk.ax.gq
    public void Is(int i) {
        int i2;
        if (this.lw != null) {
            int iGb = gq.gb(this.pn, i, this.gb.size());
            i2 = i;
            this.lw.gb(this.pn, iGb, i2, iGb == 0, iGb == this.gb.size() - 1);
        } else {
            i2 = i;
        }
        if (this.Rct) {
            this.bwT.gb(i2);
        }
    }

    public gb<T> Ofk(int i) {
        this.Ofk = i;
        gb(this.LQ, this.Czi, i, this.id, true);
        return this;
    }

    public gb ax(float f) {
        this.bwT.setIndicatorX(f);
        return this;
    }

    public gb cHk(int i) {
        this.bwT.setUnSelectedColor(i);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.Db) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.YM) {
                    jK();
                }
            } else if (action == 0) {
                cHk();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.Ofk.ax gb() {
        return new ax(getContext());
    }

    public com.bytedance.adsdk.ugeno.Ofk.pFY getAdapter() {
        return this.pFY.getAdapter();
    }

    public int getCurrentItem() {
        return this.pFY.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.Ofk.ax getViewPager() {
        return this.pFY;
    }

    public gb gq(float f) {
        this.bwT.setIndicatorY(f);
        return this;
    }

    public gb id(int i) {
        this.id = i;
        gb(this.LQ, this.Czi, this.Ofk, i, true);
        return this;
    }

    public gb jK(int i) {
        this.bwT.setSelectedColor(i);
        return this;
    }

    public gb pFY(float f) {
        this.bwT.setIndicatorHeight((int) f);
        return this;
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.cHk.ax axVar) {
        this.lw = axVar;
    }

    public void setTwoItems(boolean z) {
        this.ZMn = z;
    }

    public gb(Context context) {
        super(context);
        this.gb = new CopyOnWriteArrayList();
        this.gq = 2000;
        this.jK = 500;
        this.cHk = 500;
        this.Czi = 0;
        this.Ofk = -1;
        this.id = -1;
        this.LQ = "normal";
        this.Is = 1.0f;
        this.Rct = true;
        this.Db = true;
        this.pn = true;
        this.kf = true;
        this.fw = 0;
        this.BPf = 0;
        this.CJb = 0;
        this.eo = 0;
        this.ixo = new Runnable() { // from class: com.bytedance.adsdk.ugeno.cHk.gb.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = gb.this.pFY.getCurrentItem() + 1;
                if (gb.this.pn) {
                    if (currentItem >= 1024) {
                        gb.this.pFY.gb(512, false);
                        return;
                    } else {
                        gb.this.pFY.gb(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.Ofk.pFY adapter = gb.this.pFY.getAdapter();
                if (adapter != null) {
                    if (currentItem >= adapter.gb()) {
                        gb.this.pFY.gb(0, false);
                    } else {
                        gb.this.pFY.gb(currentItem, true);
                    }
                }
            }
        };
        this.OR = new Runnable() { // from class: com.bytedance.adsdk.ugeno.cHk.gb.3
            @Override // java.lang.Runnable
            public void run() {
                if (gb.this.Db) {
                    int currentItem = gb.this.pFY.getCurrentItem() + 1;
                    if (gb.this.pn) {
                        if (currentItem >= 1024) {
                            gb.this.pFY.gb(512, false);
                        } else {
                            gb.this.pFY.gb(currentItem, true);
                        }
                        gb gbVar = gb.this;
                        gbVar.postDelayed(gbVar.OR, gb.this.gq);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.Ofk.pFY adapter = gb.this.pFY.getAdapter();
                    if (adapter != null) {
                        if (currentItem >= adapter.gb()) {
                            gb.this.pFY.gb(0, false);
                            gb gbVar2 = gb.this;
                            gbVar2.postDelayed(gbVar2.OR, gb.this.gq);
                        } else {
                            gb.this.pFY.gb(currentItem, true);
                            gb gbVar3 = gb.this;
                            gbVar3.postDelayed(gbVar3.OR, gb.this.gq);
                        }
                    }
                }
            }
        };
        this.ax = context;
        this.ED = new FrameLayout(context);
        this.pFY = gb();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.ED.addView(this.pFY, layoutParams);
        addView(this.ED);
    }

    public gb ax(int i) {
        this.cHk = i;
        if (this.lK == null) {
            this.lK = new pFY(this.ax, rpe);
        }
        this.pFY.setScroller(this.lK);
        return this;
    }

    public void cHk() {
        removeCallbacks(this.OR);
    }

    public gb gb(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.bwT = new com.bytedance.adsdk.ugeno.cHk.gb.ax(this.ax);
        } else {
            this.bwT = new com.bytedance.adsdk.ugeno.cHk.gb.pFY(this.ax);
        }
        addView(this.bwT, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public gb gq(int i) {
        this.gq = i;
        jK();
        return this;
    }

    public gb jK(float f) {
        this.Is = f;
        return this;
    }

    public gb pFY() {
        this.bwT.gb();
        return this;
    }

    private boolean Czi() {
        return this.gb.size() <= 2 && this.pn;
    }

    public gb jK(boolean z) {
        this.YM = z;
        return this;
    }

    public gb pFY(String str) {
        this.bwT.setIndicatorDirection(str);
        return this;
    }

    public gb gq(boolean z) {
        this.bwT.setLoop(z);
        if (this.pn != z) {
            int iGb = gq.gb(z, this.pFY.getCurrentItem(), this.gb.size());
            this.pn = z;
            C0196gb c0196gb = this.Wm;
            if (c0196gb != null) {
                c0196gb.ax();
                this.pFY.setCurrentItem(iGb);
            }
        }
        return this;
    }

    public void jK() {
        removeCallbacks(this.OR);
        postDelayed(this.OR, this.gq);
    }

    public gb pFY(int i) {
        this.jK = i;
        return this;
    }

    public gb pFY(boolean z) {
        this.kf = z;
        return this;
    }

    public gb ax(boolean z) {
        this.Rct = z;
        return this;
    }

    public gb gb(float f) {
        this.bwT.setIndicatorWidth((int) f);
        return this;
    }

    public gb ax(String str) {
        this.LQ = str;
        gb(str, this.Czi, this.Ofk, this.id, true);
        return this;
    }

    public gb gb(int i) {
        this.eo = i;
        return this;
    }

    public gb gb(boolean z) {
        this.Db = z;
        jK();
        return this;
    }

    public void ax() {
        int i;
        gb(this.LQ, this.Czi, this.Ofk, this.id, true);
        if (this.Wm == null) {
            this.Wm = new C0196gb();
            this.pFY.gb((ax.gq) this);
            this.pFY.setAdapter(this.Wm);
        }
        int i2 = this.fw;
        if (i2 < 0 || i2 >= this.gb.size()) {
            this.fw = 0;
        }
        if (this.pn) {
            i = this.fw + 512;
        } else {
            i = this.fw;
        }
        this.pFY.gb(i, true);
        if (!this.pn) {
            Is(i);
        }
        if (this.Db) {
            jK();
        }
    }

    public void gb(String str, int i, int i2, int i3, boolean z) {
        C0196gb c0196gb = this.Wm;
        if (c0196gb != null) {
            c0196gb.ax();
        }
        this.pFY.setPageMargin(i);
        if (i2 > 0 || i3 > 0) {
            if (this.eo == 1) {
                this.pFY.setPadding(0, i2 + i, 0, i3 + i);
            } else {
                this.pFY.setPadding(i2 + i, 0, i3 + i, 0);
            }
            this.ED.setClipChildren(false);
            this.pFY.setClipChildren(false);
            this.pFY.setClipToPadding(false);
        }
        if (this.eo == 1) {
            com.bytedance.adsdk.ugeno.cHk.pFY.gq gqVar = new com.bytedance.adsdk.ugeno.cHk.pFY.gq();
            gqVar.gb(str);
            this.pFY.gb(true, (ax.jK) gqVar);
            this.pFY.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.pFY.gb(false, (ax.jK) new com.bytedance.adsdk.ugeno.cHk.pFY.ax());
        } else if (TextUtils.equals(str, "cube")) {
            this.pFY.gb(false, (ax.jK) new com.bytedance.adsdk.ugeno.cHk.pFY.gb());
        } else if (TextUtils.equals(str, "fade")) {
            this.pFY.gb(false, (ax.jK) new com.bytedance.adsdk.ugeno.cHk.pFY.pFY());
        } else {
            this.pFY.gb(false, (ax.jK) null);
        }
        this.pFY.setOffscreenPageLimit((int) this.Is);
    }

    public void gq() {
        cHk();
        if (this.Wm != null) {
            this.pFY.pFY((ax.gq) this);
            this.pFY.setAdapter(null);
            this.Wm = null;
            this.pFY.removeAllViews();
            this.gb.clear();
            this.bwT.ax();
        }
    }

    public View gb(int i, int i2) {
        if (this.gb.size() == 0) {
            return new View(getContext());
        }
        View viewLQ = LQ(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewLQ instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (Czi()) {
            viewLQ.setTag("two_items_tag");
        }
        if (viewLQ.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewLQ.getParent()).removeView(viewLQ);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewLQ, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (Czi()) {
            frameLayout.setTag(Integer.valueOf(i));
        }
        return frameLayout;
    }

    public gb<T> gb(T t) {
        if (t != null) {
            this.gb.add(t);
            if (this.Rct) {
                this.bwT.pFY();
            }
        }
        C0196gb c0196gb = this.Wm;
        if (c0196gb != null) {
            c0196gb.ax();
            this.bwT.gb(this.fw, this.pFY.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.Ofk.ax.gq
    public void gb(int i, float f, int i2) {
        com.bytedance.adsdk.ugeno.cHk.ax axVar = this.lw;
        if (axVar != null) {
            boolean z = this.pn;
            axVar.gb(z, gq.gb(z, i, this.gb.size()), f, i2);
        }
        if (Czi()) {
            gb(i, findViewWithTag(Integer.valueOf(i)));
            if (f > 0.0f) {
                int i3 = i + 1;
                gb(i3, findViewWithTag(Integer.valueOf(i3)));
            }
        }
    }

    private void gb(int i, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.gb.get(gq.gb(true, i, this.gb.size()));
            if (t == null) {
                return;
            }
            if (t instanceof com.bytedance.adsdk.ugeno.pFY.ax) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.pFY.ax) t).Is();
            } else if (t instanceof View) {
                viewFindViewWithTag = (View) t;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
