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
import com.novelah.storyon.R$id;
import com.ruite.ad.views.MaxHeightLinearLayout;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class FragmentTabFollowBindingImpl extends FragmentTabFollowBinding {

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public static final SparseIntArray f11550LlLiLL;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28570iI = null;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f11551LIl;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinearLayout f11552ili11;

    public FragmentTabFollowBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f28570iI, f11550LlLiLL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11551LIl = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11551LIl != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11551LIl = 2L;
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
        m8490iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f11550LlLiLL = sparseIntArray;
        sparseIntArray.put(R$id.rl_top_his, 1);
        sparseIntArray.put(R$id.iv_appname, 2);
        sparseIntArray.put(R$id.ll_read_minute, 3);
        sparseIntArray.put(R$id.iv_follow_type, 4);
        sparseIntArray.put(R$id.tv_read_minute, 5);
        sparseIntArray.put(R$id.iv_bookrack_history, 6);
        sparseIntArray.put(R$id.iv_bookrack_add, 7);
        sparseIntArray.put(R$id.rl, 8);
        sparseIntArray.put(R$id.magic_indicator, 9);
        sparseIntArray.put(R$id.vp_follow, 10);
        sparseIntArray.put(R$id.rl_ad_parent, 11);
        sparseIntArray.put(R$id.ll_ad_view, 12);
    }

    public FragmentTabFollowBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[7], (ImageView) objArr[6], (ImageView) objArr[4], (LinearLayout) objArr[12], (LinearLayout) objArr[3], (MagicIndicator) objArr[9], (RelativeLayout) objArr[8], (MaxHeightLinearLayout) objArr[11], (RelativeLayout) objArr[1], (TextView) objArr[5], (ViewPager2) objArr[10]);
        this.f11551LIl = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f11552ili11 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8490iILLL1(String str) {
        this.f28568i1 = str;
    }
}
