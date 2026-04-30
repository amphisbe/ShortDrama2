package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.GrabPointEmptyDataView;
import com.novelah.widget.GrabPointHisDataView;
import com.novelah.widget.GrabPointTopDataView;
import com.novelah.widget.GrabPointsNextSuperView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ActivityGrabPointsLayoutBindingImpl extends ActivityGrabPointsLayoutBinding {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final SparseIntArray f10277LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28273iI = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f10278LIl;

    public ActivityGrabPointsLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f28273iI, f10277LlLiLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10278LIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10278LIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10278LIl = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10277LlLiLL = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.sl_root, 2);
        sparseIntArray.put(R$id.nestedScrollView, 3);
        sparseIntArray.put(R$id.cl_top, 4);
        sparseIntArray.put(R$id.grabPointTopDataView, 5);
        sparseIntArray.put(R$id.grabPointEmptyDataView, 6);
        sparseIntArray.put(R$id.grabPointHisDataView, 7);
        sparseIntArray.put(R$id.cl_my_earn, 8);
        sparseIntArray.put(R$id.tv_my_earn, 9);
        sparseIntArray.put(R$id.guide_line, 10);
        sparseIntArray.put(R$id.tv_my_rank, 11);
        sparseIntArray.put(R$id.tv_my_total_coins, 12);
        sparseIntArray.put(R$id.grabPointsNextSuperView, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityGrabPointsLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[8];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[4];
        GrabPointEmptyDataView grabPointEmptyDataView = (GrabPointEmptyDataView) objArr[6];
        GrabPointHisDataView grabPointHisDataView = (GrabPointHisDataView) objArr[7];
        GrabPointTopDataView grabPointTopDataView = (GrabPointTopDataView) objArr[5];
        GrabPointsNextSuperView grabPointsNextSuperView = (GrabPointsNextSuperView) objArr[13];
        Guideline guideline = (Guideline) objArr[10];
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[3];
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        StateLayout stateLayout = (StateLayout) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, constraintLayout, constraintLayout2, grabPointEmptyDataView, grabPointHisDataView, grabPointTopDataView, grabPointsNextSuperView, guideline, nestedScrollView, linearLayout, stateLayout, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[9], (TextView) objArr[11], (TextView) objArr[12]);
        this.f10278LIl = -1L;
        this.f10266I1L11L.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
