package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.page.myComment.entity.MyNovelComment;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;
import com.novelah.widget.MyRatingBar;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class ItemMyNovelCommentLayoutBindingImpl extends ItemMyNovelCommentLayoutBinding {

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28667ill1LI1l = null;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static final SparseIntArray f11998lIIiIlL;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public long f28668I1IILIIL;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final RelativeLayout f28669l1Lll;

    public ItemMyNovelCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, f28667ill1LI1l, f11998lIIiIlL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28668I1IILIIL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28668I1IILIIL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28668I1IILIIL = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (2 != i) {
            return false;
        }
        m8503iILLL1((MyNovelComment) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11998lIIiIlL = sparseIntArray;
        sparseIntArray.put(R$id.rl_comment, 1);
        sparseIntArray.put(R$id.ll_comment_top, 2);
        sparseIntArray.put(R$id.civ_comment_pic, 3);
        sparseIntArray.put(R$id.tv_comment_nikename, 4);
        sparseIntArray.put(R$id.star_bar, 5);
        sparseIntArray.put(R$id.tv_comment_praise_count, 6);
        sparseIntArray.put(R$id.ll_give_a_like, 7);
        sparseIntArray.put(R$id.iv_comment_praise, 8);
        sparseIntArray.put(R$id.tv_goodCount, 9);
        sparseIntArray.put(R$id.tv_comment_content, 10);
        sparseIntArray.put(R$id.rl_author_reply, 11);
        sparseIntArray.put(R$id.ll_author_comment_top, 12);
        sparseIntArray.put(R$id.civ_author_pic, 13);
        sparseIntArray.put(R$id.tv_author_penname, 14);
        sparseIntArray.put(R$id.tv_author_edit_time, 15);
        sparseIntArray.put(R$id.tv_author_reply_sign, 16);
        sparseIntArray.put(R$id.tv_author_reply_content, 17);
        sparseIntArray.put(R$id.ll_book_info, 18);
        sparseIntArray.put(R$id.iv_book, 19);
        sparseIntArray.put(R$id.tv_novelName, 20);
        sparseIntArray.put(2131364437, 21);
        sparseIntArray.put(R$id.iv_comment_report_or_delete, 22);
        sparseIntArray.put(R$id.v_comment_bottom_line, 23);
    }

    public ItemMyNovelCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CircleImageView) objArr[13], (CircleImageView) objArr[3], (RoundImageView) objArr[19], (ImageView) objArr[8], (ImageView) objArr[22], (LinearLayout) objArr[12], (LinearLayout) objArr[18], (LinearLayout) objArr[2], (LinearLayout) objArr[7], (RelativeLayout) objArr[11], (RelativeLayout) objArr[1], (MyRatingBar) objArr[5], (TextView) objArr[15], (TextView) objArr[14], (TextView) objArr[17], (TextView) objArr[16], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[21], (TextView) objArr[9], (TextView) objArr[20], (View) objArr[23]);
        this.f28668I1IILIIL = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28669l1Lll = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8503iILLL1(MyNovelComment myNovelComment) {
        this.f28666lL = myNovelComment;
    }
}
