package com.bytedance.sdk.component.adexpress.cHk;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class cHk extends ED {
    private CJb gb;

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.cHk.ED, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void gb(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        CJb cJb = new CJb(context, com.bytedance.sdk.component.adexpress.ax.gb.ax(context), i, i2, i3, jSONObject);
        this.gb = cJb;
        addView(cJb);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.gb.setLayoutParams(layoutParams);
    }

    public CJb getShakeView() {
        return this.gb;
    }

    public void setShakeText(String str) {
        if (this.gb == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.gb.setShakeText("");
        } else {
            this.gb.setShakeText(str);
        }
    }

    public cHk(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        gb(context, i, i2, i3, jSONObject);
    }
}
