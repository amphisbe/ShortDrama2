package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class HomeMyColumnLayoutBindingImpl extends HomeMyColumnLayoutBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11623ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f11624li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f11625I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f11626iI1iI;

    public HomeMyColumnLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f11623ILLIi, f11624li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11625I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11625I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11625I1L11L = 2L;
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
        m8496iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11624li11 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 2);
        sparseIntArray.put(R$id.home_my_column_recycler, 3);
        sparseIntArray.put(R$id.tv_select_tip, 4);
        sparseIntArray.put(R$id.rv_language_set, 5);
        sparseIntArray.put(R$id.tv_save, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HomeMyColumnLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        RecyclerView recyclerView = (RecyclerView) objArr[3];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        RecyclerView recyclerView2 = (RecyclerView) objArr[5];
        Object obj = objArr[2];
        super(dataBindingComponent, view, 0, recyclerView, relativeLayout, recyclerView2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[6], (TextView) objArr[4]);
        this.f11625I1L11L = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f11626iI1iI = linearLayout;
        linearLayout.setTag(null);
        this.f11622.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8496iILLL1(String str) {
        this.f28580LLL = str;
    }
}
