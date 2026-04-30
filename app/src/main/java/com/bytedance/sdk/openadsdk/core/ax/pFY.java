package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Db.pFY.cHk;
import com.bytedance.sdk.openadsdk.core.id.BPf;
import com.bytedance.sdk.openadsdk.core.id.CJb;
import com.bytedance.sdk.openadsdk.core.id.fw;
import com.bytedance.sdk.openadsdk.core.widget.Db;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.Rct;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY extends com.bytedance.sdk.openadsdk.core.id.gb {
    public static fw[] gb = {new fw(1, 6.4f, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50), new fw(4, 1.2f, 300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)};
    private gb Db;
    private PAGBannerAdWrapperListener YM;
    private String kf;
    private CJb pn;

    public static class gb {
        TextView Czi;
        private Rct Ofk;
        ImageView ax;
        View cHk;
        public Db gb;
        YM gq;
        FrameLayout jK;
        public TextView pFY;

        public gb(ImageView imageView, TextView textView, YM ym, View view, TextView textView2) {
            this.ax = imageView;
            this.pFY = textView;
            this.gq = ym;
            this.cHk = view;
            this.Czi = textView2;
        }

        public gb(ImageView imageView, View view, TextView textView, TextView textView2, Db db, YM ym, FrameLayout frameLayout) {
            this.ax = imageView;
            this.cHk = view;
            this.Czi = textView;
            this.pFY = textView2;
            this.gb = db;
            this.gq = ym;
            this.jK = frameLayout;
        }

        public gb(ImageView imageView, View view, TextView textView, TextView textView2, Rct rct, YM ym, FrameLayout frameLayout) {
            this.ax = imageView;
            this.cHk = view;
            this.Czi = textView;
            this.pFY = textView2;
            this.Ofk = rct;
            this.gq = ym;
            this.jK = frameLayout;
        }

        public gb(View view, Db db) {
            this.cHk = view;
            this.gb = db;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(h.u, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb, com.bytedance.sdk.openadsdk.core.jK.ax, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            CreativeInfoManager.viewOnMeasure(h.u, this, widthMeasureSpec, heightMeasureSpec);
        }
    }

    private gb Czi() {
        int iPFY = Lb.pFY(this.pFY, 38.0f);
        int iPFY2 = (int) (((double) Lb.pFY(this.pFY, 25.0f)) / 5.0d);
        int iPFY3 = Lb.pFY(this.pFY, 10.0f);
        int iPFY4 = Lb.pFY(this.pFY, 2.0f);
        int iPFY5 = Lb.pFY(this.pFY, 6.0f);
        int iPFY6 = Lb.pFY(this.pFY, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.pFY);
        addView(relativeLayout, -1, -1);
        ZMn zMn = new ZMn(this.pFY);
        zMn.setId(520093738);
        TextView textView = new TextView(this.pFY);
        textView.setId(520093730);
        YM ym = new YM(this.pFY);
        ym.setId(520093735);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.pFY, this.ax);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.pFY);
        textView2.setId(520093703);
        gb gbVar = new gb(zMn, textView, ym, viewCreatePAGLogoViewByMaterial, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iPFY5);
        layoutParams.setMargins(iPFY5, 0, 0, 0);
        zMn.setLayoutParams(layoutParams);
        zMn.setBackgroundColor(-1);
        zMn.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(zMn);
        LinearLayout linearLayout = new LinearLayout(this.pFY);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, zMn.getId());
        layoutParams2.setMarginStart(iPFY6);
        layoutParams2.setMarginEnd(iPFY6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, zMn.getId());
        layoutParams2.setMargins(iPFY6, 0, iPFY6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iPFY4;
        ym.setLayoutParams(layoutParams4);
        linearLayout.addView(ym);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams5);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iPFY5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iPFY5;
        textView2.setBackground(Is.gb(this.pFY, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iPFY3, iPFY2, iPFY3, iPFY2);
        textView2.setText(bwT.gb(this.pFY, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return gbVar;
    }

    private gb Ofk() {
        int iPFY = Lb.pFY(this.pFY, 8.0f);
        int iPFY2 = Lb.pFY(this.pFY, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.pFY);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iPFY, iPFY, iPFY, iPFY2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.pFY);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        ZMn zMn = new ZMn(this.pFY);
        zMn.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 52.0f), Lb.pFY(this.pFY, 52.0f));
        zMn.setScaleType(ImageView.ScaleType.FIT_XY);
        zMn.setLayoutParams(layoutParams3);
        linearLayout.addView(zMn);
        LinearLayout linearLayout2 = new LinearLayout(this.pFY);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iPFY;
        layoutParams4.rightMargin = iPFY;
        layoutParams4.setMarginStart(iPFY);
        layoutParams4.setMarginEnd(iPFY);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.pFY);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        YM ym = new YM(this.pFY);
        ym.setId(520093735);
        linearLayout2.addView(ym, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.pFY);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 76.0f), Lb.pFY(this.pFY, 36.0f));
        textView2.setBackground(Is.gb(this.pFY, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(bwT.gb(this.pFY, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.pFY);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iPFY2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        Db db = new Db(this.pFY);
        db.setId(520093736);
        db.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(db, layoutParams8);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.pFY, this.ax);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iPFY, iPFY, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new gb(zMn, viewCreatePAGLogoViewByMaterial, textView2, textView, db, ym, frameLayout);
    }

    private void ax() {
        Lb.pFY(this.pFY, 50.0f);
        gb gbVarCzi = Czi();
        this.Db = gbVarCzi;
        ImageView imageView = gbVarCzi.ax;
        TextView textView = gbVarCzi.pFY;
        YM ym = gbVarCzi.gq;
        TextView textView2 = gbVarCzi.Czi;
        View view = gbVarCzi.cHk;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.pFY.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/pFY$1;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_pFY$1_onClick_5851fe0c0d76b28d986f343d60a391b1(view2);
                }

                public void safedk_pFY$1_onClick_5851fe0c0d76b28d986f343d60a391b1(View p0) {
                    TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).cHk);
                }
            });
        }
        if (this.ax.SMs() != null && !TextUtils.isEmpty(this.ax.SMs().gb())) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.ax.SMs().gb(), this.ax.SMs().pFY(), this.ax.SMs().ax(), imageView, this.ax);
        }
        textView.setText(this.ax.Aqy());
        if (TextUtils.isEmpty(this.ax.Joy())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.ax.Joy());
        }
        Lb.gb((TextView) null, ym, this.ax);
        gb((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        gb((View) this, true);
        gb((View) textView2, true);
    }

    private gb cHk() {
        int iPFY = Lb.pFY(this.pFY, 8.0f);
        Db db = new Db(this.pFY);
        db.setId(520093736);
        db.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(db, layoutParams);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.pFY, this.ax);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(iPFY, iPFY, 0, 0);
        layoutParams2.gravity = 8388659;
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(viewCreatePAGLogoViewByMaterial);
        return new gb(viewCreatePAGLogoViewByMaterial, db);
    }

    private void gq() {
        gb gbVarCHk = cHk();
        this.Db = gbVarCHk;
        View view = gbVarCHk.cHk;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.pFY.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/pFY$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view2);
                    safedk_pFY$2_onClick_b9bcb1a30d0e7ab3b20790f638e1c390(view2);
                }

                public void safedk_pFY$2_onClick_b9bcb1a30d0e7ab3b20790f638e1c390(View p0) {
                    TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).cHk);
                }
            });
        }
        Db db = this.Db.gb;
        if (db != null) {
            List<com.bytedance.sdk.openadsdk.core.model.fw> listLbW = this.ax.lbW();
            if (listLbW != null && !listLbW.isEmpty()) {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(listLbW.get(0), db, this.ax);
            }
            gb((View) db, true);
            db.setTag(520093762, Boolean.TRUE);
        }
    }

    private gb id() {
        int iPFY = Lb.pFY(this.pFY, 8.0f);
        int iPFY2 = Lb.pFY(this.pFY, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.pFY);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iPFY, iPFY, iPFY, iPFY2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.pFY);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        ZMn zMn = new ZMn(this.pFY);
        zMn.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 52.0f), Lb.pFY(this.pFY, 52.0f));
        zMn.setScaleType(ImageView.ScaleType.FIT_XY);
        zMn.setLayoutParams(layoutParams3);
        linearLayout.addView(zMn);
        LinearLayout linearLayout2 = new LinearLayout(this.pFY);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iPFY;
        layoutParams4.rightMargin = iPFY;
        layoutParams4.setMarginStart(iPFY);
        layoutParams4.setMarginEnd(iPFY);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.pFY);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        YM ym = new YM(this.pFY);
        ym.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = Lb.pFY(this.pFY, 4.0f);
        linearLayout2.addView(ym, layoutParams6);
        TextView textView2 = new TextView(this.pFY);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(Lb.pFY(this.pFY, 76.0f), Lb.pFY(this.pFY, 36.0f));
        textView2.setBackground(Is.gb(this.pFY, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(bwT.gb(this.pFY, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.pFY);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iPFY2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        Rct rct = new Rct(this.pFY);
        rct.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        rct.setLayoutParams(layoutParams9);
        frameLayout.addView(rct);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.pFY, this.ax);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iPFY, iPFY, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new gb(zMn, viewCreatePAGLogoViewByMaterial, textView2, textView, rct, ym, frameLayout);
    }

    private void jK() {
        TextView textView;
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
        if (bwt != null) {
            int iZU = bwt.ZU();
            if (this.ax.hZZ() == null) {
                gb gbVarOfk = Ofk();
                this.Db = gbVarOfk;
                Db db = gbVarOfk.gb;
                ImageView imageView = gbVarOfk.ax;
                TextView textView2 = gbVarOfk.pFY;
                TextView textView3 = gbVarOfk.Czi;
                View view = gbVarOfk.cHk;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.pFY.3
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/pFY$3;->onClick(Landroid/view/View;)V");
                            CreativeInfoManager.onViewClicked(h.u, view2);
                            safedk_pFY$3_onClick_bcb8df9545a16c191210b9183d5d0a6d(view2);
                        }

                        public void safedk_pFY$3_onClick_bcb8df9545a16c191210b9183d5d0a6d(View p0) {
                            TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).cHk);
                        }
                    });
                }
                ViewGroup.LayoutParams layoutParams = db.getLayoutParams();
                if (this.Czi - (Lb.pFY(this.pFY, 8.0f) * 2) >= ((this.Ofk - Lb.pFY(this.pFY, 8.0f)) - (Lb.pFY(this.pFY, 21.0f) * 2)) - Lb.pFY(this.pFY, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                db.setLayoutParams(layoutParams);
                if (iZU == 33) {
                    db.setRatio(1.0f);
                } else {
                    db.setRatio(1.91f);
                }
                List<com.bytedance.sdk.openadsdk.core.model.fw> listLbW = this.ax.lbW();
                if (listLbW != null && !listLbW.isEmpty()) {
                    com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(listLbW.get(0), db, this.ax);
                    com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(listLbW.get(0).gb(), this.Db.jK);
                }
                if (this.ax.SMs() == null || TextUtils.isEmpty(this.ax.SMs().gb())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.ax.SMs().gb(), this.ax.SMs().pFY(), this.ax.SMs().ax(), imageView, this.ax);
                }
                textView.setText(this.ax.Aqy());
                if (TextUtils.isEmpty(this.ax.Joy())) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(this.ax.Joy());
                }
                Lb.gb((TextView) null, this.Db.gq, this.ax);
                gb((View) db, true);
                db.setTag(520093762, Boolean.TRUE);
                gb((View) this, true);
                gb((View) textView3, true);
                return;
            }
            gb gbVarId = id();
            this.Db = gbVarId;
            TextView textView4 = gbVarId.pFY;
            TextView textView5 = gbVarId.Czi;
            Rct rct = gbVarId.Ofk;
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.ax.hZZ().LQ(), this.Db.jK);
            View view2 = this.Db.cHk;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.pFY.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/ax/pFY$4;->onClick(Landroid/view/View;)V");
                        CreativeInfoManager.onViewClicked(h.u, view3);
                        safedk_pFY$4_onClick_249482132f5270ee3f6d8bcbdb3334f9(view3);
                    }

                    public void safedk_pFY$4_onClick_249482132f5270ee3f6d8bcbdb3334f9(View p0) {
                        TTWebsiteActivity.gb(((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).pFY, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).ax, ((com.bytedance.sdk.openadsdk.core.id.gb) pFY.this).cHk);
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams2 = rct.getLayoutParams();
            if (iZU == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                rct.setLayoutParams(layoutParams2);
                rct.setRatio(0.5625f);
            } else if (iZU == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                rct.setLayoutParams(layoutParams2);
                rct.setRatio(1.7777778f);
            } else {
                if (this.Czi - (Lb.pFY(this.pFY, 8.0f) * 2) >= ((this.Ofk - Lb.pFY(this.pFY, 8.0f)) - (Lb.pFY(this.pFY, 21.0f) * 2)) - Lb.pFY(this.pFY, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                rct.setLayoutParams(layoutParams2);
                rct.setRatio(1.0f);
            }
            rct.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.Db.pFY.cHk videoView = getVideoView();
            if (videoView != null) {
                if (this.pn instanceof BPf) {
                    videoView.setNeedSelfManagerVideo(!((BPf) r7).Db());
                    ((BPf) this.pn).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((BPf) this.pn);
                }
                rct.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.pFY.5
                    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.cHk.gb
                    public void gb(View view3, int i) {
                        if (pFY.this.YM != null) {
                            pFY.this.YM.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.id.Ofk clickCreativeListener = this.pn.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.gb(videoView.getNativeVideoController());
                }
            }
            if (this.ax.SMs() != null && !TextUtils.isEmpty(this.ax.SMs().gb())) {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.ax.SMs().gb(), this.ax.SMs().pFY(), this.ax.SMs().ax(), this.Db.ax, this.ax);
            }
            textView4.setText(this.ax.Aqy());
            Lb.gb((TextView) null, this.Db.gq, this.ax);
            if (TextUtils.isEmpty(this.ax.Joy())) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(this.ax.Joy());
            }
            gb((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            gb((View) this, true);
            gb((View) textView5, true);
            gb(rct);
        }
    }

    private void pFY() {
        fw fwVarGb = gb(this.pn.getExpectExpressWidth(), this.pn.getExpectExpressHeight());
        if (this.pn.getExpectExpressWidth() <= 0 || this.pn.getExpectExpressHeight() <= 0) {
            int iAx = Lb.ax(this.pFY);
            this.Czi = iAx;
            this.Ofk = Float.valueOf(iAx / fwVarGb.pFY).intValue();
        } else {
            this.Czi = Lb.pFY(this.pFY, this.pn.getExpectExpressWidth());
            this.Ofk = Lb.pFY(this.pFY, this.pn.getExpectExpressHeight());
        }
        int i = this.Czi;
        if (i > 0 && i > Lb.ax(this.pFY)) {
            this.Czi = Lb.ax(this.pFY);
            this.Ofk = Float.valueOf(this.Ofk * (Lb.ax(this.pFY) / this.Czi)).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.Czi, this.Ofk);
        }
        layoutParams.width = this.Czi;
        layoutParams.height = this.Ofk;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.ax;
        if (bwt != null) {
            int iZU = bwt.ZU();
            if (iZU == 1010 || iZU == 1011 || iZU == 1012) {
                gq();
            } else {
                gb(fwVarGb);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb(View view, int i, com.bytedance.sdk.openadsdk.core.model.YM ym) {
        CJb cJb = this.pn;
        if (cJb != null) {
            cJb.gb(view, i, ym);
        }
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.YM = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.kf = str;
    }

    public pFY(@NonNull Context context) {
        super(context);
        this.pFY = context;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.bwT bwt, CJb cJb, com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk chk) {
        setBackgroundColor(-1);
        this.ax = bwt;
        this.pn = cJb;
        this.cHk = "banner_ad";
        cJb.addView(this, new ViewGroup.LayoutParams(-2, -2));
        pFY();
    }

    private void gb(fw fwVar) {
        if (fwVar.gb == 1) {
            ax();
        } else {
            jK();
        }
    }

    public static fw gb(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 450.0d) / 600.0d) ? gb[1] : gb[0];
        } catch (Throwable unused) {
            return gb[0];
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.id.gb
    public void gb() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.jK;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.ax.ax axVar = this.gq;
        if (axVar != null) {
            axVar.gb();
        } else {
            TTDelegateActivity.gb(this.ax, this.kf);
        }
    }
}
