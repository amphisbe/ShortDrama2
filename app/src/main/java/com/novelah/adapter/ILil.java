package com.novelah.adapter;

import android.content.Context;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$color;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILil extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager2 f27824I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f27825IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f27826ILil;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f8450ill;

        public IL1Iii(int i) {
            this.f8450ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ILil.this.f27824I1I.setCurrentItem(this.f8450ill);
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f27826ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setRoundRadius(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f27825IL1Iii.getResources().getColor(R$color.colorFF6C1C)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f27825IL1Iii, 32.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setText((CharSequence) this.f27826ILil.get(i));
        simplePagerTitleView.setNormalColor(this.f27825IL1Iii.getResources().getColor(2131100012));
        simplePagerTitleView.setSelectedColor(this.f27825IL1Iii.getResources().getColor(R$color.colorFF6C1C));
        simplePagerTitleView.setTextSize(15.0f);
        simplePagerTitleView.setOnClickListener(new IL1Iii(i));
        return simplePagerTitleView;
    }

    public ILil(Context context, List list, ViewPager2 viewPager2) {
        this.f27825IL1Iii = context;
        this.f27826ILil = list;
        this.f27824I1I = viewPager2;
    }
}
