package com.novelah.widget.discretescrollview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.widget.discretescrollview.DSVOrientation;
import java.util.Locale;
import p030IIiI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class DiscreteScrollLayoutManager extends RecyclerView.LayoutManager {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final I1I f29042I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13688I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f13689IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public int f13690ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public int f13691I;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f29043L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public boolean f13693LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29044LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f13694LlIl;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public Context f29046iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f13696iI1iI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f13697iILilI;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public DSVOrientation.I1I f13699ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public I1iIi.IL1Iii f29048ill1LI1l;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public int f29050lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f13702lliiI1;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public DSVScrollConfig f29049l1Lll = DSVScrollConfig.ENABLED;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public int f13695LlLiLL = 300;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f29047iIilII1 = -1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13703li11 = -1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f29041I1 = 2100;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f13704i11i = false;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Point f13705 = new Point();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Point f13692L11 = new Point();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Point f13700ill = new Point();

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public SparseArray f29045i1 = new SparseArray();

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public iILLL1 f13701lIIiIlL = new iILLL1(this);

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public int f13698iiIIi11 = 1;

    public interface I1I {
        void I1I();

        void IL1Iii();

        void ILil();

        void Ilil(boolean z);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        void mo8842IL();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        void mo8843lLi1LL(float f);
    }

    public class IL1Iii extends LinearSmoothScroller {
        public IL1Iii(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDxToMakeVisible(View view, int i) {
            return DiscreteScrollLayoutManager.this.f13699ili11.mo8809iILLL1(-DiscreteScrollLayoutManager.this.f13690ILLIi);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDyToMakeVisible(View view, int i) {
            return DiscreteScrollLayoutManager.this.f13699ili11.Ilil(-DiscreteScrollLayoutManager.this.f13690ILLIi);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        public PointF computeScrollVectorForPosition(int i) {
            return new PointF(DiscreteScrollLayoutManager.this.f13699ili11.mo8809iILLL1(DiscreteScrollLayoutManager.this.f13690ILLIi), DiscreteScrollLayoutManager.this.f13699ili11.Ilil(DiscreteScrollLayoutManager.this.f13690ILLIi));
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateTimeForScrolling(int i) {
            return (int) (Math.max(0.01f, Math.min(Math.abs(i), DiscreteScrollLayoutManager.this.f29044LLL) / DiscreteScrollLayoutManager.this.f29044LLL) * DiscreteScrollLayoutManager.this.f13695LlLiLL);
        }
    }

    public interface ILil {
        int IL1Iii();
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public void m8827ill(RecyclerView.Recycler recycler) {
        for (int i = 0; i < this.f29045i1.size(); i++) {
            this.f13701lIIiIlL.m1165llL1ii((View) this.f29045i1.valueAt(i), recycler);
        }
        this.f29045i1.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public final void llI(RecyclerView.Recycler recycler, p030IIiI.I1I i1i, int i) {
        int iApplyTo = i1i.applyTo(1);
        int i2 = this.f29047iIilII1;
        boolean z = i2 == -1 || !i1i.sameAs(i2 - this.f13703li11);
        Point point = this.f13700ill;
        Point point2 = this.f13692L11;
        point.set(point2.x, point2.y);
        int i3 = this.f13703li11;
        while (true) {
            i3 += iApplyTo;
            if (!m8820L111(i3)) {
                return;
            }
            if (i3 == this.f29047iIilII1) {
                z = true;
            }
            this.f13699ili11.mo8808L11I(i1i, this.f29044LLL, this.f13700ill);
            if (m8839LLlI1(this.f13700ill, i)) {
                m8838(recycler, i3, this.f13700ill);
            } else if (z) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f29047iIilII1 = -1;
        this.f13690ILLIi = 0;
        this.f13688I1L11L = 0;
        if (adapter2 instanceof ILil) {
            this.f13703li11 = ((ILil) adapter2).IL1Iii();
        } else {
            this.f13703li11 = 0;
        }
        this.f13701lIIiIlL.m1164lIlii();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f13703li11 = Math.min(Math.max(0, this.f13703li11), this.f13701lIIiIlL.m1159IiL() - 1);
        this.f13697iILilI = true;
    }

    public View I11L() {
        return this.f13701lIIiIlL.Ilil(0);
    }

    public int I11li1() {
        return this.f13703li11;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m8814I1L11L(int i) {
        this.f29041I1 = i;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m8815IIiI(int i) {
        this.f13691I = i;
        this.f13702lliiI1 = this.f29044LLL * i;
        this.f13701lIIiIlL.iIlLiL();
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m8816ILLIi(int i) {
        this.f13695LlLiLL = i;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m8817ILl() {
        this.f29045i1.clear();
        for (int i = 0; i < this.f13701lIIiIlL.m1166lLi1LL(); i++) {
            View viewIlil = this.f13701lIIiIlL.Ilil(i);
            this.f29045i1.put(this.f13701lIIiIlL.m1160Ll1(viewIlil), viewIlil);
        }
        for (int i2 = 0; i2 < this.f29045i1.size(); i2++) {
            this.f13701lIIiIlL.m1158IL((View) this.f29045i1.valueAt(i2));
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final void m8818IIi(int i) {
        if (this.f13703li11 != i) {
            this.f13703li11 = i;
            this.f13697iILilI = true;
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int m8819L11(int i, RecyclerView.Recycler recycler) {
        p030IIiI.I1I i1iFromDelta;
        int iLil;
        if (this.f13701lIIiIlL.m1166lLi1LL() == 0 || (iLil = Lil((i1iFromDelta = p030IIiI.I1I.fromDelta(i)))) <= 0) {
            return 0;
        }
        int iApplyTo = i1iFromDelta.applyTo(Math.min(iLil, Math.abs(i)));
        this.f13688I1L11L += iApplyTo;
        int i2 = this.f13690ILLIi;
        if (i2 != 0) {
            this.f13690ILLIi = i2 - iApplyTo;
        }
        this.f13699ili11.mo8805IL(-iApplyTo, this.f13701lIIiIlL);
        if (this.f13699ili11.ILil(this)) {
            iIi1(recycler);
        }
        m8828l1IIi1();
        m8829lIiI();
        return iApplyTo;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m8820L111(int i) {
        return i >= 0 && i < this.f13701lIIiIlL.m1159IiL();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final boolean m8821LIll() {
        int i = this.f29047iIilII1;
        if (i != -1) {
            this.f13703li11 = i;
            this.f29047iIilII1 = -1;
            this.f13688I1L11L = 0;
        }
        p030IIiI.I1I i1iFromDelta = p030IIiI.I1I.fromDelta(this.f13688I1L11L);
        if (Math.abs(this.f13688I1L11L) == this.f29044LLL) {
            this.f13703li11 += i1iFromDelta.applyTo(1);
            this.f13688I1L11L = 0;
        }
        if (m8830lIII()) {
            this.f13690ILLIi = llliI(this.f13688I1L11L);
        } else {
            this.f13690ILLIi = -this.f13688I1L11L;
        }
        if (this.f13690ILLIi == 0) {
            return true;
        }
        iIilII1();
        return false;
    }

    public boolean LL1IL(int i, int i2) {
        return this.f29049l1Lll.isScrollBlocked(p030IIiI.I1I.fromDelta(this.f13699ili11.ILL(i, i2)));
    }

    public void LLL(DSVScrollConfig dSVScrollConfig) {
        this.f29049l1Lll = dSVScrollConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int Lil(p030IIiI.I1I i1i) {
        int iAbs;
        boolean z;
        int i = this.f13690ILLIi;
        if (i != 0) {
            return Math.abs(i);
        }
        if (this.f13696iI1iI == 1 && this.f29049l1Lll.isScrollBlocked(i1i)) {
            return i1i.reverse().applyTo(this.f13688I1L11L);
        }
        boolean z2 = false;
        iAbs = 0;
        int iAbs2 = 0;
        z2 = false;
        byte b = i1i.applyTo(this.f13688I1L11L) > 0;
        if (i1i == p030IIiI.I1I.START && this.f13703li11 == 0) {
            int i2 = this.f13688I1L11L;
            z = i2 == 0;
            if (!z) {
                iAbs2 = Math.abs(i2);
            }
        } else {
            if (i1i != p030IIiI.I1I.END || this.f13703li11 != this.f13701lIIiIlL.m1159IiL() - 1) {
                iAbs = b != false ? this.f29044LLL - Math.abs(this.f13688I1L11L) : this.f29044LLL + Math.abs(this.f13688I1L11L);
                this.f29042I1IILIIL.Ilil(z2);
                return iAbs;
            }
            int i3 = this.f13688I1L11L;
            z = i3 == 0;
            if (!z) {
                iAbs2 = Math.abs(i3);
            }
        }
        iAbs = iAbs2;
        z2 = z;
        this.f29042I1IILIIL.Ilil(z2);
        return iAbs;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public void m8822LlIl(I1iIi.IL1Iii iL1Iii) {
        this.f29048ill1LI1l = iL1Iii;
    }

    public final int LlLI1(int i) {
        int iM1159IiL = this.f13701lIIiIlL.m1159IiL();
        int i2 = this.f13703li11;
        if (i2 != 0 && i < 0) {
            return 0;
        }
        int i3 = iM1159IiL - 1;
        return (i2 == i3 || i < iM1159IiL) ? i : i3;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m8823L1l() {
        int iAbs = Math.abs(this.f13688I1L11L);
        int i = this.f29044LLL;
        if (iAbs > i) {
            int i2 = this.f13688I1L11L;
            int i3 = i2 / i;
            this.f13703li11 += i3;
            this.f13688I1L11L = i2 - (i3 * i);
        }
        if (m8830lIII()) {
            this.f13703li11 += p030IIiI.I1I.fromDelta(this.f13688I1L11L).applyTo(1);
            this.f13688I1L11L = -llliI(this.f13688I1L11L);
        }
        this.f29047iIilII1 = -1;
        this.f13690ILLIi = 0;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public void m8824LlLLL(RecyclerView.Recycler recycler) {
        View viewM1161L11I = this.f13701lIIiIlL.m1161L11I(0, recycler);
        int iILL = this.f13701lIIiIlL.ILL(viewM1161L11I);
        int iM1167il = this.f13701lIIiIlL.m1167il(viewM1161L11I);
        this.f13694LlIl = iILL / 2;
        this.f13689IIiI = iM1167il / 2;
        int iMo8812il = this.f13699ili11.mo8812il(iILL, iM1167il);
        this.f29044LLL = iMo8812il;
        this.f13702lliiI1 = iMo8812il * this.f13691I;
        this.f13701lIIiIlL.I1I(viewM1161L11I, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f13699ili11.mo8810lIiI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f13699ili11.mo8807Ll1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final void i1(int i) {
        int i2 = this.f13703li11;
        if (i2 == i) {
            return;
        }
        this.f13690ILLIi = -this.f13688I1L11L;
        this.f13690ILLIi += p030IIiI.I1I.fromDelta(i - i2).applyTo(Math.abs(i - this.f13703li11) * this.f29044LLL);
        this.f29047iIilII1 = i;
        iIilII1();
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public void m8825iI1iI(boolean z) {
        this.f13704i11i = z;
    }

    public final void iIilII1() {
        IL1Iii iL1Iii = new IL1Iii(this.f29046iI);
        iL1Iii.setTargetPosition(this.f13703li11);
        this.f13701lIIiIlL.I11li1(iL1Iii);
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m8828l1IIi1() {
        this.f29042I1IILIIL.mo8843lLi1LL(-Math.min(Math.max(-1.0f, this.f13688I1L11L / (this.f29047iIilII1 != -1 ? Math.abs(this.f13688I1L11L + this.f13690ILLIi) : this.f29044LLL)), 1.0f));
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m8829lIiI() {
        if (this.f29048ill1LI1l != null) {
            int i = this.f29044LLL * this.f13698iiIIi11;
            for (int i2 = 0; i2 < this.f13701lIIiIlL.m1166lLi1LL(); i2++) {
                View viewIlil = this.f13701lIIiIlL.Ilil(i2);
                this.f29048ill1LI1l.IL1Iii(viewIlil, iIlLiL(viewIlil, i));
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final boolean m8830lIII() {
        return ((float) Math.abs(this.f13688I1L11L)) >= ((float) this.f29044LLL) * 0.6f;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m8831lIlii(RecyclerView.State state) {
        int i = this.f13703li11;
        if (i == -1 || i >= state.getItemCount()) {
            this.f13703li11 = 0;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m8832llL1ii(RecyclerView.State state, int i) {
        if (i < 0 || i >= state.getItemCount()) {
            throw new IllegalArgumentException(String.format(Locale.US, "target position out of bounds: position=%d, itemCount=%d", Integer.valueOf(i), Integer.valueOf(state.getItemCount())));
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public void m8834li11(int i) {
        this.f13698iiIIi11 = i;
        m8829lIiI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        int iMin = this.f13703li11;
        if (iMin == -1) {
            iMin = 0;
        } else if (iMin >= i) {
            iMin = Math.min(iMin + i2, this.f13701lIIiIlL.m1159IiL() - 1);
        }
        m8818IIi(iMin);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
        int iMax = this.f13703li11;
        if (this.f13701lIIiIlL.m1159IiL() == 0) {
            iMax = -1;
        } else {
            int i3 = this.f13703li11;
            if (i3 >= i) {
                if (i3 < i + i2) {
                    this.f13703li11 = -1;
                }
                iMax = Math.max(0, this.f13703li11 - i2);
            }
        }
        m8818IIi(iMax);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        if (this.f13693LIl) {
            this.f29042I1IILIIL.I1I();
            this.f13693LIl = false;
        } else if (this.f13697iILilI) {
            this.f29042I1IILIIL.mo8842IL();
            this.f13697iILilI = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        this.f13703li11 = ((Bundle) parcelable).getInt("extra_position");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        int i = this.f29047iIilII1;
        if (i != -1) {
            this.f13703li11 = i;
        }
        bundle.putInt("extra_position", this.f13703li11);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i) {
        int i2 = this.f13696iI1iI;
        if (i2 == 0 && i2 != i) {
            this.f29042I1IILIIL.ILil();
        }
        if (i == 0) {
            if (!m8821LIll()) {
                return;
            } else {
                this.f29042I1IILIIL.IL1Iii();
            }
        } else if (i == 1) {
            m8823L1l();
        }
        this.f13696iI1iI = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        if (this.f13703li11 == i) {
            return;
        }
        this.f13703li11 = i;
        this.f13701lIIiIlL.iIlLiL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (this.f13703li11 == i || this.f29047iIilII1 != -1) {
            return;
        }
        m8832llL1ii(state, i);
        if (this.f13703li11 == -1) {
            this.f13703li11 = i;
        } else {
            i1(i);
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m8835iILLl(int i, int i2) {
        int iILL = this.f13699ili11.ILL(i, i2);
        int iLlLI1 = LlLI1(this.f13703li11 + p030IIiI.I1I.fromDelta(iILL).applyTo(this.f13704i11i ? Math.abs(iILL / this.f29041I1) : 1));
        if (iILL * this.f13688I1L11L < 0 || !m8820L111(iLlLI1)) {
            m8841();
        } else {
            i1(iLlLI1);
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public int m8836lL() {
        return this.f13702lliiI1;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public View m8837l() {
        return this.f13701lIIiIlL.Ilil(r0.m1166lLi1LL() - 1);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public void m8838(RecyclerView.Recycler recycler, int i, Point point) {
        if (i < 0) {
            return;
        }
        View view = (View) this.f29045i1.get(i);
        if (view != null) {
            this.f13701lIIiIlL.IL1Iii(view);
            this.f29045i1.remove(i);
            return;
        }
        View viewM1161L11I = this.f13701lIIiIlL.m1161L11I(i, recycler);
        iILLL1 iilll1 = this.f13701lIIiIlL;
        int i2 = point.x;
        int i3 = this.f13694LlIl;
        int i4 = point.y;
        int i5 = this.f13689IIiI;
        iilll1.m1157ILl(viewM1161L11I, i2 - i3, i4 - i5, i2 + i3, i4 + i5);
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m8839LLlI1(Point point, int i) {
        return this.f13699ili11.mo8806IiL(point, this.f13694LlIl, this.f13689IIiI, i, this.f13702lliiI1);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public int m88401() {
        int i = this.f13688I1L11L;
        if (i == 0) {
            return this.f13703li11;
        }
        int i2 = this.f29047iIilII1;
        return i2 != -1 ? i2 : this.f13703li11 + p030IIiI.I1I.fromDelta(i).applyTo(1);
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m8841() {
        int i = -this.f13688I1L11L;
        this.f13690ILLIi = i;
        if (i != 0) {
            iIilII1();
        }
    }

    public DiscreteScrollLayoutManager(Context context, I1I i1i, DSVOrientation dSVOrientation) {
        this.f29046iI = context;
        this.f29042I1IILIIL = i1i;
        this.f13699ili11 = dSVOrientation.createHelper();
    }

    private int computeScrollExtent(RecyclerView.State state) {
        if (getItemCount() == 0) {
            return 0;
        }
        return (int) (computeScrollRange(state) / getItemCount());
    }

    private int computeScrollOffset(RecyclerView.State state) {
        int iComputeScrollExtent = computeScrollExtent(state);
        return (this.f13703li11 * iComputeScrollExtent) + ((int) ((this.f13688I1L11L / this.f29044LLL) * iComputeScrollExtent));
    }

    private int computeScrollRange(RecyclerView.State state) {
        if (state.getItemCount() == 0) {
            return 0;
        }
        return this.f29044LLL * (state.getItemCount() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public void iIi1(RecyclerView.Recycler recycler) {
        m8817ILl();
        this.f13699ili11.I1I(this.f13705, this.f13688I1L11L, this.f13692L11);
        int iIL1Iii = this.f13699ili11.IL1Iii(this.f13701lIIiIlL.m1163lIiI(), this.f13701lIIiIlL.m1162iILLL1());
        if (m8839LLlI1(this.f13692L11, iIL1Iii)) {
            m8838(recycler, this.f13703li11, this.f13692L11);
        }
        llI(recycler, p030IIiI.I1I.START, iIL1Iii);
        llI(recycler, p030IIiI.I1I.END, iIL1Iii);
        m8827ill(recycler);
    }

    public final float iIlLiL(View view, int i) {
        return Math.min(Math.max(-1.0f, this.f13699ili11.mo8811lLi1LL(this.f13705, getDecoratedLeft(view) + (view.getWidth() * 0.5f), getDecoratedTop(view) + (view.getHeight() * 0.5f)) / i), 1.0f);
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public void m8826ili11(RecyclerView.State state) {
        if (!state.isMeasuring() && (this.f13701lIIiIlL.m1163lIiI() != this.f29043L1iI1 || this.f13701lIIiIlL.m1162iILLL1() != this.f29050lL)) {
            this.f29043L1iI1 = this.f13701lIIiIlL.m1163lIiI();
            this.f29050lL = this.f13701lIIiIlL.m1162iILLL1();
            this.f13701lIIiIlL.m1164lIlii();
        }
        this.f13705.set(this.f13701lIIiIlL.m1163lIiI() / 2, this.f13701lIIiIlL.m1162iILLL1() / 2);
    }

    public final int llliI(int i) {
        return p030IIiI.I1I.fromDelta(i).applyTo(this.f29044LLL - Math.abs(this.f13688I1L11L));
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m8833lliiI1(DSVOrientation dSVOrientation) {
        this.f13699ili11 = dSVOrientation.createHelper();
        this.f13701lIIiIlL.m1164lIlii();
        this.f13701lIIiIlL.iIlLiL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.f13701lIIiIlL.m1166lLi1LL() > 0) {
            accessibilityEvent.setFromIndex(getPosition(I11L()));
            accessibilityEvent.setToIndex(getPosition(m8837l()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        boolean z = false;
        if (state.getItemCount() == 0) {
            this.f13701lIIiIlL.iIi1(recycler);
            this.f29047iIilII1 = -1;
            this.f13703li11 = -1;
            this.f13690ILLIi = 0;
            this.f13688I1L11L = 0;
            return;
        }
        m8831lIlii(state);
        m8826ili11(state);
        if (!this.f13693LIl) {
            if (this.f13701lIIiIlL.m1166lLi1LL() == 0) {
                z = true;
            }
            this.f13693LIl = z;
            if (z) {
                m8824LlLLL(recycler);
            }
        }
        this.f13701lIIiIlL.ILil(recycler);
        iIi1(recycler);
        m8829lIiI();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m8819L11(i, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return m8819L11(i, recycler);
    }
}
