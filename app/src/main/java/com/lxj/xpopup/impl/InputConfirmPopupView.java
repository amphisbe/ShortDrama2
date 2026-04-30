package com.lxj.xpopup.impl;

import LlIILI.IL1Iii;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import com.lxj.xpopup.impl.InputConfirmPopupView;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class InputConfirmPopupView extends ConfirmPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public CharSequence f8213ili11;

    public static /* synthetic */ void Ilil(InputConfirmPopupView inputConfirmPopupView) {
        if (inputConfirmPopupView.f8198ILLIi.getMeasuredWidth() > 0) {
            inputConfirmPopupView.f8198ILLIi.setBackgroundDrawable(lLi1LL.m7385il(lLi1LL.m7379iILLL1(inputConfirmPopupView.getContext(), inputConfirmPopupView.f8198ILLIi.getMeasuredWidth(), Color.parseColor("#888888")), lLi1LL.m7379iILLL1(inputConfirmPopupView.getContext(), inputConfirmPopupView.f8198ILLIi.getMeasuredWidth(), IL1Iii.I1I())));
        }
    }

    public EditText getEditText() {
        return this.f8198ILLIi;
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f8199L11) {
            dismiss();
        } else if (view == this.f8200LlIl && this.popupInfo.f27682I1I.booleanValue()) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        this.f8198ILLIi.setHintTextColor(Color.parseColor("#888888"));
        this.f8198ILLIi.setTextColor(Color.parseColor("#dddddd"));
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyLightTheme() {
        super.applyLightTheme();
        this.f8198ILLIi.setHintTextColor(Color.parseColor("#888888"));
        this.f8198ILLIi.setTextColor(Color.parseColor("#333333"));
    }

    @Override // com.lxj.xpopup.impl.ConfirmPopupView, com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        lLi1LL.m7375L111(this.f8198ILLIi, true);
        if (!TextUtils.isEmpty(this.f27712LLL)) {
            this.f8198ILLIi.setHint(this.f27712LLL);
        }
        if (!TextUtils.isEmpty(this.f8213ili11)) {
            this.f8198ILLIi.setText(this.f8213ili11);
            this.f8198ILLIi.setSelection(this.f8213ili11.length());
        }
        lLi1LL.LL1IL(this.f8198ILLIi, IL1Iii.I1I());
        if (this.bindLayoutId == 0) {
            this.f8198ILLIi.post(new Runnable() { // from class: I1l丨.IL1Iii
                @Override // java.lang.Runnable
                public final void run() {
                    InputConfirmPopupView.Ilil(this.f140ill);
                }
            });
        }
    }
}
