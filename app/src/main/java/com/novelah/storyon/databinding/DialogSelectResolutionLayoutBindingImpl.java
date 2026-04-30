package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class DialogSelectResolutionLayoutBindingImpl extends DialogSelectResolutionLayoutBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11172IIiI = null;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final SparseIntArray f11173lliiI1;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f11174LlIl;

    public DialogSelectResolutionLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f11172IIiI, f11173lliiI1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11174LlIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11174LlIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11174LlIl = 1L;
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
        f11173lliiI1 = sparseIntArray;
        sparseIntArray.put(R$id.recycler_view, 1);
        sparseIntArray.put(R$id.tv_report, 2);
    }

    public DialogSelectResolutionLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[0], (RecyclerView) objArr[1], (TextView) objArr[2]);
        this.f11174LlIl = -1L;
        this.f11170ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
