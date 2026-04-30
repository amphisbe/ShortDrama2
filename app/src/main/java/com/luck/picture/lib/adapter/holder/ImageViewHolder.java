package com.luck.picture.lib.adapter.holder;

import LIIiL.ILL;
import LIIiL.lIlii;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.entity.LocalMedia;
import p026I1L.I1I;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ImageViewHolder extends BaseRecyclerMediaHolder {

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final TextView f7862ILl;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final ImageView f7863lIiI;

    public ImageViewHolder(View view, lLi1LL lli1ll) {
        super(view, lli1ll);
        this.f7862ILl = (TextView) view.findViewById(R$id.tv_media_tag);
        ImageView imageView = (ImageView) view.findViewById(R$id.ivEditor);
        this.f7863lIiI = imageView;
        I1LI11.lLi1LL lli1llI1I = this.f7851lLi1LL.f665iI1L1Ll.I1I();
        int iM112lIiI = lli1llI1I.m112lIiI();
        if (lIlii.I1I(iM112lIiI)) {
            imageView.setImageResource(iM112lIiI);
        }
        int[] iArrM103Ll1 = lli1llI1I.m103Ll1();
        if (lIlii.IL1Iii(iArrM103Ll1) && (imageView.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) imageView.getLayoutParams()).removeRule(12);
            for (int i : iArrM103Ll1) {
                ((RelativeLayout.LayoutParams) this.f7863lIiI.getLayoutParams()).addRule(i);
            }
        }
        int[] iArrI11L = lli1llI1I.I11L();
        if (lIlii.IL1Iii(iArrI11L) && (this.f7862ILl.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            ((RelativeLayout.LayoutParams) this.f7862ILl.getLayoutParams()).removeRule(21);
            ((RelativeLayout.LayoutParams) this.f7862ILl.getLayoutParams()).removeRule(12);
            for (int i2 : iArrI11L) {
                ((RelativeLayout.LayoutParams) this.f7862ILl.getLayoutParams()).addRule(i2);
            }
        }
        int iM121lL = lli1llI1I.m121lL();
        if (lIlii.I1I(iM121lL)) {
            this.f7862ILl.setBackgroundResource(iM121lL);
        }
        int iM122l = lli1llI1I.m122l();
        if (lIlii.ILil(iM122l)) {
            this.f7862ILl.setTextSize(iM122l);
        }
        int iLlliI = lli1llI1I.llliI();
        if (lIlii.I1I(iLlliI)) {
            this.f7862ILl.setTextColor(iLlliI);
        }
    }

    @Override // com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder
    /* JADX INFO: renamed from: I丨L */
    public void mo7119IL(LocalMedia localMedia, int i) {
        super.mo7119IL(localMedia, i);
        if (localMedia.m7219L11() && localMedia.m7234ill()) {
            this.f7863lIiI.setVisibility(0);
        } else {
            this.f7863lIiI.setVisibility(8);
        }
        this.f7862ILl.setVisibility(0);
        if (I1I.m1096lLi1LL(localMedia.m7252lL())) {
            this.f7862ILl.setText(this.f27588Ilil.getString(R$string.ps_gif_tag));
            return;
        }
        if (I1I.m1097il(localMedia.m7252lL())) {
            this.f7862ILl.setText(this.f27588Ilil.getString(R$string.ps_webp_tag));
        } else if (ILL.m1893ILl(localMedia.getWidth(), localMedia.getHeight())) {
            this.f7862ILl.setText(this.f27588Ilil.getString(R$string.ps_long_chart));
        } else {
            this.f7862ILl.setVisibility(8);
        }
    }
}
