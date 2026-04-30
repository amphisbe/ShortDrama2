package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.bwT;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class pFY extends Dialog {
    private View Czi;
    private int Db;
    private String Is;
    private String LQ;
    private final Context Ofk;
    private String Rct;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk ax;
    private com.bytedance.sdk.openadsdk.core.jK.gb cHk;
    public InterfaceC0278pFY gb;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk gq;
    private String id;
    private com.bytedance.sdk.openadsdk.core.jK.gb jK;
    private boolean kf;
    private com.bytedance.sdk.openadsdk.core.jK.gq pFY;
    private OnBackInvokedCallback pn;

    public static class gb implements OnBackInvokedCallback {
        private final WeakReference<pFY> gb;

        public void onBackInvoked() {
            pFY pfy = this.gb.get();
            if (pfy != null) {
                CJb.gb("CustomCommonDialog", "onBackInvoked");
                pfy.onBackPressed();
            }
        }

        public gb(pFY pfy) {
            this.gb = new WeakReference<>(pfy);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.pFY$pFY, reason: collision with other inner class name */
    public interface InterfaceC0278pFY {
        void gb();

        void pFY();
    }

    private void ax() {
        if (this.pn == null || !bwT.gb()) {
            return;
        }
        CJb.gb("CustomCommonDialog", "isAtLeastT unregisterOnBackInvokedCallback");
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.pn);
    }

    private void gb() {
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.pFY.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/pFY$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_pFY$1_onClick_0a097ac5db342f30d14abaf8796e4023(view);
            }

            public void safedk_pFY$1_onClick_0a097ac5db342f30d14abaf8796e4023(View p0) {
                InterfaceC0278pFY interfaceC0278pFY = pFY.this.gb;
                if (interfaceC0278pFY != null) {
                    interfaceC0278pFY.gb();
                }
            }
        });
        this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.pFY.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/pFY$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view);
                safedk_pFY$2_onClick_dbdfe64805c12d82ec7ce4f802d4cd93(view);
            }

            public void safedk_pFY$2_onClick_dbdfe64805c12d82ec7ce4f802d4cd93(View p0) {
                InterfaceC0278pFY interfaceC0278pFY = pFY.this.gb;
                if (interfaceC0278pFY != null) {
                    interfaceC0278pFY.pFY();
                }
            }
        });
    }

    private void pFY() {
        if (TextUtils.isEmpty(this.LQ)) {
            this.ax.setVisibility(8);
        } else {
            this.ax.setText(this.LQ);
            this.ax.setVisibility(0);
        }
        if (!TextUtils.isEmpty(this.id)) {
            this.gq.setText(this.id);
        }
        if (TextUtils.isEmpty(this.Is)) {
            this.cHk.setText(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), "tt_postive_txt"));
        } else {
            this.cHk.setText(this.Is);
        }
        if (TextUtils.isEmpty(this.Rct)) {
            this.jK.setText(com.bytedance.sdk.component.utils.bwT.gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), "tt_negtive_txt"));
        } else {
            this.jK.setText(this.Rct);
        }
        int i = this.Db;
        if (i != -1) {
            this.pFY.setImageResource(i);
            this.pFY.setVisibility(0);
        } else {
            this.pFY.setVisibility(8);
        }
        if (this.kf) {
            this.Czi.setVisibility(8);
            this.jK.setVisibility(8);
        } else {
            this.jK.setVisibility(0);
            this.Czi.setVisibility(0);
        }
    }

    public pFY(Context context) {
        super(context, com.bytedance.sdk.component.utils.bwT.cHk(context, "tt_custom_dialog"));
        this.Db = -1;
        this.kf = false;
        this.Ofk = context;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        CJb.gb("CustomCommonDialog", "onBackPressed");
    }

    private View gb(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        jKVar.setMinimumWidth(gb(260.0f));
        jKVar.setPadding(0, gb(32.0f), 0, 0);
        jKVar.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_custom_dialog_bg"));
        jKVar.setOrientation(1);
        jKVar.setLayoutParams(layoutParams);
        this.ax = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = gb(16.0f);
        layoutParams2.rightMargin = gb(16.0f);
        layoutParams2.bottomMargin = gb(16.0f);
        this.ax.setGravity(17);
        this.ax.setVisibility(0);
        this.ax.setTextColor(Color.parseColor("#333333"));
        this.ax.setTextSize(18.0f);
        this.ax.setLayoutParams(layoutParams2);
        this.pFY = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = gb(16.0f);
        layoutParams3.rightMargin = gb(16.0f);
        layoutParams3.bottomMargin = gb(10.0f);
        this.pFY.setMaxHeight(gb(150.0f));
        this.pFY.setMaxWidth(gb(150.0f));
        this.pFY.setVisibility(0);
        this.pFY.setLayoutParams(layoutParams3);
        this.gq = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = gb(20.0f);
        layoutParams4.rightMargin = gb(20.0f);
        this.gq.setGravity(17);
        this.gq.setLineSpacing(gb(3.0f), 1.2f);
        this.gq.setTextSize(18.0f);
        this.gq.setTextColor(Color.parseColor("#000000"));
        this.gq.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = gb(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        jKVar2.setOrientation(0);
        jKVar2.setLayoutParams(layoutParams6);
        com.bytedance.sdk.openadsdk.core.jK.gb gbVar = new com.bytedance.sdk.openadsdk.core.jK.gb(context);
        this.jK = gbVar;
        gbVar.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = gb(10.0f);
        layoutParams7.weight = 1.0f;
        this.jK.setPadding(0, gb(16.0f), 0, gb(16.0f));
        this.jK.setBackground(null);
        this.jK.setGravity(17);
        this.jK.setSingleLine(true);
        this.jK.setTextColor(Color.parseColor("#999999"));
        this.jK.setTextSize(16.0f);
        this.jK.setLayoutParams(layoutParams7);
        this.Czi = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.Czi.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.Czi.setLayoutParams(layoutParams8);
        this.cHk = new com.bytedance.sdk.openadsdk.core.jK.gb(context);
        this.jK.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = gb(10.0f);
        layoutParams9.weight = 1.0f;
        this.cHk.setPadding(0, gb(16.0f), 0, gb(16.0f));
        this.cHk.setBackground(null);
        this.cHk.setGravity(17);
        this.cHk.setSingleLine(true);
        this.cHk.setTextColor(Color.parseColor("#38ADFF"));
        this.cHk.setTextSize(16.0f);
        this.cHk.setLayoutParams(layoutParams9);
        czi.addView(jKVar);
        jKVar.addView(this.ax);
        jKVar.addView(this.pFY);
        jKVar.addView(this.gq);
        jKVar.addView(view);
        jKVar.addView(jKVar2);
        jKVar2.addView(this.jK);
        jKVar2.addView(this.Czi);
        jKVar2.addView(this.cHk);
        return czi;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ax();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(gb(this.Ofk));
        if (bwT.gb()) {
            CJb.gb("CustomCommonDialog", "isAtLeastT registerOnBackInvokedCallback");
            this.pn = new gb(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.pn);
        }
        setCanceledOnTouchOutside(false);
        pFY();
        gb();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        pFY();
    }

    public pFY ax(String str) {
        this.Rct = str;
        return this;
    }

    public pFY pFY(String str) {
        this.Is = str;
        return this;
    }

    private int gb(float f) {
        return Lb.pFY(getContext(), f);
    }

    public pFY gb(InterfaceC0278pFY interfaceC0278pFY) {
        this.gb = interfaceC0278pFY;
        return this;
    }

    public pFY gb(String str) {
        this.id = str;
        return this;
    }
}
