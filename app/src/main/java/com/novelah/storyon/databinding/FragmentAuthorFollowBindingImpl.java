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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class FragmentAuthorFollowBindingImpl extends FragmentAuthorFollowBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11317ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f11318li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f11319I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11320iI1iI;

    public FragmentAuthorFollowBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f11317ILLIi, f11318li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11319I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11319I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11319I1L11L = 2L;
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
        m8470iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11318li11 = sparseIntArray;
        sparseIntArray.put(R$id.rl_top_follow, 1);
        sparseIntArray.put(R$id.tv_total_follow, 2);
        sparseIntArray.put(R$id.iv_edit_follow, 3);
        sparseIntArray.put(R$id.tv_cancel, 4);
        sparseIntArray.put(R$id.prl_root, 5);
        sparseIntArray.put(R$id.rv_author, 6);
    }

    public FragmentAuthorFollowBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (PageRefreshLayout) objArr[5], (RelativeLayout) objArr[1], (RecyclerView) objArr[6], (TextView) objArr[4], (TextView) objArr[2]);
        this.f11319I1L11L = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f11320iI1iI = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8470iILLL1(String str) {
        this.f28501LLL = str;
    }
}
