package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class FragmentTaskcenterLayoutBindingImpl extends FragmentTaskcenterLayoutBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11559ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f11560li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f11561I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11562iI1iI;

    public FragmentTaskcenterLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f11559ILLIi, f11560li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11561I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11561I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11561I1L11L = 2L;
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
        m8491iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11560li11 = sparseIntArray;
        sparseIntArray.put(R$id.srl_taskcenter, 1);
        sparseIntArray.put(R$id.srv_taskcenter, 2);
        sparseIntArray.put(R$id.ll_ad_view, 3);
        sparseIntArray.put(R$id.rl_dialog_bg, 4);
        sparseIntArray.put(R$id.iv_popup_bg, 5);
        sparseIntArray.put(R$id.iv_dialog_close, 6);
    }

    public FragmentTaskcenterLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[6], (ImageView) objArr[5], (LinearLayout) objArr[3], (RelativeLayout) objArr[4], (PageRefreshLayout) objArr[1], (RecyclerView) objArr[2]);
        this.f11561I1L11L = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f11562iI1iI = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8491iILLL1(String str) {
        this.f28571LLL = str;
    }
}
