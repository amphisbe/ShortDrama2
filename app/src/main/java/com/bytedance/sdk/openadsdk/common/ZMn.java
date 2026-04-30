package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ZMn extends Dialog {
    private static final String[] pFY = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};
    private String ax;
    private ImageView cHk;
    private final Handler gb;
    private TextView gq;
    private Button jK;

    public ZMn(@NonNull Context context) {
        super(context, bwT.cHk(context, "tt_privacy_dialog_theme_ad_report"));
        this.gb = new Handler(Looper.getMainLooper());
        this.ax = "";
    }

    private void pFY() {
        final String strCHk = iwK.cHk();
        final String strOfk = iwK.Ofk();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ZMn.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/ZMn$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ZMn$1_onClick_ee33304a5a3f7498593036956aa2dc57(view);
            }

            public void safedk_ZMn$1_onClick_ee33304a5a3f7498593036956aa2dc57(View p0) {
                ClipboardManager clipboardManager = (ClipboardManager) ZMn.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, strCHk, strOfk, str, str2, ZMn.this.ax};
                    for (int i = 0; i < ZMn.pFY.length; i++) {
                        sb.append(ZMn.pFY[i]);
                        sb.append(": ");
                        sb.append(strArr[i]);
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.ZMn.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/common/ZMn$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_ZMn$2_onClick_97fedddedc1e4c683932f9313c679039(view);
            }

            public void safedk_ZMn$2_onClick_97fedddedc1e4c683932f9313c679039(View p0) {
                ZMn.this.gq.setText("loading ...");
                ZMn.this.cancel();
            }
        });
    }

    public void gb(String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        JSONObject jSONObjectCl;
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectCl = PangleNetworkBridge.jsonObjectInit(str);
            } else {
                jSONObjectCl = bwt.Cl();
            }
            this.ax = com.bytedance.sdk.component.utils.gb.gb(jSONObjectCl).toString();
        } catch (JSONException e) {
            CJb.ax("TTPrivacyAdReportDialog", e.getMessage());
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(gb(getContext()), new ViewGroup.LayoutParams(Lb.ax(getContext()), (int) (((double) Lb.jK(getContext())) * 0.9d)));
        pFY();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.gb.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.ZMn.3
                @Override // java.lang.Runnable
                public void run() {
                    ZMn.this.gq.setText(ZMn.this.ax);
                }
            }, 1000L);
        } catch (Exception e) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e);
        }
    }

    private View gb(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        jKVar.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_ad_report_info_bg"));
        jKVar.setOrientation(1);
        jKVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setLayoutParams(new ViewGroup.LayoutParams(-1, gb(44.0f)));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(gb(191.0f), gb(24.0f));
        layoutParams2.addRule(13);
        ofk.setGravity(17);
        ofk.setText("Ad Report");
        ofk.setTextColor(Color.parseColor("#161823"));
        ofk.setTextSize(1, 17.0f);
        ofk.setLayoutParams(layoutParams2);
        this.cHk = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(gb(40.0f), gb(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = gb(8.0f);
        this.cHk.setPadding(gb(12.0f), gb(14.0f), gb(12.0f), gb(14.0f));
        this.cHk.setImageResource(bwT.gq(context, "tt_ad_xmark"));
        this.cHk.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, gb(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = gb(16.0f);
        layoutParams5.rightMargin = gb(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(gb(16.0f));
        layoutParams5.setMarginEnd(gb(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        jKVar2.setOrientation(1);
        jKVar2.setLayoutParams(layoutParams6);
        String strCHk = iwK.cHk();
        String strOfk = iwK.Ofk();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb = gb(context, "SDK version", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb2 = gb(context, "App", strCHk);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb3 = gb(context, "App version", strOfk);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb4 = gb(context, "OS", str);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb5 = gb(context, "Device", str2);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb6 = gb(context, "Creative info", "loading ...");
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, gb(76.0f));
        jKVar3.setBackgroundColor(-1);
        jKVar3.setLayoutParams(layoutParams7);
        this.jK = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int iGb = gb(16.0f);
        layoutParams8.setMargins(iGb, iGb, iGb, iGb);
        this.jK.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_ad_report_info_button_bg"));
        this.jK.setText("copy all");
        this.jK.setTextColor(Color.parseColor("#333333"));
        this.jK.setTextSize(14.0f);
        this.jK.setLayoutParams(layoutParams8);
        jKVar.addView(czi);
        czi.addView(ofk);
        czi.addView(this.cHk);
        jKVar.addView(view);
        jKVar.addView(scrollView);
        scrollView.addView(jKVar2);
        jKVar2.addView(jKVarGb);
        jKVar2.addView(jKVarGb2);
        jKVar2.addView(jKVarGb3);
        jKVar2.addView(jKVarGb4);
        jKVar2.addView(jKVarGb5);
        jKVar2.addView(jKVarGb6);
        jKVar.addView(jKVar3);
        jKVar3.addView(this.jK);
        return jKVar;
    }

    private com.bytedance.sdk.openadsdk.core.jK.jK gb(Context context, String str, String str2) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : gb(74.0f));
        jKVar.setOrientation(1);
        jKVar.setPadding(0, gb(16.0f), 0, gb(16.0f));
        jKVar.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = gb(7.0f);
        ofk.setIncludeFontPadding(false);
        ofk.setText(str);
        ofk.setTextColor(Color.parseColor("#333333"));
        ofk.setTextSize(16.0f);
        ofk.setTypeface(Typeface.defaultFromStyle(1));
        ofk.setLayoutParams(layoutParams2);
        jKVar.addView(ofk);
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk2 = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        if (str.equals("Creative info")) {
            this.gq = ofk2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        ofk2.setIncludeFontPadding(false);
        ofk2.setTextColor(Color.parseColor("#666666"));
        ofk2.setText(str2);
        ofk2.setTextSize(14.0f);
        ofk2.setLayoutParams(layoutParams3);
        jKVar.addView(ofk2);
        return jKVar;
    }

    private int gb(float f) {
        return Lb.pFY(getContext(), f);
    }
}
