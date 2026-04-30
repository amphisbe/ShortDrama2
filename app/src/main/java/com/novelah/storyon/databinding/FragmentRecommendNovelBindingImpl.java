package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class FragmentRecommendNovelBindingImpl extends FragmentRecommendNovelBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11527I1L11L = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final SparseIntArray f11528ILLIi;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f11529iI1iI;

    public FragmentRecommendNovelBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f11527I1L11L, f11528ILLIi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11529iI1iI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11529iI1iI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11529iI1iI = 2L;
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
        m8488iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11528ILLIi = sparseIntArray;
        sparseIntArray.put(R$id.prl_root, 1);
        sparseIntArray.put(R$id.rv_book_recommend, 2);
        sparseIntArray.put(R$id.ll_bottom_guide, 3);
        sparseIntArray.put(R$id.gtv_book_history_guide, 4);
        sparseIntArray.put(R$id.gtv_guide, 5);
    }

    public FragmentRecommendNovelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[0], (GuideBookHistoryView) objArr[4], (GuideTaskView) objArr[5], (LinearLayout) objArr[3], (PageRefreshLayout) objArr[1], (RecyclerView) objArr[2]);
        this.f11529iI1iI = -1L;
        this.f11524ill.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8488iILLL1(String str) {
        this.f28565LLL = str;
    }
}
