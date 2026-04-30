package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.bytedance.sdk.component.utils.rpe;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends TextSwitcher implements ViewSwitcher.ViewFactory, rpe.gb {
    private int Czi;
    private int Db;
    private int Is;
    private int LQ;
    private int Ofk;
    private int Rct;
    private int ax;
    private TextView cHk;
    Animation.AnimationListener gb;
    private final int gq;
    private float id;
    private Context jK;
    private List<String> pFY;
    private Handler pn;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    public void gb() {
        int i = this.Rct;
        if (i == 1) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.bwT.id(this.jK, "tt_text_animation_y_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.bwT.id(this.jK, "tt_text_animation_y_out"));
        } else if (i == 0) {
            setInAnimation(getContext(), com.bytedance.sdk.component.utils.bwT.id(this.jK, "tt_text_animation_x_in"));
            setOutAnimation(getContext(), com.bytedance.sdk.component.utils.bwT.id(this.jK, "tt_text_animation_x_in"));
            getInAnimation().setInterpolator(new LinearInterpolator());
            getOutAnimation().setInterpolator(new LinearInterpolator());
            getInAnimation().setAnimationListener(this.gb);
            getOutAnimation().setAnimationListener(this.gb);
        }
        this.pn.sendEmptyMessage(1);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(getContext());
        this.cHk = textView;
        textView.setTextColor(this.Ofk);
        this.cHk.setTextSize(this.id);
        this.cHk.setMaxLines(this.LQ);
        this.cHk.setTextAlignment(this.Db);
        return this.cHk;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(com.bytedance.sdk.component.adexpress.dynamic.jK.Is.pFY(this.pFY.get(this.Is), this.id, false)[0], 1073741824), i);
        } catch (Exception unused) {
            super.onMeasure(i, i2);
        }
    }

    public void pFY() {
        List<String> list = this.pFY;
        if (list == null || list.size() <= 0) {
            return;
        }
        int i = this.ax;
        this.ax = i + 1;
        this.Is = i;
        setText(this.pFY.get(i));
        if (this.ax > this.pFY.size() - 1) {
            this.ax = 0;
        }
    }

    public void setAnimationDuration(int i) {
        this.Czi = i;
    }

    public void setAnimationText(List<String> list) {
        this.pFY = list;
    }

    public void setAnimationType(int i) {
        this.Rct = i;
    }

    public void setMaxLines(int i) {
        this.LQ = i;
    }

    public void setTextColor(int i) {
        this.Ofk = i;
    }

    public void setTextSize(float f) {
        this.id = f;
    }

    public gb(Context context, int i, float f, int i2, int i3) {
        super(context);
        this.pFY = new ArrayList();
        this.ax = 0;
        this.gq = 1;
        this.pn = new rpe(Looper.getMainLooper(), this);
        this.gb = new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.cHk.gb.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (gb.this.cHk != null) {
                    gb.this.cHk.setText("");
                }
            }
        };
        this.jK = context;
        this.Ofk = i;
        this.id = f;
        this.LQ = i2;
        this.Db = i3;
        ax();
    }

    private void ax() {
        setFactory(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.pn.sendEmptyMessageDelayed(1, this.Czi);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.pn.removeMessages(1);
    }

    @Override // com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what != 1) {
            return;
        }
        pFY();
        this.pn.sendEmptyMessageDelayed(1, this.Czi);
    }
}
