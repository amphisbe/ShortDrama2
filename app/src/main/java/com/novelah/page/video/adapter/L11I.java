package com.novelah.page.video.adapter;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$color;
import com.novelah.widget.PagerTitleView;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import p253lIL.IL;

/* JADX INFO: renamed from: com.novelah.page.video.adapter.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class L11I extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager2 f28200I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f28201IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f28202ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f9993IL;

    /* JADX INFO: renamed from: com.novelah.page.video.adapter.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f9994ill;

        public IL1Iii(int i) {
            this.f9994ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            L11I.this.f28200I1I.setCurrentItem(this.f9994ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f28202ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        if (!this.f9993IL) {
            linePagerIndicator.setLineHeight(0.0f);
            linePagerIndicator.setYOffset(0.0f);
            return linePagerIndicator;
        }
        linePagerIndicator.setYOffset(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f28201IL1Iii.getResources().getColor(2131100058)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f28201IL1Iii, 30.0d));
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        PagerTitleView pagerTitleView = new PagerTitleView(context);
        pagerTitleView.setText((CharSequence) this.f28202ILil.get(i));
        pagerTitleView.setNormalColor(this.f28201IL1Iii.getResources().getColor(R$color.color828282));
        pagerTitleView.setSelectedColor(this.f28201IL1Iii.getResources().getColor(this.f9993IL ? 2131100058 : R$color.colorFF6C1C));
        pagerTitleView.setSelectedsize(this.f9993IL ? 15 : 14);
        pagerTitleView.setNormalSize(this.f9993IL ? 14 : 13);
        pagerTitleView.setOnClickListener(new IL1Iii(i));
        return pagerTitleView;
    }

    public L11I(Context context, List list, ViewPager2 viewPager2, boolean z) {
        this.f28201IL1Iii = context;
        this.f28202ILil = list;
        this.f28200I1I = viewPager2;
        this.f9993IL = z;
    }
}
