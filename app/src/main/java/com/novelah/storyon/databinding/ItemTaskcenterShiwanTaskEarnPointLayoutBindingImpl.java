package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ItemTaskcenterShiwanTaskEarnPointLayoutBindingImpl extends ItemTaskcenterShiwanTaskEarnPointLayoutBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SparseIntArray f28735i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28736iIilII1 = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f12356ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f12357li11;

    public ItemTaskcenterShiwanTaskEarnPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28736iIilII1, f28735i1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f12357li11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f12357li11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f12357li11 = 2L;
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
        m8509iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28735i1 = sparseIntArray;
        sparseIntArray.put(R$id.rl_shiwan_content, 1);
        sparseIntArray.put(R$id.rl_shiwan_rank, 2);
        sparseIntArray.put(R$id.rl_rank_bottom, 3);
        sparseIntArray.put(R$id.tv_rank_info2, 4);
        sparseIntArray.put(R$id.recyclerView, 5);
        sparseIntArray.put(R$id.tv_earn_point1, 6);
        sparseIntArray.put(R$id.tv_earn_point2, 7);
        sparseIntArray.put(R$id.tv_earn_point_tips, 8);
    }

    public ItemTaskcenterShiwanTaskEarnPointLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[5], (RelativeLayout) objArr[3], (RelativeLayout) objArr[1], (LinearLayout) objArr[2], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (AppCompatTextView) objArr[4]);
        this.f12357li11 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f12356ILLIi = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8509iILLL1(String str) {
        this.f12348I1L11L = str;
    }
}
