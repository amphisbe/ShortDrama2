package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;
import com.novelah.widget.NestedScrollableHost;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ItemTaskcenterReadBookVideoPointLayoutBindingImpl extends ItemTaskcenterReadBookVideoPointLayoutBinding {

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static final SparseIntArray f28728l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28729lL = null;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public long f28730L1iI1;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final RelativeLayout f12330i11i;

    public ItemTaskcenterReadBookVideoPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, f28729lL, f28728l1Lll));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28730L1iI1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28730L1iI1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28730L1iI1 = 2L;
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
        m8507iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28728l1Lll = sparseIntArray;
        sparseIntArray.put(R$id.tv_watch_some, 1);
        sparseIntArray.put(R$id.ll_task_watch_top, 2);
        sparseIntArray.put(R$id.iv_earn_point_count, 3);
        sparseIntArray.put(R$id.tv_count_point, 4);
        sparseIntArray.put(R$id.tv_go_watch, 5);
        sparseIntArray.put(R$id.tv_watch_tip, 6);
        sparseIntArray.put(R$id.ns_watch_task, 7);
        sparseIntArray.put(R$id.recycler_watch_task, 8);
        sparseIntArray.put(R$id.rl_other_watch_task, 9);
        sparseIntArray.put(R$id.tv_watch_some_other, 10);
        sparseIntArray.put(R$id.ll_task_watch_top_other, 11);
        sparseIntArray.put(R$id.iv_earn_point_count_other, 12);
        sparseIntArray.put(R$id.tv_count_point_other, 13);
        sparseIntArray.put(R$id.tv_watch_tip_other, 14);
        sparseIntArray.put(R$id.rl_task_pro, 15);
        sparseIntArray.put(R$id.pro_other, 16);
        sparseIntArray.put(R$id.rl_reward_and_count_other, 17);
        sparseIntArray.put(R$id.iv_progress_gold, 18);
        sparseIntArray.put(R$id.tv_curPartTotalGold, 19);
        sparseIntArray.put(R$id.tv_go_watch_other, 20);
    }

    public ItemTaskcenterReadBookVideoPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[12], (ImageView) objArr[18], (LinearLayout) objArr[2], (LinearLayout) objArr[11], (NestedScrollableHost) objArr[7], (ProgressBar) objArr[16], (RecyclerView) objArr[8], (RelativeLayout) objArr[9], (RelativeLayout) objArr[17], (RelativeLayout) objArr[15], (TextView) objArr[4], (TextView) objArr[13], (TextView) objArr[19], (TextView) objArr[5], (TextView) objArr[20], (TextView) objArr[1], (TextView) objArr[10], (TextView) objArr[6], (TextView) objArr[14]);
        this.f28730L1iI1 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f12330i11i = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8507iILLL1(String str) {
        this.f28723I1 = str;
    }
}
