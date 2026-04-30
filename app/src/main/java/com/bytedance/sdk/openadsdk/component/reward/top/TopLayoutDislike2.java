package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.jK.Ofk;
import com.bytedance.sdk.openadsdk.core.jK.gq;
import com.bytedance.sdk.openadsdk.core.jK.jK;
import com.bytedance.sdk.openadsdk.core.model.CJb;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.settings.Db;
import com.bytedance.sdk.openadsdk.core.widget.cHk;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TopLayoutDislike2 extends jK implements gb<TopLayoutDislike2> {
    private boolean hasCutDown;
    private boolean hasShowClose;
    private boolean isVast;
    private gq mCloseBtn;
    private View mImgDislike;
    private ImageView mImgSound;
    private boolean mIsSoundMute;
    private TextView mNextAdTextTv;
    private jK mPlayableNextAd;
    private CharSequence mProgressStr;
    private ImageView mSkipIV;
    private TextView mTextViewCountDown;
    private pFY mTopListener;
    private boolean shouldShowSkipTime;
    private int skipTime;
    private int videoDuration;

    public TopLayoutDislike2(@NonNull Context context) {
        this(context, null);
    }

    public void clickDislike() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.jK, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.jK, android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ImageView getCommonRingBGImageView() {
        gq gqVar = new gq(getContext());
        int iPFY = Lb.pFY(getContext(), 5.0f);
        gqVar.setPadding(iPFY, iPFY, iPFY, iPFY);
        gqVar.setScaleType(ImageView.ScaleType.CENTER);
        gqVar.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.gb());
        return gqVar;
    }

    private void initListener() {
        View view = this.mImgDislike;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_TopLayoutDislike2$1_onClick_07c8465f593befce97bf882266401e5e(view2);
                }

                public void safedk_TopLayoutDislike2$1_onClick_07c8465f593befce97bf882266401e5e(View p0) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.pFY(p0);
                    }
                }
            });
        }
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_TopLayoutDislike2$2_onClick_3ac04b14d259e05ac6c7043f98736e22(view2);
                }

                public void safedk_TopLayoutDislike2$2_onClick_3ac04b14d259e05ac6c7043f98736e22(View p0) {
                    TopLayoutDislike2.this.mIsSoundMute = !r0.mIsSoundMute;
                    TopLayoutDislike2.this.mImgSound.setImageDrawable(TopLayoutDislike2.this.mSkipIV != null ? TopLayoutDislike2.this.mIsSoundMute ? bwT.ax(TopLayoutDislike2.this.getContext(), "tt_reward_full_mute") : bwT.ax(TopLayoutDislike2.this.getContext(), "tt_reward_full_unmute") : TopLayoutDislike2.this.mIsSoundMute ? Is.gb(TopLayoutDislike2.this.getContext(), "tt_mute_wrapper") : Is.gb(TopLayoutDislike2.this.getContext(), "tt_unmute_wrapper"));
                    if (TopLayoutDislike2.this.mImgSound.getDrawable() != null) {
                        TopLayoutDislike2.this.mImgSound.getDrawable().setAutoMirrored(true);
                    }
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        Object tag = TopLayoutDislike2.this.mImgSound.getTag(TopLayoutDislike2.this.mImgSound.getId());
                        TopLayoutDislike2.this.mTopListener.gb(p0, tag instanceof String ? tag.toString() : "nativeClick");
                    }
                    View p02 = TopLayoutDislike2.this.mImgSound;
                    p02.setTag(TopLayoutDislike2.this.mImgSound.getId(), null);
                }
            });
        }
        ImageView imageView2 = this.mSkipIV;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$3;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_TopLayoutDislike2$3_onClick_27400631db877f6de09e30aa42f2ac4b(view2);
                }

                public void safedk_TopLayoutDislike2$3_onClick_27400631db877f6de09e30aa42f2ac4b(View p0) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.gb(p0);
                    }
                }
            });
        } else {
            TextView textView = this.mTextViewCountDown;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$4;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view2);
                        safedk_TopLayoutDislike2$4_onClick_bb506814ec67772454de11ab04684503(view2);
                    }

                    public void safedk_TopLayoutDislike2$4_onClick_bb506814ec67772454de11ab04684503(View p0) {
                        if (TopLayoutDislike2.this.mTopListener != null) {
                            TopLayoutDislike2.this.mTopListener.gb(p0);
                        }
                    }
                });
            }
        }
        gq gqVar = this.mCloseBtn;
        if (gqVar != null) {
            gqVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$5;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_TopLayoutDislike2$5_onClick_ccdece47b8e4c126ceaafe865e66e5a9(view2);
                }

                public void safedk_TopLayoutDislike2$5_onClick_ccdece47b8e4c126ceaafe865e66e5a9(View p0) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.ax(p0);
                    }
                }
            });
        }
        jK jKVar = this.mPlayableNextAd;
        if (jKVar != null) {
            jKVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/top/TopLayoutDislike2$6;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_TopLayoutDislike2$6_onClick_de9ead704de5f29bb914af0dc93be5b7(view2);
                }

                public void safedk_TopLayoutDislike2$6_onClick_de9ead704de5f29bb914af0dc93be5b7(View p0) {
                    if (TopLayoutDislike2.this.mTopListener != null) {
                        TopLayoutDislike2.this.mTopListener.gq(p0);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void initView(com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        int iPFY = Lb.pFY(getContext(), 16.0f);
        int iPFY2 = Lb.pFY(getContext(), 20.0f);
        int iPFY3 = Lb.pFY(getContext(), 28.0f);
        this.mImgSound = getCommonRingBGImageView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iPFY3, iPFY3);
        layoutParams.leftMargin = iPFY;
        layoutParams.topMargin = iPFY2;
        this.mImgSound.setId(YM.VA);
        this.mImgSound.setLayoutParams(layoutParams);
        ImageView commonRingBGImageView = getCommonRingBGImageView();
        this.mImgDislike = commonRingBGImageView;
        commonRingBGImageView.setId(520093713);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iPFY3, iPFY3);
        layoutParams2.topMargin = iPFY2;
        layoutParams2.leftMargin = iPFY;
        this.mImgDislike.setLayoutParams(layoutParams2);
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, 0);
        layoutParams3.weight = 1.0f;
        view.setLayoutParams(layoutParams3);
        Ofk ofk = new Ofk(getContext());
        this.mTextViewCountDown = ofk;
        ofk.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.pFY());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Lb.pFY(getContext(), 28.0f));
        layoutParams4.topMargin = Lb.pFY(getContext(), 20.0f);
        int iPFY4 = Lb.pFY(getContext(), 16.0f);
        layoutParams2.rightMargin = iPFY4;
        layoutParams4.rightMargin = iPFY4;
        int iPFY5 = Lb.pFY(getContext(), 12.0f);
        Lb.pFY(getContext(), 5.0f);
        this.mTextViewCountDown.setPadding(iPFY5, 0, iPFY5, 0);
        this.mTextViewCountDown.setLayoutParams(layoutParams4);
        this.mTextViewCountDown.setGravity(17);
        this.mTextViewCountDown.setTextColor(-1);
        this.mTextViewCountDown.setTextSize(14.0f);
        this.mTextViewCountDown.setVisibility(8);
        jK jKVar = new jK(getContext());
        this.mPlayableNextAd = jKVar;
        jKVar.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, iPFY3);
        layoutParams5.topMargin = Lb.pFY(getContext(), 20.0f);
        layoutParams5.rightMargin = Lb.pFY(getContext(), 16.0f);
        this.mPlayableNextAd.setLayoutParams(layoutParams5);
        this.mPlayableNextAd.setBackground(com.bytedance.sdk.openadsdk.core.widget.gq.pFY());
        this.mPlayableNextAd.setVisibility(8);
        this.mNextAdTextTv = new Ofk(getContext());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, Lb.pFY(getContext(), 28.0f));
        layoutParams6.gravity = 16;
        this.mNextAdTextTv.setLayoutParams(layoutParams6);
        this.mNextAdTextTv.setPadding(iPFY5, 0, 0, 0);
        String strWm = ixo.Wm(bwt);
        if (TextUtils.isEmpty(strWm)) {
            this.mNextAdTextTv.setText(bwT.pFY(getContext(), "tt_multiple_playable_next_ad_tips"));
        } else {
            this.mNextAdTextTv.setText(strWm);
        }
        this.mNextAdTextTv.setGravity(17);
        this.mNextAdTextTv.setTextColor(-1);
        this.mNextAdTextTv.setTextSize(14.0f);
        gq gqVar = new gq(getContext());
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(iPFY5, iPFY5);
        layoutParams7.rightMargin = iPFY5;
        gqVar.setScaleType(ImageView.ScaleType.CENTER);
        layoutParams7.gravity = 16;
        gqVar.setLayoutParams(layoutParams7);
        gqVar.setImageResource(bwT.gq(ZMn.gb(), "tt_ad_arrow_right"));
        this.mPlayableNextAd.addView(this.mNextAdTextTv);
        this.mPlayableNextAd.addView(gqVar);
        ImageView commonRingBGImageView2 = getCommonRingBGImageView();
        this.mSkipIV = commonRingBGImageView2;
        commonRingBGImageView2.setId(520093714);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(iPFY3, iPFY3);
        layoutParams8.topMargin = iPFY2;
        layoutParams8.rightMargin = iPFY;
        this.mSkipIV.setLayoutParams(layoutParams8);
        this.mSkipIV.setScaleType(ImageView.ScaleType.CENTER_CROP);
        gq gqVarPFY = cHk.pFY(getContext());
        this.mCloseBtn = gqVarPFY;
        gqVarPFY.setId(520093708);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams9.gravity = 8388661;
        layoutParams9.topMargin = Lb.pFY(getContext(), 20.0f);
        layoutParams9.rightMargin = Lb.pFY(getContext(), 24.0f);
        this.mCloseBtn.setLayoutParams(layoutParams9);
        this.mCloseBtn.setContentDescription(bwT.gb(getContext(), "tt_ad_close_text"));
        this.mCloseBtn.setVisibility(8);
        addView(this.mImgSound);
        addView(this.mImgDislike);
        addView(view);
        addView(this.mTextViewCountDown);
        addView(this.mPlayableNextAd);
        addView(this.mSkipIV);
        addView(this.mCloseBtn);
    }

    private void updateTime(boolean z) {
        if (this.hasShowClose) {
            return;
        }
        if (this.shouldShowSkipTime) {
            this.mSkipIV.setVisibility(8);
            this.mTextViewCountDown.setVisibility(0);
        } else if (z) {
            this.mTextViewCountDown.setVisibility(0);
            this.mSkipIV.setVisibility(8);
        } else {
            this.mTextViewCountDown.setVisibility(8);
            this.mSkipIV.setVisibility(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void clickSkip() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.performClick();
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void clickSound(String str) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setTag(imageView.getId(), str);
            this.mImgSound.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public View getCloseButton() {
        return this.mCloseBtn;
    }

    public TopLayoutDislike2 load(@NonNull com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        initView(bwt);
        this.mImgDislike.setVisibility(0);
        ((ImageView) this.mImgDislike).setImageResource(bwT.gq(ZMn.gb(), "tt_reward_full_feedback"));
        if (!Db.Bt().Db(String.valueOf(bwt.ItR())) || bwt.HMo() == 5 || bwt.HMo() == 6) {
            this.mSkipIV.setImageResource(bwT.gq(ZMn.gb(), "tt_close_btn"));
        } else {
            this.mSkipIV.setImageResource(bwT.gq(ZMn.gb(), "tt_skip_btn"));
        }
        if (this.mSkipIV.getDrawable() != null) {
            this.mSkipIV.getDrawable().setAutoMirrored(true);
        }
        this.mSkipIV.setVisibility(8);
        this.videoDuration = bwt.hZZ() == null ? 0 : ((int) bwt.hZZ().cHk()) * bwt.hZZ().ED();
        if (CJb.gq(bwt) && bwt.BPf() != null) {
            this.videoDuration = (int) bwt.BPf().pFY();
        } else if (CJb.jK(bwt) && bwt.BPf() != null) {
            this.videoDuration = (int) bwt.BPf().gq();
        }
        if (this.videoDuration <= 0) {
            this.videoDuration = 10;
        }
        if (bwt.azh() != 8 || bwt.MIe() == null) {
            this.skipTime = bwt.zU();
        } else {
            this.skipTime = bwt.RuP();
        }
        if (ixo.ax(bwt)) {
            this.skipTime = ZMn.gq().gb(String.valueOf(bwt.ItR()), bwt.BQT());
            this.videoDuration = bwt.cTe();
        }
        int i = this.skipTime;
        this.shouldShowSkipTime = i == -1 || i >= this.videoDuration;
        if (bwt.QU()) {
            this.mImgDislike.setVisibility(8);
            this.isVast = true;
        }
        this.mTextViewCountDown.setVisibility(4);
        this.mTextViewCountDown.setText("");
        this.mTextViewCountDown.setEnabled(false);
        this.mTextViewCountDown.setClickable(false);
        initListener();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setListener(pFY pfy) {
        this.mTopListener = pfy;
    }

    public void setShouldShowSkipTime(boolean z) {
        this.shouldShowSkipTime = z;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowDislike(boolean z) {
        View view = this.mImgDislike;
        if (view == null || this.isVast) {
            return;
        }
        view.setVisibility(z ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowEndCardNextAd(boolean z, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        jK jKVar = this.mPlayableNextAd;
        if (jKVar != null) {
            jKVar.setVisibility(z ? 0 : 8);
            if (this.mNextAdTextTv == null || !z || bwt == null || bwt.tG() == null) {
                return;
            }
            String strPFY = bwt.tG().pFY();
            if (TextUtils.isEmpty(strPFY)) {
                return;
            }
            this.mNextAdTextTv.setText(strPFY);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowPlayableNextAd(boolean z, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        jK jKVar = this.mPlayableNextAd;
        if (jKVar != null) {
            jKVar.setVisibility(z ? 0 : 8);
            if (this.mNextAdTextTv == null || !z) {
                return;
            }
            String strWm = ixo.Wm(bwt);
            if (TextUtils.isEmpty(strWm)) {
                this.mNextAdTextTv.setText(bwT.pFY(getContext(), "tt_multiple_playable_next_ad_tips"));
            } else {
                this.mNextAdTextTv.setText(strWm);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowSkip(boolean z) {
        TextView textView = this.mTextViewCountDown;
        if (textView == null) {
            return;
        }
        if (!z) {
            textView.setText("");
        }
        if (this.mSkipIV.getVisibility() == 4) {
            return;
        }
        this.hasShowClose = !z;
        this.mSkipIV.setVisibility((z && this.hasCutDown) ? 0 : 8);
        this.mTextViewCountDown.setVisibility(z & (TextUtils.isEmpty(this.mTextViewCountDown.getText()) ^ true) ? 0 : 8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setShowSound(boolean z) {
        ImageView imageView = this.mImgSound;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipEnable(boolean z) {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setEnabled(z);
            this.mSkipIV.setClickable(z);
            return;
        }
        TextView textView = this.mTextViewCountDown;
        if (textView != null) {
            textView.setEnabled(z);
            this.mTextViewCountDown.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipInvisiable() {
        this.mTextViewCountDown.setWidth(20);
        this.mTextViewCountDown.setVisibility(4);
        this.mSkipIV.setVisibility(4);
        this.hasShowClose = true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSoundMute(boolean z) {
        this.mIsSoundMute = z;
        this.mImgSound.setImageDrawable(this.mSkipIV != null ? z ? bwT.ax(getContext(), "tt_reward_full_mute") : bwT.ax(getContext(), "tt_reward_full_unmute") : z ? Is.gb(getContext(), "tt_mute_wrapper") : Is.gb(getContext(), "tt_unmute_wrapper"));
        if (this.mImgSound.getDrawable() != null) {
            this.mImgSound.getDrawable().setAutoMirrored(true);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showCountDownText() {
        this.mTextViewCountDown.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showSkipButton() {
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        this.mTextViewCountDown.setVisibility(8);
    }

    public TopLayoutDislike2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mProgressStr = "";
        setOrientation(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setSkipText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mTextViewCountDown.setVisibility(8);
            return;
        }
        this.mTextViewCountDown.setText(charSequence);
        if (this.mTextViewCountDown.getVisibility() != 0) {
            this.mTextViewCountDown.setVisibility(0);
        }
        ImageView imageView = this.mSkipIV;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        int i;
        if (!TextUtils.isEmpty(charSequence)) {
            this.mProgressStr = charSequence;
        }
        if (this.mSkipIV != null) {
            this.hasCutDown = true;
            if (this.shouldShowSkipTime) {
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + CmcdData.STREAMING_FORMAT_SS);
                updateTime(false);
                return;
            }
            String str = (String) this.mProgressStr;
            try {
                int i2 = this.skipTime;
                if (i2 == 0) {
                    i = Integer.parseInt(str);
                } else {
                    i = i2 - (this.videoDuration - Integer.parseInt(str));
                }
                if (i > 0) {
                    if (this.skipTime == 0) {
                        updateTime(false);
                        return;
                    }
                    this.mTextViewCountDown.setText(i + CmcdData.STREAMING_FORMAT_SS);
                    updateTime(true);
                    return;
                }
                this.mTextViewCountDown.setText(((Object) this.mProgressStr) + CmcdData.STREAMING_FORMAT_SS);
                updateTime(false);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.gb
    public void showCloseButton() {
        setSkipInvisiable();
        this.mSkipIV.setVisibility(8);
        this.mCloseBtn.setVisibility(0);
    }
}
