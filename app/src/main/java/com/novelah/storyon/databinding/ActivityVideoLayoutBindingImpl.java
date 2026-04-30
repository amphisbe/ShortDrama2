package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.AdSupportCreationView;
import com.novelah.widget.LockableViewPager2Overlay;
import com.novelah.widget.MaxHeightRelativeLayout;
import com.novelah.widget.PlayGalleryView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivityVideoLayoutBindingImpl extends ActivityVideoLayoutBinding {

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28393LIlLi = null;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public static final SparseIntArray f28394lI1I1;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public long f28395LII;

    public ActivityVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 41, f28393LIlLi, f28394lI1I1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28395LII = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28395LII != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28395LII = 1L;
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
        f28394lI1I1 = sparseIntArray;
        sparseIntArray.put(R$id.sl_root, 1);
        sparseIntArray.put(R$id.rl, 2);
        sparseIntArray.put(R$id.view, 3);
        sparseIntArray.put(R$id.lockableViewPager2Overlay, 4);
        sparseIntArray.put(R$id.view_pager2, 5);
        sparseIntArray.put(R$id.ll_top_close, 6);
        sparseIntArray.put(R$id.video_detail_close, 7);
        sparseIntArray.put(R$id.video_detail_page_title, 8);
        sparseIntArray.put(R$id.tv_title_video_num, 9);
        sparseIntArray.put(R$id.iv_top_more, 10);
        sparseIntArray.put(R$id.v_bottom_mask, 11);
        sparseIntArray.put(R$id.ll_right, 12);
        sparseIntArray.put(R$id.ll_follow, 13);
        sparseIntArray.put(R$id.iv_follow, 14);
        sparseIntArray.put(R$id.tv_follow, 15);
        sparseIntArray.put(R$id.ll_comment, 16);
        sparseIntArray.put(R$id.iv_comment, 17);
        sparseIntArray.put(R$id.tv_comment, 18);
        sparseIntArray.put(R$id.ll_share, 19);
        sparseIntArray.put(R$id.iv_share_video, 20);
        sparseIntArray.put(R$id.tv_share, 21);
        sparseIntArray.put(R$id.view_music, 22);
        sparseIntArray.put(R$id.tv_video_title, 23);
        sparseIntArray.put(R$id.tv_ad_free, 24);
        sparseIntArray.put(R$id.view_support_creation, 25);
        sparseIntArray.put(R$id.layout_bottom_video, 26);
        sparseIntArray.put(R$id.iv_video_list, 27);
        sparseIntArray.put(R$id.tv_video_select, 28);
        sparseIntArray.put(R$id.tv_select_video, 29);
        sparseIntArray.put(R$id.ll_landscape_bottom_controls, 30);
        sparseIntArray.put(R$id.ll_follow_landscape, 31);
        sparseIntArray.put(R$id.iv_follow_landscape, 32);
        sparseIntArray.put(R$id.tv_follow_landscape, 33);
        sparseIntArray.put(R$id.ll_share_landscape, 34);
        sparseIntArray.put(R$id.iv_share_landscape, 35);
        sparseIntArray.put(R$id.tv_share_landscape, 36);
        sparseIntArray.put(R$id.ll_select_episode_landscape, 37);
        sparseIntArray.put(R$id.tv_select_episode_landscape, 38);
        sparseIntArray.put(R$id.dragParentView, 39);
        sparseIntArray.put(R$id.playGalleryView, 40);
    }

    public ActivityVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[39], (ImageView) objArr[17], (ImageView) objArr[14], (ImageView) objArr[32], (ImageView) objArr[35], (ImageView) objArr[20], (ImageView) objArr[10], (ImageView) objArr[27], (MaxHeightRelativeLayout) objArr[26], (LinearLayout) objArr[16], (LinearLayout) objArr[13], (LinearLayout) objArr[31], (LinearLayout) objArr[30], (ConstraintLayout) objArr[12], (LinearLayout) objArr[37], (LinearLayout) objArr[19], (LinearLayout) objArr[34], (LinearLayout) objArr[6], (LockableViewPager2Overlay) objArr[4], (PlayGalleryView) objArr[40], (RelativeLayout) objArr[2], (RelativeLayout) objArr[0], (StateLayout) objArr[1], (TextView) objArr[24], (TextView) objArr[18], (TextView) objArr[15], (TextView) objArr[33], (TextView) objArr[38], (TextView) objArr[29], (TextView) objArr[21], (TextView) objArr[36], (TextView) objArr[9], (TextView) objArr[28], (TextView) objArr[23], (View) objArr[11], (ImageView) objArr[7], (TextView) objArr[8], (View) objArr[3], (View) objArr[22], (ViewPager2) objArr[5], (AdSupportCreationView) objArr[25]);
        this.f28395LII = -1L;
        this.f10576i11i.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
