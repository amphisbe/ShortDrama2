package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DialogGrabInvestPointLayoutBindingImpl extends DialogGrabInvestPointLayoutBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10851ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f10852li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f10853I1L11L;

    public DialogGrabInvestPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f10851ILLIi, f10852li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10853I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10853I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10853I1L11L = 1L;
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
        f10852li11 = sparseIntArray;
        sparseIntArray.put(R$id.tv_tip, 1);
        sparseIntArray.put(R$id.ll_my_points, 2);
        sparseIntArray.put(R$id.tv_my_gold, 3);
        sparseIntArray.put(R$id.cl_watch_video, 4);
        sparseIntArray.put(R$id.tv_watch_time, 5);
        sparseIntArray.put(R$id.rc_points, 6);
        sparseIntArray.put(R$id.tv_get_btn, 7);
    }

    public DialogGrabInvestPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[4], (LinearLayout) objArr[0], (LinearLayout) objArr[2], (RecyclerView) objArr[6], (TextView) objArr[7], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[5]);
        this.f10853I1L11L = -1L;
        this.f10850.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
