package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.recommend.widget.CustomRelativeLayout;
import com.novelah.page.recommend.widget.VerticalScrollView;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.CollectView;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.LikeView;
import com.novelah.widget.MusicView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ItemHomeBookBindingImpl extends ItemHomeBookBinding {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final SparseIntArray f11865LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28617iI = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f11866LIl;

    public ItemHomeBookBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f28617iI, f11865LlLiLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11866LIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11866LIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11866LIl = 1L;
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
        f11865LlLiLL = sparseIntArray;
        sparseIntArray.put(R$id.customParent, 1);
        sparseIntArray.put(R$id.iv_cover, 2);
        sparseIntArray.put(R$id.tv_book_name, 3);
        sparseIntArray.put(R$id.verticalScrollView, 4);
        sparseIntArray.put(R$id.tv_summary, 5);
        sparseIntArray.put(R$id.ll_right, 6);
        sparseIntArray.put(R$id.iv_author, 7);
        sparseIntArray.put(R$id.iv_focus, 8);
        sparseIntArray.put(R$id.avl_like, 9);
        sparseIntArray.put(R$id.iv_more, 10);
        sparseIntArray.put(R$id.view_music, 11);
        sparseIntArray.put(R$id.rl_start_reading, 12);
        sparseIntArray.put(R$id.iv_scroll, 13);
    }

    public ItemHomeBookBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LikeView) objArr[9], (CustomRelativeLayout) objArr[1], (ExposureLayout) objArr[0], (CircleImageView) objArr[7], (ImageView) objArr[2], (CollectView) objArr[8], (ImageView) objArr[10], (ImageView) objArr[13], (ConstraintLayout) objArr[6], (RelativeLayout) objArr[12], (TextView) objArr[3], (TextView) objArr[5], (VerticalScrollView) objArr[4], (MusicView) objArr[11]);
        this.f11866LIl = -1L;
        this.f11857L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
