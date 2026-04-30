package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ActivityLandscapeVideoBindingImpl extends ActivityLandscapeVideoBinding {

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10330I = null;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public static final SparseIntArray f10331iiIIi11;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public long f10332LlLiLL;

    public ActivityLandscapeVideoBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f10330I, f10331iiIIi11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10332LlLiLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10332LlLiLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10332LlLiLL = 1L;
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
        f10331iiIIi11 = sparseIntArray;
        sparseIntArray.put(R$id.player_container, 1);
        sparseIntArray.put(R$id.ll_top_close, 2);
        sparseIntArray.put(R$id.video_detail_close, 3);
        sparseIntArray.put(R$id.video_detail_page_title, 4);
        sparseIntArray.put(R$id.tv_title_video_num, 5);
        sparseIntArray.put(R$id.iv_top_more, 6);
        sparseIntArray.put(R$id.ll_landscape_bottom_controls, 7);
        sparseIntArray.put(R$id.ll_follow_landscape, 8);
        sparseIntArray.put(R$id.iv_follow_landscape, 9);
        sparseIntArray.put(R$id.tv_follow_landscape, 10);
        sparseIntArray.put(R$id.ll_share_landscape, 11);
        sparseIntArray.put(R$id.iv_share_landscape, 12);
        sparseIntArray.put(R$id.tv_share_landscape, 13);
        sparseIntArray.put(R$id.ll_select_episode_landscape, 14);
        sparseIntArray.put(R$id.tv_select_episode_landscape, 15);
    }

    public ActivityLandscapeVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[9], (ImageView) objArr[12], (ImageView) objArr[6], (LinearLayout) objArr[8], (LinearLayout) objArr[7], (LinearLayout) objArr[14], (LinearLayout) objArr[11], (LinearLayout) objArr[2], (FrameLayout) objArr[1], (RelativeLayout) objArr[0], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[13], (TextView) objArr[5], (ImageView) objArr[3], (TextView) objArr[4]);
        this.f10332LlLiLL = -1L;
        this.f10320ILLIi.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
