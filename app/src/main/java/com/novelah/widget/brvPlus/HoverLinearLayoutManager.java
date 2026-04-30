package com.novelah.widget.brvPlus;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.BindingAdapter;
import com.drake.brv.listener.OnHoverAttachListener;
import com.drake.brv.listener.SnapLinearSmoothScroller;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class HoverLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f13330I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RecyclerView.AdapterDataObserver f13331IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f13332ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f13333L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f28970LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f13334LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f13335iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public BindingAdapter f13336ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public View f13337lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f13338li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f13339;

    public class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewTreeObserver f13340ill;

        public IL1Iii(ViewTreeObserver viewTreeObserver) {
            this.f13340ill = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f13340ill.removeOnGlobalLayoutListener(this);
            if (HoverLinearLayoutManager.this.f13335iI1iI != -1) {
                HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
                hoverLinearLayoutManager.scrollToPositionWithOffset(hoverLinearLayoutManager.f13335iI1iI, HoverLinearLayoutManager.this.f13330I1L11L);
                HoverLinearLayoutManager.this.m8627iILLl(-1, Integer.MIN_VALUE);
            }
        }
    }

    public class ILil extends RecyclerView.AdapterDataObserver {
        public ILil() {
        }

        private void IL1Iii(int i) {
            Integer num = (Integer) HoverLinearLayoutManager.this.f13334LlIl.remove(i);
            int iM8621LlLLL = HoverLinearLayoutManager.this.m8621LlLLL(num.intValue());
            if (iM8621LlLLL != -1) {
                HoverLinearLayoutManager.this.f13334LlIl.add(iM8621LlLLL, num);
            } else {
                HoverLinearLayoutManager.this.f13334LlIl.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            HoverLinearLayoutManager.this.f13334LlIl.clear();
            int itemCount = HoverLinearLayoutManager.this.f13336ill.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                if (HoverLinearLayoutManager.this.f13336ill.isHover(i)) {
                    HoverLinearLayoutManager.this.f13334LlIl.add(Integer.valueOf(i));
                }
            }
            if (HoverLinearLayoutManager.this.f13337lliiI1 == null || HoverLinearLayoutManager.this.f13334LlIl.contains(Integer.valueOf(HoverLinearLayoutManager.this.f28970LLL))) {
                return;
            }
            HoverLinearLayoutManager.this.llI(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            int size = HoverLinearLayoutManager.this.f13334LlIl.size();
            if (size > 0) {
                for (int iM8621LlLLL = HoverLinearLayoutManager.this.m8621LlLLL(i); iM8621LlLLL != -1 && iM8621LlLLL < size; iM8621LlLLL++) {
                    HoverLinearLayoutManager.this.f13334LlIl.set(iM8621LlLLL, Integer.valueOf(((Integer) HoverLinearLayoutManager.this.f13334LlIl.get(iM8621LlLLL)).intValue() + i2));
                }
            }
            for (int i3 = i; i3 < i + i2; i3++) {
                if (HoverLinearLayoutManager.this.f13336ill.isHover(i3)) {
                    int iM8621LlLLL2 = HoverLinearLayoutManager.this.m8621LlLLL(i3);
                    if (iM8621LlLLL2 != -1) {
                        HoverLinearLayoutManager.this.f13334LlIl.add(iM8621LlLLL2, Integer.valueOf(i3));
                    } else {
                        HoverLinearLayoutManager.this.f13334LlIl.add(Integer.valueOf(i3));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            int i4;
            int size = HoverLinearLayoutManager.this.f13334LlIl.size();
            if (size > 0) {
                for (int iM8621LlLLL = HoverLinearLayoutManager.this.m8621LlLLL(Math.min(i, i2)); iM8621LlLLL != -1 && iM8621LlLLL < size; iM8621LlLLL++) {
                    int iIntValue = ((Integer) HoverLinearLayoutManager.this.f13334LlIl.get(iM8621LlLLL)).intValue();
                    if (iIntValue >= i && iIntValue < i + i3) {
                        i4 = (i2 - i) + iIntValue;
                    } else if (i < i2 && iIntValue >= i + i3 && iIntValue <= i2) {
                        i4 = iIntValue - i3;
                    } else if (i <= i2 || iIntValue < i2 || iIntValue > i) {
                        return;
                    } else {
                        i4 = iIntValue + i3;
                    }
                    if (i4 == iIntValue) {
                        return;
                    }
                    HoverLinearLayoutManager.this.f13334LlIl.set(iM8621LlLLL, Integer.valueOf(i4));
                    IL1Iii(iM8621LlLLL);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            int size = HoverLinearLayoutManager.this.f13334LlIl.size();
            if (size > 0) {
                int i3 = i + i2;
                for (int i4 = i3 - 1; i4 >= i; i4--) {
                    int iM8629l = HoverLinearLayoutManager.this.m8629l(i4);
                    if (iM8629l != -1) {
                        HoverLinearLayoutManager.this.f13334LlIl.remove(iM8629l);
                        size--;
                    }
                }
                if (HoverLinearLayoutManager.this.f13337lliiI1 != null && !HoverLinearLayoutManager.this.f13334LlIl.contains(Integer.valueOf(HoverLinearLayoutManager.this.f28970LLL))) {
                    HoverLinearLayoutManager.this.llI(null);
                }
                for (int iM8621LlLLL = HoverLinearLayoutManager.this.m8621LlLLL(i3); iM8621LlLLL != -1 && iM8621LlLLL < size; iM8621LlLLL++) {
                    HoverLinearLayoutManager.this.f13334LlIl.set(iM8621LlLLL, Integer.valueOf(((Integer) HoverLinearLayoutManager.this.f13334LlIl.get(iM8621LlLLL)).intValue() - i2));
                }
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f13342L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Parcelable f13343ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f13344;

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
            this.f13343ill = parcel.readParcelable(SavedState.class.getClassLoader());
            this.f13344 = parcel.readInt();
            this.f13342L11 = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f13343ill, i);
            parcel.writeInt(this.f13344);
            parcel.writeInt(this.f13342L11);
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    private void m8622l1IIi1(int i, int i2, boolean z) {
        m8627iILLl(-1, Integer.MIN_VALUE);
        if (!z) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int iM86321 = m86321(i);
        if (iM86321 == -1 || m8629l(i) != -1) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int i3 = i - 1;
        if (m8629l(i3) != -1) {
            super.scrollToPositionWithOffset(i3, i2);
            return;
        }
        if (this.f13337lliiI1 == null || iM86321 != m8629l(this.f28970LLL)) {
            m8627iILLl(i, i2);
            super.scrollToPositionWithOffset(i, i2);
        } else {
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            super.scrollToPositionWithOffset(i, i2 + this.f13337lliiI1.getHeight());
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    private void m8630(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        m8622l1IIi1(i, i2, true);
    }

    private void I11li1() {
        View view;
        int i = this.f13338li11 + 1;
        this.f13338li11 = i;
        if (i != 1 || (view = this.f13337lliiI1) == null) {
            return;
        }
        attachView(view);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    private void m8617IIi(RecyclerView.Recycler recycler, boolean z) {
        View view;
        View childAt;
        int viewAdapterPosition;
        View childAt2;
        int size = this.f13334LlIl.size();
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
                    if (m8631LLlI1(childAt, layoutParams)) {
                        viewAdapterPosition = layoutParams.getViewAdapterPosition();
                        break;
                    }
                    i++;
                }
            }
            if (childAt != null && viewAdapterPosition != -1) {
                int iM86321 = m86321(viewAdapterPosition);
                int iIntValue = iM86321 != -1 ? ((Integer) this.f13334LlIl.get(iM86321)).intValue() : -1;
                int i2 = iM86321 + 1;
                int iIntValue2 = size > i2 ? ((Integer) this.f13334LlIl.get(i2)).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != viewAdapterPosition || m8618L111(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f13337lliiI1;
                    if (view2 != null && getItemViewType(view2) != this.f13336ill.getItemViewType(iIntValue)) {
                        llI(recycler);
                    }
                    if (this.f13337lliiI1 == null) {
                        I11L(recycler, iIntValue);
                    }
                    if (z || getPosition(this.f13337lliiI1) != iIntValue) {
                        m8628lL(recycler, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - viewAdapterPosition))) != this.f13337lliiI1) {
                        view = childAt2;
                    }
                    View view3 = this.f13337lliiI1;
                    view3.setTranslationX(m8624lIII(view3, view));
                    View view4 = this.f13337lliiI1;
                    view4.setTranslationY(LL1IL(view4, view));
                    return;
                }
            }
        }
        if (this.f13337lliiI1 != null) {
            llI(recycler);
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    private void m8620L1l(RecyclerView.Adapter adapter) {
        BindingAdapter bindingAdapter = this.f13336ill;
        if (bindingAdapter != null) {
            bindingAdapter.unregisterAdapterDataObserver(this.f13331IIiI);
        }
        if (!(adapter instanceof BindingAdapter)) {
            this.f13336ill = null;
            this.f13334LlIl.clear();
        } else {
            BindingAdapter bindingAdapter2 = (BindingAdapter) adapter;
            this.f13336ill = bindingAdapter2;
            bindingAdapter2.registerAdapterDataObserver(this.f13331IIiI);
            this.f13331IIiI.onChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int m8621LlLLL(int i) {
        int size = this.f13334LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (((Integer) this.f13334LlIl.get(i4)).intValue() >= i) {
                    size = i4;
                }
            }
            if (((Integer) this.f13334LlIl.get(i3)).intValue() >= i) {
                return i3;
            }
            i2 = i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llI(RecyclerView.Recycler recycler) {
        View view = this.f13337lliiI1;
        this.f13337lliiI1 = null;
        this.f28970LLL = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        OnHoverAttachListener onHoverAttachListener = this.f13336ill.getOnHoverAttachListener();
        if (onHoverAttachListener != null) {
            onHoverAttachListener.detachHover(view);
        }
        stopIgnoringView(view);
        removeView(view);
        if (recycler != null) {
            recycler.recycleView(view);
        }
    }

    private void llliI() {
        View view;
        int i = this.f13338li11 - 1;
        this.f13338li11 = i;
        if (i != 0 || (view = this.f13337lliiI1) == null) {
            return;
        }
        detachView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m8627iILLl(int i, int i2) {
        this.f13335iI1iI = i;
        this.f13330I1L11L = i2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    private void m8628lL(RecyclerView.Recycler recycler, int i) {
        recycler.bindViewToPosition(this.f13337lliiI1, i);
        this.f28970LLL = i;
        m8630(this.f13337lliiI1);
        if (this.f13335iI1iI != -1) {
            ViewTreeObserver viewTreeObserver = this.f13337lliiI1.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new IL1Iii(viewTreeObserver));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int m8629l(int i) {
        int size = this.f13334LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f13334LlIl.get(i3)).intValue() > i) {
                size = i3 - 1;
            } else {
                if (((Integer) this.f13334LlIl.get(i3)).intValue() >= i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private int m86321(int i) {
        int size = this.f13334LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f13334LlIl.get(i3)).intValue() <= i) {
                if (i3 < this.f13334LlIl.size() - 1) {
                    int i4 = i3 + 1;
                    if (((Integer) this.f13334LlIl.get(i4)).intValue() <= i) {
                        i2 = i4;
                    }
                }
                return i3;
            }
            size = i3 - 1;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f13335iI1iI = savedState.f13344;
            this.f13330I1L11L = savedState.f13342L11;
            parcelable = savedState.f13343ill;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f13343ill = super.onSaveInstanceState();
        savedState.f13344 = this.f13335iI1iI;
        savedState.f13342L11 = this.f13330I1L11L;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        scrollToPositionWithOffset(i, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        SnapLinearSmoothScroller snapLinearSmoothScroller = new SnapLinearSmoothScroller(recyclerView.getContext());
        snapLinearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(snapLinearSmoothScroller);
    }

    public HoverLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f13334LlIl = new ArrayList(0);
        this.f13331IIiI = new ILil();
        this.f28970LLL = -1;
        this.f13335iI1iI = -1;
        this.f13330I1L11L = 0;
        this.f13332ILLIi = true;
        this.f13338li11 = 0;
    }

    private void I11L(RecyclerView.Recycler recycler, int i) {
        View viewForPosition = recycler.getViewForPosition(i);
        OnHoverAttachListener onHoverAttachListener = this.f13336ill.getOnHoverAttachListener();
        if (onHoverAttachListener != null) {
            onHoverAttachListener.attachHover(viewForPosition);
        }
        addView(viewForPosition);
        m8630(viewForPosition);
        ignoreView(viewForPosition);
        this.f13337lliiI1 = viewForPosition;
        this.f28970LLL = i;
        this.f13338li11 = 1;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    private boolean m8618L111(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                if (view.getBottom() - view.getTranslationY() <= getHeight() + this.f13333L11) {
                    return false;
                }
                return true;
            }
            if (view.getTop() + view.getTranslationY() >= this.f13333L11) {
                return false;
            }
            return true;
        }
        if (getReverseLayout()) {
            if (view.getRight() - view.getTranslationX() <= getWidth() + this.f13339) {
                return false;
            }
            return true;
        }
        if (view.getLeft() + view.getTranslationX() >= this.f13339) {
            return false;
        }
        return true;
    }

    private float LL1IL(View view, View view2) {
        if (getOrientation() == 1) {
            float height = this.f13333L11;
            if (getReverseLayout()) {
                height += getHeight() - view.getHeight();
            }
            if (view2 != null) {
                int i = 0;
                if (getReverseLayout()) {
                    if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        i = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).bottomMargin;
                    }
                    return Math.max(view2.getBottom() + i, height);
                }
                if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    i = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).topMargin;
                }
                return Math.min((view2.getTop() - i) - view.getHeight(), height);
            }
            return height;
        }
        return this.f13333L11;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    private float m8624lIII(View view, View view2) {
        if (getOrientation() != 1) {
            float width = this.f13339;
            if (getReverseLayout()) {
                width += getWidth() - view.getWidth();
            }
            if (view2 != null) {
                int i = 0;
                if (getReverseLayout()) {
                    if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        i = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).rightMargin;
                    }
                    return Math.max(view2.getRight() + i, width);
                }
                if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    i = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).leftMargin;
                }
                return Math.min((view2.getLeft() - i) - view.getWidth(), width);
            }
            return width;
        }
        return this.f13339;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    private boolean m8631LLlI1(View view, RecyclerView.LayoutParams layoutParams) {
        if (!layoutParams.isItemRemoved() && !layoutParams.isViewInvalid()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    if (view.getTop() + view.getTranslationY() > getHeight() + this.f13333L11) {
                        return false;
                    }
                    return true;
                }
                if (view.getBottom() - view.getTranslationY() < this.f13333L11) {
                    return false;
                }
                return true;
            }
            if (getReverseLayout()) {
                if (view.getLeft() + view.getTranslationX() > getWidth() + this.f13339) {
                    return false;
                }
                return true;
            }
            if (view.getRight() - view.getTranslationX() >= this.f13339) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (super.canScrollHorizontally() && this.f13332ILLIi) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (super.canScrollVertically() && this.f13332ILLIi) {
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        I11li1();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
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

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        I11li1();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        I11li1();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstCompletelyVisibleItemPosition() {
        llliI();
        int iFindFirstCompletelyVisibleItemPosition = super.findFirstCompletelyVisibleItemPosition();
        I11li1();
        return iFindFirstCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() {
        llliI();
        int iFindFirstVisibleItemPosition = super.findFirstVisibleItemPosition();
        I11li1();
        return iFindFirstVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastCompletelyVisibleItemPosition() {
        llliI();
        int iFindLastCompletelyVisibleItemPosition = super.findLastCompletelyVisibleItemPosition();
        I11li1();
        return iFindLastCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastVisibleItemPosition() {
        llliI();
        int iFindLastVisibleItemPosition = super.findLastVisibleItemPosition();
        I11li1();
        return iFindLastVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View findViewByPosition(int i) {
        llliI();
        View viewFindViewByPosition = super.findViewByPosition(i);
        I11li1();
        return viewFindViewByPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        m8620L1l(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m8620L1l(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i, recycler, state);
        I11li1();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        super.onLayoutChildren(recycler, state);
        I11li1();
        if (!state.isPreLayout()) {
            m8617IIi(recycler, true);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        I11li1();
        if (iScrollHorizontallyBy != 0) {
            m8617IIi(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        I11li1();
        if (iScrollVerticallyBy != 0) {
            m8617IIi(recycler, false);
        }
        return iScrollVerticallyBy;
    }
}
