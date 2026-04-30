package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.zhy.view.flowlayout.TagFlowLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivitySearchDataBindingBindingImpl extends ActivitySearchDataBindingBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final SparseIntArray f28344I1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10472iILilI = null;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public long f10473iiIIi11;

    public ActivitySearchDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, f10472iILilI, f28344I1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.f10473iiIIi11;
            this.f10473iiIIi11 = 0L;
        }
        String str = this.f10461I;
        if ((j & 3) != 0) {
            this.f28342iI.setHint(str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10473iiIIi11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10473iiIIi11 = 2L;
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
        mo8458iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28344I1 = sparseIntArray;
        sparseIntArray.put(R$id.iv_back, 2);
        sparseIntArray.put(R$id.iv, 3);
        sparseIntArray.put(R$id.iv_clear, 4);
        sparseIntArray.put(R$id.tv_search, 5);
        sparseIntArray.put(R$id.ll_history, 6);
        sparseIntArray.put(R$id.ll_search_his, 7);
        sparseIntArray.put(R$id.iv_delete, 8);
        sparseIntArray.put(R$id.id_flowlayout, 9);
        sparseIntArray.put(R$id.tv_tips, 10);
        sparseIntArray.put(R$id.tv_hot_novel, 11);
        sparseIntArray.put(R$id.hot_recyclerView, 12);
        sparseIntArray.put(R$id.rl_search_result, 13);
        sparseIntArray.put(R$id.fl_content, 14);
        sparseIntArray.put(R$id.prl_root, 15);
        sparseIntArray.put(R$id.recycler_view, 16);
    }

    public ActivitySearchDataBindingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[14], (RecyclerView) objArr[12], (TagFlowLayout) objArr[9], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[4], (ImageView) objArr[8], (LinearLayout) objArr[6], (LinearLayout) objArr[7], (PageRefreshLayout) objArr[15], (RecyclerView) objArr[16], (RelativeLayout) objArr[13], (LinearLayout) objArr[0], (TextView) objArr[11], (TextView) objArr[5], (EditText) objArr[1], (TextView) objArr[10]);
        this.f10473iiIIi11 = -1L;
        this.f28341i1.setTag(null);
        this.f28342iI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // com.novelah.storyon.databinding.ActivitySearchDataBindingBinding
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo8458iILLL1(String str) {
        this.f10461I = str;
        synchronized (this) {
            this.f10473iiIIi11 |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }
}
