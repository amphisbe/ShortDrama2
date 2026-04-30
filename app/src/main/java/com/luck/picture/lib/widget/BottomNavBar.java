package com.luck.picture.lib.widget;

import LIIiL.Ll1;
import LIIiL.lIlii;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BottomNavBar extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f7998IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public CheckBox f7999L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public lLi1LL f8000LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public TextView f8001ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f8002;

    public class IL1Iii implements CompoundButton.OnCheckedChangeListener {
        public IL1Iii() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            BottomNavBar bottomNavBar = BottomNavBar.this;
            bottomNavBar.f8000LlIl.f21875LLL = z;
            bottomNavBar.f7999L11.setChecked(BottomNavBar.this.f8000LlIl.f21875LLL);
            ILil iLil = BottomNavBar.this.f7998IIiI;
            if (iLil != null) {
                iLil.IL1Iii();
                if (z && BottomNavBar.this.f8000LlIl.m1107iILLL1() == 0) {
                    BottomNavBar.this.f7998IIiI.I1I();
                }
            }
        }
    }

    public static class ILil {
        public void I1I() {
        }

        public abstract void IL1Iii();

        public void ILil() {
        }

        /* JADX INFO: renamed from: I丨L */
        public void mo7037IL() {
        }
    }

    public BottomNavBar(Context context) {
        super(context);
        Ilil();
    }

    public void I1I() {
    }

    public final void ILil() {
        if (!this.f8000LlIl.f678iILiiLl) {
            this.f7999L11.setText(getContext().getString(R$string.ps_default_original_image));
            return;
        }
        long jLlI = 0;
        for (int i = 0; i < this.f8000LlIl.m1107iILLL1(); i++) {
            jLlI += ((LocalMedia) this.f8000LlIl.m1105IiL().get(i)).llI();
        }
        if (jLlI <= 0) {
            this.f7999L11.setText(getContext().getString(R$string.ps_default_original_image));
        } else {
            this.f7999L11.setText(getContext().getString(R$string.ps_original_image, Ll1.Ilil(jLlI)));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m7292IiL() {
        ILil();
        I1LI11.ILil ILil2 = this.f8000LlIl.f665iI1L1Ll.ILil();
        if (this.f8000LlIl.m1107iILLL1() <= 0) {
            this.f8001ill.setEnabled(false);
            int iM67ILl = ILil2.m67ILl();
            if (lIlii.I1I(iM67ILl)) {
                this.f8001ill.setTextColor(iM67ILl);
            } else {
                this.f8001ill.setTextColor(ContextCompat.getColor(getContext(), R$color.ps_color_9b));
            }
            String string = lIlii.I1I(ILil2.Lil()) ? getContext().getString(ILil2.Lil()) : ILil2.m73lIiI();
            if (lIlii.m1931lLi1LL(string)) {
                this.f8001ill.setText(string);
                return;
            } else {
                this.f8001ill.setText(getContext().getString(R$string.ps_preview));
                return;
            }
        }
        this.f8001ill.setEnabled(true);
        int iM74lIlii = ILil2.m74lIlii();
        if (lIlii.I1I(iM74lIlii)) {
            this.f8001ill.setTextColor(iM74lIlii);
        } else {
            this.f8001ill.setTextColor(ContextCompat.getColor(getContext(), R$color.ps_color_fa632d));
        }
        String string2 = lIlii.I1I(ILil2.iIi1()) ? getContext().getString(ILil2.iIi1()) : ILil2.m75llL1ii();
        if (!lIlii.m1931lLi1LL(string2)) {
            this.f8001ill.setText(getContext().getString(R$string.ps_preview_num, Integer.valueOf(this.f8000LlIl.m1107iILLL1())));
        } else if (lIlii.m1929IL(string2)) {
            this.f8001ill.setText(String.format(string2, Integer.valueOf(this.f8000LlIl.m1107iILLL1())));
        } else {
            this.f8001ill.setText(string2);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m7293iILLL1() {
        this.f7999L11.setChecked(this.f8000LlIl.f21875LLL);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void mo7294lLi1LL() {
        lLi1LL lli1ll = this.f8000LlIl;
        if (lli1ll.f21859I1I) {
            setVisibility(8);
            return;
        }
        I1LI11.ILil ILil2 = lli1ll.f665iI1L1Ll.ILil();
        if (this.f8000LlIl.f678iILiiLl) {
            this.f7999L11.setVisibility(0);
            int iM72iILLL1 = ILil2.m72iILLL1();
            if (lIlii.I1I(iM72iILLL1)) {
                this.f7999L11.setButtonDrawable(iM72iILLL1);
            }
            String string = lIlii.I1I(ILil2.m77il()) ? getContext().getString(ILil2.m77il()) : ILil2.m69IiL();
            if (lIlii.m1931lLi1LL(string)) {
                this.f7999L11.setText(string);
            }
            int iILL = ILil2.ILL();
            if (lIlii.ILil(iILL)) {
                this.f7999L11.setTextSize(iILL);
            }
            int iM71L11I = ILil2.m71L11I();
            if (lIlii.I1I(iM71L11I)) {
                this.f7999L11.setTextColor(iM71L11I);
            }
        }
        int iM76lLi1LL = ILil2.m76lLi1LL();
        if (lIlii.ILil(iM76lLi1LL)) {
            getLayoutParams().height = iM76lLi1LL;
        } else {
            getLayoutParams().height = LIIiL.lLi1LL.IL1Iii(getContext(), 46.0f);
        }
        int iIlil = ILil2.Ilil();
        if (lIlii.I1I(iIlil)) {
            setBackgroundColor(iIlil);
        }
        int iM67ILl = ILil2.m67ILl();
        if (lIlii.I1I(iM67ILl)) {
            this.f8001ill.setTextColor(iM67ILl);
        }
        int iLlLI1 = ILil2.LlLI1();
        if (lIlii.ILil(iLlLI1)) {
            this.f8001ill.setTextSize(iLlLI1);
        }
        String string2 = lIlii.I1I(ILil2.Lil()) ? getContext().getString(ILil2.Lil()) : ILil2.m73lIiI();
        if (lIlii.m1931lLi1LL(string2)) {
            this.f8001ill.setText(string2);
        }
        String string3 = lIlii.I1I(ILil2.I1I()) ? getContext().getString(ILil2.I1I()) : ILil2.IL1Iii();
        if (lIlii.m1931lLi1LL(string3)) {
            this.f8002.setText(string3);
        }
        int iM68IL = ILil2.m68IL();
        if (lIlii.ILil(iM68IL)) {
            this.f8002.setTextSize(iM68IL);
        }
        int iILil = ILil2.ILil();
        if (lIlii.I1I(iILil)) {
            this.f8002.setTextColor(iILil);
        }
        int iM72iILLL12 = ILil2.m72iILLL1();
        if (lIlii.I1I(iM72iILLL12)) {
            this.f7999L11.setButtonDrawable(iM72iILLL12);
        }
        String string4 = lIlii.I1I(ILil2.m77il()) ? getContext().getString(ILil2.m77il()) : ILil2.m69IiL();
        if (lIlii.m1931lLi1LL(string4)) {
            this.f7999L11.setText(string4);
        }
        int iILL2 = ILil2.ILL();
        if (lIlii.ILil(iILL2)) {
            this.f7999L11.setTextSize(iILL2);
        }
        int iM71L11I2 = ILil2.m71L11I();
        if (lIlii.I1I(iM71L11I2)) {
            this.f7999L11.setTextColor(iM71L11I2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f7998IIiI != null && view.getId() == R$id.ps_tv_preview) {
            this.f7998IIiI.mo7037IL();
        }
    }

    public void setOnBottomNavBarListener(ILil iLil) {
        this.f7998IIiI = iLil;
    }

    public BottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Ilil();
    }

    public void Ilil() {
        m7291IL();
        setClickable(true);
        setFocusable(true);
        this.f8000LlIl = iILLL1.I1I().m1103IL();
        this.f8001ill = (TextView) findViewById(R$id.ps_tv_preview);
        this.f8002 = (TextView) findViewById(R$id.ps_tv_editor);
        this.f7999L11 = (CheckBox) findViewById(R$id.cb_original);
        this.f8001ill.setOnClickListener(this);
        this.f8002.setVisibility(8);
        setBackgroundColor(ContextCompat.getColor(getContext(), R$color.ps_color_grey));
        this.f7999L11.setChecked(this.f8000LlIl.f21875LLL);
        this.f7999L11.setOnCheckedChangeListener(new IL1Iii());
        I1I();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m7291IL() {
        View.inflate(getContext(), R$layout.ps_bottom_nav_bar, this);
    }

    public BottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Ilil();
    }
}
