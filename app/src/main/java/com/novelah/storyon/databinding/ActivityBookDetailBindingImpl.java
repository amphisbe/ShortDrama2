package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;
import com.novelah.widget.ExposureLayout;
import com.novelah.widget.InnerTag;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.ResizableImageView;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ActivityBookDetailBindingImpl extends ActivityBookDetailBinding {

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public static final SparseIntArray f28255IIi1II;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10191iliiL = null;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public long f10192Li1IL1;

    public ActivityBookDetailBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 52, f10191iliiL, f28255IIi1II));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10192Li1IL1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10192Li1IL1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10192Li1IL1 = 2L;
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
        m8441iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28255IIi1II = sparseIntArray;
        sparseIntArray.put(R$id.svDpContent, 1);
        sparseIntArray.put(R$id.ll_top, 2);
        sparseIntArray.put(R$id.iv_bg, 3);
        sparseIntArray.put(R$id.iv_bookphoto, 4);
        sparseIntArray.put(R$id.tv_bookname, 5);
        sparseIntArray.put(R$id.rl_more, 6);
        sparseIntArray.put(R$id.tv_bookauthor, 7);
        sparseIntArray.put(R$id.iv_more, 8);
        sparseIntArray.put(R$id.tv_bookstatus, 9);
        sparseIntArray.put(R$id.tv_bookwordsnum, 10);
        sparseIntArray.put(R$id.rl_reward, 11);
        sparseIntArray.put(R$id.iv_reward, 12);
        sparseIntArray.put(R$id.tv_give_reward, 13);
        sparseIntArray.put(R$id.ll_price, 14);
        sparseIntArray.put(R$id.tv_price, 15);
        sparseIntArray.put(R$id.tv_price2, 16);
        sparseIntArray.put(R$id.tv_point_empty, 17);
        sparseIntArray.put(R$id.tv_point, 18);
        sparseIntArray.put(R$id.tv_point_fen, 19);
        sparseIntArray.put(R$id.star_bar, 20);
        sparseIntArray.put(R$id.tv_point_number, 21);
        sparseIntArray.put(R$id.tv_comment_state, 22);
        sparseIntArray.put(R$id.tv_name, 23);
        sparseIntArray.put(R$id.outTagView, 24);
        sparseIntArray.put(R$id.tv_description, 25);
        sparseIntArray.put(R$id.ll_novelmenu, 26);
        sparseIntArray.put(R$id.tvnewchaper, 27);
        sparseIntArray.put(R$id.ll_shuping, 28);
        sparseIntArray.put(R$id.ll_toShuping, 29);
        sparseIntArray.put(R$id.tv_shupingCounter, 30);
        sparseIntArray.put(R$id.rv_shuping, 31);
        sparseIntArray.put(R$id.ll_video, 32);
        sparseIntArray.put(R$id.rv_video, 33);
        sparseIntArray.put(R$id.exposureLayout, 34);
        sparseIntArray.put(R$id.ll_guess_u_like, 35);
        sparseIntArray.put(R$id.rv_guess_u_like, 36);
        sparseIntArray.put(R$id.rl_title, 37);
        sparseIntArray.put(R$id.ll_back, 38);
        sparseIntArray.put(R$id.iv_back, 39);
        sparseIntArray.put(R$id.tv_title, 40);
        sparseIntArray.put(R$id.ll_download_top, 41);
        sparseIntArray.put(R$id.iv_download_bt, 42);
        sparseIntArray.put(R$id.ll_share, 43);
        sparseIntArray.put(R$id.iv_share, 44);
        sparseIntArray.put(R$id.ll_more, 45);
        sparseIntArray.put(R$id.iv_top_more, 46);
        sparseIntArray.put(R$id.ll_bottom, 47);
        sparseIntArray.put(R$id.llDpAddBookShelf, 48);
        sparseIntArray.put(R$id.tvDpAddBookShelf, 49);
        sparseIntArray.put(R$id.llread, 50);
        sparseIntArray.put(R$id.tv_read, 51);
    }

    public ActivityBookDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ExposureLayout) objArr[34], (ImageView) objArr[39], (ResizableImageView) objArr[3], (RoundImageView) objArr[4], (ImageView) objArr[42], (ImageView) objArr[8], (ImageView) objArr[12], (ImageView) objArr[44], (ImageView) objArr[46], (LinearLayout) objArr[38], (LinearLayout) objArr[47], (LinearLayout) objArr[41], (LinearLayout) objArr[48], (LinearLayout) objArr[35], (LinearLayout) objArr[45], (LinearLayout) objArr[26], (LinearLayout) objArr[14], (LinearLayout) objArr[43], (LinearLayout) objArr[28], (LinearLayout) objArr[29], (RelativeLayout) objArr[2], (LinearLayout) objArr[32], (LinearLayout) objArr[50], (InnerTag) objArr[24], (RelativeLayout) objArr[0], (RelativeLayout) objArr[6], (RelativeLayout) objArr[11], (RelativeLayout) objArr[37], (RecyclerView) objArr[36], (RecyclerView) objArr[31], (RecyclerView) objArr[33], (MyRatingBar) objArr[20], (NestedScrollView) objArr[1], (TextView) objArr[7], (TextView) objArr[5], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[22], (ExpandTextView) objArr[25], (TextView) objArr[49], (TextView) objArr[13], (TextView) objArr[23], (TextView) objArr[18], (TextView) objArr[17], (TextView) objArr[19], (TextView) objArr[21], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[51], (TextView) objArr[30], (TextView) objArr[40], (TextView) objArr[27]);
        this.f10192Li1IL1 = -1L;
        this.f28250l1Lll.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8441iILLL1(String str) {
        this.f10189ili = str;
    }
}
