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
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ActivityVipSubLayoutBindingImpl extends ActivityVipSubLayoutBinding {

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10596lIIiIlL = null;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static final SparseIntArray f10597i11LL;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final ConstraintLayout f28404I1IILIIL;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public long f28405ill1LI1l;

    public ActivityVipSubLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, f10596lIIiIlL, f10597i11LL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28405ill1LI1l = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28405ill1LI1l != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28405ill1LI1l = 1L;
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
        f10597i11LL = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 2);
        sparseIntArray.put(R$id.fl_content, 3);
        sparseIntArray.put(R$id.prl_root, 4);
        sparseIntArray.put(R$id.rl_vip_top, 5);
        sparseIntArray.put(R$id.civ_user_photo, 6);
        sparseIntArray.put(R$id.tv_user_name, 7);
        sparseIntArray.put(R$id.tv_user_code, 8);
        sparseIntArray.put(R$id.iv_vip_no_ad, 9);
        sparseIntArray.put(R$id.iv_vip_watch, 10);
        sparseIntArray.put(R$id.iv_vip_logo, 11);
        sparseIntArray.put(R$id.tv_vip_package, 12);
        sparseIntArray.put(R$id.recyclerView, 13);
        sparseIntArray.put(R$id.tv_sub_desc, 14);
        sparseIntArray.put(R$id.tv_sub_desc1, 15);
        sparseIntArray.put(R$id.tv_sub_desc2, 16);
        sparseIntArray.put(R$id.tv_sub_desc3, 17);
        sparseIntArray.put(R$id.tv_sub_desc4, 18);
        sparseIntArray.put(R$id.rl_chat, 19);
        sparseIntArray.put(R$id.rl_customer_service, 20);
        sparseIntArray.put(R$id.iv_arrow_left, 21);
        sparseIntArray.put(R$id.iv_arrow_right, 22);
        sparseIntArray.put(R$id.tv_customer_service, 23);
        sparseIntArray.put(R$id.tv_chat_tip, 24);
        sparseIntArray.put(R$id.recycler_chat, 25);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityVipSubLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        CircleImageView circleImageView = (CircleImageView) objArr[6];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[3];
        ImageView imageView = (ImageView) objArr[21];
        ImageView imageView2 = (ImageView) objArr[22];
        ImageView imageView3 = (ImageView) objArr[11];
        ImageView imageView4 = (ImageView) objArr[9];
        ImageView imageView5 = (ImageView) objArr[10];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[4];
        RecyclerView recyclerView = (RecyclerView) objArr[25];
        RecyclerView recyclerView2 = (RecyclerView) objArr[13];
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[19];
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[20];
        RelativeLayout relativeLayout4 = (RelativeLayout) objArr[5];
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        Object obj = objArr[2];
        super(dataBindingComponent, view, 0, circleImageView, relativeLayout, imageView, imageView2, imageView3, imageView4, imageView5, pageRefreshLayout, recyclerView, recyclerView2, relativeLayout2, relativeLayout3, relativeLayout4, linearLayout, obj != null ? UicompTitleBarWhiteBgHomeBinding.bind((View) obj) : null, (TextView) objArr[24], (TextView) objArr[23], (TextView) objArr[14], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[18], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[12]);
        this.f28405ill1LI1l = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28404I1IILIIL = constraintLayout;
        constraintLayout.setTag(null);
        this.f10590ili11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
