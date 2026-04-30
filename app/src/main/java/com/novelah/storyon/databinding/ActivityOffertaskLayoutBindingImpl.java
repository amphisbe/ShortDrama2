package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$id;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class ActivityOffertaskLayoutBindingImpl extends ActivityOffertaskLayoutBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f10377I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10378iI1iI = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28303LLL;

    public ActivityOffertaskLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f10378iI1iI, f10377I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28303LLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28303LLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28303LLL = 2L;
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
        m8455iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10377I1L11L = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.magic_indicator, 2);
        sparseIntArray.put(R$id.v_line, 3);
        sparseIntArray.put(R$id.viewpager, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityOffertaskLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        MagicIndicator magicIndicator = (MagicIndicator) objArr[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, magicIndicator, relativeLayout, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (View) objArr[3], (ViewPager2) objArr[4]);
        this.f28303LLL = -1L;
        this.f10376.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8455iILLL1(String str) {
        this.f10375lliiI1 = str;
    }
}
