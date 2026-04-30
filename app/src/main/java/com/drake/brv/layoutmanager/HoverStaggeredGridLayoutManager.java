package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.drake.brv.BindingAdapter;
import com.drake.brv.listener.OnHoverAttachListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class HoverStaggeredGridLayoutManager extends StaggeredGridLayoutManager {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public int f4689I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public RecyclerView.AdapterDataObserver f4690IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f4691ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public float f4692L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f25013LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f4693LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public int f4694iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public BindingAdapter f4695ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public View f4696lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public float f4697;

    public class IL1Iii implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ ViewTreeObserver f4698ill;

        public IL1Iii(ViewTreeObserver viewTreeObserver) {
            this.f4698ill = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f4698ill.removeOnGlobalLayoutListener(this);
            if (HoverStaggeredGridLayoutManager.this.f4694iI1iI != -1) {
                HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                hoverStaggeredGridLayoutManager.scrollToPositionWithOffset(hoverStaggeredGridLayoutManager.f4694iI1iI, HoverStaggeredGridLayoutManager.this.f4689I1L11L);
                HoverStaggeredGridLayoutManager.this.m4394iILLl(-1, Integer.MIN_VALUE);
            }
        }
    }

    public class ILil extends RecyclerView.AdapterDataObserver {
        public ILil() {
        }

        public /* synthetic */ ILil(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, IL1Iii iL1Iii) {
            this();
        }

        private void IL1Iii(int i) {
            Integer num = (Integer) HoverStaggeredGridLayoutManager.this.f4693LlIl.remove(i);
            int iM4388LlLLL = HoverStaggeredGridLayoutManager.this.m4388LlLLL(num.intValue());
            if (iM4388LlLLL != -1) {
                HoverStaggeredGridLayoutManager.this.f4693LlIl.add(iM4388LlLLL, num);
            } else {
                HoverStaggeredGridLayoutManager.this.f4693LlIl.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            HoverStaggeredGridLayoutManager.this.f4693LlIl.clear();
            int itemCount = HoverStaggeredGridLayoutManager.this.f4695ill.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                if (HoverStaggeredGridLayoutManager.this.f4695ill.isHover(i)) {
                    HoverStaggeredGridLayoutManager.this.f4693LlIl.add(Integer.valueOf(i));
                }
            }
            if (HoverStaggeredGridLayoutManager.this.f4696lliiI1 == null || HoverStaggeredGridLayoutManager.this.f4693LlIl.contains(Integer.valueOf(HoverStaggeredGridLayoutManager.this.f25013LLL))) {
                return;
            }
            HoverStaggeredGridLayoutManager.this.llI(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            int size = HoverStaggeredGridLayoutManager.this.f4693LlIl.size();
            if (size > 0) {
                for (int iM4388LlLLL = HoverStaggeredGridLayoutManager.this.m4388LlLLL(i); iM4388LlLLL != -1 && iM4388LlLLL < size; iM4388LlLLL++) {
                    HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL, Integer.valueOf(((Integer) HoverStaggeredGridLayoutManager.this.f4693LlIl.get(iM4388LlLLL)).intValue() + i2));
                }
            }
            for (int i3 = i; i3 < i + i2; i3++) {
                if (HoverStaggeredGridLayoutManager.this.f4695ill.isHover(i3)) {
                    int iM4388LlLLL2 = HoverStaggeredGridLayoutManager.this.m4388LlLLL(i3);
                    if (iM4388LlLLL2 != -1) {
                        HoverStaggeredGridLayoutManager.this.f4693LlIl.add(iM4388LlLLL2, Integer.valueOf(i3));
                    } else {
                        HoverStaggeredGridLayoutManager.this.f4693LlIl.add(Integer.valueOf(i3));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            int size = HoverStaggeredGridLayoutManager.this.f4693LlIl.size();
            if (size > 0) {
                if (i < i2) {
                    for (int iM4388LlLLL = HoverStaggeredGridLayoutManager.this.m4388LlLLL(i); iM4388LlLLL != -1 && iM4388LlLLL < size; iM4388LlLLL++) {
                        int iIntValue = ((Integer) HoverStaggeredGridLayoutManager.this.f4693LlIl.get(iM4388LlLLL)).intValue();
                        if (iIntValue >= i && iIntValue < i + i3) {
                            HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL, Integer.valueOf(iIntValue - (i2 - i)));
                            IL1Iii(iM4388LlLLL);
                        } else {
                            if (iIntValue < i + i3 || iIntValue > i2) {
                                return;
                            }
                            HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL, Integer.valueOf(iIntValue - i3));
                            IL1Iii(iM4388LlLLL);
                        }
                    }
                    return;
                }
                for (int iM4388LlLLL2 = HoverStaggeredGridLayoutManager.this.m4388LlLLL(i2); iM4388LlLLL2 != -1 && iM4388LlLLL2 < size; iM4388LlLLL2++) {
                    int iIntValue2 = ((Integer) HoverStaggeredGridLayoutManager.this.f4693LlIl.get(iM4388LlLLL2)).intValue();
                    if (iIntValue2 >= i && iIntValue2 < i + i3) {
                        HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL2, Integer.valueOf(iIntValue2 + (i2 - i)));
                        IL1Iii(iM4388LlLLL2);
                    } else {
                        if (iIntValue2 < i2 || iIntValue2 > i) {
                            return;
                        }
                        HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL2, Integer.valueOf(iIntValue2 + i3));
                        IL1Iii(iM4388LlLLL2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            int size = HoverStaggeredGridLayoutManager.this.f4693LlIl.size();
            if (size > 0) {
                int i3 = i + i2;
                for (int i4 = i3 - 1; i4 >= i; i4--) {
                    int iM4396l = HoverStaggeredGridLayoutManager.this.m4396l(i4);
                    if (iM4396l != -1) {
                        HoverStaggeredGridLayoutManager.this.f4693LlIl.remove(iM4396l);
                        size--;
                    }
                }
                if (HoverStaggeredGridLayoutManager.this.f4696lliiI1 != null && !HoverStaggeredGridLayoutManager.this.f4693LlIl.contains(Integer.valueOf(HoverStaggeredGridLayoutManager.this.f25013LLL))) {
                    HoverStaggeredGridLayoutManager.this.llI(null);
                }
                for (int iM4388LlLLL = HoverStaggeredGridLayoutManager.this.m4388LlLLL(i3); iM4388LlLLL != -1 && iM4388LlLLL < size; iM4388LlLLL++) {
                    HoverStaggeredGridLayoutManager.this.f4693LlIl.set(iM4388LlLLL, Integer.valueOf(((Integer) HoverStaggeredGridLayoutManager.this.f4693LlIl.get(iM4388LlLLL)).intValue() - i2));
                }
            }
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new IL1Iii();

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f4700L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Parcelable f4701ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f4702;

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
            this.f4701ill = parcel.readParcelable(SavedState.class.getClassLoader());
            this.f4702 = parcel.readInt();
            this.f4700L11 = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f4701ill, i);
            parcel.writeInt(this.f4702);
            parcel.writeInt(this.f4700L11);
        }
    }

    public HoverStaggeredGridLayoutManager(int i, int i2) {
        super(i, i2);
        this.f4693LlIl = new ArrayList(0);
        this.f4690IIiI = new ILil(this, null);
        this.f25013LLL = -1;
        this.f4694iI1iI = -1;
        this.f4689I1L11L = 0;
        this.f4691ILLIi = true;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    private void m4389l1IIi1(int i, int i2, boolean z) {
        m4394iILLl(-1, Integer.MIN_VALUE);
        if (!z) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int iM43991 = m43991(i);
        if (iM43991 == -1 || m4396l(i) != -1) {
            super.scrollToPositionWithOffset(i, i2);
            return;
        }
        int i3 = i - 1;
        if (m4396l(i3) != -1) {
            super.scrollToPositionWithOffset(i3, i2);
            return;
        }
        if (this.f4696lliiI1 == null || iM43991 != m4396l(this.f25013LLL)) {
            m4394iILLl(i, i2);
            super.scrollToPositionWithOffset(i, i2);
        } else {
            if (i2 == Integer.MIN_VALUE) {
                i2 = 0;
            }
            super.scrollToPositionWithOffset(i, i2 + this.f4696lliiI1.getHeight());
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    private void m4397(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public void scrollToPositionWithOffset(int i, int i2) {
        m4389l1IIi1(i, i2, true);
    }

    private void I11li1() {
        View view = this.f4696lliiI1;
        if (view != null) {
            attachView(view);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    private void m4385LIll(RecyclerView.Recycler recycler, boolean z) {
        View view;
        View childAt;
        int viewAdapterPosition;
        View childAt2;
        int size = this.f4693LlIl.size();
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
                    if (m4398LLlI1(childAt, layoutParams)) {
                        viewAdapterPosition = layoutParams.getViewAdapterPosition();
                        break;
                    }
                    i++;
                }
            }
            if (childAt != null && viewAdapterPosition != -1) {
                int iM43991 = m43991(viewAdapterPosition);
                int iIntValue = iM43991 != -1 ? ((Integer) this.f4693LlIl.get(iM43991)).intValue() : -1;
                int i2 = iM43991 + 1;
                int iIntValue2 = size > i2 ? ((Integer) this.f4693LlIl.get(i2)).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != viewAdapterPosition || m4384L111(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f4696lliiI1;
                    if (view2 != null && getItemViewType(view2) != this.f4695ill.getItemViewType(iIntValue)) {
                        llI(recycler);
                    }
                    if (this.f4696lliiI1 == null) {
                        I11L(recycler, iIntValue);
                    }
                    if (z || getPosition(this.f4696lliiI1) != iIntValue) {
                        m4395lL(recycler, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i + (iIntValue2 - viewAdapterPosition))) != this.f4696lliiI1) {
                        view = childAt2;
                    }
                    View view3 = this.f4696lliiI1;
                    view3.setTranslationX(m4391lIII(view3, view));
                    View view4 = this.f4696lliiI1;
                    view4.setTranslationY(LL1IL(view4, view));
                    return;
                }
            }
        }
        if (this.f4696lliiI1 != null) {
            llI(recycler);
        }
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    private void m4387L1l(RecyclerView.Adapter adapter) {
        BindingAdapter bindingAdapter = this.f4695ill;
        if (bindingAdapter != null) {
            bindingAdapter.unregisterAdapterDataObserver(this.f4690IIiI);
        }
        if (!(adapter instanceof BindingAdapter)) {
            this.f4695ill = null;
            this.f4693LlIl.clear();
        } else {
            BindingAdapter bindingAdapter2 = (BindingAdapter) adapter;
            this.f4695ill = bindingAdapter2;
            bindingAdapter2.registerAdapterDataObserver(this.f4690IIiI);
            this.f4690IIiI.onChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public int m4388LlLLL(int i) {
        int size = this.f4693LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (((Integer) this.f4693LlIl.get(i4)).intValue() >= i) {
                    size = i4;
                }
            }
            if (((Integer) this.f4693LlIl.get(i3)).intValue() >= i) {
                return i3;
            }
            i2 = i3 + 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llI(RecyclerView.Recycler recycler) {
        View view = this.f4696lliiI1;
        this.f4696lliiI1 = null;
        this.f25013LLL = -1;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        OnHoverAttachListener onHoverAttachListener = this.f4695ill.getOnHoverAttachListener();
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
        View view = this.f4696lliiI1;
        if (view != null) {
            detachView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public void m4394iILLl(int i, int i2) {
        this.f4694iI1iI = i;
        this.f4689I1L11L = i2;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    private void m4395lL(RecyclerView.Recycler recycler, int i) {
        recycler.bindViewToPosition(this.f4696lliiI1, i);
        this.f25013LLL = i;
        m4397(this.f4696lliiI1);
        if (this.f4694iI1iI != -1) {
            ViewTreeObserver viewTreeObserver = this.f4696lliiI1.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new IL1Iii(viewTreeObserver));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int m4396l(int i) {
        int size = this.f4693LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f4693LlIl.get(i3)).intValue() > i) {
                size = i3 - 1;
            } else {
                if (((Integer) this.f4693LlIl.get(i3)).intValue() >= i) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private int m43991(int i) {
        int size = this.f4693LlIl.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (((Integer) this.f4693LlIl.get(i3)).intValue() <= i) {
                if (i3 < this.f4693LlIl.size() - 1) {
                    int i4 = i3 + 1;
                    if (((Integer) this.f4693LlIl.get(i4)).intValue() <= i) {
                        i2 = i4;
                    }
                }
                return i3;
            }
            size = i3 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public HoverStaggeredGridLayoutManager m4400IIi(boolean z) {
        this.f4691ILLIi = z;
        return this;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f4694iI1iI = savedState.f4702;
            this.f4689I1L11L = savedState.f4700L11;
            parcelable = savedState.f4701ill;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.f4701ill = super.onSaveInstanceState();
        savedState.f4702 = this.f4694iI1iI;
        savedState.f4700L11 = this.f4689I1L11L;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        scrollToPositionWithOffset(i, Integer.MIN_VALUE);
    }

    private void I11L(RecyclerView.Recycler recycler, int i) {
        View viewForPosition = recycler.getViewForPosition(i);
        OnHoverAttachListener onHoverAttachListener = this.f4695ill.getOnHoverAttachListener();
        if (onHoverAttachListener != null) {
            onHoverAttachListener.attachHover(viewForPosition);
        }
        addView(viewForPosition);
        m4397(viewForPosition);
        ignoreView(viewForPosition);
        this.f4696lliiI1 = viewForPosition;
        this.f25013LLL = i;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    private boolean m4384L111(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                if (view.getBottom() - view.getTranslationY() <= getHeight() + this.f4692L11) {
                    return false;
                }
                return true;
            }
            if (view.getTop() + view.getTranslationY() >= this.f4692L11) {
                return false;
            }
            return true;
        }
        if (getReverseLayout()) {
            if (view.getRight() - view.getTranslationX() <= getWidth() + this.f4697) {
                return false;
            }
            return true;
        }
        if (view.getLeft() + view.getTranslationX() >= this.f4697) {
            return false;
        }
        return true;
    }

    private float LL1IL(View view, View view2) {
        if (getOrientation() == 1) {
            float height = this.f4692L11;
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
        return this.f4692L11;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    private float m4391lIII(View view, View view2) {
        if (getOrientation() != 1) {
            float width = this.f4697;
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
        return this.f4697;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    private boolean m4398LLlI1(View view, RecyclerView.LayoutParams layoutParams) {
        if (!layoutParams.isItemRemoved() && !layoutParams.isViewInvalid()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    if (view.getTop() + view.getTranslationY() > getHeight() + this.f4692L11) {
                        return false;
                    }
                    return true;
                }
                if (view.getBottom() - view.getTranslationY() < this.f4692L11) {
                    return false;
                }
                return true;
            }
            if (getReverseLayout()) {
                if (view.getLeft() + view.getTranslationX() > getWidth() + this.f4697) {
                    return false;
                }
                return true;
            }
            if (view.getRight() - view.getTranslationX() >= this.f4697) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (super.canScrollHorizontally() && this.f4691ILLIi) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (super.canScrollVertically() && this.f4691ILLIi) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(state);
        I11li1();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(state);
        I11li1();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        llliI();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(state);
        I11li1();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i) {
        llliI();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i);
        I11li1();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        I11li1();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(state);
        I11li1();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        llliI();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(state);
        I11li1();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        m4387L1l(adapter2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m4387L1l(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i, recycler, state);
        I11li1();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        super.onLayoutChildren(recycler, state);
        I11li1();
        if (!state.isPreLayout()) {
            m4385LIll(recycler, true);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
        I11li1();
        if (iScrollHorizontallyBy != 0) {
            m4385LIll(recycler, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        llliI();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
        I11li1();
        if (iScrollVerticallyBy != 0) {
            m4385LIll(recycler, false);
        }
        return iScrollVerticallyBy;
    }

    public HoverStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f4693LlIl = new ArrayList(0);
        this.f4690IIiI = new ILil(this, null);
        this.f25013LLL = -1;
        this.f4694iI1iI = -1;
        this.f4689I1L11L = 0;
        this.f4691ILLIi = true;
    }
}
