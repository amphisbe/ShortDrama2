package com.novelah.widget.discretescrollview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$string;
import com.novelah.storyon.R$styleable;
import com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class DiscreteScrollView extends RecyclerView {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final int f13706lliiI1 = DSVOrientation.HORIZONTAL.ordinal();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13707IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f13708L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Runnable f13709LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public DiscreteScrollLayoutManager f13710ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f13711;

    public interface I1I {
        void IL1Iii(float f, int i, int i2, @Nullable RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ViewHolder viewHolder2);
    }

    public class IL1Iii implements Runnable {
        public IL1Iii() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DiscreteScrollView.this.Lil();
        }
    }

    public interface ILil {
        void IL1Iii(@Nullable RecyclerView.ViewHolder viewHolder, int i);
    }

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.DiscreteScrollView$I丨L, reason: invalid class name */
    public interface IL {
        void I1I(@NonNull RecyclerView.ViewHolder viewHolder, int i);

        void IL1Iii(float f, int i, int i2, @Nullable RecyclerView.ViewHolder viewHolder, @Nullable RecyclerView.ViewHolder viewHolder2);

        void ILil(@NonNull RecyclerView.ViewHolder viewHolder, int i);
    }

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.DiscreteScrollView$l丨Li1LL, reason: invalid class name */
    public class lLi1LL implements DiscreteScrollLayoutManager.I1I {
        public lLi1LL() {
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        public void I1I() {
            DiscreteScrollView.this.Lil();
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        public void IL1Iii() {
            int iI11li1;
            RecyclerView.ViewHolder viewHolderM8852lIiI;
            if ((DiscreteScrollView.this.f13708L11.isEmpty() && DiscreteScrollView.this.f13711.isEmpty()) || (viewHolderM8852lIiI = DiscreteScrollView.this.m8852lIiI((iI11li1 = DiscreteScrollView.this.f13710ill.I11li1()))) == null) {
                return;
            }
            DiscreteScrollView.this.m8853lIlii(viewHolderM8852lIiI, iI11li1);
            DiscreteScrollView.this.LlLI1(viewHolderM8852lIiI, iI11li1);
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        public void ILil() {
            int iI11li1;
            RecyclerView.ViewHolder viewHolderM8852lIiI;
            DiscreteScrollView discreteScrollView = DiscreteScrollView.this;
            discreteScrollView.removeCallbacks(discreteScrollView.f13709LlIl);
            if (DiscreteScrollView.this.f13711.isEmpty() || (viewHolderM8852lIiI = DiscreteScrollView.this.m8852lIiI((iI11li1 = DiscreteScrollView.this.f13710ill.I11li1()))) == null) {
                return;
            }
            DiscreteScrollView.this.iIi1(viewHolderM8852lIiI, iI11li1);
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        public void Ilil(boolean z) {
            if (DiscreteScrollView.this.f13707IIiI) {
                DiscreteScrollView.this.setOverScrollMode(z ? 0 : 2);
            }
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo8842IL() {
            DiscreteScrollView.this.Lil();
        }

        @Override // com.novelah.widget.discretescrollview.DiscreteScrollLayoutManager.I1I
        /* JADX INFO: renamed from: l丨Li1LL */
        public void mo8843lLi1LL(float f) {
            int currentItem;
            int iM88401;
            if (DiscreteScrollView.this.f13711.isEmpty() || (currentItem = DiscreteScrollView.this.getCurrentItem()) == (iM88401 = DiscreteScrollView.this.f13710ill.m88401())) {
                return;
            }
            DiscreteScrollView discreteScrollView = DiscreteScrollView.this;
            discreteScrollView.m8854llL1ii(f, currentItem, iM88401, discreteScrollView.m8852lIiI(currentItem), DiscreteScrollView.this.m8852lIiI(iM88401));
        }
    }

    public DiscreteScrollView(Context context) {
        super(context);
        this.f13709LlIl = new IL1Iii();
        m8850ILl(null);
    }

    public void setClampTransformProgressAfter(@IntRange(from = 1) int i) {
        if (i <= 1) {
            throw new IllegalArgumentException("must be >= 1");
        }
        this.f13710ill.m8834li11(i);
    }

    public void ILL(I1I i1i) {
        m8851Ll1(new p282lLILiL.IL1Iii(i1i));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m8850ILl(AttributeSet attributeSet) {
        this.f13711 = new ArrayList();
        this.f13708L11 = new ArrayList();
        int i = f13706lliiI1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.DiscreteScrollView);
            i = typedArrayObtainStyledAttributes.getInt(0, i);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f13707IIiI = getOverScrollMode() != 2;
        DiscreteScrollLayoutManager discreteScrollLayoutManager = new DiscreteScrollLayoutManager(getContext(), new lLi1LL(), DSVOrientation.values()[i]);
        this.f13710ill = discreteScrollLayoutManager;
        setLayoutManager(discreteScrollLayoutManager);
    }

    public final void Lil() {
        removeCallbacks(this.f13709LlIl);
        if (this.f13708L11.isEmpty()) {
            return;
        }
        int iI11li1 = this.f13710ill.I11li1();
        RecyclerView.ViewHolder viewHolderM8852lIiI = m8852lIiI(iI11li1);
        if (viewHolderM8852lIiI == null) {
            post(this.f13709LlIl);
        } else {
            LlLI1(viewHolderM8852lIiI, iI11li1);
        }
    }

    public final void LlLI1(RecyclerView.ViewHolder viewHolder, int i) {
        Iterator it = this.f13708L11.iterator();
        while (it.hasNext()) {
            ((ILil) it.next()).IL1Iii(viewHolder, i);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public void m8851Ll1(IL il2) {
        this.f13711.add(il2);
    }

    public void addOnItemChangedListener(@NonNull ILil iLil) {
        this.f13708L11.add(iLil);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        if (this.f13710ill.LL1IL(i, i2)) {
            return false;
        }
        boolean zFling = super.fling(i, i2);
        if (zFling) {
            this.f13710ill.m8835iILLl(i, i2);
            return zFling;
        }
        this.f13710ill.m8841();
        return zFling;
    }

    public int getCurrentItem() {
        return this.f13710ill.I11li1();
    }

    public final void iIi1(RecyclerView.ViewHolder viewHolder, int i) {
        Iterator it = this.f13711.iterator();
        while (it.hasNext()) {
            ((IL) it.next()).I1I(viewHolder, i);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public RecyclerView.ViewHolder m8852lIiI(int i) {
        View viewFindViewByPosition = this.f13710ill.findViewByPosition(i);
        if (viewFindViewByPosition != null) {
            return getChildViewHolder(viewFindViewByPosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m8853lIlii(RecyclerView.ViewHolder viewHolder, int i) {
        Iterator it = this.f13711.iterator();
        while (it.hasNext()) {
            ((IL) it.next()).ILil(viewHolder, i);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m8854llL1ii(float f, int i, int i2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        Iterator it = this.f13711.iterator();
        while (it.hasNext()) {
            ((IL) it.next()).IL1Iii(f, i, i2, viewHolder, viewHolder2);
        }
    }

    public void removeItemChangedListener(@NonNull ILil iLil) {
        this.f13708L11.remove(iLil);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        int iI11li1 = this.f13710ill.I11li1();
        super.scrollToPosition(i);
        if (iI11li1 != i) {
            Lil();
        }
    }

    public void setItemTransformer(I1iIi.IL1Iii iL1Iii) {
        this.f13710ill.m8822LlIl(iL1Iii);
    }

    public void setItemTransitionTimeMillis(@IntRange(from = 10) int i) {
        this.f13710ill.m8816ILLIi(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof DiscreteScrollLayoutManager)) {
            throw new IllegalArgumentException(getContext().getString(R$string.dsv_ex_msg_dont_set_lm));
        }
        super.setLayoutManager(layoutManager);
    }

    public void setOffscreenItems(int i) {
        this.f13710ill.m8815IIiI(i);
    }

    public void setOrientation(DSVOrientation dSVOrientation) {
        this.f13710ill.m8833lliiI1(dSVOrientation);
    }

    public void setOverScrollEnabled(boolean z) {
        this.f13707IIiI = z;
        setOverScrollMode(2);
    }

    public void setScrollConfig(@NonNull DSVScrollConfig dSVScrollConfig) {
        this.f13710ill.LLL(dSVScrollConfig);
    }

    public void setSlideOnFling(boolean z) {
        this.f13710ill.m8825iI1iI(z);
    }

    public void setSlideOnFlingThreshold(int i) {
        this.f13710ill.m8814I1L11L(i);
    }

    public DiscreteScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13709LlIl = new IL1Iii();
        m8850ILl(attributeSet);
    }

    public DiscreteScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13709LlIl = new IL1Iii();
        m8850ILl(attributeSet);
    }
}
