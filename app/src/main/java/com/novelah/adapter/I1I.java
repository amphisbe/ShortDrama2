package com.novelah.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import com.novelah.storyon.R$color;
import com.novelah.widget.dialog.InviteAndAskCardDialog;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class I1I extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public InviteAndAskCardDialog.IiL f27818I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f27819IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f27820ILil;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8444ill;

        public IL1Iii(int i) {
            this.f8444ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            I1I.this.f27818I1I.IL1Iii(this.f8444ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f27820ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setYOffset(p068Lli1l.ILil.IL1Iii(context, 1.0d));
        linePagerIndicator.setLineHeight(p068Lli1l.ILil.IL1Iii(context, 1.5d));
        linePagerIndicator.setColors(Integer.valueOf(this.f27819IL1Iii.getResources().getColor(2131099790)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f27819IL1Iii, 20.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText((CharSequence) this.f27820ILil.get(i));
        simplePagerTitleView.setNormalColor(this.f27819IL1Iii.getResources().getColor(R$color.color333333));
        simplePagerTitleView.setSelectedColor(this.f27819IL1Iii.getResources().getColor(R$color.color333333));
        simplePagerTitleView.setTextSize(17.0f);
        simplePagerTitleView.setTypeface(Typeface.DEFAULT, 1);
        simplePagerTitleView.setOnClickListener(new IL1Iii(i));
        return simplePagerTitleView;
    }

    public I1I(Context context, List list, InviteAndAskCardDialog.IiL iiL) {
        this.f27819IL1Iii = context;
        this.f27820ILil = list;
        this.f27818I1I = iiL;
    }
}
