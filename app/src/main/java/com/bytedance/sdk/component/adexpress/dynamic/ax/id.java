package com.bytedance.sdk.component.adexpress.dynamic.ax;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.cHk.lK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import com.smartdigimkt.f3.b;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class id extends FrameLayout implements Ofk {
    private com.bytedance.sdk.component.adexpress.cHk.fw Czi;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.LQ Is;
    private boolean LQ;
    private View.OnTouchListener Ofk;
    private com.bytedance.sdk.component.adexpress.pFY.Db Rct;
    private com.bytedance.sdk.component.adexpress.dynamic.gq.Czi ax;
    private String cHk;
    private Context gb;
    private View gq;
    private int id;
    private Czi jK;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK pFY;

    public id(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi) {
        super(context);
        this.gb = context;
        this.pFY = jKVar;
        this.ax = czi;
        Czi();
    }

    private void Czi() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.cHk = this.ax.HzY();
        this.id = this.ax.we();
        this.LQ = this.ax.VsY();
        Czi cziGb = LQ.gb(this.gb, this.pFY, this.ax, this.Is, this.Rct);
        this.jK = cziGb;
        if (cziGb != null) {
            this.gq = cziGb.ax();
            if (this.ax.jnv()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.cHk, "6")) {
                if (!this.ax.tR() || TextUtils.isEmpty(this.ax.sNp())) {
                    this.Czi = new com.bytedance.sdk.component.adexpress.cHk.fw(this.gb, Color.parseColor("#99000000"));
                } else {
                    this.Czi = new com.bytedance.sdk.component.adexpress.cHk.fw(this.gb, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(this.ax.sNp()));
                }
                FrameLayout frameLayout = new FrameLayout(this.gb);
                frameLayout.addView(this.Czi, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.id.1
                    @Override // java.lang.Runnable
                    public void run() {
                        id.this.Czi.pFY();
                    }
                });
            }
            if (gb(this.cHk) && com.bytedance.sdk.component.adexpress.gq.pFY()) {
                int color = Color.parseColor("#99000000");
                if (this.ax.tR() && !TextUtils.isEmpty(this.ax.sNp())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(this.ax.sNp());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.gb);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.jK.ax());
            gb(this.jK.ax());
            setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private boolean Ofk() {
        return (this.ax.VsY() || TextUtils.equals(b.j, this.cHk) || TextUtils.equals("16", this.cHk) || TextUtils.equals("17", this.cHk) || TextUtils.equals("18", this.cHk) || TextUtils.equals("20", this.cHk) || TextUtils.equals("29", this.cHk) || TextUtils.equals("10", this.cHk)) ? false : true;
    }

    private boolean gb(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void id() {
        if (this.Ofk != null) {
            setOnClickListener((View.OnClickListener) this.pFY.getDynamicClickListener());
            performClick();
            if (this.ax.yF()) {
                return;
            }
            setVisibility(8);
        }
    }

    public void ax() {
        Czi czi = this.jK;
        if (czi != null) {
            czi.gb();
        }
    }

    public void cHk() {
        if (this.gq != null && TextUtils.equals(this.cHk, "2")) {
            View view = this.gq;
            if (view instanceof com.bytedance.sdk.component.adexpress.cHk.ax) {
                ((com.bytedance.sdk.component.adexpress.cHk.ax) view).gq();
            }
        }
    }

    public void gq() {
        Czi czi = this.jK;
        if (czi != null) {
            czi.pFY();
        }
    }

    public void jK() {
        if (this.gq != null && TextUtils.equals(this.cHk, "2")) {
            View view = this.gq;
            if (view instanceof com.bytedance.sdk.component.adexpress.cHk.ax) {
                ((com.bytedance.sdk.component.adexpress.cHk.ax) view).ax();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.Ofk instanceof com.bytedance.sdk.component.adexpress.dynamic.ax.gb.ax) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk
    public void pFY() {
        if (Ofk()) {
            setOnClickListener((View.OnClickListener) this.pFY.getDynamicClickListener());
            performClick();
            if (this.ax.yF()) {
                return;
            }
            setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Czi czi = this.jK;
            if (czi != null) {
                czi.pFY();
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public id(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jK jKVar, com.bytedance.sdk.component.adexpress.dynamic.gq.Czi czi, com.bytedance.sdk.component.adexpress.dynamic.gq.LQ lq, com.bytedance.sdk.component.adexpress.pFY.Db db) {
        super(context);
        this.gb = context;
        this.pFY = jKVar;
        this.ax = czi;
        this.Is = lq;
        this.Rct = db;
        Czi();
    }

    private void gb(ViewGroup viewGroup) {
        if (this.gq == null) {
            return;
        }
        String str = this.cHk;
        str.getClass();
        switch (str) {
            case "0":
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.jK(this, this.id);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "1":
            case "6":
                if (!this.ax.tR() || TextUtils.isEmpty(this.ax.sNp())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.cHk(this);
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.pFY(this, this);
                break;
            case "5":
                if (this.ax.tR() && !TextUtils.isEmpty(this.ax.sNp())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.gq.Czi.gb(this.ax.sNp()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.ax(this);
                this.gq.setTag(2);
                break;
            case "8":
            case "11":
                this.pFY.setClipChildren(false);
                this.pFY.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.pFY.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.cHk(this);
                break;
            case "9":
            case "17":
                this.gq.setTag(2);
                break;
            case "10":
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.gq(this, this.id, this.LQ);
                break;
            case "12":
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.ax(this);
                this.gq.setTag(2);
                break;
            case "13":
            case "24":
                if (this.cHk.equals("24") && com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    this.pFY.setClipChildren(false);
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.cHk(this);
                    break;
                } else {
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.jK(this, this.id);
                    break;
                }
                break;
            case "14":
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.pFY(this, this);
                break;
            case "16":
                View view = this.gq;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.cHk.BPf) && ((com.bytedance.sdk.component.adexpress.cHk.BPf) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.cHk.BPf) this.gq).getShakeLayout().setTag(2);
                }
                this.gq.setTag(2);
                break;
            case "18":
                View view2 = this.gq;
                if (view2 != null && (view2 instanceof lK) && ((lK) view2).getWriggleLayout() != null) {
                    ((lK) this.gq).getWriggleLayout().setTag(2);
                }
                this.gq.setTag(2);
                break;
            case "20":
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.gb(this, this.id, viewGroup);
                break;
            case "22":
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.Ofk(this, this.LQ);
                    break;
                } else {
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.Czi(this, this.id, viewGroup);
                    break;
                }
                break;
            case "23":
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.cHk(this);
                    break;
                }
                break;
            case "25":
                if (com.bytedance.sdk.component.adexpress.gq.pFY()) {
                    this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.Ofk(this, this.LQ);
                    break;
                }
                break;
            case "29":
                View view3 = this.gq;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.cHk.cHk) && ((com.bytedance.sdk.component.adexpress.cHk.cHk) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.cHk.cHk) this.gq).getShakeView().setTag(2);
                }
                this.Ofk = new com.bytedance.sdk.component.adexpress.dynamic.ax.gb.jK(this, this.id);
                break;
        }
        View.OnTouchListener onTouchListener = this.Ofk;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (Ofk()) {
            this.gq.setTag(2);
            setOnClickListener((View.OnClickListener) this.pFY.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.ax.Ofk
    public void gb() {
        if (TextUtils.equals(this.cHk, "6")) {
            com.bytedance.sdk.component.adexpress.cHk.fw fwVar = this.Czi;
            if (fwVar != null) {
                fwVar.ax();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.id.2
                    @Override // java.lang.Runnable
                    public void run() {
                        id.this.id();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.cHk, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.ax.id.3
                @Override // java.lang.Runnable
                public void run() {
                    id.this.id();
                }
            }, 400L);
        } else {
            id();
        }
    }
}
