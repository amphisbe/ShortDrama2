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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DialogGrabGoWatchLayoutBindingImpl extends DialogGrabGoWatchLayoutBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10830ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f10831li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f10832I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final FrameLayout f10833iI1iI;

    public DialogGrabGoWatchLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f10830ILLIi, f10831li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10832I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10832I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10832I1L11L = 1L;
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
        f10831li11 = sparseIntArray;
        sparseIntArray.put(R$id.tv_tip, 1);
        sparseIntArray.put(R$id.cl_watch_video, 2);
        sparseIntArray.put(R$id.tv_watch_time, 3);
        sparseIntArray.put(R$id.tv_watch_task_info, 4);
        sparseIntArray.put(R$id.tv_go_watch, 5);
        sparseIntArray.put(R$id.tv_countdown, 6);
        sparseIntArray.put(R$id.iv_close_dialog, 7);
    }

    public DialogGrabGoWatchLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[2], (ImageView) objArr[7], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.f10832I1L11L = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f10833iI1iI = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
