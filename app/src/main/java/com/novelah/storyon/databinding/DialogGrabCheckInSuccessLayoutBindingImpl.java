package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class DialogGrabCheckInSuccessLayoutBindingImpl extends DialogGrabCheckInSuccessLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10821I1L11L = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final SparseIntArray f10822ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final FrameLayout f28432LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f10823iI1iI;

    public DialogGrabCheckInSuccessLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f10821I1L11L, f10822ILLIi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10823iI1iI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10823iI1iI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10823iI1iI = 1L;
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
        f10822ILLIi = sparseIntArray;
        sparseIntArray.put(R$id.tv_tip, 1);
        sparseIntArray.put(R$id.tv_grab_issue, 2);
        sparseIntArray.put(R$id.iv_grab_gold, 3);
        sparseIntArray.put(R$id.tv_get_btn, 4);
        sparseIntArray.put(R$id.tv_tomorrow_come, 5);
        sparseIntArray.put(R$id.iv_close_dialog, 6);
    }

    public DialogGrabCheckInSuccessLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[6], (ImageView) objArr[3], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[5]);
        this.f10823iI1iI = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f28432LLL = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
