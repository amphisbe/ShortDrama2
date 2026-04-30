package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ActivityVideoInfoLayoutBindingImpl extends ActivityVideoInfoLayoutBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28376i1 = null;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SparseIntArray f10551ili11;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f28377iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final ConstraintLayout f10552li11;

    public ActivityVideoInfoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f28376i1, f10551ili11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28377iIilII1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28377iIilII1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28377iIilII1 = 1L;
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
        f10551ili11 = sparseIntArray;
        sparseIntArray.put(R$id.fl_top_mask, 1);
        sparseIntArray.put(R$id.root, 2);
        sparseIntArray.put(R$id.title_iv_left_image, 3);
        sparseIntArray.put(R$id.prl_root, 4);
        sparseIntArray.put(R$id.recyclerView, 5);
        sparseIntArray.put(R$id.fl_bottom_bg, 6);
        sparseIntArray.put(R$id.ll_follow, 7);
        sparseIntArray.put(R$id.iv_follow, 8);
        sparseIntArray.put(R$id.tv_follow, 9);
        sparseIntArray.put(R$id.ll_continue, 10);
    }

    public ActivityVideoInfoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[6], (FrameLayout) objArr[1], (ImageView) objArr[8], (LinearLayout) objArr[10], (LinearLayout) objArr[7], (PageRefreshLayout) objArr[4], (RecyclerView) objArr[5], (ConstraintLayout) objArr[2], (ImageView) objArr[3], (TextView) objArr[9]);
        this.f28377iIilII1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f10552li11 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
