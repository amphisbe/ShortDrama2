package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.video.adapter.SampleCoverVideo;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class LayoutViewpager2ItemBindingImpl extends LayoutViewpager2ItemBinding {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final SparseIntArray f28776LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12523lliiI1 = null;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f12524IIiI;

    public LayoutViewpager2ItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f12523lliiI1, f28776LLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12524IIiI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12524IIiI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12524IIiI = 1L;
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
        f28776LLL = sparseIntArray;
        sparseIntArray.put(R$id.video_item_player, 1);
        sparseIntArray.put(R$id.view_landscape, 2);
        sparseIntArray.put(R$id.tv_landscape_switch, 3);
    }

    public LayoutViewpager2ItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[0], (TextView) objArr[3], (SampleCoverVideo) objArr[1], (View) objArr[2]);
        this.f12524IIiI = -1L;
        this.f12521ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
