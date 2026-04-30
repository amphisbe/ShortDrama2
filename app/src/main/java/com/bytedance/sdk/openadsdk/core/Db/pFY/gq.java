package com.bytedance.sdk.openadsdk.core.Db.pFY;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rpe;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.widget.BPf;
import com.bytedance.sdk.openadsdk.core.widget.fw;
import com.bytedance.sdk.openadsdk.utils.Is;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.YM;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gq extends jK {
    private int Ah;
    private View Bn;
    private SeekBar ChH;
    private int Cp;
    private TextView Dy;
    private final Rect FR;
    private ImageView HMo;
    private TextView HzY;
    private float JCb;
    private float KY;
    private final Rect KiD;
    private float Kj;
    private TextView Lb;
    private ColorStateList MIe;
    private View QLD;
    private int TXb;
    private TextView UF;
    private final Rect UZV;
    private boolean VsY;
    private int WM;
    private ImageView Xia;
    private float Xr;
    private final Rect bWe;
    private TextView cP;
    private float eff;
    private final int fOT;
    private final View.OnTouchListener gX;
    private ColorStateList ib;
    private View iwK;
    private ImageView jnv;
    private final rpe jtD;
    private final int lm;
    private final Rect osh;
    private int sF;
    private int sNp;
    private boolean tR;
    private TextView td;
    private ColorStateList wQM;
    private ImageView we;
    private TextView xQf;
    private final fw yF;

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bytedance.sdk.openadsdk.core.widget.BPf.pFY
    public void Is() {
        gb(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public /* bridge */ /* synthetic */ void gb(Object obj, WeakReference weakReference, boolean z) {
        gb((bwT) obj, (WeakReference<Context>) weakReference, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void jK() {
        this.jtD.removeMessages(1);
        this.jtD.sendMessageDelayed(this.jtD.obtainMessage(1), 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void pFY(boolean z) {
        int i = LQ() ? this.fOT : this.ZMn;
        int iPFY = LQ() ? this.lm : this.fw;
        if (this.CJb <= 0 || this.BPf <= 0 || i <= 0) {
            return;
        }
        if (!eo() && !LQ() && (this.Wm & 8) != 8) {
            iPFY = Lb.pFY(this.lK, 228.0f);
        }
        int i2 = this.BPf;
        int i3 = this.CJb;
        int i4 = (int) (i3 * ((i * 1.0f) / i2));
        if (i4 > iPFY) {
            i = (int) (i2 * ((iPFY * 1.0f) / i3));
        } else {
            iPFY = i4;
        }
        if (!z && !LQ()) {
            i = this.ZMn;
            iPFY = this.fw;
        }
        this.gq.gb(i, iPFY);
    }

    private void lK() {
        TextView textView = this.xQf;
        if (textView != null) {
            textView.setTextSize(0, this.JCb);
            ColorStateList colorStateList = this.MIe;
            if (colorStateList != null) {
                this.xQf.setTextColor(colorStateList);
            }
            this.xQf.setAlpha(this.eff);
            this.xQf.setShadowLayer(Lb.pFY(this.lK, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.bwT.Czi(this.lK, "tt_72000000"));
            TextView textView2 = this.xQf;
            Rect rect = this.osh;
            Lb.gb(textView2, rect.left, rect.top, rect.right, rect.bottom);
        }
        TextView textView3 = this.cP;
        if (textView3 != null) {
            textView3.setTextSize(0, this.Xr);
            ColorStateList colorStateList2 = this.ib;
            if (colorStateList2 != null) {
                this.cP.setTextColor(colorStateList2);
            }
            this.cP.setAlpha(this.KY);
            this.cP.setShadowLayer(Lb.pFY(this.lK, 1.0f), 0.0f, 0.0f, com.bytedance.sdk.component.utils.bwT.Czi(this.lK, "tt_72000000"));
            TextView textView4 = this.cP;
            Rect rect2 = this.UZV;
            Lb.gb(textView4, rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        ImageView imageView = this.HMo;
        if (imageView != null) {
            Rect rect3 = this.bWe;
            Lb.gb(imageView, rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        ImageView imageView2 = this.HMo;
        if (imageView2 != null) {
            imageView2.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this.lK, "tt_enlarge_video"));
        }
        TextView textView5 = this.Dy;
        if (textView5 != null) {
            ColorStateList colorStateList3 = this.wQM;
            if (colorStateList3 != null) {
                textView5.setTextColor(colorStateList3);
            }
            this.Dy.setAlpha(this.Kj);
            TextView textView6 = this.Dy;
            Rect rect4 = this.UZV;
            Lb.gb(textView6, rect4.left, rect4.top, rect4.right, rect4.bottom);
        }
        View view = this.iwK;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = this.WM;
            this.iwK.setLayoutParams(layoutParams);
            this.iwK.setBackground(Is.gb(this.lK, "tt_video_black_desc_gradient"));
        }
        pFY(false, true);
    }

    private void lw() {
        DisplayMetrics displayMetrics = this.lK.getResources().getDisplayMetrics();
        TextView textView = this.xQf;
        if (textView != null) {
            this.JCb = textView.getTextSize();
            this.xQf.setTextSize(2, 14.0f);
            ColorStateList textColors = this.xQf.getTextColors();
            this.MIe = textColors;
            if (textColors != null) {
                this.xQf.setTextColor(-1);
            }
            this.eff = this.xQf.getAlpha();
            this.xQf.setAlpha(0.85f);
            this.xQf.setShadowLayer(0.0f, Lb.pFY(this.lK, 0.5f), Lb.pFY(this.lK, 0.5f), com.bytedance.sdk.component.utils.bwT.Czi(this.lK, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams = this.xQf.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.osh.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                Lb.gb(this.xQf, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.osh.top, (int) TypedValue.applyDimension(1, 14.0f, displayMetrics), this.osh.bottom);
            }
        }
        TextView textView2 = this.cP;
        if (textView2 != null) {
            this.Xr = textView2.getTextSize();
            this.cP.setTextSize(2, 14.0f);
            ColorStateList textColors2 = this.cP.getTextColors();
            this.ib = textColors2;
            if (textColors2 != null) {
                this.cP.setTextColor(-1);
            }
            this.KY = this.cP.getAlpha();
            this.cP.setAlpha(0.85f);
            this.cP.setShadowLayer(0.0f, Lb.pFY(this.lK, 0.5f), Lb.pFY(this.lK, 0.5f), com.bytedance.sdk.component.utils.bwT.Czi(this.lK, "tt_b2000000"));
            ViewGroup.LayoutParams layoutParams2 = this.cP.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                this.UZV.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                TextView textView3 = this.cP;
                int iApplyDimension = (int) TypedValue.applyDimension(1, 14.0f, displayMetrics);
                Rect rect = this.UZV;
                Lb.gb(textView3, iApplyDimension, rect.top, rect.right, rect.bottom);
            }
        }
        ImageView imageView = this.HMo;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                this.bWe.set(marginLayoutParams3.leftMargin, marginLayoutParams3.topMargin, marginLayoutParams3.rightMargin, marginLayoutParams3.bottomMargin);
                ImageView imageView2 = this.HMo;
                Rect rect2 = this.bWe;
                Lb.gb(imageView2, rect2.left, rect2.top, (int) TypedValue.applyDimension(1, 16.0f, displayMetrics), this.bWe.bottom);
            }
        }
        ImageView imageView3 = this.HMo;
        if (imageView3 != null) {
            imageView3.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this.lK, "tt_shrink_fullscreen"));
        }
        TextView textView4 = this.Dy;
        if (textView4 != null) {
            ColorStateList textColors3 = textView4.getTextColors();
            this.wQM = textColors3;
            if (textColors3 != null) {
                this.Dy.setTextColor(-1);
            }
            this.Kj = this.Dy.getAlpha();
            this.Dy.setAlpha(0.85f);
            ViewGroup.LayoutParams layoutParams4 = this.Dy.getLayoutParams();
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                this.KiD.set(marginLayoutParams4.leftMargin, marginLayoutParams4.topMargin, marginLayoutParams4.rightMargin, marginLayoutParams4.bottomMargin);
                TextView textView5 = this.Dy;
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 1.0f, displayMetrics);
                Rect rect3 = this.UZV;
                Lb.gb(textView5, iApplyDimension2, rect3.top, rect3.right, rect3.bottom);
            }
        }
        View view = this.iwK;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            this.WM = layoutParams5.height;
            layoutParams5.height = (int) TypedValue.applyDimension(1, 49.0f, displayMetrics);
            this.iwK.setLayoutParams(layoutParams5);
            this.iwK.setBackgroundResource(com.bytedance.sdk.component.utils.bwT.gq(this.lK, "tt_shadow_fullscreen_top"));
        }
        pFY(false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void Czi() {
        bwT bwt;
        Lb.cHk(this.cHk);
        Lb.cHk(this.Czi);
        Lb.jK(this.QLD);
        if (this.Ofk != null && (bwt = this.lw) != null && bwt.hZZ() != null && this.lw.hZZ().LQ() != null) {
            Lb.cHk(this.Ofk);
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.lw.hZZ().LQ(), this.lw.hZZ().ax(), this.lw.hZZ().pFY(), this.Ofk, this.lw);
        }
        if (this.jK.getVisibility() == 0) {
            Lb.gb((View) this.jK, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bytedance.sdk.openadsdk.core.widget.BPf.pFY
    public boolean LQ() {
        return this.VsY;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void Ofk() {
        Lb.jK(this.cHk);
        Lb.jK(this.QLD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void ax(boolean z) {
        TextView textView = this.Lb;
        if (textView != null) {
            Lb.gb((View) textView, (!this.eo && z) ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void cHk() {
        this.jtD.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void id() {
        this.ChH.setProgress(0);
        this.ChH.setSecondaryProgress(0);
        this.cP.setText(com.bytedance.sdk.component.utils.bwT.gb(this.lK, "tt_00_00"));
        this.xQf.setText(com.bytedance.sdk.component.utils.bwT.gb(this.lK, "tt_00_00"));
        gq(8);
        if (Wm()) {
            this.gq.setVisibility(8);
        }
        ImageView imageView = this.Ofk;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        gq(8);
        Lb.gb(this.Bn, 8);
        Lb.gb(this.LQ, 8);
        Lb.gb((View) this.Is, 8);
        Lb.gb(this.Rct, 8);
        Lb.gb((View) this.Db, 8);
        Lb.gb((View) this.pn, 8);
        Lb.gb((View) this.kf, 8);
        BPf bPf = this.rpe;
        if (bPf != null) {
            bPf.gb(true);
        }
    }

    public gq(Context context, ViewGroup viewGroup, boolean z, int i, bwT bwt, com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar, boolean z2) {
        super(context, viewGroup, z, i, bwt, axVar, z2);
        this.jtD = new rpe(this);
        this.VsY = false;
        this.tR = false;
        this.sNp = 0;
        this.Ah = 0;
        this.sF = 0;
        this.Cp = 0;
        this.TXb = 0;
        this.FR = new Rect();
        this.KiD = new Rect();
        this.WM = 0;
        this.gX = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$7;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                CreativeInfoManager.onViewTouched(h.u, view, motionEvent);
                return safedk_gq$7_onTouch_3e857a9c32a0b6d2545b2053f652dc87(view, motionEvent);
            }

            public boolean safedk_gq$7_onTouch_3e857a9c32a0b6d2545b2053f652dc87(View p0, MotionEvent p1) {
                int actionMasked = p1.getActionMasked();
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        p0.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                } else {
                    p0.getParent().requestDisallowInterceptTouchEvent(true);
                }
                return false;
            }
        };
        this.osh = new Rect();
        this.UZV = new Rect();
        this.bWe = new Rect();
        this.lK = ZMn.gb().getApplicationContext();
        gq(z2);
        this.ax = viewGroup;
        this.eo = z;
        fw fwVar = new fw(this);
        this.yF = fwVar;
        fwVar.gb(this.eo);
        DisplayMetrics displayMetrics = this.lK.getResources().getDisplayMetrics();
        this.lm = displayMetrics.widthPixels;
        this.fOT = displayMetrics.heightPixels;
        this.Wm = i;
        this.oD = axVar;
        this.lw = bwt;
        gq(8);
        gb(context, this.ax);
        gq();
        Rct();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(Context context, View view) {
        super.gb(context, view);
        this.UF = (TextView) view.findViewById(YM.pqc);
        this.Xia = (ImageView) view.findViewById(YM.lbW);
        this.iwK = view.findViewById(YM.sS);
        this.jnv = (ImageView) view.findViewById(YM.xRg);
        this.Lb = (TextView) view.findViewById(YM.Qyb);
        this.Dy = (TextView) view.findViewById(YM.GwD);
        this.HzY = (TextView) view.findViewById(YM.Iye);
        this.QLD = view.findViewById(YM.SMs);
        this.we = (ImageView) view.findViewById(YM.EHN);
        TextView textView = (TextView) view.findViewById(YM.zC);
        this.td = textView;
        textView.setText(com.bytedance.sdk.component.utils.bwT.gb(context, "tt_video_retry_des_txt"));
        this.ChH = (SeekBar) view.findViewById(YM.yP);
        this.cP = (TextView) view.findViewById(YM.Oft);
        this.xQf = (TextView) view.findViewById(YM.Pi);
        this.Bn = view.findViewById(YM.Joy);
        this.HMo = (ImageView) view.findViewById(YM.Ebt);
        this.id = view.findViewById(YM.rQe);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gq() {
        int i;
        super.gq();
        this.yF.gb(this.ax);
        ImageView imageView = this.Xia;
        int i2 = 8;
        if (!this.eo && (this.Wm & 1) != 1) {
            i = 0;
        } else {
            i = 8;
        }
        Lb.gb((View) imageView, i);
        this.Xia.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$1_onClick_e409b25a8b1afd878e69dc7141c94840(view);
            }

            public void safedk_gq$1_onClick_e409b25a8b1afd878e69dc7141c94840(View p0) {
                if (gq.this.YM()) {
                    gq gqVar = gq.this;
                    gqVar.ixo.ax(gqVar, p0);
                }
            }
        });
        TextView textView = this.UF;
        if (!this.eo || (this.Wm & 2) == 2) {
            i2 = 0;
        }
        Lb.gb((View) textView, i2);
        this.UF.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$2_onClick_fa2c57b539e76d64963134c7214fd8b8(view);
            }

            public void safedk_gq$2_onClick_fa2c57b539e76d64963134c7214fd8b8(View p0) {
                if (gq.this.YM()) {
                    gq gqVar = gq.this;
                    gqVar.ixo.gq(gqVar, p0);
                }
            }
        });
        this.jnv.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$3;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$3_onClick_316c80d3e503786823be2c8b0f302592(view);
            }

            public void safedk_gq$3_onClick_316c80d3e503786823be2c8b0f302592(View p0) {
                if (gq.this.YM()) {
                    gq gqVar = gq.this;
                    gqVar.ixo.jK(gqVar, p0);
                }
            }
        });
        this.we.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$4;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$4_onClick_db644d9e45557f2cb36b4f8d5b18ea5d(view);
            }

            public void safedk_gq$4_onClick_db644d9e45557f2cb36b4f8d5b18ea5d(View p0) {
                gq.this.pFY(false, true);
                gq.this.Ofk();
                gq.this.Czi();
                gq.this.YM();
            }
        });
        this.HMo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/Db/pFY/gq$5;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_gq$5_onClick_3d56f1112bbb55aeb5a0a326c734a44f(view);
            }

            public void safedk_gq$5_onClick_3d56f1112bbb55aeb5a0a326c734a44f(View p0) {
                if (gq.this.YM()) {
                    gq gqVar = gq.this;
                    gqVar.ixo.pFY(gqVar, p0);
                }
            }
        });
        this.ChH.setThumbOffset(0);
        this.ChH.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.Db.pFY.gq.6
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                if (gq.this.YM()) {
                    gq gqVar = gq.this;
                    gqVar.ixo.gb(gqVar, i3, z);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (!gq.this.VsY && gq.this.lK != null) {
                    seekBar.setThumb(Is.gb(ZMn.gb(), "tt_seek_thumb_press"));
                }
                if (gq.this.YM()) {
                    seekBar.setThumbOffset(0);
                    gq gqVar = gq.this;
                    gqVar.ixo.pFY(gqVar, seekBar.getProgress());
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (!gq.this.VsY && gq.this.lK != null) {
                    seekBar.setThumb(Is.gb(ZMn.gb(), "tt_seek_thumb_normal"));
                }
                if (gq.this.YM()) {
                    seekBar.setThumbOffset(0);
                    gq gqVar = gq.this;
                    gqVar.ixo.gb(gqVar, seekBar.getProgress());
                }
            }
        });
        this.ChH.setOnTouchListener(this.gX);
    }

    private void jK(boolean z) {
        if (z) {
            lw();
        } else {
            lK();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void pFY(@Nullable ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = this.ax) == null || !(viewGroup2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        this.VsY = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ax.getLayoutParams();
        marginLayoutParams.width = this.sF;
        marginLayoutParams.height = this.Cp;
        marginLayoutParams.leftMargin = this.Ah;
        marginLayoutParams.topMargin = this.sNp;
        this.ax.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(3, this.TXb);
            viewGroup.setLayoutParams(layoutParams2);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            Rect rect = this.FR;
            Lb.gb(viewGroup, rect.left, rect.top, rect.right, rect.bottom);
        }
        pFY(true);
        this.HMo.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this.lK, "tt_enlarge_video"));
        this.ChH.setThumb(Is.gb(this.lK, "tt_seek_thumb_normal"));
        this.ChH.setThumbOffset(0);
        com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb((View) this.ax, true);
        jK(this.VsY);
        Lb.gb(this.iwK, 8);
        if ((this.Wm & 2) == 2) {
            Lb.gb((View) this.UF, 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(String str) {
        TextView textView = this.Lb;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.Dy;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(int i) {
        View view = this.Bn;
        if (view == null || view.getVisibility() != 0) {
            this.ChH.setProgress(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(long j, long j2) {
        this.cP.setText(com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j2));
        this.xQf.setText(com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j));
        this.ChH.setProgress(com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j, j2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bykv.vk.openvk.gb.gb.gb.gq.pFY
    public void gb() {
        gb(false, this.eo);
        BPf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(long j) {
        this.xQf.setText(com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb(j));
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(bwT bwt, WeakReference<Context> weakReference, boolean z) {
        String strIye;
        String strGb;
        bwT bwt2;
        if (bwt == null) {
            return;
        }
        gb(this.ax, ZMn.gb());
        gb(false, this.eo);
        Lb.gb(this.LQ, 0);
        Lb.gb((View) this.Is, 0);
        Lb.gb(this.Rct, 0);
        if (this.Is != null && (bwt2 = this.lw) != null && bwt2.hZZ() != null && this.lw.hZZ().LQ() != null) {
            com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.lw.hZZ().LQ(), this.lw.hZZ().ax(), this.lw.hZZ().pFY(), this.Is, this.lw);
        }
        if (!TextUtils.isEmpty(bwt.Bt())) {
            strIye = bwt.Bt();
        } else if (!TextUtils.isEmpty(bwt.Aqy())) {
            strIye = bwt.Aqy();
        } else if (!TextUtils.isEmpty(bwt.Iye())) {
            strIye = bwt.Iye();
        } else {
            strIye = "";
        }
        bwT bwt3 = this.lw;
        if (bwt3 != null && bwt3.SMs() != null && this.lw.SMs().gb() != null) {
            Lb.gb((View) this.Db, 0);
            Lb.gb((View) this.pn, 4);
            if (this.Db != null) {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(this.lw.SMs(), this.Db, bwt);
                this.Db.setOnClickListener(this.MW);
                this.Db.setOnTouchListener(this.MW);
            }
        } else if (!TextUtils.isEmpty(strIye)) {
            Lb.gb((View) this.Db, 4);
            Lb.gb((View) this.pn, 0);
            TextView textView = this.pn;
            if (textView != null) {
                textView.setText(strIye.substring(0, 1));
                this.pn.setOnClickListener(this.MW);
                this.pn.setOnTouchListener(this.MW);
            }
        }
        if (this.kf != null && !TextUtils.isEmpty(strIye)) {
            this.kf.setText(strIye);
        }
        Lb.gb((View) this.kf, 0);
        Lb.gb((View) this.YM, 0);
        int iKq = bwt.Kq();
        if (iKq == 4) {
            strGb = com.bytedance.sdk.component.utils.bwT.gb(this.lK, "tt_video_download_apk");
        } else if (iKq != 5) {
            strGb = com.bytedance.sdk.component.utils.bwT.gb(this.lK, "tt_video_mobile_go_detail");
        } else {
            strGb = com.bytedance.sdk.component.utils.bwT.gb(this.lK, "tt_video_dial_phone");
        }
        TextView textView2 = this.YM;
        if (textView2 != null) {
            textView2.setText(strGb);
            this.YM.setOnClickListener(this.MW);
            this.YM.setOnTouchListener(this.MW);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public boolean pFY(int i) {
        SeekBar seekBar = this.ChH;
        return seekBar != null && i > seekBar.getSecondaryProgress();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null && (this.ax.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            this.VsY = true;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ax.getLayoutParams();
            this.Ah = marginLayoutParams.leftMargin;
            this.sNp = marginLayoutParams.topMargin;
            this.sF = marginLayoutParams.width;
            this.Cp = marginLayoutParams.height;
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.leftMargin = 0;
            this.ax.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                int[] rules = layoutParams2.getRules();
                this.TXb = rules.length > 0 ? rules[3] : 0;
                layoutParams2.addRule(3, 0);
                viewGroup.setLayoutParams(layoutParams2);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                this.FR.set(marginLayoutParams2.leftMargin, marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                Lb.gb(viewGroup, 0, 0, 0, 0);
            }
            pFY(true);
            this.HMo.setImageDrawable(com.bytedance.sdk.component.utils.bwT.ax(this.lK, "tt_shrink_video"));
            this.ChH.setThumb(Is.gb(this.lK, "tt_seek_thumb_fullscreen_selector"));
            this.ChH.setThumbOffset(0);
            com.bykv.vk.openvk.gb.gb.pFY.gq.gb.gb((View) this.ax, false);
            jK(this.VsY);
            Lb.gb(this.iwK, 8);
            if (!this.eo) {
                Lb.gb((View) this.Xia, 8);
                Lb.gb((View) this.UF, 8);
            } else if ((this.Wm & 1) == 1) {
                Lb.gb((View) this.Xia, 8);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bytedance.sdk.component.utils.rpe.gb
    public void gb(Message message) {
        if (message.what != 1) {
            return;
        }
        Is();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(boolean z, boolean z2, boolean z3) {
        Lb.gb(this.Bn, 0);
        if (this.VsY) {
            Lb.gb(this.iwK, 0);
            Lb.gb((View) this.Dy, 0);
        } else if (z3) {
            Lb.gb(this.iwK, 8);
        }
        Lb.gb((View) this.jK, (!z || this.cHk.getVisibility() == 0) ? 8 : 0);
        if (!this.eo && !this.VsY) {
            if ((this.Wm & 1) != 1 && !z3) {
                Lb.gb((View) this.Xia, 0);
            }
            Lb.gb((View) this.UF, z3 ? 8 : 0);
        }
        Lb.gb((View) this.cP, 0);
        Lb.gb((View) this.xQf, 0);
        Lb.gb((View) this.ChH, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK
    public void gb(boolean z, boolean z2) {
        Lb.gb(this.Bn, 8);
        Lb.gb(this.iwK, 8);
        Lb.gb((View) this.jK, 8);
        if (!this.eo && !this.VsY) {
            Lb.gb((View) this.Xia, 8);
            if ((this.Wm & 2) != 2) {
                Lb.gb((View) this.UF, 8);
            }
        } else if ((this.Wm & 1) == 1) {
            Lb.gb((View) this.Xia, 8);
        }
        if (z2) {
            Lb.gb((View) this.Xia, 8);
            Lb.gb((View) this.UF, 8);
        }
        ax(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Db.pFY.jK, com.bytedance.sdk.openadsdk.core.widget.fw.gb
    public void gb(View view, boolean z) {
        if (LQ()) {
            String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
            bwT bwt = this.lw;
            if (bwt != null && !TextUtils.isEmpty(bwt.Aqy())) {
                gb(this.lw.Aqy());
            }
            this.HzY.setText(str);
        } else {
            gb("");
            this.HzY.setText("");
        }
        if (this.OR) {
            return;
        }
        ax(this.eo && !this.VsY);
        if (YM()) {
            this.ixo.gb(this, view, true, this.cHk.getVisibility() != 0);
        }
    }
}
