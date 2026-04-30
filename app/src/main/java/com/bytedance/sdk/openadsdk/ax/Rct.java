package com.bytedance.sdk.openadsdk.ax;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.GravityCompat;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.h;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Rct extends Dialog {
    private final LQ Czi;
    private com.bytedance.sdk.openadsdk.core.jK.pFY ax;
    private com.bytedance.sdk.openadsdk.core.jK.gq cHk;
    private com.bytedance.sdk.openadsdk.core.jK.jK gb;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk gq;
    private com.bytedance.sdk.openadsdk.core.jK.Ofk jK;
    private gb pFY;

    public interface gb {
        void ax();

        void gb();

        void gb(int i, FilterWord filterWord, String str);

        void pFY();
    }

    public Rct(Context context, LQ lq) {
        super(context, bwT.cHk(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
        this.Czi = lq;
    }

    private void ax() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    private void gb(View view) {
        gb((EditText) this.ax);
        LQ lq = this.Czi;
        if (lq != null) {
            String strCzi = lq.Czi();
            if (!TextUtils.isEmpty(strCzi)) {
                this.ax.setText(strCzi);
                this.gq.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(strCzi.length()), "/200"));
            }
            this.jK.setEnabled(true ^ TextUtils.isEmpty(strCzi));
        }
        this.jK.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.Rct.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/Rct$1;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view2);
                safedk_Rct$1_onClick_28607b4cff0de2b8285fb0010ab3a2ac(view2);
            }

            public void safedk_Rct$1_onClick_28607b4cff0de2b8285fb0010ab3a2ac(View p0) {
                String string = Rct.this.ax.getText().toString();
                if (Rct.this.pFY != null) {
                    Rct.this.pFY.gb(4, LQ.gb, string);
                }
                Rct.this.dismiss();
            }
        });
        this.cHk.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ax.Rct.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/ax/Rct$2;->onClick(Landroid/view/View;)V");
                CreativeInfoManager.onViewClicked(h.u, view2);
                safedk_Rct$2_onClick_5ff4790f5f883032da41d6e865beaf71(view2);
            }

            public void safedk_Rct$2_onClick_5ff4790f5f883032da41d6e865beaf71(View p0) {
                if (Rct.this.pFY != null) {
                    Rct.this.pFY.pFY();
                }
                Rct.this.dismiss();
            }
        });
        this.ax.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.ax.Rct.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                com.bytedance.sdk.openadsdk.core.jK.Ofk ofk;
                int iRound = Math.round(charSequence.length());
                Rct.this.gq.setText(iRound + "/200");
                boolean z = true;
                if (iRound <= 0) {
                    ofk = Rct.this.jK;
                    if (Rct.this.Czi == null || TextUtils.isEmpty(Rct.this.Czi.Czi())) {
                        z = false;
                    }
                } else if (!Rct.this.jK.isEnabled()) {
                    ofk = Rct.this.jK;
                } else {
                    return;
                }
                ofk.setEnabled(z);
            }
        });
    }

    private void gq() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.ax.Rct.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (Rct.this.pFY != null) {
                    Rct.this.pFY.ax();
                }
            }
        });
    }

    public void pFY() {
        InputMethodManager inputMethodManager;
        com.bytedance.sdk.openadsdk.core.jK.pFY pfy = this.ax;
        if (pfy == null || (inputMethodManager = (InputMethodManager) pfy.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.gb.getWindowToken(), 0);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        pFY();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVarGb = gb(ZMn.gb());
        this.gb = jKVarGb;
        setContentView(jKVarGb);
        gb(this.gb);
        ax();
        gb();
        gq();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        gb gbVar = this.pFY;
        if (gbVar != null) {
            gbVar.gb();
        }
    }

    public static void gb(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.ax.Rct.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                while (i < i2) {
                    int type = Character.getType(charSequence.charAt(i));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(200)});
    }

    public void gb(gb gbVar) {
        this.pFY = gbVar;
    }

    public void gb() {
        com.bytedance.sdk.openadsdk.core.jK.pFY pfy = this.ax;
        if (pfy == null) {
            return;
        }
        pfy.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void gb(String str, com.bytedance.sdk.openadsdk.core.model.bwT bwt) {
        LQ lq = this.Czi;
        if (lq != null) {
            lq.gb(str, bwt);
        }
    }

    private com.bytedance.sdk.openadsdk.core.jK.jK gb(Context context) {
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        jKVar.setOrientation(1);
        jKVar.setBackground(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_dislike_dialog_bg"));
        com.bytedance.sdk.openadsdk.core.jK.Czi czi = new com.bytedance.sdk.openadsdk.core.jK.Czi(context);
        czi.setLayoutParams(new LinearLayout.LayoutParams(-1, Lb.pFY(context, 48.0f)));
        this.cHk = new com.bytedance.sdk.openadsdk.core.jK.gq(context);
        int iPFY = Lb.pFY(context, 24.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iPFY, iPFY);
        layoutParams.addRule(16);
        layoutParams.addRule(11);
        int iPFY2 = Lb.pFY(context, 10.0f);
        layoutParams.topMargin = iPFY2;
        layoutParams.rightMargin = iPFY2;
        this.cHk.setLayoutParams(layoutParams);
        this.cHk.setClickable(true);
        this.cHk.setFocusable(true);
        this.cHk.setImageDrawable(com.bytedance.sdk.openadsdk.utils.Is.gb(context, "tt_titlebar_close_seletor"));
        com.bytedance.sdk.openadsdk.core.jK.Ofk ofk = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = Lb.pFY(context, 12.0f);
        ofk.setLayoutParams(layoutParams2);
        ofk.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        ofk.setGravity(17);
        ofk.setSingleLine(true);
        ofk.setText(bwT.gb(context, "tt_other_reason"));
        ofk.setTextColor(Color.parseColor("#161823"));
        ofk.setTextSize(15.0f);
        ofk.setTypeface(Typeface.defaultFromStyle(0));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, Lb.pFY(context, 0.5f)));
        view.setBackgroundColor(Color.argb(51, 22, 24, 35));
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar2 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        jKVar2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        jKVar2.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.jK.pFY pfy = new com.bytedance.sdk.openadsdk.core.jK.pFY(context);
        this.ax = pfy;
        pfy.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200), new InputFilter.AllCaps()});
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Lb.pFY(context, 16.0f);
        layoutParams3.rightMargin = Lb.pFY(context, 16.0f);
        layoutParams3.topMargin = Lb.pFY(context, 11.5f);
        this.ax.setLayoutParams(layoutParams3);
        this.ax.setLines(4);
        this.ax.setGravity(48);
        this.ax.setTextSize(15.0f);
        this.ax.setTextColor(Color.rgb(22, 24, 35));
        this.ax.setHintTextColor(Color.parseColor("#57161823"));
        this.ax.setBackground(null);
        this.ax.setImeOptions(268435456);
        com.bytedance.sdk.openadsdk.core.jK.jK jKVar3 = new com.bytedance.sdk.openadsdk.core.jK.jK(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iPFY3 = Lb.pFY(context, 16.0f);
        int iPFY4 = Lb.pFY(context, 17.0f);
        jKVar3.setPadding(iPFY3, iPFY4, iPFY3, iPFY4);
        jKVar3.setLayoutParams(layoutParams4);
        jKVar3.setOrientation(0);
        this.gq = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.gravity = 8388611;
        this.gq.setLayoutParams(layoutParams5);
        this.gq.setText(String.format("0%s", "/200"));
        this.gq.setGravity(8388611);
        this.gq.setTextColor(Color.parseColor("#57161823"));
        this.gq.setTextSize(15.0f);
        this.jK = new com.bytedance.sdk.openadsdk.core.jK.Ofk(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.gravity = GravityCompat.END;
        this.jK.setLayoutParams(layoutParams6);
        this.jK.setTextSize(14.0f);
        this.jK.setTextColor(-1);
        this.jK.setVisibility(0);
        this.jK.setSingleLine(true);
        int iPFY5 = Lb.pFY(context, 27.0f);
        int iPFY6 = Lb.pFY(context, 5.0f);
        this.jK.setPadding(iPFY5, iPFY6, iPFY5, iPFY6);
        int iPFY7 = Lb.pFY(context, 6.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = iPFY7;
        gradientDrawable.setCornerRadius(f);
        int iRgb = Color.rgb(254, 44, 85);
        gradientDrawable.setColor(iRgb);
        gradientDrawable.setAlpha(102);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setColor(iRgb);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        this.jK.setBackground(stateListDrawable);
        this.jK.setText(bwT.gb(context, "tt_done"));
        this.jK.setEnabled(false);
        jKVar.addView(czi);
        jKVar.addView(view);
        jKVar.addView(jKVar2);
        czi.addView(this.cHk);
        czi.addView(ofk);
        jKVar2.addView(this.ax);
        jKVar2.addView(jKVar3);
        jKVar3.addView(this.gq);
        jKVar3.addView(this.jK);
        return jKVar;
    }
}
