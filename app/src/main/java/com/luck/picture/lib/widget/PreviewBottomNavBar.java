package com.luck.picture.lib.widget;

import I1LI11.ILil;
import LIIiL.lIlii;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.widget.BottomNavBar;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class PreviewBottomNavBar extends BottomNavBar {
    public PreviewBottomNavBar(Context context) {
        super(context);
    }

    public PreviewBottomNavBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar
    public void I1I() {
        this.f8001ill.setVisibility(8);
        this.f8002.setOnClickListener(this);
        TextView textView = this.f8002;
        this.f8000LlIl.getClass();
        textView.setVisibility(8);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m7298L11I(boolean z) {
        TextView textView = this.f8002;
        this.f8000LlIl.getClass();
        textView.setVisibility(8);
    }

    public TextView getEditor() {
        return this.f8002;
    }

    public PreviewBottomNavBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo7294lLi1LL() {
        super.mo7294lLi1LL();
        ILil ILil2 = this.f8000LlIl.f665iI1L1Ll.ILil();
        if (lIlii.I1I(ILil2.m70Ll1())) {
            setBackgroundColor(ILil2.m70Ll1());
        } else if (lIlii.ILil(ILil2.Ilil())) {
            setBackgroundColor(ILil2.Ilil());
        }
    }

    @Override // com.luck.picture.lib.widget.BottomNavBar, android.view.View.OnClickListener
    public void onClick(View view) {
        BottomNavBar.ILil iLil;
        super.onClick(view);
        if (view.getId() == R$id.ps_tv_editor && (iLil = this.f7998IIiI) != null) {
            iLil.ILil();
        }
    }
}
