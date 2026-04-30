package com.luck.picture.lib.widget;

import I1LI11.I1I;
import I1LI11.ILil;
import LIIiL.iIlLiL;
import LIIiL.lIlii;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class CompleteSelectView extends LinearLayout {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Animation f8003L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLi1LL f8004LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f8005ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8006;

    public CompleteSelectView(Context context) {
        super(context);
        ILil();
    }

    public void setSelectedChange(boolean z) {
        I1I i1i = this.f8004LlIl.f665iI1L1Ll;
        I1LI11.lLi1LL lli1llI1I = i1i.I1I();
        if (this.f8004LlIl.m1107iILLL1() > 0) {
            setEnabled(true);
            int iM119iILLl = lli1llI1I.m119iILLl();
            if (lIlii.I1I(iM119iILLl)) {
                setBackgroundResource(iM119iILLl);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            String string = lIlii.I1I(lli1llI1I.m117lliiI1()) ? getContext().getString(lli1llI1I.m117lliiI1()) : lli1llI1I.m102LlIl();
            if (!lIlii.m1931lLi1LL(string)) {
                this.f8006.setText(getContext().getString(R$string.ps_completed));
            } else if (lIlii.Ilil(string)) {
                this.f8006.setText(String.format(string, Integer.valueOf(this.f8004LlIl.m1107iILLL1()), Integer.valueOf(this.f8004LlIl.f21864ILL)));
            } else {
                this.f8006.setText(string);
            }
            int iLLL = lli1llI1I.LLL();
            if (lIlii.ILil(iLLL)) {
                this.f8006.setTextSize(iLLL);
            }
            int iM92IIiI = lli1llI1I.m92IIiI();
            if (lIlii.I1I(iM92IIiI)) {
                this.f8006.setTextColor(iM92IIiI);
            } else {
                this.f8006.setTextColor(ContextCompat.getColor(getContext(), R$color.ps_color_fa632d));
            }
            if (!i1i.ILil().I11L()) {
                this.f8005ill.setVisibility(8);
                return;
            }
            if (this.f8005ill.getVisibility() == 8 || this.f8005ill.getVisibility() == 4) {
                this.f8005ill.setVisibility(0);
            }
            if (TextUtils.equals(iIlLiL.m1923iILLL1(Integer.valueOf(this.f8004LlIl.m1107iILLL1())), this.f8005ill.getText())) {
                return;
            }
            this.f8005ill.setText(iIlLiL.m1923iILLL1(Integer.valueOf(this.f8004LlIl.m1107iILLL1())));
            this.f8004LlIl.getClass();
            this.f8005ill.startAnimation(this.f8003L11);
            return;
        }
        if (z && lli1llI1I.m93ILLIi()) {
            setEnabled(true);
            int iM119iILLl2 = lli1llI1I.m119iILLl();
            if (lIlii.I1I(iM119iILLl2)) {
                setBackgroundResource(iM119iILLl2);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            int iM92IIiI2 = lli1llI1I.m92IIiI();
            if (lIlii.I1I(iM92IIiI2)) {
                this.f8006.setTextColor(iM92IIiI2);
            } else {
                this.f8006.setTextColor(ContextCompat.getColor(getContext(), R$color.ps_color_9b));
            }
        } else {
            setEnabled(this.f8004LlIl.f704);
            int iM95IIi = lli1llI1I.m95IIi();
            if (lIlii.I1I(iM95IIi)) {
                setBackgroundResource(iM95IIi);
            } else {
                setBackgroundResource(R$drawable.ps_ic_trans_1px);
            }
            int iM110ill = lli1llI1I.m110ill();
            if (lIlii.I1I(iM110ill)) {
                this.f8006.setTextColor(iM110ill);
            } else {
                this.f8006.setTextColor(ContextCompat.getColor(getContext(), R$color.ps_color_9b));
            }
        }
        this.f8005ill.setVisibility(8);
        String string2 = lIlii.I1I(lli1llI1I.m126()) ? getContext().getString(lli1llI1I.m126()) : lli1llI1I.m101LIll();
        if (!lIlii.m1931lLi1LL(string2)) {
            this.f8006.setText(getContext().getString(R$string.ps_please_select));
        } else if (lIlii.Ilil(string2)) {
            this.f8006.setText(String.format(string2, Integer.valueOf(this.f8004LlIl.m1107iILLL1()), Integer.valueOf(this.f8004LlIl.f21864ILL)));
        } else {
            this.f8006.setText(string2);
        }
        int iM98L11 = lli1llI1I.m98L11();
        if (lIlii.ILil(iM98L11)) {
            this.f8006.setTextSize(iM98L11);
        }
    }

    public void I1I() {
        I1I i1i = this.f8004LlIl.f665iI1L1Ll;
        I1LI11.lLi1LL lli1llI1I = i1i.I1I();
        if (lIlii.I1I(lli1llI1I.m95IIi())) {
            setBackgroundResource(lli1llI1I.m95IIi());
        }
        String string = lIlii.I1I(lli1llI1I.m126()) ? getContext().getString(lli1llI1I.m126()) : lli1llI1I.m101LIll();
        if (lIlii.m1931lLi1LL(string)) {
            if (lIlii.Ilil(string)) {
                this.f8006.setText(String.format(string, Integer.valueOf(this.f8004LlIl.m1107iILLL1()), Integer.valueOf(this.f8004LlIl.f21864ILL)));
            } else {
                this.f8006.setText(string);
            }
        }
        int iM98L11 = lli1llI1I.m98L11();
        if (lIlii.ILil(iM98L11)) {
            this.f8006.setTextSize(iM98L11);
        }
        int iM110ill = lli1llI1I.m110ill();
        if (lIlii.I1I(iM110ill)) {
            this.f8006.setTextColor(iM110ill);
        }
        ILil ILil2 = i1i.ILil();
        if (ILil2.I11L()) {
            int iIIlLiL = ILil2.iIlLiL();
            if (lIlii.I1I(iIIlLiL)) {
                this.f8005ill.setBackgroundResource(iIIlLiL);
            }
            int iM78lL = ILil2.m78lL();
            if (lIlii.ILil(iM78lL)) {
                this.f8005ill.setTextSize(iM78lL);
            }
            int iI11li1 = ILil2.I11li1();
            if (lIlii.I1I(iI11li1)) {
                this.f8005ill.setTextColor(iI11li1);
            }
        }
    }

    public CompleteSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ILil();
    }

    public void IL1Iii() {
        LayoutInflater.from(getContext()).inflate(R$layout.ps_complete_selected_layout, this);
    }

    public final void ILil() {
        IL1Iii();
        setOrientation(0);
        this.f8005ill = (TextView) findViewById(R$id.ps_tv_select_num);
        this.f8006 = (TextView) findViewById(R$id.ps_tv_complete);
        setGravity(16);
        this.f8003L11 = AnimationUtils.loadAnimation(getContext(), R$anim.ps_anim_modal_in);
        this.f8004LlIl = iILLL1.I1I().m1103IL();
    }

    public CompleteSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ILil();
    }
}
