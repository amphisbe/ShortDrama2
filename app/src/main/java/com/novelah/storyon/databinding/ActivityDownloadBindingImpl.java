package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ActivityDownloadBindingImpl extends ActivityDownloadBinding {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final SparseIntArray f10245LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28264iI = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f10246LIl;

    public ActivityDownloadBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f28264iI, f10245LlLiLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10246LIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10246LIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10246LIl = 2L;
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
        m8446iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10245LlLiLL = sparseIntArray;
        sparseIntArray.put(R$id.title_iv_left_image, 1);
        sparseIntArray.put(R$id.title_tv_title, 2);
        sparseIntArray.put(R$id.tv_select_all, 3);
        sparseIntArray.put(R$id.sl_root, 4);
        sparseIntArray.put(R$id.recyclerView, 5);
        sparseIntArray.put(R$id.rl_bottom, 6);
        sparseIntArray.put(R$id.f28221ll, 7);
        sparseIntArray.put(R$id.tv_select_total_jifen, 8);
        sparseIntArray.put(R$id.tv_diamonds, 9);
        sparseIntArray.put(R$id.tv_point, 10);
        sparseIntArray.put(R$id.iv_get_vip, 11);
        sparseIntArray.put(R$id.tv_download, 12);
    }

    public ActivityDownloadBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[11], (RelativeLayout) objArr[7], (RecyclerView) objArr[5], (RelativeLayout) objArr[6], (LinearLayout) objArr[0], (StateLayout) objArr[4], (ImageView) objArr[1], (TextView) objArr[2], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[3], (TextView) objArr[8]);
        this.f10246LIl = -1L;
        this.f10235IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8446iILLL1(String str) {
        this.f10240ili11 = str;
    }
}
