package com.novelah.adapter;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$color;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager2 f27821I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f27822IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f27823ILil;

    /* JADX INFO: renamed from: com.novelah.adapter.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class ViewOnClickListenerC0620IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8446ill;

        public ViewOnClickListenerC0620IL1Iii(int i) {
            this.f8446ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IL1Iii.this.f27821I1I.setCurrentItem(this.f8446ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f27823ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f27822IL1Iii.getResources().getColor(2131100058)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f27822IL1Iii, 30.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText((CharSequence) this.f27823ILil.get(i));
        simplePagerTitleView.setNormalColor(this.f27822IL1Iii.getResources().getColor(R$color.color_CCC4BF));
        simplePagerTitleView.setSelectedColor(this.f27822IL1Iii.getResources().getColor(2131100058));
        simplePagerTitleView.setTextSize(18.0f);
        simplePagerTitleView.setOnClickListener(new ViewOnClickListenerC0620IL1Iii(i));
        return simplePagerTitleView;
    }

    public IL1Iii(Context context, List list, ViewPager2 viewPager2) {
        this.f27822IL1Iii = context;
        this.f27823ILil = list;
        this.f27821I1I = viewPager2;
    }
}
