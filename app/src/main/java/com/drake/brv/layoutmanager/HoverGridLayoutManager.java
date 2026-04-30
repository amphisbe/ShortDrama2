package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.listener.OnHoverAttachListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class HoverGridLayoutManager extends GridLayoutManager {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f4660I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RecyclerView.AdapterDataObserver f4661IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f4662ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f4663L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f25009LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f4664LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f4665iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public BindingAdapter f4666ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public View f4667lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f4668;

    public class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewTreeObserver f4669ill;

        public IL1Iii(ViewTreeObserver viewTreeObserver) {
            this.f4669ill = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f4669ill.removeOnGlobalLayoutListener(this);
            if (HoverGridLayoutManager.this.f4665iI1iI != -1) {
                HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
                hoverGridLayoutManager.scrollToPositionWithOffset(hoverGridLayoutManager.f4665iI1iI, HoverGridLayoutManager.this.f4660I1L11L);
                HoverGridLayoutManager.this.m4353iILLl(-1, Integer.MIN_VALUE);
            }
        }
    }

    public class ILil extends RecyclerView.AdapterDataObserver {
        public ILil() {
        }

        public /* synthetic */ ILil(HoverGridLayoutManager hoverGridLayoutManager, IL1Iii iL1Iii) {
            this();
        }

        public final void IL1Iii(int i) {
            Integer num = (Integer) HoverGridLayoutManager.this.f4664LlIl.remove(i);
            int iM4350LlLLL = HoverGridLayoutManager.this.m4350LlLLL(num.intValue());
            if (iM4350LlLLL != -1) {
                HoverGridLayoutManager.this.f4664LlIl.add(iM4350LlLLL, num);
            } else {
                HoverGridLayoutManager.this.f4664LlIl.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            HoverGridLayoutManager.this.f4664LlIl.clear();
            int itemCount = HoverGridLayoutManager.this.f4666ill.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                if (HoverGridLayoutManager.this.f4666ill.isHover(i)) {
                    HoverGridLayoutManager.this.f4664LlIl.add(Integer.valueOf(i));
                }
            }
            if (HoverGridLayoutManager.this.f4667lliiI1 == null || HoverGridLayoutManager.this.f4664LlIl.contains(Integer.valueOf(HoverGridLayoutManager.this.f25009LLL))) {
                return;
            }
            HoverGridLayoutManager.this.llI(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            int size = HoverGridLayoutManager.this.f4664LlIl.size();
            if (size > 0) {
                for (int iM4350LlLLL = HoverGridLayoutManager.this.m4350LlLLL(i); iM4350LlLLL != -1 && iM4350LlLLL < size; iM4350LlLLL++) {
                    HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL, Integer.valueOf(((Integer) HoverGridLayoutManager.this.f4664LlIl.get(iM4350LlLLL)).intValue() + i2));
                }
            }
            for (int i3 = i; i3 < i + i2; i3++) {
                if (HoverGridLayoutManager.this.f4666ill.isHover(i3)) {
                    int iM4350LlLLL2 = HoverGridLayoutManager.this.m4350LlLLL(i3);
                    if (iM4350LlLLL2 != -1) {
                        HoverGridLayoutManager.this.f4664LlIl.add(iM4350LlLLL2, Integer.valueOf(i3));
                    } else {
                        HoverGridLayoutManager.this.f4664LlIl.add(Integer.valueOf(i3));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            int size = HoverGridLayoutManager.this.f4664LlIl.size();
            if (size > 0) {
                if (i < i2) {
                    for (int iM4350LlLLL = HoverGridLayoutManager.this.m4350LlLLL(i); iM4350LlLLL != -1 && iM4350LlLLL < size; iM4350LlLLL++) {
                        int iIntValue = ((Integer) HoverGridLayoutManager.this.f4664LlIl.get(iM4350LlLLL)).intValue();
                        if (iIntValue >= i && iIntValue < i + i3) {
                            HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL, Integer.valueOf(iIntValue - (i2 - i)));
                            IL1Iii(iM4350LlLLL);
                        } else {
                            if (iIntValue < i + i3 || iIntValue > i2) {
                                return;
                            }
                            HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL, Integer.valueOf(iIntValue - i3));
                            IL1Iii(iM4350LlLLL);
                        }
                    }
                    return;
                }
                for (int iM4350LlLLL2 = HoverGridLayoutManager.this.m4350LlLLL(i2); iM4350LlLLL2 != -1 && iM4350LlLLL2 < size; iM4350LlLLL2++) {
                    int iIntValue2 = ((Integer) HoverGridLayoutManager.this.f4664LlIl.get(iM4350LlLLL2)).intValue();
                    if (iIntValue2 >= i && iIntValue2 < i + i3) {
                        HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL2, Integer.valueOf(iIntValue2 + (i2 - i)));
                        IL1Iii(iM4350LlLLL2);
                    } else {
                        if (iIntValue2 < i2 || iIntValue2 > i) {
                            return;
                        }
                        HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL2, Integer.valueOf(iIntValue2 + i3));
                        IL1Iii(iM4350LlLLL2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            int size = HoverGridLayoutManager.this.f4664LlIl.size();
            if (size > 0) {
                int i3 = i + i2;
                for (int i4 = i3 - 1; i4 >= i; i4--) {
                    int iM4355l = HoverGridLayoutManager.this.m4355l(i4);
                    if (iM4355l != -1) {
                        HoverGridLayoutManager.this.f4664LlIl.remove(iM4355l);
                        size--;
                    }
                }
                if (HoverGridLayoutManager.this.f4667lliiI1 != null && !HoverGridLayoutManager.this.f4664LlIl.contains(Integer.valueOf(HoverGridLayoutManager.this.f25009LLL))) {
                    HoverGridLayoutManager.this.llI(null);
                }
                for (int iM4350LlLLL = HoverGridLayoutManager.this.m4350LlLLL(i3); iM4350LlLLL != -1 && iM4350LlLLL < size; iM4350LlLLL++) {
                    HoverGridLayoutManager.this.f4664LlIl.set(iM4350LlLLL, Integer.valueOf(((Integer) HoverGridLayoutManager.this.f4664LlIl.get(iM4350LlLLL)).intValue() - i2));
                }
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f4671L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Parcelable f4672ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f4673;

        public class IL1Iii implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SavedState(Parcel parcel) {
            this.f4672ill = parcel.readParcelable(SavedState.class.getClassLoader());
            this.f4673 = parcel.readInt();
            this.f4671L11 = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f4672ill, i);
            parcel.writeInt(this.f4673);
            parcel.writeInt(this.f4671L11);
        }
    }

    public HoverGridLayoutManager(Context context, int i, int i2, boolean z) {
        super(context, i, i2, z);
        this.f4664LlIl = new ArrayList(0);
        this.f4661IIiI = new ILil(this, null);
        this.f25009LLL = -1;
        this.f4665iI1iI = -1;
        this.f4660I1L11L = 0;
        this.f4662ILLIi = true;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final void m4351l1IIi1(int i, int i2, boolean z) {
        m4353iILLl(-1, Integer.MIN_VALUE);
        if (!z) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int iM43581 = m43581(i);
        if (iM43581 == -1 || m4355l(i) != -1) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int i3 = i - 1;
        if (m4355l(i3) != -1) {
            super.scrollToPositionWithOffset(i3, i2);
            return;
        }
        if (this.f4667lliiI1 == null || iM43581 != m4355l(this.f25009LLL)) {
            m4353iILLl(i, i2);
            super.scrollToPositionWithOffset(i, i2);
        } else {
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            super.scrollToPositionWithOffset(i, i2 + this.f4667lliiI1.getHeight());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        m4351l1IIi1(i, i2, true);
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m4356(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    public final void I11li1() {
        View view = this.f4667lliiI1;
        if (view != null) {
            attachView(view);
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public HoverGridLayoutManager m4346IIi(boolean z) {
        this.f4662ILLIi = z;
        return this;
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final void m4348LIll(RecyclerView.Recycler recycler, boolean z) {
        View view;
        View childAt;
        int viewAdapterPosition;
        View childAt2;
        int size = this.f4664LlIl.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i = 0;
            while (true) {
                view = null;
                if (i >= childCount) {
                    childAt = null;
                    viewAdapterPosition = -1;
                    i = -1;
                    break;
                } else {
                    childAt = getChildAt(i);
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
                    if (m4357LLlI1(childAt, layoutParams)) {
                        viewAdapterPosition = layoutParams.getViewAdapterPosition();
                        break;
                    }
                    i++;
                }
            }
            if (childAt != null && viewAdapterPosition != -1) {
                int iM43581 = m43581(viewAdapterPosition);
                int iIntValue = iM43581 != -1 ? ((Integer) this.f4664LlIl.get(iM43581)).intValue() : -1;
                int i2 = iM43581 + 1;
                int iIntValue2 = size > i2 ? ((Integer) this.f4664LlIl.get(i2)).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != viewAdapterPosition || m4347L111(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f4667lliiI1;
                    if (view2 != null && getItemViewType(view2) != this.f4666ill.getItemViewType(iIntValue)) {
                        llI(recycler);
                    }
                    if (this.f4667lliiI1 == null) {
                        I11L(recycler, iIntValue);
                    }
                    if (z || getPosition(this.f4667lliiI1) != iIntValue) {
                        m4354lL(recycler, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - viewAdapterPosition))) != this.f4667lliiI1) {
                        view = childAt2;
                    }
                    View view3 = this.f4667lliiI1;
                    view3.setTranslationX(m4352lIII(view3, view));
                    View view4 = this.f4667lliiI1;
                    view4.setTranslationY(LL1IL(view4, view));
                    return;
                }
            }
        }
        if (this.f4667lliiI1 != null) {
            llI(recycler);
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final void m4349L1l(RecyclerView.Adapter adapter) {
        BindingAdapter bindingAdapter = this.f4666ill;
        if (bindingAdapter != null) {
            bindingAdapter.unregisterAdapterDataObserver(this.f4661IIiI);
        }
        if (!(adapter instanceof BindingAdapter)) {
            this.f4666ill = null;
            this.f4664LlIl.clear();
        } else {
            BindingAdapter bindingAdapter2 = (BindingAdapter) adapter;
            this.f4666ill = bindingAdapter2;
            bindingAdapter2.registerAdapterDataObserver(this.f4661IIiI);
            this.f4661IIiI.onChanged();
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final int m4350LlLLL(int i) {
        int size = this.f4664LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (((Integer) this.f4664LlIl.get(i4)).intValue() >= i) {
                    size = i4;
                }
            }
            if (((Integer) this.f4664LlIl.get(i3)).intValue() >= i) {
                return i3;
            }
            i2 = i3 + 1;
        }
        return -1;
    }

    public final void llI(RecyclerView.Recycler recycler) {
        View view = this.f4667lliiI1;
        this.f4667lliiI1 = null;
        this.f25009LLL = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        OnHoverAttachListener onHoverAttachListener = this.f4666ill.getOnHoverAttachListener();
        if (onHoverAttachListener != null) {
            onHoverAttachListener.detachHover(view);
        }
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    public final void llliI() {
        View view = this.f4667lliiI1;
        if (view != null) {
            detachView(view);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f4665iI1iI = savedState.f4673;
            this.f4660I1L11L = savedState.f4671L11;
            parcelable = savedState.f4672ill;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f4672ill = super.onSaveInstanceState();
        savedState.f4673 = this.f4665iI1iI;
        savedState.f4671L11 = this.f4660I1L11L;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        scrollToPositionWithOffset(i, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final void m4353iILLl(int i, int i2) {
        this.f4665iI1iI = i;
        this.f4660I1L11L = i2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m4354lL(RecyclerView.Recycler recycler, int i) {
        recycler.bindViewToPosition(this.f4667lliiI1, i);
        this.f25009LLL = i;
        m4356(this.f4667lliiI1);
        if (this.f4665iI1iI != -1) {
            ViewTreeObserver viewTreeObserver = this.f4667lliiI1.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new IL1Iii(viewTreeObserver));
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final int m4355l(int i) {
        int size = this.f4664LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f4664LlIl.get(i3)).intValue() > i) {
                size = i3 - 1;
            } else {
                if (((Integer) this.f4664LlIl.get(i3)).intValue() >= i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final int m43581(int i) {
        int size = this.f4664LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f4664LlIl.get(i3)).intValue() <= i) {
                if (i3 < this.f4664LlIl.size() - 1) {
                    int i4 = i3 + 1;
                    if (((Integer) this.f4664LlIl.get(i4)).intValue() <= i) {
                        i2 = i4;
                    }
                }
                return i3;
            }
            size = i3 - 1;
        }
        return -1;
    }

    public final void I11L(RecyclerView.Recycler recycler, int i) {
        View viewForPosition = recycler.getViewForPosition(i);
        OnHoverAttachListener onHoverAttachListener = this.f4666ill.getOnHoverAttachListener();
        if (onHoverAttachListener != null) {
            onHoverAttachListener.attachHover(viewForPosition);
        }
        addView(viewForPosition);
        m4356(viewForPosition);
        ignoreView(viewForPosition);
        this.f4667lliiI1 = viewForPosition;
        this.f25009LLL = i;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final boolean m4347L111(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                if (view.getBottom() - view.getTranslationY() <= getHeight() + this.f4663L11) {
                    return false;
                }
                return true;
            }
            if (view.getTop() + view.getTranslationY() >= this.f4663L11) {
                return false;
            }
            return true;
        }
        if (getReverseLayout()) {
            if (view.getRight() - view.getTranslationX() <= getWidth() + this.f4668) {
                return false;
            }
            return true;
        }
        if (view.getLeft() + view.getTranslationX() >= this.f4668) {
            return false;
        }
        return true;
    }

    public final float LL1IL(View view, View view2) {
        if (getOrientation() == 1) {
            float height = this.f4663L11;
            if (getReverseLayout()) {
                height += getHeight() - view.getHeight();
            }
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getBottom(), height);
                }
                return Math.min(view2.getTop() - view.getHeight(), height);
            }
            return height;
        }
        return this.f4663L11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (super.canScrollHorizontally() && this.f4662ILLIi) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (super.canScrollVertically() && this.f4662ILLIi) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        I11li1();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        I11li1();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        I11li1();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        llliI();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i);
        I11li1();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        I11li1();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        I11li1();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        I11li1();
        return iComputeVerticalScrollRange;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final float m4352lIII(View view, View view2) {
        if (getOrientation() != 1) {
            float width = this.f4668;
            if (getReverseLayout()) {
                width += getWidth() - view.getWidth();
            }
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getRight(), width);
                }
                return Math.min(view2.getLeft() - view.getWidth(), width);
            }
            return width;
        }
        return this.f4668;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        m4349L1l(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m4349L1l(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i, recycler, state);
        I11li1();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        super.onLayoutChildren(recycler, state);
        I11li1();
        if (!state.isPreLayout()) {
            m4348LIll(recycler, true);
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        I11li1();
        if (iScrollHorizontallyBy != 0) {
            m4348LIll(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        I11li1();
        if (iScrollVerticallyBy != 0) {
            m4348LIll(recycler, false);
        }
        return iScrollVerticallyBy;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final boolean m4357LLlI1(View view, RecyclerView.LayoutParams layoutParams) {
        if (!layoutParams.isItemRemoved() && !layoutParams.isViewInvalid()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    if (view.getTop() + view.getTranslationY() > getHeight() + this.f4663L11) {
                        return false;
                    }
                    return true;
                }
                if (view.getBottom() - view.getTranslationY() < this.f4663L11) {
                    return false;
                }
                return true;
            }
            if (getReverseLayout()) {
                if (view.getLeft() + view.getTranslationX() > getWidth() + this.f4668) {
                    return false;
                }
                return true;
            }
            if (view.getRight() - view.getTranslationX() >= this.f4668) {
                return true;
            }
        }
        return false;
    }

    public HoverGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f4664LlIl = new ArrayList(0);
        this.f4661IIiI = new ILil(this, null);
        this.f25009LLL = -1;
        this.f4665iI1iI = -1;
        this.f4660I1L11L = 0;
        this.f4662ILLIi = true;
    }
}
