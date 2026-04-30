package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.bytedance.sdk.openadsdk.core.widget.YM;
import com.bytedance.sdk.openadsdk.core.widget.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.facebook.internal.NativeProtocol;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONObject;
import p005IIiI.IL1Iii;
import p005IIiI.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class jK extends com.bytedance.sdk.openadsdk.core.jK.jK {
    private boolean Czi;
    private com.bytedance.sdk.openadsdk.component.reward.gb.gb Ofk;
    private TextView ax;
    private TextView cHk;
    private YM gb;
    private ZMn gq;
    private TextView jK;
    private TextView pFY;

    public static class gb implements com.bytedance.sdk.component.jK.YM {
        private final String ax;
        private final bwT gb;
        private final WeakReference<ImageView> gq;
        private final String pFY;

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(com.bytedance.sdk.component.jK.Is is) {
            Object objPFY = is.pFY();
            if (objPFY != null) {
                ImageView imageView = this.gq.get();
                if (objPFY instanceof Bitmap) {
                    if (imageView != null) {
                        imageView.setImageBitmap((Bitmap) objPFY);
                    }
                } else if (objPFY instanceof Drawable) {
                    if (Build.VERSION.SDK_INT >= 28 && IL1Iii.IL1Iii(objPFY)) {
                        ILil.IL1Iii(objPFY).start();
                    }
                    if (imageView != null) {
                        imageView.setImageDrawable((Drawable) objPFY);
                    }
                }
                com.bytedance.sdk.openadsdk.gq.ax.pFY(this.gb, this.ax, "load_vast_icon_success", (JSONObject) null);
            }
        }

        public gb(ImageView imageView, bwT bwt, String str, String str2) {
            this.gq = new WeakReference<>(imageView);
            this.gb = bwt;
            this.pFY = str;
            this.ax = str2;
        }

        @Override // com.bytedance.sdk.component.jK.YM
        public void gb(int i, String str, @Nullable Throwable th) {
            gb(i, str, this.pFY);
        }

        private void gb(final int i, final String str, final String str2) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(new com.bytedance.sdk.component.Ofk.Ofk("load_vast_icon_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.gb.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, i);
                        jSONObject.put("description", i + ":" + str);
                        jSONObject.put("url", str2);
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(gb.this.gb, gb.this.ax, "load_vast_icon_fail", jSONObject);
                }
            });
        }
    }

    private void gq() {
        this.Czi = true;
        bwT bwt = this.Ofk.pFY;
        int iHMo = bwt.HMo();
        if ((iHMo == 43 || iHMo == 44) && ixo.pFY(bwt)) {
            ax();
        } else if (this.Ofk.xQf == 1) {
            cHk();
        } else {
            jK();
        }
        if (this.pFY == null) {
            this.pFY = (TextView) this.Ofk.iwK.findViewById(520093705);
        }
        TextView textView = this.pFY;
        if (textView != null) {
            textView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int width = ((ViewGroup) jK.this.pFY.getParent()).getWidth();
                    if (width > 0) {
                        jK.this.pFY.setMaxWidth((int) (width * 0.45f));
                    }
                }
            });
            if (!bwt.QU()) {
                this.pFY.setText(bwt.gX() == 3 ? getButtonTextForNewStyleBar() : bwt.Joy());
            } else if (bwt.tEL() != null && TextUtils.isEmpty(bwt.tEL().cHk())) {
                Lb.gb((View) this.pFY, 8);
            }
        }
        if (this.gq != null && bwt.SMs() != null && !TextUtils.isEmpty(bwt.SMs().gb())) {
            String strGb = bwt.SMs().gb();
            if (bwt.QU()) {
                com.bytedance.sdk.openadsdk.id.gq.gb(bwt.SMs()).ax(1).gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, bwt.SMs().gb(), new gb(this.gq, bwt, strGb, this.Ofk.jK)));
                if (bwt.tEL() != null && bwt.tEL().pFY() != null) {
                    bwt.tEL().pFY().pFY(0L);
                }
            } else {
                com.bytedance.sdk.openadsdk.fw.pFY.pFY().gb(bwt.SMs(), this.gq, bwt);
            }
        }
        TextView textView2 = this.jK;
        if (textView2 != null) {
            textView2.setText(bwt.Aqy());
        }
        TextView textView3 = this.cHk;
        if (textView3 != null) {
            textView3.setText(gb(bwt));
        }
        if (this.ax != null) {
            String strLw = ixo.lw(this.Ofk.pFY);
            if (TextUtils.isEmpty(strLw)) {
                strLw = "Play now";
            }
            this.ax.setText(strLw);
            this.ax.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/jK$2;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_jK$2_onClick_e23ee73016276517d1b2de7f8f9f4ce7(view);
                }

                public void safedk_jK$2_onClick_e23ee73016276517d1b2de7f8f9f4ce7(View p0) {
                    if (jK.this.Ofk != null) {
                        com.bytedance.sdk.openadsdk.component.reward.gb.gb(jK.this.Ofk);
                    }
                }
            });
        }
        YM ym = this.gb;
        if (ym != null) {
            Lb.gb((TextView) null, ym, bwt);
        }
        if (this.Ofk.xQf == 2 && bwt.gX() == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.pFY.getLayoutParams();
            layoutParams.height = Lb.pFY(this.Ofk.HzY, 55.0f);
            layoutParams.topMargin = Lb.pFY(this.Ofk.HzY, 20.0f);
            this.pFY.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) getLayoutParams();
            layoutParams2.bottomMargin = Lb.pFY(this.Ofk.HzY, 12.0f);
            setLayoutParams(layoutParams2);
        }
        pFY();
    }

    private void jK() {
        setOrientation(0);
        setGravity(16);
        Context context = getContext();
        setPadding(Lb.pFY(context, 16.0f), Lb.pFY(context, 12.0f), Lb.pFY(context, 16.0f), Lb.pFY(context, 12.0f));
        ZMn zMn = new ZMn(context);
        this.gq = zMn;
        zMn.setBackgroundColor(0);
        this.gq.setId(com.bytedance.sdk.openadsdk.utils.YM.pFY);
        addView(this.gq, new LinearLayout.LayoutParams(Lb.pFY(context, 48.0f), Lb.pFY(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = Lb.pFY(context, 12.0f);
        layoutParams.weight = 1.0f;
        addView(jKVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        this.jK.setGravity(16);
        this.jK.setSingleLine(true);
        this.jK.setTextSize(2, 17.0f);
        this.jK.setId(com.bytedance.sdk.openadsdk.utils.YM.ax);
        this.jK.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        jKVar.addView(this.jK, new LinearLayout.LayoutParams(-1, -2));
        YM ym = new YM(context);
        this.gb = ym;
        ym.setId(com.bytedance.sdk.openadsdk.utils.YM.jK);
        jKVar.addView(this.gb, new LinearLayout.LayoutParams(-2, Lb.pFY(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.pFY = ofk2;
        ofk2.setGravity(17);
        this.pFY.setEllipsize(truncateAt);
        this.pFY.setSingleLine(true);
        this.pFY.setTextColor(-1);
        this.pFY.setTextSize(2, 16.0f);
        this.pFY.setId(520093705);
        this.pFY.setBackground(gb(context));
        this.pFY.setText(this.Ofk.pFY.Joy());
        addView(this.pFY, new LinearLayout.LayoutParams(Lb.pFY(context, 164.0f), Lb.pFY(context, 36.0f)));
    }

    public void ax() {
        Context context = getContext();
        int iPFY = Lb.pFY(context, 12.0f);
        setPadding(iPFY, iPFY, iPFY, iPFY);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        jKVar.setOrientation(0);
        jKVar.setGravity(16);
        addView(jKVar, layoutParams);
        ZMn zMn = new ZMn(context);
        this.gq = zMn;
        zMn.setBackgroundColor(0);
        this.gq.setId(com.bytedance.sdk.openadsdk.utils.YM.pFY);
        jKVar.addView(this.gq, new LinearLayout.LayoutParams(Lb.pFY(context, 54.0f), Lb.pFY(context, 54.0f)));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = Lb.pFY(context, 12.0f);
        jKVar.addView(jKVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        this.jK.setGravity(16);
        this.jK.setSingleLine(true);
        this.jK.setTextSize(2, 17.0f);
        this.jK.setId(com.bytedance.sdk.openadsdk.utils.YM.ax);
        this.jK.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        jKVar2.addView(this.jK, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.cHk = ofk2;
        ofk2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.cHk.setTextSize(2, 13.0f);
        this.cHk.setMaxLines(2);
        this.cHk.setAlpha(0.8f);
        this.cHk.setEllipsize(truncateAt);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Lb.pFY(context, 4.0f);
        jKVar2.addView(this.cHk, layoutParams3);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = Lb.pFY(context, 12.0f);
        jKVar3.setOrientation(0);
        addView(jKVar3, layoutParams4);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk3 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.ax = ofk3;
        ofk3.setGravity(17);
        this.ax.setEllipsize(truncateAt);
        this.ax.setSingleLine(true);
        this.ax.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.ax.setTextSize(2, 16.0f);
        this.ax.setBackground(pFY(context));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, Lb.pFY(context, 36.0f), 1.0f);
        layoutParams5.rightMargin = Lb.pFY(context, 3.0f);
        jKVar3.addView(this.ax, layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk4 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.pFY = ofk4;
        ofk4.setGravity(17);
        this.pFY.setEllipsize(truncateAt);
        this.pFY.setSingleLine(true);
        this.pFY.setTextColor(-1);
        this.pFY.setTextSize(2, 16.0f);
        this.pFY.setId(520093705);
        this.pFY.setBackground(ax(context));
        this.pFY.setText(this.Ofk.pFY.Joy());
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, Lb.pFY(context, 36.0f), 1.0f);
        layoutParams6.leftMargin = Lb.pFY(context, 3.0f);
        jKVar3.addView(this.pFY, layoutParams6);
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

    private String gb(bwT bwt) {
        return !TextUtils.isEmpty(bwt.Aqy()) ? bwt.Aqy() : !TextUtils.isEmpty(bwt.Iye()) ? bwt.Iye() : "";
    }

    private String getCnOrEnBtnText() {
        return this.Ofk.pFY.Kq() != 4 ? "View" : "Install";
    }

    public String getButtonTextForNewStyleBar() {
        boolean zEquals;
        String strJoy;
        String strAx = iwK.ax(this.Ofk.HzY);
        if (strAx == null) {
            strAx = "";
        }
        try {
            zEquals = strAx.equals(Locale.ENGLISH.getLanguage());
        } catch (Throwable unused) {
            zEquals = false;
        }
        if (TextUtils.isEmpty(this.Ofk.pFY.Joy())) {
            strJoy = this.Ofk.pFY.Kq() != 4 ? "View" : "Install";
        } else {
            strJoy = this.Ofk.pFY.Joy();
            if (strJoy == null || !iwK.cHk(strJoy) || strJoy.length() <= 2) {
                if (strJoy != null && !iwK.cHk(strJoy) && strJoy.length() > 7 && zEquals) {
                    strJoy = getCnOrEnBtnText();
                }
            } else if (zEquals) {
                strJoy = getCnOrEnBtnText();
            }
        }
        if (zEquals && !iwK.cHk(strJoy)) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.pFY.getLayoutParams();
            layoutParams.bottomMargin = Lb.pFY(this.Ofk.HzY, 4.0f);
            this.pFY.setLayoutParams(layoutParams);
        }
        return strJoy;
    }

    public void pFY() {
        com.bytedance.sdk.openadsdk.core.pFY.jK jKVarJK = this.Ofk.ixo.jK();
        final com.bytedance.sdk.openadsdk.core.pFY.pFY pfyGq = this.Ofk.ixo.gq();
        final bwT bwt = this.Ofk.pFY;
        if (bwt.JCb() == null) {
            return;
        }
        if (bwt.gX() != 5 && this.pFY != null) {
            if (bwt.JCb().jK) {
                this.pFY.setOnClickListener(jKVarJK);
                this.pFY.setOnTouchListener(jKVarJK);
            } else {
                this.pFY.setOnClickListener(pfyGq);
            }
        }
        if (bwt.gX() == 1) {
            if (!bwt.JCb().gb) {
                Lb.gb((View) this, (View.OnClickListener) pfyGq, "TTBaseVideoActivity#mRlDownloadBar");
                this.jK.setOnClickListener(pfyGq);
                this.gb.setOnClickListener(pfyGq);
                this.gq.setOnClickListener(pfyGq);
                return;
            }
            Lb.gb((View) this, (View.OnClickListener) jKVarJK, "TTBaseVideoActivity#mRlDownloadBar");
            Lb.gb((View) this, (View.OnTouchListener) jKVarJK, "TTBaseVideoActivity#mRlDownloadBar");
            this.jK.setOnClickListener(jKVarJK);
            this.jK.setOnTouchListener(jKVarJK);
            this.gb.setOnClickListener(jKVarJK);
            this.gb.setOnTouchListener(jKVarJK);
            this.gq.setOnClickListener(jKVarJK);
            this.gq.setOnTouchListener(jKVarJK);
            return;
        }
        if (bwt.gX() != 5) {
            if (!bwt.JCb().ax) {
                Lb.gb((View) this, (View.OnClickListener) pfyGq, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            } else {
                Lb.gb((View) this, (View.OnClickListener) jKVarJK, "TTBaseVideoActivity#mRlDownloadBar");
                Lb.gb((View) this, (View.OnTouchListener) jKVarJK, "TTBaseVideoActivity#mRlDownloadBar");
                return;
            }
        }
        String str = "VAST_ICON";
        if (!bwt.JCb().jK) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/component/reward/view/jK$5;->onClick(Landroid/view/View;)V");
                    CreativeInfoManager.onViewClicked(h.u, view);
                    safedk_jK$5_onClick_66d0c2fdfd09ed5cea7b22e6a83d67b9(view);
                }

                public void safedk_jK$5_onClick_66d0c2fdfd09ed5cea7b22e6a83d67b9(View p0) {
                    View.OnClickListener onClickListener2 = pfyGq;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(p0);
                    }
                    if (p0 == null || !"VAST_ICON".equals(p0.getTag(570425345))) {
                        if (bwt.tEL() != null) {
                            bwt.tEL().gb().Czi(jK.this.Ofk.bwT.Rct());
                        }
                    } else {
                        if (bwt.tEL() == null || bwt.tEL().pFY() == null) {
                            return;
                        }
                        bwt.tEL().pFY().gb(jK.this.Ofk.bwT.Rct());
                    }
                }
            };
            TextView textView = this.pFY;
            if (textView != null) {
                textView.setOnClickListener(onClickListener);
            }
            TextView textView2 = this.jK;
            if (textView2 != null && !TextUtils.isEmpty(textView2.getText())) {
                this.jK.setOnClickListener(onClickListener);
            }
            ZMn zMn = this.gq;
            if (zMn != null) {
                zMn.setTag(570425345, "VAST_ICON");
                this.gq.setOnClickListener(pfyGq);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.pFY.Czi czi = new com.bytedance.sdk.openadsdk.core.pFY.Czi("VAST_ACTION_BUTTON", bwt.tEL(), jKVarJK) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.3
        };
        com.bytedance.sdk.openadsdk.core.pFY.Czi czi2 = new com.bytedance.sdk.openadsdk.core.pFY.Czi(str, bwt.tEL(), jKVarJK) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.jK.4
        };
        TextView textView3 = this.pFY;
        if (textView3 != null) {
            textView3.setOnClickListener(czi);
            this.pFY.setOnTouchListener(czi);
        }
        ZMn zMn2 = this.gq;
        if (zMn2 != null) {
            zMn2.setOnClickListener(czi2);
            this.gq.setOnTouchListener(czi2);
        }
        TextView textView4 = this.jK;
        if (textView4 == null || TextUtils.isEmpty(textView4.getText())) {
            return;
        }
        this.jK.setOnClickListener(czi);
        this.jK.setOnTouchListener(czi);
    }

    public jK(@NonNull Context context) {
        super(context);
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(-1);
    }

    private void cHk() {
        Context context = getContext();
        setPadding(Lb.pFY(context, 16.0f), Lb.pFY(context, 16.0f), Lb.pFY(context, 16.0f), Lb.pFY(context, 24.0f));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setOrientation(0);
        jKVar.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = Lb.pFY(context, 12.0f);
        addView(jKVar, layoutParams);
        ZMn zMn = new ZMn(context);
        this.gq = zMn;
        zMn.setBackgroundColor(0);
        this.gq.setId(com.bytedance.sdk.openadsdk.utils.YM.pFY);
        jKVar.addView(this.gq, new LinearLayout.LayoutParams(Lb.pFY(context, 48.0f), Lb.pFY(context, 48.0f)));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = Lb.pFY(context, 12.0f);
        jKVar.addView(jKVar2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.jK = ofk;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        ofk.setEllipsize(truncateAt);
        this.jK.setGravity(16);
        this.jK.setSingleLine(true);
        this.jK.setTextSize(2, 17.0f);
        this.jK.setId(com.bytedance.sdk.openadsdk.utils.YM.ax);
        this.jK.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        jKVar2.addView(this.jK, new LinearLayout.LayoutParams(-1, -2));
        YM ym = new YM(context);
        this.gb = ym;
        ym.setId(com.bytedance.sdk.openadsdk.utils.YM.jK);
        jKVar2.addView(this.gb, new LinearLayout.LayoutParams(-2, Lb.pFY(context, 14.0f)));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        this.pFY = ofk2;
        ofk2.setGravity(17);
        this.pFY.setEllipsize(truncateAt);
        this.pFY.setSingleLine(true);
        this.pFY.setTextColor(-1);
        this.pFY.setTextSize(2, 16.0f);
        this.pFY.setId(520093705);
        this.pFY.setBackground(gb(context));
        this.pFY.setText(this.Ofk.pFY.Joy());
        addView(this.pFY, new LinearLayout.LayoutParams(-1, Lb.pFY(context, 36.0f)));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && !this.Czi) {
            gq();
        }
    }

    public void gb() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe("scaleX", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6), PropertyValuesHolder.ofKeyframe("scaleY", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3, keyframeOfFloat4, keyframeOfFloat5, keyframeOfFloat6));
        objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public void gb(com.bytedance.sdk.openadsdk.component.reward.gb.gb gbVar) {
        this.Ofk = gbVar;
        if (gbVar.pFY.gX() == 1) {
            gq();
        }
    }

    private static Drawable gb(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#1A73E8"));
        gradientDrawable.setCornerRadius(Lb.pFY(context, 18.0f));
        return gradientDrawable;
    }

    private static Drawable pFY(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#000000"));
        gradientDrawable.setAlpha(30);
        gradientDrawable.setCornerRadius(Lb.pFY(context, 8.0f));
        return gradientDrawable;
    }

    private static Drawable ax(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FE2C55"));
        gradientDrawable.setCornerRadius(Lb.pFY(context, 8.0f));
        return gradientDrawable;
    }
}
