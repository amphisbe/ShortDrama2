package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.storyon.R$id;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityReadHistoryBindingImpl extends ActivityReadHistoryBinding {

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10413ILLIi = null;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public static final SparseIntArray f10414li11;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public long f10415I1L11L;

    public ActivityReadHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f10413ILLIi, f10414li11));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10415I1L11L = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10415I1L11L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10415I1L11L = 2L;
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
        m8456iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f10414li11 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.fl_content, 2);
        sparseIntArray.put(R$id.ll_type, 3);
        sparseIntArray.put(R$id.magic_indicator, 4);
        sparseIntArray.put(2131361998, 5);
        sparseIntArray.put(R$id.vp_article, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityReadHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        View view2 = (View) objArr[5];
        FrameLayout frameLayout = (FrameLayout) objArr[2];
        LinearLayout linearLayout = (LinearLayout) objArr[3];
        MagicIndicator magicIndicator = (MagicIndicator) objArr[4];
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, view2, frameLayout, linearLayout, magicIndicator, linearLayout2, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (ViewPager2) objArr[6]);
        this.f10415I1L11L = -1L;
        this.f10406IIiI.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8456iILLL1(String str) {
        this.f10409iI1iI = str;
    }
}
