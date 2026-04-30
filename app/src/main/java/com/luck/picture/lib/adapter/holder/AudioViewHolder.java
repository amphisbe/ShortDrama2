package com.luck.picture.lib.adapter.holder;

import LIIiL.IL;
import LIIiL.lIlii;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.entity.LocalMedia;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class AudioViewHolder extends BaseRecyclerMediaHolder {

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final TextView f7841lIiI;

    @Override // com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void mo7120IiL(String str) {
        this.f27587ILil.setImageResource(R$drawable.ps_audio_placeholder);
    }

    public AudioViewHolder(View view, lLi1LL lli1ll) {
        super(view, lli1ll);
        TextView textView = (TextView) view.findViewById(R$id.tv_duration);
        this.f7841lIiI = textView;
        I1LI11.lLi1LL lli1llI1I = this.f7851lLi1LL.f665iI1L1Ll.I1I();
        int iM97IiL = lli1llI1I.m97IiL();
        if (lIlii.I1I(iM97IiL)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(iM97IiL, 0, 0, 0);
        }
        int iILL = lli1llI1I.ILL();
        if (lIlii.ILil(iILL)) {
            textView.setTextSize(iILL);
        }
        int iM120il = lli1llI1I.m120il();
        if (lIlii.I1I(iM120il)) {
            textView.setTextColor(iM120il);
        }
        int iM108iILLL1 = lli1llI1I.m108iILLL1();
        if (lIlii.I1I(iM108iILLL1)) {
            textView.setBackgroundResource(iM108iILLL1);
        }
        int[] iArrM105L11I = lli1llI1I.m105L11I();
        if (lIlii.IL1Iii(iArrM105L11I) && (textView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) textView.getLayoutParams()).removeRule(12);
            for (int i : iArrM105L11I) {
                ((RelativeLayout.LayoutParams) this.f7841lIiI.getLayoutParams()).addRule(i);
            }
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void mo7119IL(LocalMedia localMedia, int i) {
        super.mo7119IL(localMedia, i);
        this.f7841lIiI.setText(IL.ILil(localMedia.m7242llL1ii()));
    }
}
