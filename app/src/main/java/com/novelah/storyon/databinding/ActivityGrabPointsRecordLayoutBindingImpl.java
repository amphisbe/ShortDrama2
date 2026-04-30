package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivityGrabPointsRecordLayoutBindingImpl extends ActivityGrabPointsRecordLayoutBinding {

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public static final SparseIntArray f10289LIl;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10290ili11 = null;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f28276i1;

    public ActivityGrabPointsRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f10290ili11, f10289LIl));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28276i1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28276i1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28276i1 = 1L;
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
        f10289LIl = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.sl_root, 2);
        sparseIntArray.put(R$id.cl_my_earn, 3);
        sparseIntArray.put(R$id.tv_my_earn, 4);
        sparseIntArray.put(R$id.tv_my_rank, 5);
        sparseIntArray.put(R$id.guide_line, 6);
        sparseIntArray.put(R$id.tv_my_total_coins, 7);
        sparseIntArray.put(R$id.guide_line2, 8);
        sparseIntArray.put(R$id.tv_my_total_grab_coins, 9);
        sparseIntArray.put(R$id.magic_indicator, 10);
        sparseIntArray.put(R$id.viewPager2, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityGrabPointsRecordLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[3];
        Guideline guideline = (Guideline) objArr[6];
        Guideline guideline2 = (Guideline) objArr[8];
        MagicIndicator magicIndicator = (MagicIndicator) objArr[10];
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        StateLayout stateLayout = (StateLayout) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, constraintLayout, guideline, guideline2, magicIndicator, linearLayout, stateLayout, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[7], (TextView) objArr[9], (ViewPager2) objArr[11]);
        this.f28276i1 = -1L;
        this.f10280IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
