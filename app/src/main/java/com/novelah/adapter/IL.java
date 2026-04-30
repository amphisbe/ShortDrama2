package com.novelah.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* JADX INFO: renamed from: com.novelah.adapter.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class IL extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager2 f27827I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f27828IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f27829ILil;

    /* JADX INFO: renamed from: com.novelah.adapter.I丨L$IL1Iii */
    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8452ill;

        public IL1Iii(int i) {
            this.f8452ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IL.this.f27827I1I.setCurrentItem(this.f8452ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f27829ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setYOffset(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f27828IL1Iii.getResources().getColor(2131099790)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f27828IL1Iii, 35.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.IL getTitleView(Context context, int i) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText((CharSequence) this.f27829ILil.get(i));
        simplePagerTitleView.setNormalColor(this.f27828IL1Iii.getResources().getColor(2131099822));
        simplePagerTitleView.setSelectedColor(this.f27828IL1Iii.getResources().getColor(2131099790));
        simplePagerTitleView.setTextSize(15.0f);
        simplePagerTitleView.setTypeface(Typeface.DEFAULT, 1);
        simplePagerTitleView.setOnClickListener(new IL1Iii(i));
        return simplePagerTitleView;
    }

    public IL(Context context, List list, ViewPager2 viewPager2) {
        this.f27828IL1Iii = context;
        this.f27829ILil = list;
        this.f27827I1I = viewPager2;
    }
}
