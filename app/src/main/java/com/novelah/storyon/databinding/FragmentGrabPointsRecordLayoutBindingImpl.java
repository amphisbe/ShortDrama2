package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class FragmentGrabPointsRecordLayoutBindingImpl extends FragmentGrabPointsRecordLayoutBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11443IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final SparseIntArray f11444lliiI1;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11445L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f11446LlIl;

    public FragmentGrabPointsRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f11443IIiI, f11444lliiI1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11446LlIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11446LlIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11446LlIl = 1L;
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
        f11444lliiI1 = sparseIntArray;
        sparseIntArray.put(R$id.prl_root, 1);
        sparseIntArray.put(R$id.rv_common, 2);
    }

    public FragmentGrabPointsRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PageRefreshLayout) objArr[1], (RecyclerView) objArr[2]);
        this.f11446LlIl = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f11445L11 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
