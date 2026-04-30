package com.luck.picture.lib.adapter.holder;

import LIIiL.lIlii;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$string;
import p026I1L.IL;
import p026I1L.iILLL1;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class CameraViewHolder extends BaseRecyclerMediaHolder {
    public CameraViewHolder(View view) {
        String strI1I;
        super(view);
        TextView textView = (TextView) view.findViewById(R$id.tvCamera);
        lLi1LL lli1llM1103IL = iILLL1.I1I().m1103IL();
        this.f7851lLi1LL = lli1llM1103IL;
        I1LI11.lLi1LL lli1llI1I = lli1llM1103IL.f665iI1L1Ll.I1I();
        int iIL1Iii = lli1llI1I.IL1Iii();
        if (lIlii.I1I(iIL1Iii)) {
            textView.setBackgroundColor(iIL1Iii);
        }
        int iILil = lli1llI1I.ILil();
        if (lIlii.I1I(iILil)) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(0, iILil, 0, 0);
        }
        if (lIlii.I1I(lli1llI1I.Ilil())) {
            strI1I = view.getContext().getString(lli1llI1I.Ilil());
        } else {
            strI1I = lli1llI1I.I1I();
        }
        if (lIlii.m1931lLi1LL(strI1I)) {
            textView.setText(strI1I);
        } else if (this.f7851lLi1LL.f21862IL1Iii == IL.ILil()) {
            textView.setText(view.getContext().getString(R$string.ps_tape));
        }
        int iM116lLi1LL = lli1llI1I.m116lLi1LL();
        if (lIlii.ILil(iM116lLi1LL)) {
            textView.setTextSize(iM116lLi1LL);
        }
        int iM96IL = lli1llI1I.m96IL();
        if (lIlii.I1I(iM96IL)) {
            textView.setTextColor(iM96IL);
        }
    }
}
