package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityEmptyBindingImpl extends ActivityEmptyBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28265LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10251lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f10252IIiI;

    public ActivityEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f10251lliiI1, f28265LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10252IIiI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10252IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10252IIiI = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (1 != i) {
            return false;
        }
        m8447iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28265LLL = sparseIntArray;
        sparseIntArray.put(R$id.title_top_view, 1);
        sparseIntArray.put(R$id.content_frame, 2);
    }

    public ActivityEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[2], (LinearLayout) objArr[0], (View) objArr[1]);
        this.f10252IIiI = -1L;
        this.f10250.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8447iILLL1(String str) {
        this.f10248LlIl = str;
    }
}
