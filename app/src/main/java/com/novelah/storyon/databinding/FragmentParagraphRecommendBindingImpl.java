package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class FragmentParagraphRecommendBindingImpl extends FragmentParagraphRecommendBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SparseIntArray f28559i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28560iIilII1 = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f11503li11;

    public FragmentParagraphRecommendBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28560iIilII1, f28559i1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11503li11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11503li11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11503li11 = 2L;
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
        m8485iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28559i1 = sparseIntArray;
        sparseIntArray.put(R$id.rl_comment_content, 1);
        sparseIntArray.put(R$id.prl_root, 2);
        sparseIntArray.put(R$id.rv_base, 3);
        sparseIntArray.put(R$id.rl_comment, 4);
        sparseIntArray.put(R$id.iv_edit, 5);
        sparseIntArray.put(R$id.tv_comment_content, 6);
        sparseIntArray.put(R$id.iv_clear, 7);
        sparseIntArray.put(R$id.tv_send, 8);
    }

    public FragmentParagraphRecommendBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[7], (ImageView) objArr[5], (PageRefreshLayout) objArr[2], (RelativeLayout) objArr[4], (RelativeLayout) objArr[1], (RelativeLayout) objArr[0], (RecyclerView) objArr[3], (TextView) objArr[6], (TextView) objArr[8]);
        this.f11503li11 = -1L;
        this.f11501lliiI1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8485iILLL1(String str) {
        this.f11496ILLIi = str;
    }
}
