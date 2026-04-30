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
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.discretescrollview.DiscreteScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ActivityWordCollectTaskLayoutBindingImpl extends ActivityWordCollectTaskLayoutBinding {

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public static final SparseIntArray f10615iIl1il;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10616i11LL = null;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public long f10617lIIiIlL;

    public ActivityWordCollectTaskLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, f10616i11LL, f10615iIl1il));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10617lIIiIlL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10617lIIiIlL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10617lIIiIlL = 2L;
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
        m8464iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10615iIl1il = sparseIntArray;
        sparseIntArray.put(R$id.rl_top_title, 1);
        sparseIntArray.put(R$id.iv_back, 2);
        sparseIntArray.put(R$id.tv_task_time, 3);
        sparseIntArray.put(R$id.iv_card_record, 4);
        sparseIntArray.put(R$id.prl_root, 5);
        sparseIntArray.put(R$id.nestedScrollView, 6);
        sparseIntArray.put(R$id.rl_top, 7);
        sparseIntArray.put(R$id.tv_task_time_show, 8);
        sparseIntArray.put(R$id.tv_task_name, 9);
        sparseIntArray.put(R$id.tv_task_reward, 10);
        sparseIntArray.put(R$id.rl_bottom, 11);
        sparseIntArray.put(R$id.ds_recyclerview, 12);
        sparseIntArray.put(R$id.rl_cover, 13);
        sparseIntArray.put(R$id.tv_compound_count, 14);
        sparseIntArray.put(R$id.tv_countdown_time, 15);
        sparseIntArray.put(R$id.tv_open_all_card, 16);
        sparseIntArray.put(R$id.rl_get_now, 17);
        sparseIntArray.put(R$id.my_card, 18);
        sparseIntArray.put(R$id.tv_get_now, 19);
        sparseIntArray.put(R$id.rcv_card, 20);
        sparseIntArray.put(R$id.rl_task_explain, 21);
        sparseIntArray.put(R$id.iv_help, 22);
        sparseIntArray.put(R$id.tv_task_count, 23);
        sparseIntArray.put(R$id.tv_task_update, 24);
        sparseIntArray.put(R$id.iv_more, 25);
    }

    public ActivityWordCollectTaskLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (DiscreteScrollView) objArr[12], (ImageView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[22], (ImageView) objArr[25], (TextView) objArr[18], (NestedScrollView) objArr[6], (PageRefreshLayout) objArr[5], (RecyclerView) objArr[20], (RelativeLayout) objArr[11], (RelativeLayout) objArr[13], (RelativeLayout) objArr[17], (RelativeLayout) objArr[21], (LinearLayout) objArr[7], (RelativeLayout) objArr[1], (LinearLayout) objArr[0], (TextView) objArr[14], (TextView) objArr[15], (TextView) objArr[19], (TextView) objArr[16], (TextView) objArr[23], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[24]);
        this.f10617lIIiIlL = -1L;
        this.f28411iI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8464iILLL1(String str) {
        this.f28413ill1LI1l = str;
    }
}
