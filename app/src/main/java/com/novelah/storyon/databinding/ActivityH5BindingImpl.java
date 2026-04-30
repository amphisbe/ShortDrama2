package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ActivityH5BindingImpl extends ActivityH5Binding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10298ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f10299li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f10300I1L11L;

    public ActivityH5BindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f10298ILLIi, f10299li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10300I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10300I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10300I1L11L = 2L;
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
        m8449iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10299li11 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.ll_ad_view, 2);
        sparseIntArray.put(R$id.fl_content, 3);
        sparseIntArray.put(R$id.prl_root, 4);
        sparseIntArray.put(R$id.view_login_fragment_phone, 5);
        sparseIntArray.put(2131363333, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityH5BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[3];
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[4];
        ProgressBar progressBar = (ProgressBar) objArr[6];
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, frameLayout, linearLayout, pageRefreshLayout, progressBar, linearLayout2, obj != null ? UicompTitleBarWhiteBgHomeBinding.bind((View) obj) : null, (WebView) objArr[5]);
        this.f10300I1L11L = -1L;
        this.f10291IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8449iILLL1(String str) {
        this.f10294iI1iI = str;
    }
}
