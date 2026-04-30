package com.novelah.page.read.commentAndErrorDialog;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p253lIL.IL;

/* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lLi1LL extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager f28051I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f28052IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f28053ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f28054Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f9426IL;

    /* JADX INFO: renamed from: com.novelah.page.read.commentAndErrorDialog.l丨Li1LL$IL1Iii */
    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f9427ill;

        public IL1Iii(int i) {
            this.f9427ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            lLi1LL.this.f28051I1I.setCurrentItem(this.f9427ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f28053ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setYOffset(p068Lli1l.ILil.IL1Iii(context, 5.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f28054Ilil));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f28052IL1Iii, 35.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText((CharSequence) this.f28053ILil.get(i));
        simplePagerTitleView.setNormalColor(this.f9426IL);
        simplePagerTitleView.setSelectedColor(this.f28054Ilil);
        simplePagerTitleView.setTextSize(14.0f);
        simplePagerTitleView.setTypeface(Typeface.DEFAULT, 1);
        simplePagerTitleView.setOnClickListener(new IL1Iii(i));
        return simplePagerTitleView;
    }

    public lLi1LL(Context context, List list, ViewPager viewPager, int i, int i2) {
        this.f28052IL1Iii = context;
        this.f28053ILil = list;
        this.f28051I1I = viewPager;
        this.f9426IL = i;
        this.f28054Ilil = i2;
    }
}
