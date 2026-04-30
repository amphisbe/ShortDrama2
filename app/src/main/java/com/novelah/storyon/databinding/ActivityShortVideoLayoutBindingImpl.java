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
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.AdSupportCreationView;
import com.novelah.widget.MaxHeightRelativeLayout;
import com.novelah.widget.PlayGalleryView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ActivityShortVideoLayoutBindingImpl extends ActivityShortVideoLayoutBinding {

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public static final SparseIntArray f28356LI11;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10500iIl1il = null;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public long f10501i11LL;

    public ActivityShortVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, f10500iIl1il, f28356LI11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10501i11LL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10501i11LL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10501i11LL = 2L;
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
        m8460iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28356LI11 = sparseIntArray;
        sparseIntArray.put(R$id.sl_root, 1);
        sparseIntArray.put(R$id.rl, 2);
        sparseIntArray.put(R$id.video_item_player, 3);
        sparseIntArray.put(R$id.ll_top_close, 4);
        sparseIntArray.put(R$id.video_detail_close, 5);
        sparseIntArray.put(R$id.video_detail_page_title, 6);
        sparseIntArray.put(R$id.tv_title_video_num, 7);
        sparseIntArray.put(R$id.iv_top_more, 8);
        sparseIntArray.put(R$id.ll_right, 9);
        sparseIntArray.put(R$id.ll_follow, 10);
        sparseIntArray.put(R$id.iv_follow, 11);
        sparseIntArray.put(R$id.tv_follow, 12);
        sparseIntArray.put(R$id.ll_comment, 13);
        sparseIntArray.put(R$id.iv_comment, 14);
        sparseIntArray.put(R$id.tv_comment, 15);
        sparseIntArray.put(R$id.ll_share, 16);
        sparseIntArray.put(R$id.iv_share_video, 17);
        sparseIntArray.put(R$id.tv_share, 18);
        sparseIntArray.put(R$id.view_music, 19);
        sparseIntArray.put(R$id.view_support_creation, 20);
        sparseIntArray.put(R$id.layout_bottom_video, 21);
        sparseIntArray.put(R$id.iv_video_list, 22);
        sparseIntArray.put(R$id.tv_video_select, 23);
        sparseIntArray.put(R$id.tv_select_video, 24);
        sparseIntArray.put(R$id.dragParentView, 25);
        sparseIntArray.put(R$id.playGalleryView, 26);
    }

    public ActivityShortVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[25], (ImageView) objArr[14], (ImageView) objArr[11], (ImageView) objArr[17], (ImageView) objArr[8], (ImageView) objArr[22], (MaxHeightRelativeLayout) objArr[21], (LinearLayout) objArr[13], (LinearLayout) objArr[10], (ConstraintLayout) objArr[9], (LinearLayout) objArr[16], (LinearLayout) objArr[4], (PlayGalleryView) objArr[26], (RelativeLayout) objArr[2], (RelativeLayout) objArr[0], (StateLayout) objArr[1], (TextView) objArr[15], (TextView) objArr[12], (TextView) objArr[24], (TextView) objArr[18], (TextView) objArr[7], (TextView) objArr[23], (ImageView) objArr[5], (TextView) objArr[6], (FrameLayout) objArr[3], (View) objArr[19], (AdSupportCreationView) objArr[20]);
        this.f10501i11LL = -1L;
        this.f10487LIl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8460iILLL1(String str) {
        this.f10495lIIiIlL = str;
    }
}
