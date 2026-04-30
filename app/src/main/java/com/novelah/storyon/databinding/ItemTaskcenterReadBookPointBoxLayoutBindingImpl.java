package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ItemTaskcenterReadBookPointBoxLayoutBindingImpl extends ItemTaskcenterReadBookPointBoxLayoutBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28718i1 = null;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final SparseIntArray f12301ili11;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public long f28719iIilII1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f12302li11;

    public ItemTaskcenterReadBookPointBoxLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f28718i1, f12301ili11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28719iIilII1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28719iIilII1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28719iIilII1 = 2L;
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
        m8505iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f12301ili11 = sparseIntArray;
        sparseIntArray.put(R$id.v_left, 1);
        sparseIntArray.put(R$id.v_right, 2);
        sparseIntArray.put(R$id.rl_get_point, 3);
        sparseIntArray.put(R$id.iv_point_box, 4);
        sparseIntArray.put(R$id.rl_progress, 5);
        sparseIntArray.put(R$id.tv_now_point, 6);
        sparseIntArray.put(R$id.tv_task_points, 7);
        sparseIntArray.put(R$id.pro_box_bottom, 8);
        sparseIntArray.put(R$id.tv_get_points, 9);
    }

    public ItemTaskcenterReadBookPointBoxLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (ProgressBar) objArr[8], (RelativeLayout) objArr[3], (RelativeLayout) objArr[5], (AppCompatTextView) objArr[9], (TextView) objArr[6], (TextView) objArr[7], (View) objArr[1], (View) objArr[2]);
        this.f28719iIilII1 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f12302li11 = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8505iILLL1(String str) {
        this.f12294ILLIi = str;
    }
}
