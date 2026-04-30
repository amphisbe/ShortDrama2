package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.novelah.storyon.R$id;
import com.novelah.widget.DragView;
import com.novelah.widget.FloatAwardView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ActivityHomeBindingImpl extends ActivityHomeBinding {

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public static final SparseIntArray f28283l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28284lL = null;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public long f28285L1iI1;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final RelativeLayout f10317i11i;

    public ActivityHomeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, f28284lL, f28283l1Lll));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28285L1iI1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28285L1iI1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28285L1iI1 = 2L;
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
        m8450iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28283l1Lll = sparseIntArray;
        sparseIntArray.put(R$id.view, 1);
        sparseIntArray.put(R$id.vp2, 2);
        sparseIntArray.put(R$id.drag_View, 3);
        sparseIntArray.put(R$id.float_award_view, 4);
        sparseIntArray.put(R$id.bottomNavigationView, 5);
        sparseIntArray.put(R$id.ll_bottom_view, 6);
        sparseIntArray.put(R$id.view1, 7);
        sparseIntArray.put(R$id.view2, 8);
        sparseIntArray.put(R$id.iv_invite, 9);
        sparseIntArray.put(R$id.ll_bage, 10);
        sparseIntArray.put(R$id.view3, 11);
        sparseIntArray.put(R$id.view4, 12);
        sparseIntArray.put(R$id.rl_edit_follow, 13);
        sparseIntArray.put(R$id.ll_select_all, 14);
        sparseIntArray.put(R$id.iv_select_all, 15);
        sparseIntArray.put(R$id.tv_select_all, 16);
        sparseIntArray.put(R$id.ll_delete_follow, 17);
        sparseIntArray.put(R$id.iv_delete, 18);
        sparseIntArray.put(R$id.tv_delete, 19);
        sparseIntArray.put(R$id.dragParentView, 20);
    }

    public ActivityHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BottomNavigationView) objArr[5], (RelativeLayout) objArr[20], (DragView) objArr[3], (FloatAwardView) objArr[4], (ImageView) objArr[18], (ImageView) objArr[9], (ImageView) objArr[15], (LinearLayout) objArr[10], (LinearLayout) objArr[6], (LinearLayout) objArr[17], (LinearLayout) objArr[14], (RelativeLayout) objArr[13], (TextView) objArr[19], (TextView) objArr[16], (View) objArr[1], (View) objArr[7], (View) objArr[8], (View) objArr[11], (View) objArr[12], (ViewPager2) objArr[2]);
        this.f28285L1iI1 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f10317i11i = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8450iILLL1(String str) {
        this.f28278I1 = str;
    }
}
