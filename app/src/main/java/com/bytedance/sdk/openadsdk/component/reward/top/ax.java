package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax extends View implements gb<ax> {
    private gb<ax> gb;

    public ax(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public ax gb(@NonNull bwT bwt) {
        if (this.gb == null) {
            TopLayoutDislike2 topLayoutDislike2M4320load = new TopLayoutDislike2(getContext()).load(bwt);
            this.gb = topLayoutDislike2M4320load;
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                gb(topLayoutDislike2M4320load, (ViewGroup) parent);
            }
        }
        return this;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public ax(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void clickSkip() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void clickSound(String str) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.clickSound(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public View getCloseButton() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            return gbVar.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.gb;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setListener(pFY pfy) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setListener(pfy);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowDislike(boolean z) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setShowDislike(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowEndCardNextAd(boolean z, bwT bwt) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setShowEndCardNextAd(z, bwt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowPlayableNextAd(boolean z, bwT bwt) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setShowPlayableNextAd(z, bwt);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowSkip(boolean z) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setShowSkip(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowSound(boolean z) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setShowSound(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipEnable(boolean z) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setSkipEnable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipInvisiable() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipText(CharSequence charSequence) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSoundMute(boolean z) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showCloseButton() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showCountDownText() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showSkipButton() {
        gb<ax> gbVar = this.gb;
        if (gbVar != null) {
            gbVar.showSkipButton();
        }
    }

    public ax(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void gb(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(YM.Cl);
        }
    }
}
