package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import i11lLl.ILil;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.R$layout;
import p253lIL.I1I;
import p253lIL.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class CommonNavigator extends FrameLayout implements LlLL.IL1Iii, ILil.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public float f18029I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public p253lIL.IL1Iii f18030IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f18031ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public DataSetObserver f18032I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public LinearLayout f18033L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f18034LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f32155LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public I1I f18035LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public List f18036LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public int f32156i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f32157iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f18037iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f32158iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public boolean f18038ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public HorizontalScrollView f18039ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public ILil f18040lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f18041li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public LinearLayout f18042;

    public class IL1Iii extends DataSetObserver {
        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }

        public IL1Iii() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f18040lliiI1.m9977Ll1(CommonNavigator.this.f18030IIiI.getCount());
            CommonNavigator.this.ILL();
        }
    }

    @Override // LlLL.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2644iILLL1() {
    }

    @Override // i11lLl.ILil.IL1Iii
    public void I1I(int i, int i2) {
        LinearLayout linearLayout = this.f18042;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof IL) {
            ((IL) childAt).I1I(i, i2);
        }
        if (this.f32155LLL || this.f18041li11 || this.f18039ill == null || this.f18036LlLiLL.size() <= 0) {
            return;
        }
        p1901II1L.IL1Iii iL1Iii = (p1901II1L.IL1Iii) this.f18036LlLiLL.get(Math.min(this.f18036LlLiLL.size() - 1, i));
        if (this.f18037iI1iI) {
            float fIL1Iii = iL1Iii.IL1Iii() - (this.f18039ill.getWidth() * this.f18029I1L11L);
            if (this.f18031ILLIi) {
                this.f18039ill.smoothScrollTo((int) fIL1Iii, 0);
                return;
            } else {
                this.f18039ill.scrollTo((int) fIL1Iii, 0);
                return;
            }
        }
        int scrollX = this.f18039ill.getScrollX();
        int i3 = iL1Iii.f33013IL1Iii;
        if (scrollX > i3) {
            if (this.f18031ILLIi) {
                this.f18039ill.smoothScrollTo(i3, 0);
                return;
            } else {
                this.f18039ill.scrollTo(i3, 0);
                return;
            }
        }
        int scrollX2 = this.f18039ill.getScrollX() + getWidth();
        int i4 = iL1Iii.f33012I1I;
        if (scrollX2 < i4) {
            if (this.f18031ILLIi) {
                this.f18039ill.smoothScrollTo(i4 - getWidth(), 0);
            } else {
                this.f18039ill.scrollTo(i4 - getWidth(), 0);
            }
        }
    }

    @Override // i11lLl.ILil.IL1Iii
    public void IL1Iii(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f18042;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof IL) {
            ((IL) childAt).IL1Iii(i, i2, f, z);
        }
    }

    @Override // i11lLl.ILil.IL1Iii
    public void ILil(int i, int i2) {
        LinearLayout linearLayout = this.f18042;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof IL) {
            ((IL) childAt).ILil(i, i2);
        }
    }

    @Override // LlLL.IL1Iii
    public void Ilil() {
        p253lIL.IL1Iii iL1Iii = this.f18030IIiI;
        if (iL1Iii != null) {
            iL1Iii.notifyDataSetChanged();
        }
    }

    @Override // i11lLl.ILil.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public void mo9982IL(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f18042;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i);
        if (childAt instanceof IL) {
            ((IL) childAt).mo8439IL(i, i2, f, z);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m14227Ll1() {
        LinearLayout.LayoutParams layoutParams;
        int iM9979iILLL1 = this.f18040lliiI1.m9979iILLL1();
        for (int i = 0; i < iM9979iILLL1; i++) {
            Object titleView = this.f18030IIiI.getTitleView(getContext(), i);
            if (titleView instanceof View) {
                View view = (View) titleView;
                if (this.f32155LLL) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f18030IIiI.getTitleWeight(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f18042.addView(view, layoutParams);
            }
        }
        p253lIL.IL1Iii iL1Iii = this.f18030IIiI;
        if (iL1Iii != null) {
            I1I indicator = iL1Iii.getIndicator(getContext());
            this.f18035LlIl = indicator;
            if (indicator instanceof View) {
                this.f18033L11.addView((View) this.f18035LlIl, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public p253lIL.IL1Iii getAdapter() {
        return this.f18030IIiI;
    }

    public int getLeftPadding() {
        return this.f32156i1;
    }

    public I1I getPagerIndicator() {
        return this.f18035LlIl;
    }

    public int getRightPadding() {
        return this.f32158iIilII1;
    }

    public float getScrollPivotX() {
        return this.f18029I1L11L;
    }

    public LinearLayout getTitleContainer() {
        return this.f18042;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m14228lIiI() {
        this.f18036LlLiLL.clear();
        int iM9979iILLL1 = this.f18040lliiI1.m9979iILLL1();
        for (int i = 0; i < iM9979iILLL1; i++) {
            p1901II1L.IL1Iii iL1Iii = new p1901II1L.IL1Iii();
            View childAt = this.f18042.getChildAt(i);
            if (childAt != 0) {
                iL1Iii.f33013IL1Iii = childAt.getLeft();
                iL1Iii.f33014ILil = childAt.getTop();
                iL1Iii.f33012I1I = childAt.getRight();
                int bottom = childAt.getBottom();
                iL1Iii.f19175IL = bottom;
                if (childAt instanceof p253lIL.ILil) {
                    p253lIL.ILil iLil = (p253lIL.ILil) childAt;
                    iL1Iii.f33015Ilil = iLil.getContentLeft();
                    iL1Iii.f19178lLi1LL = iLil.getContentTop();
                    iL1Iii.f19177iILLL1 = iLil.getContentRight();
                    iL1Iii.f19176IiL = iLil.getContentBottom();
                } else {
                    iL1Iii.f33015Ilil = iL1Iii.f33013IL1Iii;
                    iL1Iii.f19178lLi1LL = iL1Iii.f33014ILil;
                    iL1Iii.f19177iILLL1 = iL1Iii.f33012I1I;
                    iL1Iii.f19176IiL = bottom;
                }
            }
            this.f18036LlLiLL.add(iL1Iii);
        }
    }

    @Override // LlLL.IL1Iii
    public void onPageScrollStateChanged(int i) {
        if (this.f18030IIiI != null) {
            this.f18040lliiI1.m9976IiL(i);
            I1I i1i = this.f18035LlIl;
            if (i1i != null) {
                i1i.onPageScrollStateChanged(i);
            }
        }
    }

    @Override // LlLL.IL1Iii
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f18030IIiI != null) {
            this.f18040lliiI1.m9978L11I(i, f, i2);
            I1I i1i = this.f18035LlIl;
            if (i1i != null) {
                i1i.onPageScrolled(i, f, i2);
            }
            if (this.f18039ill == null || this.f18036LlLiLL.size() <= 0 || i < 0 || i >= this.f18036LlLiLL.size() || !this.f18041li11) {
                return;
            }
            int iMin = Math.min(this.f18036LlLiLL.size() - 1, i);
            int iMin2 = Math.min(this.f18036LlLiLL.size() - 1, i + 1);
            p1901II1L.IL1Iii iL1Iii = (p1901II1L.IL1Iii) this.f18036LlLiLL.get(iMin);
            p1901II1L.IL1Iii iL1Iii2 = (p1901II1L.IL1Iii) this.f18036LlLiLL.get(iMin2);
            float fIL1Iii = iL1Iii.IL1Iii() - (this.f18039ill.getWidth() * this.f18029I1L11L);
            this.f18039ill.scrollTo((int) (fIL1Iii + (((iL1Iii2.IL1Iii() - (this.f18039ill.getWidth() * this.f18029I1L11L)) - fIL1Iii) * f)), 0);
        }
    }

    @Override // LlLL.IL1Iii
    public void onPageSelected(int i) {
        if (this.f18030IIiI != null) {
            this.f18040lliiI1.m9981il(i);
            I1I i1i = this.f18035LlIl;
            if (i1i != null) {
                i1i.onPageSelected(i);
            }
        }
    }

    public void setAdapter(p253lIL.IL1Iii iL1Iii) {
        p253lIL.IL1Iii iL1Iii2 = this.f18030IIiI;
        if (iL1Iii2 == iL1Iii) {
            return;
        }
        if (iL1Iii2 != null) {
            iL1Iii2.unregisterDataSetObserver(this.f18032I);
        }
        this.f18030IIiI = iL1Iii;
        if (iL1Iii == null) {
            this.f18040lliiI1.m9977Ll1(0);
            ILL();
            return;
        }
        iL1Iii.registerDataSetObserver(this.f18032I);
        this.f18040lliiI1.m9977Ll1(this.f18030IIiI.getCount());
        if (this.f18042 != null) {
            this.f18030IIiI.notifyDataSetChanged();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f32155LLL = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f18037iI1iI = z;
    }

    public void setFollowTouch(boolean z) {
        this.f18041li11 = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f18038ili11 = z;
    }

    public void setLeftPadding(int i) {
        this.f32156i1 = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f32157iI = z;
    }

    public void setRightPadding(int i) {
        this.f32158iIilII1 = i;
    }

    public void setScrollPivotX(float f) {
        this.f18029I1L11L = f;
    }

    public void setSkimOver(boolean z) {
        this.f18034LIl = z;
        this.f18040lliiI1.ILL(z);
    }

    public void setSmoothScroll(boolean z) {
        this.f18031ILLIi = z;
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f18029I1L11L = 0.5f;
        this.f18031ILLIi = true;
        this.f18041li11 = true;
        this.f32157iI = true;
        this.f18036LlLiLL = new ArrayList();
        this.f18032I = new IL1Iii();
        ILil iLil = new ILil();
        this.f18040lliiI1 = iLil;
        iLil.setNavigatorScrollListener(this);
    }

    public final void ILL() {
        View viewInflate;
        removeAllViews();
        if (this.f32155LLL) {
            viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout_no_scroll, this);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout, this);
        }
        this.f18039ill = (HorizontalScrollView) viewInflate.findViewById(R$id.scroll_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.title_container);
        this.f18042 = linearLayout;
        linearLayout.setPadding(this.f32156i1, 0, this.f32158iIilII1, 0);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R$id.indicator_container);
        this.f18033L11 = linearLayout2;
        if (this.f18038ili11) {
            linearLayout2.getParent().bringChildToFront(this.f18033L11);
        }
        m14227Ll1();
    }

    @Override // LlLL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2645lLi1LL() {
        ILL();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f18030IIiI != null) {
            m14228lIiI();
            I1I i1i = this.f18035LlIl;
            if (i1i != null) {
                i1i.IL1Iii(this.f18036LlLiLL);
            }
            if (this.f32157iI && this.f18040lliiI1.m9980lLi1LL() == 0) {
                onPageSelected(this.f18040lliiI1.Ilil());
                onPageScrolled(this.f18040lliiI1.Ilil(), 0.0f, 0);
            }
        }
    }
}
