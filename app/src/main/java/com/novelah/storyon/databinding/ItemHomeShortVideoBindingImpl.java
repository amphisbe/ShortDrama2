package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemHomeShortVideoBindingImpl extends ItemHomeShortVideoBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28623I1 = null;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public static final SparseIntArray f11888i11i;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public long f11889iILilI;

    public ItemHomeShortVideoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, f28623I1, f11888i11i));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11889iILilI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11889iILilI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11889iILilI = 1L;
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
        f11888i11i = sparseIntArray;
        sparseIntArray.put(R$id.fl_fragment, 1);
        sparseIntArray.put(R$id.fl_bg, 2);
        sparseIntArray.put(R$id.ll_video_info, 3);
        sparseIntArray.put(R$id.video_title, 4);
        sparseIntArray.put(R$id.tag_recyclerview, 5);
        sparseIntArray.put(R$id.video_intro, 6);
        sparseIntArray.put(R$id.video_desc, 7);
        sparseIntArray.put(R$id.ll_right, 8);
        sparseIntArray.put(R$id.ll_follow, 9);
        sparseIntArray.put(R$id.iv_follow, 10);
        sparseIntArray.put(R$id.tv_follow, 11);
        sparseIntArray.put(R$id.ll_comment, 12);
        sparseIntArray.put(R$id.iv_comment, 13);
        sparseIntArray.put(R$id.tv_comment, 14);
        sparseIntArray.put(R$id.ll_share, 15);
        sparseIntArray.put(R$id.iv_share_video, 16);
        sparseIntArray.put(R$id.tv_share, 17);
        sparseIntArray.put(R$id.view_music, 18);
    }

    public ItemHomeShortVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[2], (FrameLayout) objArr[1], (ImageView) objArr[13], (ImageView) objArr[10], (ImageView) objArr[16], (LinearLayout) objArr[12], (LinearLayout) objArr[9], (ConstraintLayout) objArr[8], (LinearLayout) objArr[15], (LinearLayout) objArr[3], (StateLayout) objArr[0], (RecyclerView) objArr[5], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[17], (TextView) objArr[7], (ExpandTextView) objArr[6], (TextView) objArr[4], (View) objArr[18]);
        this.f11889iILilI = -1L;
        this.f11886li11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
