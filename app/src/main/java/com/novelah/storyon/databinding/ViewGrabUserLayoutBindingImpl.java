package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ViewGrabUserLayoutBindingImpl extends ViewGrabUserLayoutBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28843LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12880lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f12881IIiI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12882LlIl;

    public ViewGrabUserLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f12880lliiI1, f28843LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12881IIiI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12881IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12881IIiI = 1L;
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
        f28843LLL = sparseIntArray;
        sparseIntArray.put(R$id.civ_user_photo, 1);
        sparseIntArray.put(R$id.tv_user_name, 2);
        sparseIntArray.put(R$id.tv_user_gold, 3);
    }

    public ViewGrabUserLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CircleImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f12881IIiI = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f12882LlIl = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
