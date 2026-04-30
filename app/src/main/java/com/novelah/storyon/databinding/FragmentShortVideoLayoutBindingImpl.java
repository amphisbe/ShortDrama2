package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class FragmentShortVideoLayoutBindingImpl extends FragmentShortVideoLayoutBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11537ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f11538li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f11539I1L11L;

    public FragmentShortVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f11537ILLIi, f11538li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11539I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11539I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11539I1L11L = 2L;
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
        m8489iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11538li11 = sparseIntArray;
        sparseIntArray.put(R$id.rl_top, 1);
        sparseIntArray.put(R$id.prl_root, 2);
        sparseIntArray.put(R$id.rv_book, 3);
        sparseIntArray.put(R$id.ll_bottom_guide, 4);
        sparseIntArray.put(R$id.gtv_video_history_guide, 5);
        sparseIntArray.put(R$id.gtv_guide, 6);
    }

    public FragmentShortVideoLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (GuideTaskView) objArr[6], (GuideBookHistoryView) objArr[5], (LinearLayout) objArr[4], (RelativeLayout) objArr[0], (PageRefreshLayout) objArr[2], (RelativeLayout) objArr[1], (RecyclerView) objArr[3]);
        this.f11539I1L11L = -1L;
        this.f11532LlIl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8489iILLL1(String str) {
        this.f11533iI1iI = str;
    }
}
