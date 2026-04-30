package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.page.recommend.widget.GuideRelativeLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class FragmentHomeBookBindingImpl extends FragmentHomeBookBinding {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final SparseIntArray f28540i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28541iIilII1 = null;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final RelativeLayout f11455ILLIi;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public long f11456li11;

    public FragmentHomeBookBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28541iIilII1, f28540i1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11456li11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11456li11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11456li11 = 2L;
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
        m8481iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28540i1 = sparseIntArray;
        sparseIntArray.put(R$id.fl_content, 1);
        sparseIntArray.put(R$id.viewPager2, 2);
        sparseIntArray.put(R$id.ll_bottom_guide, 3);
        sparseIntArray.put(R$id.gtv_book_history_guide, 4);
        sparseIntArray.put(R$id.gtv_guide, 5);
        sparseIntArray.put(R$id.guide1, 6);
        sparseIntArray.put(R$id.guide2, 7);
        sparseIntArray.put(R$id.guide3, 8);
    }

    public FragmentHomeBookBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1], (GuideBookHistoryView) objArr[4], (GuideTaskView) objArr[5], (GuideRelativeLayout) objArr[6], (GuideRelativeLayout) objArr[7], (GuideRelativeLayout) objArr[8], (LinearLayout) objArr[3], (ViewPager2) objArr[2]);
        this.f11456li11 = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f11455ILLIi = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8481iILLL1(String str) {
        this.f11447I1L11L = str;
    }
}
