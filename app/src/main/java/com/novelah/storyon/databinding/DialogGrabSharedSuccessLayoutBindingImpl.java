package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class DialogGrabSharedSuccessLayoutBindingImpl extends DialogGrabSharedSuccessLayoutBinding {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final SparseIntArray f28439iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10878li11 = null;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final FrameLayout f10879I1L11L;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public long f10880ILLIi;

    public DialogGrabSharedSuccessLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f10878li11, f28439iIilII1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10880ILLIi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10880ILLIi != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10880ILLIi = 1L;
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
        f28439iIilII1 = sparseIntArray;
        sparseIntArray.put(R$id.tv_grab_issue, 1);
        sparseIntArray.put(R$id.tv_success_grab, 2);
        sparseIntArray.put(R$id.iv_grab_gold, 3);
        sparseIntArray.put(R$id.cl_gold_count, 4);
        sparseIntArray.put(R$id.tv_gold_count, 5);
        sparseIntArray.put(R$id.tv_earn_include, 6);
        sparseIntArray.put(R$id.tv_get_btn, 7);
        sparseIntArray.put(R$id.iv_close_dialog, 8);
    }

    public DialogGrabSharedSuccessLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[4], (ImageView) objArr[8], (ImageView) objArr[3], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[2]);
        this.f10880ILLIi = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f10879I1L11L = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
