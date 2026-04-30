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
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivityNovelCommentListBindingImpl extends ActivityNovelCommentListBinding {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28299I1IILIIL = null;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final SparseIntArray f28300ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public long f28301l1Lll;

    public ActivityNovelCommentListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, f28299I1IILIIL, f28300ill1LI1l));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28301l1Lll = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28301l1Lll != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28301l1Lll = 2L;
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
        m8453iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28300ill1LI1l = sparseIntArray;
        sparseIntArray.put(R$id.rl_title, 1);
        sparseIntArray.put(R$id.img_back, 2);
        sparseIntArray.put(R$id.tv_title, 3);
        sparseIntArray.put(R$id.img_help, 4);
        sparseIntArray.put(R$id.rl_author, 5);
        sparseIntArray.put(R$id.iv_avatar, 6);
        sparseIntArray.put(R$id.tv_name, 7);
        sparseIntArray.put(R$id.tv_funs, 8);
        sparseIntArray.put(R$id.rl_follow, 9);
        sparseIntArray.put(R$id.iv, 10);
        sparseIntArray.put(R$id.tv_follow, 11);
        sparseIntArray.put(R$id.ttt, 12);
        sparseIntArray.put(R$id.tv_point_empty, 13);
        sparseIntArray.put(R$id.tv_point, 14);
        sparseIntArray.put(R$id.tv_point_fen, 15);
        sparseIntArray.put(R$id.bigStarBar, 16);
        sparseIntArray.put(R$id.tv_point_number, 17);
        sparseIntArray.put(R$id.tv_comment_state, 18);
        sparseIntArray.put(R$id.tttt, 19);
        sparseIntArray.put(R$id.fl_video_list, 20);
        sparseIntArray.put(R$id.prl_root, 21);
        sparseIntArray.put(R$id.base_recyclerView, 22);
    }

    public ActivityNovelCommentListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[22], (MyRatingBar) objArr[16], (FrameLayout) objArr[20], (ImageView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[10], (RoundImageView) objArr[6], (PageRefreshLayout) objArr[21], (RelativeLayout) objArr[5], (RelativeLayout) objArr[9], (RelativeLayout) objArr[1], (LinearLayout) objArr[0], (RelativeLayout) objArr[12], (TextView) objArr[19], (TextView) objArr[18], (TextView) objArr[11], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[14], (TextView) objArr[13], (TextView) objArr[15], (TextView) objArr[17], (TextView) objArr[3]);
        this.f28301l1Lll = -1L;
        this.f28297iIilII1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8453iILLL1(String str) {
        this.f28298lL = str;
    }
}
