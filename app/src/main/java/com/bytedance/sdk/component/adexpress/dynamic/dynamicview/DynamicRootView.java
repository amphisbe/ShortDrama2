package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.gq, com.bytedance.sdk.component.adexpress.theme.gb {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private jK dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.cHk.gb mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.pFY.Is mRenderListener;
    private com.bytedance.sdk.component.adexpress.pFY.Db mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.pFY muteListener;
    protected final com.bytedance.sdk.component.adexpress.pFY.pn renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.ax> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.jK videoListener;
    public View videoView;

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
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

    public jK renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, ViewGroup viewGroup, int i) {
        if (ofk == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> listIs = ofk.Is();
        jK jKVarGb = com.bytedance.sdk.component.adexpress.dynamic.gb.pFY.gb(this.mContext, this, ofk);
        if (jKVarGb instanceof pst) {
            callBackRenderFail(i == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(ofk);
        jKVarGb.ax();
        if (viewGroup != null) {
            viewGroup.addView(jKVarGb);
            setClipChildren(viewGroup, ofk);
        }
        if (listIs == null || listIs.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk> it = listIs.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), jKVarGb, i);
        }
        return jKVarGb;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        for (int i3 = 0; i3 < this.timeOutListener.size(); i3++) {
            if (this.timeOutListener.get(i3) != null) {
                this.timeOutListener.get(i3).gb(charSequence, i == 1, i2, z);
            }
        }
    }

    private boolean checkSizeValid() {
        jK jKVar = this.dynamicBaseWidget;
        return jKVar.jK > 0.0f && jKVar.cHk > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !ofk.Wm()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible(jK jKVar, int i) {
        if (jKVar == null) {
            return;
        }
        if (jKVar.getBeginInvisibleAndShow()) {
            jKVar.setVisibility(i);
            View view = jKVar.kf;
            if (view != null) {
                view.setVisibility(i);
            }
        }
        int childCount = jKVar.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            if (jKVar.getChildAt(i2) instanceof jK) {
                beginShowFromInvisible((jK) jKVar.getChildAt(i2), i);
            }
        }
    }

    public void callBackRenderFail(int i, String str) {
        this.renderResult.gb(false);
        this.renderResult.pFY(i);
        this.renderResult.gb(str);
        this.mRenderListener.gb(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.cHk.gb getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.pFY.Is getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.pFY.Db getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.ax> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.gb
    public void onThemeChanged(int i) {
        jK jKVar = this.dynamicBaseWidget;
        if (jKVar == null) {
            return;
        }
        jKVar.gb(i);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void onvideoComplate() {
        try {
            this.videoListener.gb();
        } catch (Exception unused) {
        }
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.pFY(view);
    }

    public void setLogoUnionHeight(int i) {
        this.logoUnionHeight = i;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.pFY pfy) {
        this.muteListener = pfy;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.pFY.Is is) {
        this.mRenderListener = is;
        this.mDynamicClickListener.gb(is);
    }

    public void setScoreCountWithIcon(int i) {
        this.scoreCountWithIcon = i;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setSoundMute(boolean z) {
        com.bytedance.sdk.component.adexpress.dynamic.pFY pfy = this.muteListener;
        if (pfy != null) {
            pfy.setSoundMute(z);
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.ax axVar) {
        this.timeOutListener.add(axVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.gq
    public void setTimeUpdate(int i) {
        this.videoListener.setTimeUpdate(i);
    }

    public void setTimedown(int i) {
        this.timedown = i;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.jK jKVar) {
        this.videoListener = jKVar;
    }

    public void updateRenderInfoForVideo(double d, double d2, double d3, double d4, float f) {
        this.renderResult.ax(d);
        this.renderResult.gq(d2);
        this.renderResult.jK(d3);
        this.renderResult.cHk(d4);
        this.renderResult.gb(f);
        this.renderResult.pFY(f);
        this.renderResult.ax(f);
        this.renderResult.gq(f);
    }

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.pFY.Db db, com.bytedance.sdk.component.adexpress.dynamic.cHk.gb gbVar) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.pFY.pn pnVar = new com.bytedance.sdk.component.adexpress.pFY.pn();
        this.renderResult = pnVar;
        pnVar.gb(2);
        this.mDynamicClickListener = gbVar;
        gbVar.gb(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.gb(this);
        this.mIsMute = z;
        this.mRenderRequest = db;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk) {
        com.bytedance.sdk.component.adexpress.dynamic.gq.cHk chkJK;
        com.bytedance.sdk.component.adexpress.dynamic.gq.jK jKVarLQ = ofk.LQ();
        if (jKVarLQ == null || (chkJK = jKVarLQ.jK()) == null) {
            return;
        }
        this.renderResult.pFY(chkJK.EHN());
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.gq.Ofk ofk, int i) {
        this.dynamicBaseWidget = renderDynamicView(ofk, this, i);
        this.renderResult.gb(true);
        this.renderResult.gb(this.dynamicBaseWidget.jK);
        this.renderResult.pFY(this.dynamicBaseWidget.cHk);
        this.renderResult.gb(this.videoView);
        this.mRenderListener.gb(this.renderResult);
    }
}
