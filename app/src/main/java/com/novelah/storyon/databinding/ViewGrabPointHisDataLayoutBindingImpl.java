package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ViewGrabPointHisDataLayoutBindingImpl extends ViewGrabPointHisDataLayoutBinding {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28818I1IILIIL = null;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final SparseIntArray f28819ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public long f28820l1Lll;

    public ViewGrabPointHisDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 24, f28818I1IILIIL, f28819ill1LI1l));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28820l1Lll = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28820l1Lll != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28820l1Lll = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28819ill1LI1l = sparseIntArray;
        sparseIntArray.put(R$id.tv_last_result, 1);
        sparseIntArray.put(R$id.tv_past_records, 2);
        sparseIntArray.put(R$id.ll_success, 3);
        sparseIntArray.put(R$id.tv_success_number, 4);
        sparseIntArray.put(R$id.tv_fail_number, 5);
        sparseIntArray.put(R$id.rl_record_number_one, 6);
        sparseIntArray.put(R$id.tv_record_number_one, 7);
        sparseIntArray.put(R$id.civ_record_number_one, 8);
        sparseIntArray.put(R$id.tv_record_number_name_one, 9);
        sparseIntArray.put(R$id.iv_record_number_one_gold, 10);
        sparseIntArray.put(R$id.tv_record_number_one_gold, 11);
        sparseIntArray.put(R$id.rl_record_number_two, 12);
        sparseIntArray.put(R$id.tv_record_number_two, 13);
        sparseIntArray.put(R$id.civ_record_number_two, 14);
        sparseIntArray.put(R$id.tv_record_number_name_two, 15);
        sparseIntArray.put(R$id.iv_record_number_two_gold, 16);
        sparseIntArray.put(R$id.tv_record_number_two_gold, 17);
        sparseIntArray.put(R$id.rl_record_number_three, 18);
        sparseIntArray.put(R$id.tv_record_number_three, 19);
        sparseIntArray.put(R$id.civ_record_number_three, 20);
        sparseIntArray.put(R$id.tv_record_number_name_three, 21);
        sparseIntArray.put(R$id.iv_record_number_three_gold, 22);
        sparseIntArray.put(R$id.tv_record_number_three_gold, 23);
    }

    public ViewGrabPointHisDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CircleImageView) objArr[8], (CircleImageView) objArr[20], (CircleImageView) objArr[14], (ConstraintLayout) objArr[0], (ImageView) objArr[10], (ImageView) objArr[22], (ImageView) objArr[16], (LinearLayout) objArr[3], (RelativeLayout) objArr[6], (RelativeLayout) objArr[18], (RelativeLayout) objArr[12], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[9], (TextView) objArr[21], (TextView) objArr[15], (TextView) objArr[7], (TextView) objArr[11], (TextView) objArr[19], (TextView) objArr[23], (TextView) objArr[13], (TextView) objArr[17], (TextView) objArr[4]);
        this.f28820l1Lll = -1L;
        this.f12816LlIl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
