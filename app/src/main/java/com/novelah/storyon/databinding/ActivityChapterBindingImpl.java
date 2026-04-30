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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityChapterBindingImpl extends ActivityChapterBinding {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final SparseIntArray f28259iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10217li11 = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public long f10218ILLIi;

    public ActivityChapterBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f10217li11, f28259iIilII1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10218ILLIi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10218ILLIi != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10218ILLIi = 2L;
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
        m8444iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28259iIilII1 = sparseIntArray;
        sparseIntArray.put(R$id.ll_back, 1);
        sparseIntArray.put(R$id.tvbookname, 2);
        sparseIntArray.put(2131361998, 3);
        sparseIntArray.put(R$id.rcv, 4);
        sparseIntArray.put(R$id.rl_lock, 5);
        sparseIntArray.put(R$id.tv_lock, 6);
        sparseIntArray.put(R$id.tv_discount, 7);
    }

    public ActivityChapterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[3], (LinearLayout) objArr[1], (RecyclerView) objArr[4], (RelativeLayout) objArr[5], (LinearLayout) objArr[0], (TextView) objArr[7], (TextView) objArr[6], (TextView) objArr[2]);
        this.f10218ILLIi = -1L;
        this.f10210IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8444iILLL1(String str) {
        this.f10209I1L11L = str;
    }
}
