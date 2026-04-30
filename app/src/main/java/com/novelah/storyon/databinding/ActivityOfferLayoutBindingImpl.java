package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ActivityOfferLayoutBindingImpl extends ActivityOfferLayoutBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28302LLL = null;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final SparseIntArray f10369iI1iI;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public long f10370lliiI1;

    public ActivityOfferLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f28302LLL, f10369iI1iI));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10370lliiI1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10370lliiI1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10370lliiI1 = 2L;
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
        m8454iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10369iI1iI = sparseIntArray;
        sparseIntArray.put(R$id.title_iv_left_image, 1);
        sparseIntArray.put(R$id.title_tv_title, 2);
        sparseIntArray.put(R$id.sl_root, 3);
    }

    public ActivityOfferLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[0], (StateLayout) objArr[3], (ImageView) objArr[1], (TextView) objArr[2]);
        this.f10370lliiI1 = -1L;
        this.f10367ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8454iILLL1(String str) {
        this.f10364IIiI = str;
    }
}
