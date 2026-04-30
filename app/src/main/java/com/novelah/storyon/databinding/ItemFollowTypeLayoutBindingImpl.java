package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemFollowTypeLayoutBindingImpl extends ItemFollowTypeLayoutBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28598LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11804lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f11805IIiI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11806LlIl;

    public ItemFollowTypeLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f11804lliiI1, f28598LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11805IIiI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11805IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11805IIiI = 1L;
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
        f28598LLL = sparseIntArray;
        sparseIntArray.put(R$id.v_follow_line, 1);
        sparseIntArray.put(R$id.tv_follow_name, 2);
        sparseIntArray.put(R$id.tv_follow_more, 3);
    }

    public ItemFollowTypeLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[2], (View) objArr[1]);
        this.f11805IIiI = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f11806LlIl = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
