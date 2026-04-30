package com.luck.picture.lib.widget;

import I1LI11.iILLL1;
import LIIiL.lIlii;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.luck.picture.lib.R$drawable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class PreviewTitleBar extends TitleBar {
    public PreviewTitleBar(Context context) {
        super(context);
    }

    public PreviewTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PreviewTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.luck.picture.lib.widget.TitleBar
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo7299IL() {
        super.mo7299IL();
        iILLL1 iilll1M65IL = this.f8039I1L11L.f665iI1L1Ll.m65IL();
        if (lIlii.I1I(iilll1M65IL.ILil())) {
            setBackgroundColor(iilll1M65IL.ILil());
        } else if (lIlii.ILil(iilll1M65IL.Ilil())) {
            setBackgroundColor(iilll1M65IL.Ilil());
        }
        if (lIlii.I1I(iilll1M65IL.I1I())) {
            this.f8048.setImageResource(iilll1M65IL.I1I());
        }
        this.f8045ill.setOnClickListener(null);
        this.f8044iI1iI.setOnClickListener(null);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f8045ill.getLayoutParams();
        layoutParams.removeRule(17);
        layoutParams.addRule(14);
        this.f8045ill.setBackgroundResource(R$drawable.ps_ic_trans_1px);
        this.f8046lliiI1.setVisibility(8);
        this.f8042L11.setVisibility(8);
        this.f8044iI1iI.setVisibility(8);
    }
}
