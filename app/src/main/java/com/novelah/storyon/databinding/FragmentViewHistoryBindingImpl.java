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
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class FragmentViewHistoryBindingImpl extends FragmentViewHistoryBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28574i1 = null;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SparseIntArray f11578ili11;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f28575iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f11579li11;

    public FragmentViewHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28574i1, f11578ili11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28575iIilII1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28575iIilII1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28575iIilII1 = 2L;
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
        m8493iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11578ili11 = sparseIntArray;
        sparseIntArray.put(R$id.prl_root, 1);
        sparseIntArray.put(R$id.rv_common, 2);
        sparseIntArray.put(R$id.rl_edit_his, 3);
        sparseIntArray.put(R$id.ll_select_all, 4);
        sparseIntArray.put(R$id.iv_select_all, 5);
        sparseIntArray.put(R$id.tv_select_all, 6);
        sparseIntArray.put(R$id.ll_delete_follow, 7);
        sparseIntArray.put(R$id.iv_delete, 8);
        sparseIntArray.put(R$id.tv_delete, 9);
    }

    public FragmentViewHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (ImageView) objArr[5], (LinearLayout) objArr[7], (LinearLayout) objArr[4], (PageRefreshLayout) objArr[1], (RelativeLayout) objArr[3], (RecyclerView) objArr[2], (TextView) objArr[9], (TextView) objArr[6]);
        this.f28575iIilII1 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f11579li11 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8493iILLL1(String str) {
        this.f11571ILLIi = str;
    }
}
