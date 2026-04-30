package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;
import com.novelah.widget.CapsuleTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ViewGrabPointEmptyDataLayoutBindingImpl extends ViewGrabPointEmptyDataLayoutBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12806IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final SparseIntArray f12807lliiI1;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ConstraintLayout f12808L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f12809LlIl;

    public ViewGrabPointEmptyDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f12806IIiI, f12807lliiI1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12809LlIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12809LlIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12809LlIl = 1L;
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
        f12807lliiI1 = sparseIntArray;
        sparseIntArray.put(R$id.ctv_title, 1);
        sparseIntArray.put(R$id.iv_grab_empty, 2);
    }

    public ViewGrabPointEmptyDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CapsuleTextView) objArr[1], (ImageView) objArr[2]);
        this.f12809LlIl = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f12808L11 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
