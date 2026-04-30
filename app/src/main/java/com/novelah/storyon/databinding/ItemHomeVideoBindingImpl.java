package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.page.video.FullscreenLandscapeVideo;
import com.novelah.storyon.R$id;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ItemHomeVideoBindingImpl extends ItemHomeVideoBinding {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28631I1IILIIL = null;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final SparseIntArray f28632ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public long f28633l1Lll;

    public ItemHomeVideoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, f28631I1IILIIL, f28632ill1LI1l));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28633l1Lll = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28633l1Lll != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28633l1Lll = 1L;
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
        f28632ill1LI1l = sparseIntArray;
        sparseIntArray.put(R$id.rl, 1);
        sparseIntArray.put(R$id.fl_video, 2);
        sparseIntArray.put(R$id.gsyVideoPlayer, 3);
        sparseIntArray.put(R$id.v_bottom_mask, 4);
        sparseIntArray.put(R$id.fl_bg, 5);
        sparseIntArray.put(R$id.ll_video_info, 6);
        sparseIntArray.put(R$id.video_title, 7);
        sparseIntArray.put(R$id.tag_recyclerview, 8);
        sparseIntArray.put(R$id.video_intro, 9);
        sparseIntArray.put(R$id.video_desc, 10);
        sparseIntArray.put(R$id.ll_right, 11);
        sparseIntArray.put(R$id.ll_follow, 12);
        sparseIntArray.put(R$id.iv_follow, 13);
        sparseIntArray.put(R$id.tv_follow, 14);
        sparseIntArray.put(R$id.ll_comment, 15);
        sparseIntArray.put(R$id.iv_comment, 16);
        sparseIntArray.put(R$id.tv_comment, 17);
        sparseIntArray.put(R$id.ll_share, 18);
        sparseIntArray.put(R$id.iv_share_video, 19);
        sparseIntArray.put(R$id.tv_share, 20);
        sparseIntArray.put(R$id.view_music, 21);
        sparseIntArray.put(R$id.view_landscape, 22);
        sparseIntArray.put(R$id.tv_landscape_switch, 23);
    }

    public ItemHomeVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[5], (FrameLayout) objArr[2], (FullscreenLandscapeVideo) objArr[3], (ImageView) objArr[16], (ImageView) objArr[13], (ImageView) objArr[19], (LinearLayout) objArr[15], (LinearLayout) objArr[12], (ConstraintLayout) objArr[11], (LinearLayout) objArr[18], (LinearLayout) objArr[6], (RelativeLayout) objArr[1], (StateLayout) objArr[0], (RecyclerView) objArr[8], (TextView) objArr[17], (TextView) objArr[14], (TextView) objArr[23], (TextView) objArr[20], (View) objArr[4], (TextView) objArr[10], (ExpandTextView) objArr[9], (TextView) objArr[7], (View) objArr[22], (View) objArr[21]);
        this.f28633l1Lll = -1L;
        this.f28627i1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
