package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ViewGrabPointsNextOneLayoutBindingImpl extends ViewGrabPointsNextOneLayoutBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28840LLL = null;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final SparseIntArray f12857iI1iI;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ConstraintLayout f12858IIiI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f12859lliiI1;

    public ViewGrabPointsNextOneLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f28840LLL, f12857iI1iI));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12859lliiI1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12859lliiI1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12859lliiI1 = 1L;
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
        f12857iI1iI = sparseIntArray;
        sparseIntArray.put(R$id.guideline1, 1);
        sparseIntArray.put(R$id.iv_grab_start_left, 2);
        sparseIntArray.put(R$id.iv_grab_start_right, 3);
        sparseIntArray.put(R$id.tv_grab_start_left, 4);
    }

    public ViewGrabPointsNextOneLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Guideline) objArr[1], (ImageView) objArr[2], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f12859lliiI1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f12858IIiI = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
