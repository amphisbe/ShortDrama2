package com.lxj.xpopup.impl;

import LlIILI.IL1Iii;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.core.ILil;
import com.lxj.xpopup.util.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ConfirmPopupView extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public CharSequence f8196I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public CharSequence f8197IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public EditText f8198ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f8199L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public CharSequence f27712LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f8200LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f27713i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public CharSequence f8201iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public View f27714iIilII1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f8202ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public CharSequence f8203lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public View f8204li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8205;

    public TextView getCancelTextView() {
        return (TextView) findViewById(R$id.tv_cancel);
    }

    public TextView getConfirmTextView() {
        return (TextView) findViewById(R$id.tv_confirm);
    }

    public TextView getContentTextView() {
        return (TextView) findViewById(R$id.tv_content);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i != 0 ? i : R$layout._xpopup_center_impl_confirm;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        ILil iLil = this.popupInfo;
        if (iLil == null) {
            return 0;
        }
        int i = iLil.f27684ILL;
        return i == 0 ? (int) (((double) lLi1LL.m7380lIiI(getContext())) * 0.8d) : i;
    }

    public TextView getTitleTextView() {
        return (TextView) findViewById(R$id.tv_title);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f8199L11) {
            dismiss();
        } else if (view == this.f8200LlIl && this.popupInfo.f27682I1I.booleanValue()) {
            dismiss();
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyDarkTheme() {
        super.applyDarkTheme();
        TextView textView = this.f8202ill;
        Resources resources = getResources();
        int i = R$color._xpopup_white_color;
        textView.setTextColor(resources.getColor(i));
        this.f8205.setTextColor(getResources().getColor(i));
        this.f8199L11.setTextColor(getResources().getColor(i));
        this.f8200LlIl.setTextColor(getResources().getColor(i));
        View view = this.f8204li11;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        }
        View view2 = this.f27714iIilII1;
        if (view2 != null) {
            view2.setBackgroundColor(getResources().getColor(R$color._xpopup_list_dark_divider));
        }
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void applyLightTheme() {
        super.applyLightTheme();
        TextView textView = this.f8202ill;
        Resources resources = getResources();
        int i = R$color._xpopup_content_color;
        textView.setTextColor(resources.getColor(i));
        this.f8205.setTextColor(getResources().getColor(i));
        this.f8199L11.setTextColor(Color.parseColor("#666666"));
        this.f8200LlIl.setTextColor(IL1Iii.I1I());
        View view = this.f8204li11;
        if (view != null) {
            view.setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        }
        View view2 = this.f27714iIilII1;
        if (view2 != null) {
            view2.setBackgroundColor(getResources().getColor(R$color._xpopup_list_divider));
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f8202ill = (TextView) findViewById(R$id.tv_title);
        this.f8205 = (TextView) findViewById(R$id.tv_content);
        this.f8199L11 = (TextView) findViewById(R$id.tv_cancel);
        this.f8200LlIl = (TextView) findViewById(R$id.tv_confirm);
        this.f8205.setMovementMethod(LinkMovementMethod.getInstance());
        this.f8198ILLIi = (EditText) findViewById(R$id.et_input);
        this.f8204li11 = findViewById(R$id.xpopup_divider1);
        this.f27714iIilII1 = findViewById(R$id.xpopup_divider2);
        this.f8199L11.setOnClickListener(this);
        this.f8200LlIl.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.f8197IIiI)) {
            this.f8202ill.setText(this.f8197IIiI);
        } else {
            lLi1LL.m7375L111(this.f8202ill, false);
        }
        if (!TextUtils.isEmpty(this.f8203lliiI1)) {
            this.f8205.setText(this.f8203lliiI1);
        } else {
            lLi1LL.m7375L111(this.f8205, false);
        }
        if (!TextUtils.isEmpty(this.f8201iI1iI)) {
            this.f8199L11.setText(this.f8201iI1iI);
        }
        if (!TextUtils.isEmpty(this.f8196I1L11L)) {
            this.f8200LlIl.setText(this.f8196I1L11L);
        }
        if (this.f27713i1) {
            lLi1LL.m7375L111(this.f8199L11, false);
            lLi1LL.m7375L111(this.f27714iIilII1, false);
        }
        applyTheme();
    }
}
