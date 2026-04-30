package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ItemTaskcenterReadEarnPointLayoutBindingImpl extends ItemTaskcenterReadEarnPointLayoutBinding {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final SparseIntArray f12341LIl;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f12342ili11 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f28732i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RelativeLayout f28733iIilII1;

    public ItemTaskcenterReadEarnPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f12342ili11, f12341LIl));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28732i1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28732i1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28732i1 = 2L;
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
        m8508iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12341LIl = sparseIntArray;
        sparseIntArray.put(R$id.rl_shiwan_content, 1);
        sparseIntArray.put(R$id.rl_container, 2);
        sparseIntArray.put(R$id.ll_title, 3);
        sparseIntArray.put(R$id.iv_gold_challenge, 4);
        sparseIntArray.put(R$id.ll_tips, 5);
        sparseIntArray.put(R$id.tv_title, 6);
        sparseIntArray.put(R$id.tv_total_point, 7);
        sparseIntArray.put(R$id.tv_guize, 8);
        sparseIntArray.put(R$id.tv_task_item_do, 9);
        sparseIntArray.put(R$id.recyclerView, 10);
    }

    public ItemTaskcenterReadEarnPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (LinearLayout) objArr[5], (LinearLayout) objArr[3], (RecyclerView) objArr[10], (RelativeLayout) objArr[2], (RelativeLayout) objArr[1], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[7]);
        this.f28732i1 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28733iIilII1 = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8508iILLL1(String str) {
        this.f12339li11 = str;
    }
}
