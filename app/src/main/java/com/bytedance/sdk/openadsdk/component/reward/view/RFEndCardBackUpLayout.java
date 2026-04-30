package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.jK.ax {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.gb.gb adContext;
    private PAGLogoView adLogo;
    private ZMn ivIcon;
    private boolean mInit;
    private YM rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk tvDesc;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk tvDownload;
    private TextView tvTitle;

    public static final class gb extends Drawable {
        private final int ax;
        Path gb = new Path();
        private final Drawable pFY;

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.gb);
            canvas.drawColor(-1);
            this.pFY.draw(canvas);
        }

        public gb(Context context) {
            this.pFY = bwT.ax(context, "tt_ad_bg_header_gradient");
            this.ax = Lb.pFY(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            float f = i3;
            this.pFY.setBounds(i, i2, i3, (int) (((1.0f * f) / this.pFY.getIntrinsicWidth()) * this.pFY.getIntrinsicHeight()));
            this.gb.reset();
            Path path = this.gb;
            RectF rectF = new RectF(0.0f, 0.0f, f, i4);
            int i5 = this.ax;
            path.addRoundRect(rectF, i5, i5, Path.Direction.CCW);
        }
    }

    private void initData(com.bytedance.sdk.openadsdk.core.model.bwT bwt, com.bytedance.sdk.openadsdk.core.jK.Ofk ofk) {
        setDownloadButtonData(ofk, bwt, -1);
        bindIconData(this.ivIcon, bwt);
        YM ym = this.rbScore;
        if (ym != null) {
            Lb.gb((TextView) null, ym, bwt);
            if (bwt.pqc() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (bwt.pqc() != null && !TextUtils.isEmpty(bwt.pqc().pFY())) {
                this.tvTitle.setText(bwt.pqc().pFY());
            } else if (TextUtils.isEmpty(bwt.Bt())) {
                this.tvTitle.setVisibility(8);
            } else {
                this.tvTitle.setText(bwt.Bt());
            }
        }
        if (this.tvDesc != null) {
            String strAqy = bwt.Aqy();
            if (TextUtils.isEmpty(strAqy)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(strAqy);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/RFEndCardBackUpLayout$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_RFEndCardBackUpLayout$1_onClick_e3cd0b4f7141da5a0d1c7900657d88b3(view);
            }

            public void safedk_RFEndCardBackUpLayout$1_onClick_e3cd0b4f7141da5a0d1c7900657d88b3(View p0) {
                try {
                    TTWebsiteActivity.gb(RFEndCardBackUpLayout.this.adContext.Lb, RFEndCardBackUpLayout.this.adContext.pFY, RFEndCardBackUpLayout.this.adContext.jK);
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.jK.Ofk ofk, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (ofk == null) {
            return;
        }
        String strIye = bwt.Iye();
        if (TextUtils.isEmpty(strIye)) {
            return;
        }
        ofk.setText(strIye);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.jK.gq gqVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        if (gqVar == null || bwt.SMs() == null || TextUtils.isEmpty(bwt.SMs().gb())) {
            return;
        }
        com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(bwt.SMs(), gqVar, bwt);
    }

    private void bindTitleData(TextView textView, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str) {
        if (textView != null) {
            if (bwt.pqc() == null || TextUtils.isEmpty(bwt.pqc().pFY())) {
                textView.setText(str);
            } else {
                textView.setText(bwt.pqc().pFY());
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.jK.jK jKVar) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.adContext.pFY;
        if (bwt != null) {
            List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = bwt.ax().gq();
            for (int i = 0; i < listGq.size() && i < 3; i++) {
                initSingleCardInThreeCardStyle(jKVar, listGq.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.jK.jK jKVar) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.adContext.pFY;
        if (bwt != null) {
            List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = bwt.ax().gq();
            for (int i = 0; i < listGq.size() && i < 2; i++) {
                initSingleCardInTwoCardStyle(jKVar, listGq.get(i), i);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.jK.jK jKVar, int i) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.adContext.pFY;
        if (bwt != null) {
            List<com.bytedance.sdk.openadsdk.core.model.bwT> listGq = bwt.ax().gq();
            for (int i2 = 0; i2 < listGq.size() && i2 < i && i2 < 3; i2++) {
                initSingleCardInTwoCardStyleLandscape(jKVar, listGq.get(i2), i2, i);
            }
        }
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.jK.jK jKVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(1);
        jKVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i > 0) {
            layoutParams.setMargins(Lb.pFY(context, 12.0f), 0, 0, 0);
        }
        jKVar2.setBackground(new gb(context));
        jKVar.addView(jKVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar3.setOrientation(0);
        jKVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = Lb.pFY(context, 20.0f);
        layoutParams2.leftMargin = Lb.pFY(context, 17.0f);
        layoutParams2.rightMargin = Lb.pFY(context, 30.0f);
        jKVar2.addView(jKVar3, layoutParams2);
        ZMn zMn = new ZMn(context);
        jKVar3.addView(zMn, new FrameLayout.LayoutParams(Lb.pFY(context, 44.0f), Lb.pFY(context, 44.0f)));
        bindIconData(zMn, bwt);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar4 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Lb.pFY(context, 7.0f);
        jKVar3.addView(jKVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        ofk.setTextSize(18.0f);
        ofk.setTextColor(Color.parseColor("#161823"));
        ofk.setGravity(8388611);
        ofk.setTypeface(null, 1);
        jKVar4.addView(ofk, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(ofk, bwt, bwt.Bt());
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar5 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar5.setOrientation(0);
        jKVar5.setGravity(16);
        jKVar4.addView(jKVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk2.setTextSize(16.0f);
        ofk2.setTextColor(Color.parseColor("#80161823"));
        jKVar5.addView(ofk2, new ViewGroup.LayoutParams(-2, -2));
        YM ym = new YM(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = Lb.pFY(context, 8.0f);
        jKVar5.addView(ym, layoutParams4);
        Lb.gb(ofk2, ym, bwt, 18);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        if (i2 == 2) {
            ofk3.setSingleLine(true);
        } else {
            ofk3.setLines(2);
        }
        ofk3.setEllipsize(truncateAt);
        ofk3.setTextSize(16.0f);
        ofk3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i3 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i3;
        layoutParams5.leftMargin = i3;
        layoutParams5.topMargin = Lb.pFY(context, 12.0f);
        jKVar2.addView(ofk3, layoutParams5);
        bindDescData(ofk3, bwt);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk4.setGravity(17);
        ofk4.setId(520093707);
        ofk4.setText(bwT.gb(context, "tt_video_download_apk"));
        ofk4.setTextColor(-1);
        ofk4.setTextSize(2, 16.0f);
        ofk4.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, Lb.pFY(context, 36.0f));
        layoutParams6.setMargins(Lb.pFY(context, 20.0f), Lb.pFY(context, 22.0f), Lb.pFY(context, 20.0f), Lb.pFY(context, 20.0f));
        jKVar2.addView(ofk4, layoutParams6);
        setDownloadButtonData(ofk4, bwt, i);
    }

    private void initViews() {
        com.bytedance.sdk.openadsdk.activity.Ofk ofk;
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        if (this.adContext.pFY.iwK() && (ofk = this.adContext.yF) != null && ofk.Xia() && this.shownAdCount > 1) {
            initOneSlotMultipleAdsLayout();
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.adContext.pFY;
        if (bwt.QU()) {
            initViewsForVast();
        } else {
            initViewsDefault();
            initData(bwt, this.tvDownload);
        }
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.jK.Ofk ofk, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i) {
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.adContext;
        com.bytedance.sdk.openadsdk.core.pFY.jK jKVarGb = gbVar.ixo.gb(gbVar, bwt);
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar2 = this.adContext;
        jKVarGb.gb(com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(gbVar2.Lb, gbVar2.jK));
        if (i != -1) {
            HashMap map = new HashMap();
            int i2 = i + 1;
            map.put("ad_show_order", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            jKVarGb.gb(map);
        }
        ofk.setOnClickListener(jKVarGb);
        ofk.setOnTouchListener(jKVarGb);
        CharSequence charSequenceJoy = bwt.Joy();
        if (TextUtils.isEmpty(charSequenceJoy)) {
            return;
        }
        ofk.setText(charSequenceJoy);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.adContext = gbVar;
        if (gbVar.pFY.QU()) {
            initViews();
        }
    }

    public void setShownAdCount(int i) {
        this.shownAdCount = i;
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.YM.osh);
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(Lb.pFY(context, 16.0f), 0, Lb.pFY(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(jKVar, layoutParams);
        if (this.adContext.xQf == 2) {
            com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
            jKVar2.setOrientation(0);
            jKVar.addView(jKVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(jKVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(jKVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(jKVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar = this.adContext;
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(gbVar.Lb, gbVar.pFY);
        viewCreatePAGLogoViewByMaterial.setId(520093757);
        jKVar.addView(viewCreatePAGLogoViewByMaterial);
        viewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/RFEndCardBackUpLayout$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_RFEndCardBackUpLayout$2_onClick_44d18a2021a676cfae96a2f3caf48cf7(view);
            }

            public void safedk_RFEndCardBackUpLayout$2_onClick_44d18a2021a676cfae96a2f3caf48cf7(View p0) {
                TTWebsiteActivity.gb(RFEndCardBackUpLayout.this.adContext.Lb, RFEndCardBackUpLayout.this.adContext.pFY, RFEndCardBackUpLayout.this.adContext.jK);
            }
        });
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.jK.jK jKVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i) {
        int iPFY;
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(1);
        jKVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (i > 0) {
            iPFY = Lb.pFY(context, 12.0f);
        } else {
            iPFY = 0;
        }
        layoutParams.setMargins(0, iPFY, 0, 0);
        jKVar2.setBackground(new gb(context));
        jKVar.addView(jKVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar3.setOrientation(0);
        jKVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = Lb.pFY(context, 20.0f);
        layoutParams2.leftMargin = Lb.pFY(context, 17.0f);
        layoutParams2.rightMargin = Lb.pFY(context, 30.0f);
        jKVar2.addView(jKVar3, layoutParams2);
        ZMn zMn = new ZMn(context);
        jKVar3.addView(zMn, new FrameLayout.LayoutParams(Lb.pFY(context, 70.0f), Lb.pFY(context, 63.0f)));
        bindIconData(zMn, bwt);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar4 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Lb.pFY(context, 7.0f);
        jKVar3.addView(jKVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        ofk.setTextSize(18.0f);
        ofk.setTextColor(Color.parseColor("#161823"));
        ofk.setGravity(8388611);
        ofk.setTypeface(null, 1);
        jKVar4.addView(ofk, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(ofk, bwt, bwt.Bt());
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk2.setSingleLine(true);
        ofk2.setEllipsize(truncateAt);
        ofk2.setTextSize(16.0f);
        ofk2.setTextColor(Color.parseColor("#80161823"));
        jKVar4.addView(ofk2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(ofk2, bwt);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar5 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar5.setOrientation(0);
        jKVar5.setGravity(16);
        jKVar4.addView(jKVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk3.setTextSize(16.0f);
        ofk3.setTextColor(Color.parseColor("#80161823"));
        jKVar5.addView(ofk3, new ViewGroup.LayoutParams(-2, -2));
        YM ym = new YM(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = Lb.pFY(context, 8.0f);
        jKVar5.addView(ym, layoutParams4);
        Lb.gb(ofk3, ym, bwt, 18);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk4.setGravity(17);
        ofk4.setId(520093707);
        ofk4.setText(bwT.gb(context, "tt_video_download_apk"));
        ofk4.setTextColor(-1);
        ofk4.setTextSize(2, 16.0f);
        ofk4.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, Lb.pFY(context, 36.0f));
        layoutParams5.setMargins(Lb.pFY(context, 20.0f), Lb.pFY(context, 22.0f), Lb.pFY(context, 20.0f), Lb.pFY(context, 20.0f));
        jKVar2.addView(ofk4, layoutParams5);
        setDownloadButtonData(ofk4, bwt, i);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.jK.jK jKVar, com.bytedance.sdk.openadsdk.core.model.bwT bwt, int i) {
        int iPFY;
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(1);
        jKVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        if (i > 0) {
            iPFY = Lb.pFY(context, 12.0f);
        } else {
            iPFY = 0;
        }
        layoutParams.setMargins(0, iPFY, 0, 0);
        jKVar2.setBackground(new gb(context));
        jKVar.addView(jKVar2, layoutParams);
        ZMn zMn = new ZMn(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Lb.pFY(context, 70.0f), Lb.pFY(context, 63.0f));
        layoutParams2.setMargins(0, Lb.pFY(context, 24.0f), 0, Lb.pFY(context, 12.0f));
        jKVar2.addView(zMn, layoutParams2);
        bindIconData(zMn, bwt);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        ofk.setTextSize(18.0f);
        ofk.setTextColor(Color.parseColor("#161823"));
        ofk.setGravity(17);
        ofk.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(Lb.pFY(context, 56.0f), 0, Lb.pFY(context, 56.0f), 0);
        jKVar2.addView(ofk, layoutParams3);
        bindTitleData(ofk, bwt, bwt.Bt());
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk2.setSingleLine(true);
        ofk2.setEllipsize(truncateAt);
        ofk2.setTextSize(16.0f);
        ofk2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(Lb.pFY(context, 56.0f), Lb.pFY(context, 4.0f), Lb.pFY(context, 56.0f), 0);
        jKVar2.addView(ofk2, layoutParams4);
        bindDescData(ofk2, bwt);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar3.setOrientation(0);
        jKVar3.setGravity(16);
        jKVar2.addView(jKVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk3.setTextSize(16.0f);
        ofk3.setTextColor(Color.parseColor("#80161823"));
        jKVar3.addView(ofk3, new ViewGroup.LayoutParams(-2, -2));
        YM ym = new YM(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = Lb.pFY(context, 8.0f);
        jKVar3.addView(ym, layoutParams5);
        Lb.gb(ofk3, ym, bwt, 18);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        ofk4.setGravity(17);
        ofk4.setId(520093707);
        ofk4.setText(bwT.gb(context, "tt_video_download_apk"));
        ofk4.setTextColor(-1);
        ofk4.setTextSize(2, 16.0f);
        ofk4.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, Lb.pFY(context, 36.0f));
        layoutParams6.setMargins(Lb.pFY(context, 20.0f), Lb.pFY(context, 36.0f), Lb.pFY(context, 20.0f), Lb.pFY(context, 20.0f));
        jKVar2.addView(ofk4, layoutParams6);
        setDownloadButtonData(ofk4, bwt, i);
    }

    private void initViewsDefault() {
        boolean z;
        FrameLayout.LayoutParams layoutParams;
        Context context = getContext();
        if (this.adContext.pFY.Rnz() == 1) {
            z = true;
        } else {
            z = false;
        }
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setGravity(1);
        jKVar.setOrientation(1);
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(Lb.pFY(context, 327.0f), -2);
        }
        layoutParams.gravity = 17;
        int iPFY = Lb.pFY(context, 24.0f);
        layoutParams.rightMargin = iPFY;
        layoutParams.leftMargin = iPFY;
        addView(jKVar, layoutParams);
        ZMn zMn = new ZMn(context);
        this.ivIcon = zMn;
        zMn.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Lb.pFY(context, 80.0f), Lb.pFY(context, 80.0f));
        layoutParams2.bottomMargin = Lb.pFY(context, 12.0f);
        jKVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.tvTitle = ofk;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(Lb.pFY(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        jKVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.tvDesc = ofk2;
        ofk2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Lb.pFY(context, 8.0f);
        jKVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new YM(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Lb.pFY(context, 16.0f));
        layoutParams4.topMargin = Lb.pFY(context, 12.0f);
        this.rbScore.setVisibility(8);
        jKVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.tvDownload = ofk3;
        ofk3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(bwT.gb(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, Lb.pFY(context, 44.0f));
        layoutParams5.topMargin = Lb.pFY(context, 54.0f);
        jKVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, this.adContext.pFY);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, Lb.pFY(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = Lb.pFY(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = Lb.pFY(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = Lb.pFY(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        com.bytedance.sdk.openadsdk.core.jK.gq gqVar = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        gqVar.setId(com.bytedance.sdk.openadsdk.utils.YM.Ofk);
        gqVar.setVisibility(8);
        addView(gqVar, new FrameLayout.LayoutParams(-1, -1));
        View chk = new com.bytedance.sdk.component.id.cHk(context, true);
        chk.setVisibility(8);
        chk.setId(com.bytedance.sdk.openadsdk.utils.YM.id);
        addView(chk, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            initViews();
        }
    }
}
