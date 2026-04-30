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
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.MaxHeightRelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class FragmentErrorRewardedVoteLayoutBindingImpl extends FragmentErrorRewardedVoteLayoutBinding {

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28534L1iI1 = null;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static final SparseIntArray f28535lL;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public long f11430i11i;

    public FragmentErrorRewardedVoteLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, f28534L1iI1, f28535lL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11430i11i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11430i11i != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11430i11i = 2L;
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
        m8479iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28535lL = sparseIntArray;
        sparseIntArray.put(R$id.rl_top_bar, 1);
        sparseIntArray.put(R$id.title_iv_left_image, 2);
        sparseIntArray.put(R$id.title_tv_title, 3);
        sparseIntArray.put(R$id.title_iv_right_image, 4);
        sparseIntArray.put(R$id.fl_vote_content, 5);
        sparseIntArray.put(R$id.fl_article_list, 6);
        sparseIntArray.put(R$id.tv_original_content_tip, 7);
        sparseIntArray.put(R$id.tv_original_content_top, 8);
        sparseIntArray.put(R$id.sl_root, 9);
        sparseIntArray.put(R$id.fl_center_vote, 10);
        sparseIntArray.put(R$id.rl_center_vote, 11);
        sparseIntArray.put(R$id.rv_vote, 12);
        sparseIntArray.put(R$id.rl_click_read_more, 13);
        sparseIntArray.put(R$id.fl_vote_top_bg, 14);
        sparseIntArray.put(R$id.tv_original_content_bottom, 15);
        sparseIntArray.put(R$id.rl_vote_bottom, 16);
        sparseIntArray.put(R$id.ll_submit_vote, 17);
        sparseIntArray.put(R$id.tv_submit_vote, 18);
        sparseIntArray.put(R$id.tv_vote_rewarded_tip, 19);
    }

    public FragmentErrorRewardedVoteLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RelativeLayout) objArr[6], (FrameLayout) objArr[10], (FrameLayout) objArr[5], (FrameLayout) objArr[14], (LinearLayout) objArr[0], (LinearLayout) objArr[17], (MaxHeightRelativeLayout) objArr[11], (RelativeLayout) objArr[13], (RelativeLayout) objArr[1], (RelativeLayout) objArr[16], (RecyclerView) objArr[12], (StateLayout) objArr[9], (ImageView) objArr[2], (ImageView) objArr[4], (TextView) objArr[3], (TextView) objArr[15], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[18], (TextView) objArr[19]);
        this.f11430i11i = -1L;
        this.f11415IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8479iILLL1(String str) {
        this.f28529I1 = str;
    }
}
