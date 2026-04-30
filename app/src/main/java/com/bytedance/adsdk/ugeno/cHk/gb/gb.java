package com.bytedance.adsdk.ugeno.cHk.gb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.bytedance.adsdk.ugeno.cHk.gq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class gb extends LinearLayout {
    private int Czi;
    private float Is;
    private float LQ;
    private boolean Ofk;
    private String Rct;
    protected int ax;
    private int cHk;
    protected Context gb;
    private List<View> gq;
    private int id;
    private int jK;
    protected int pFY;

    public abstract Drawable pFY(int i);

    public void pFY() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof pFY) {
            this.ax = this.pFY;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.pFY, this.ax);
        if (getOrientation() == 1) {
            int i = this.Czi;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.Czi;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(pFY(this.cHk));
        this.gq.add(view);
    }

    public void ax() {
        this.gq.clear();
        removeAllViews();
    }

    public void gb(int i, int i2) {
        Iterator<View> it = this.gq.iterator();
        while (it.hasNext()) {
            it.next().setBackground(pFY(this.cHk));
        }
        if (i < 0 || i >= this.gq.size()) {
            i = 0;
        }
        if (this.gq.size() > 0) {
            this.gq.get(i).setBackground(pFY(this.jK));
            this.id = i2;
        }
    }

    public int getSize() {
        return this.gq.size();
    }

    public void setIndicatorDirection(String str) {
        this.Rct = str;
        if (TextUtils.equals(str, "column")) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorHeight(int i) {
        this.ax = i;
    }

    public void setIndicatorWidth(int i) {
        this.pFY = i;
    }

    public void setIndicatorX(float f) {
        this.LQ = f;
    }

    public void setIndicatorY(float f) {
        this.Is = f;
    }

    public void setLoop(boolean z) {
        this.Ofk = z;
    }

    public void setSelectedColor(int i) {
        this.jK = i;
    }

    public void setUnSelectedColor(int i) {
        this.cHk = i;
    }

    public gb(Context context) {
        super(context);
        this.jK = SupportMenu.CATEGORY_MASK;
        this.cHk = -16776961;
        this.Czi = 5;
        this.pFY = 40;
        this.ax = 20;
        this.Rct = "row";
        this.gb = context;
        this.gq = new ArrayList();
        setOrientation(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        layoutParams.topMargin = (int) (((int) ((height * r5) / 100.0f)) - ((getHeight() * this.Is) / 100.0f));
        layoutParams.leftMargin = (int) (((int) ((width * r0) / 100.0f)) - ((width2 * this.LQ) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public void gb() {
        post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.cHk.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                gb.this.gq();
            }
        });
    }

    public void gb(int i) {
        if (this instanceof pFY) {
            this.ax = this.pFY;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.pFY, this.ax);
        if (getOrientation() == 1) {
            int i2 = this.Czi;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.Czi;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.pFY, this.ax);
        if (getOrientation() == 1) {
            int i4 = this.Czi;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.Czi;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int iGb = gq.gb(this.Ofk, this.id, this.gq.size());
        int iGb2 = gq.gb(this.Ofk, i, this.gq.size());
        if (this.gq.size() == 0) {
            iGb2 = 0;
        }
        if (!this.gq.isEmpty() && gq.gb(iGb, this.gq) && gq.gb(iGb2, this.gq)) {
            this.gq.get(iGb).setBackground(pFY(this.cHk));
            this.gq.get(iGb).setLayoutParams(layoutParams2);
            this.gq.get(iGb2).setBackground(pFY(this.jK));
            this.gq.get(iGb2).setLayoutParams(layoutParams);
            this.id = i;
        }
    }
}
