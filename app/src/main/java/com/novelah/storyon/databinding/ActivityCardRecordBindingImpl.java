package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.novelah.storyon.R$id;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ActivityCardRecordBindingImpl extends ActivityCardRecordBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public static final SparseIntArray f10206I1L11L;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10207iI1iI = null;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f28257LLL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final UicompTitleBarWhiteBgBinding f10208lliiI1;

    public ActivityCardRecordBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f10207iI1iI, f10206I1L11L));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28257LLL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28257LLL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28257LLL = 2L;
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
        m8443iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10206I1L11L = sparseIntArray;
        sparseIntArray.put(2131361998, 2);
        sparseIntArray.put(R$id.magic_indicator, 3);
        sparseIntArray.put(R$id.vp_comment, 4);
    }

    public ActivityCardRecordBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[2], (MagicIndicator) objArr[3], (LinearLayout) objArr[0], (ViewPager) objArr[4]);
        this.f28257LLL = -1L;
        Object obj = objArr[1];
        this.f10208lliiI1 = obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null;
        this.f10202L11.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8443iILLL1(String str) {
        this.f10201IIiI = str;
    }
}
