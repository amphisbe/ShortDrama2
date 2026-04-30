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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityBookTypeLayoutBindingImpl extends ActivityBookTypeLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f10199I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10200iI1iI = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28256LLL;

    public ActivityBookTypeLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f10200iI1iI, f10199I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28256LLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28256LLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28256LLL = 2L;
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
        m8442iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10199I1L11L = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.fl_content, 2);
        sparseIntArray.put(R$id.prl_root, 3);
        sparseIntArray.put(R$id.rv_book_type, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityBookTypeLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[2];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[3];
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        RecyclerView recyclerView = (RecyclerView) objArr[4];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, frameLayout, pageRefreshLayout, linearLayout, recyclerView, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null);
        this.f28256LLL = -1L;
        this.f10194L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8442iILLL1(String str) {
        this.f10197lliiI1 = str;
    }
}
