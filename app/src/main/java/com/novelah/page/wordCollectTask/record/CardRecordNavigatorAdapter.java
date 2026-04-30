package com.novelah.page.wordCollectTask.record;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.novelah.storyon.R$color;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class CardRecordNavigatorAdapter extends p253lIL.IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ViewPager f28215I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Context f28216IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public List f28217ILil;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f10122ill;

        public IL1Iii(int i) {
            this.f10122ill = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CardRecordNavigatorAdapter.this.f28215I1I.setCurrentItem(this.f10122ill);
        }
    }

    public class TitleView extends SimplePagerTitleView {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public float f10124L11;

        public TitleView(Context context) {
            super(context);
            this.f10124L11 = 0.5f;
            int iIL1Iii = p068Lli1l.ILil.IL1Iii(context, 10.0d);
            setPadding(iIL1Iii, 0, iIL1Iii, 5);
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p253lIL.IL
        public void I1I(int i, int i2) {
            setTextSize(15.0f);
            setTypeface(Typeface.defaultFromStyle(0));
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p253lIL.IL
        public void IL1Iii(int i, int i2, float f, boolean z) {
            if (f >= this.f10124L11) {
                setTextColor(this.f18094ill);
            } else {
                setTextColor(this.f18095);
            }
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p253lIL.IL
        public void ILil(int i, int i2) {
            setTextSize(14.0f);
            setTypeface(Typeface.defaultFromStyle(0));
        }

        @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p253lIL.IL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void mo8439IL(int i, int i2, float f, boolean z) {
            if (f >= this.f10124L11) {
                setTextColor(this.f18095);
            } else {
                setTextColor(this.f18094ill);
            }
        }

        public float getChangePercent() {
            return this.f10124L11;
        }

        public void setChangePercent(float f) {
            this.f10124L11 = f;
        }
    }

    @Override // p253lIL.IL1Iii
    public int getCount() {
        return this.f28217ILil.size();
    }

    @Override // p253lIL.IL1Iii
    public p253lIL.I1I getIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setMode(2);
        linePagerIndicator.setYOffset(p068Lli1l.ILil.IL1Iii(context, 3.0d));
        linePagerIndicator.setColors(Integer.valueOf(this.f28216IL1Iii.getResources().getColor(R$color.colorCAC8F7)));
        linePagerIndicator.setLineWidth(p068Lli1l.ILil.IL1Iii(this.f28216IL1Iii, 34.0d));
        return linePagerIndicator;
    }

    @Override // p253lIL.IL1Iii
    public IL getTitleView(Context context, int i) {
        TitleView titleView = new TitleView(context);
        titleView.setText((CharSequence) this.f28217ILil.get(i));
        titleView.setNormalColor(this.f28216IL1Iii.getResources().getColor(R$color.colorACABC5));
        titleView.setSelectedColor(this.f28216IL1Iii.getResources().getColor(R$color.colorCAC8F7));
        titleView.setTextSize(15.0f);
        titleView.setOnClickListener(new IL1Iii(i));
        return titleView;
    }

    public CardRecordNavigatorAdapter(Context context, List list, ViewPager viewPager) {
        this.f28216IL1Iii = context;
        this.f28217ILil = list;
        this.f28215I1I = viewPager;
    }
}
