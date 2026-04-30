package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class DialogGrabMissChanceLayoutBindingImpl extends DialogGrabMissChanceLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f10859I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10860iI1iI = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28436LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final FrameLayout f10861lliiI1;

    public DialogGrabMissChanceLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f10860iI1iI, f10859I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28436LLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28436LLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28436LLL = 1L;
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
        f10859I1L11L = sparseIntArray;
        sparseIntArray.put(R$id.tv_tip, 1);
        sparseIntArray.put(R$id.tv_grab_issue, 2);
        sparseIntArray.put(R$id.iv_grab_gold, 3);
        sparseIntArray.put(R$id.tv_get_btn, 4);
        sparseIntArray.put(R$id.iv_close_dialog, 5);
    }

    public DialogGrabMissChanceLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (ImageView) objArr[3], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[1]);
        this.f28436LLL = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f10861lliiI1 = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
