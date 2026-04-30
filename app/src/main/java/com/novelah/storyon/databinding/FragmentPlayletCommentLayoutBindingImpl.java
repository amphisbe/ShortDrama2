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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class FragmentPlayletCommentLayoutBindingImpl extends FragmentPlayletCommentLayoutBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28562i1 = null;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SparseIntArray f11514ili11;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f28563iIilII1;

    public FragmentPlayletCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28562i1, f11514ili11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28563iIilII1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28563iIilII1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28563iIilII1 = 2L;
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
        m8486iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11514ili11 = sparseIntArray;
        sparseIntArray.put(R$id.tv_comment_count, 1);
        sparseIntArray.put(R$id.rl_comment_content, 2);
        sparseIntArray.put(R$id.prl_root, 3);
        sparseIntArray.put(R$id.rv_base, 4);
        sparseIntArray.put(R$id.rl_comment, 5);
        sparseIntArray.put(R$id.rl_comment_place, 6);
        sparseIntArray.put(R$id.iv_edit, 7);
        sparseIntArray.put(R$id.tv_comment_content, 8);
        sparseIntArray.put(R$id.tv_send, 9);
    }

    public FragmentPlayletCommentLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[7], (PageRefreshLayout) objArr[3], (RelativeLayout) objArr[5], (RelativeLayout) objArr[2], (RelativeLayout) objArr[6], (RelativeLayout) objArr[0], (RecyclerView) objArr[4], (TextView) objArr[8], (TextView) objArr[1], (TextView) objArr[9]);
        this.f28563iIilII1 = -1L;
        this.f11511lliiI1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8486iILLL1(String str) {
        this.f11512li11 = str;
    }
}
