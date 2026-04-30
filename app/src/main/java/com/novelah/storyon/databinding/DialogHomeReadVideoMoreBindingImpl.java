package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class DialogHomeReadVideoMoreBindingImpl extends DialogHomeReadVideoMoreBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f10925I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10926iI1iI = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28450LLL;

    public DialogHomeReadVideoMoreBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f10926iI1iI, f10925I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28450LLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28450LLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28450LLL = 1L;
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
        f10925I1L11L = sparseIntArray;
        sparseIntArray.put(R$id.v_guide, 1);
        sparseIntArray.put(R$id.tv_1, 2);
        sparseIntArray.put(R$id.rv, 3);
        sparseIntArray.put(R$id.v_line, 4);
        sparseIntArray.put(R$id.tv_cancel, 5);
    }

    public DialogHomeReadVideoMoreBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[0], (RecyclerView) objArr[3], (TextView) objArr[2], (TextView) objArr[5], (View) objArr[1], (View) objArr[4]);
        this.f28450LLL = -1L;
        this.f10922ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
