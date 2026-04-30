package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.NestedWebView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class FrgWebPageLayoutBindingImpl extends FrgWebPageLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11592I1L11L = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final SparseIntArray f11593ILLIi;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28577LLL;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f11594iI1iI;

    public FrgWebPageLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f11592I1L11L, f11593ILLIi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11594iI1iI = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11594iI1iI != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11594iI1iI = 2L;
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
        m8495iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11593ILLIi = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(2131363333, 2);
        sparseIntArray.put(R$id.fl_content, 3);
        sparseIntArray.put(R$id.prl_root, 4);
        sparseIntArray.put(R$id.view_login_fragment_phone, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FrgWebPageLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[3];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[4];
        ProgressBar progressBar = (ProgressBar) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, frameLayout, pageRefreshLayout, progressBar, obj != null ? UicompTitleBarWhiteBgHomeWorkBinding.bind((View) obj) : null, (NestedWebView) objArr[5]);
        this.f11594iI1iI = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28577LLL = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8495iILLL1(String str) {
        this.f11590lliiI1 = str;
    }
}
