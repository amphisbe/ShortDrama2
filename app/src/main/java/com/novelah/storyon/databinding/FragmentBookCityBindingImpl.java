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
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.BubbleView;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class FragmentBookCityBindingImpl extends FragmentBookCityBinding {

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28508I1IILIIL = null;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final SparseIntArray f28509ill1LI1l;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public long f28510l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final RelativeLayout f28511lL;

    public FragmentBookCityBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, f28508I1IILIIL, f28509ill1LI1l));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28510l1Lll = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28510l1Lll != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28510l1Lll = 2L;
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
        m8471iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28509ill1LI1l = sparseIntArray;
        sparseIntArray.put(R$id.iv_blur_background, 1);
        sparseIntArray.put(R$id.fl_blur_background, 2);
        sparseIntArray.put(R$id.rl_top, 3);
        sparseIntArray.put(R$id.rl_top_search, 4);
        sparseIntArray.put(R$id.rl_goto_search, 5);
        sparseIntArray.put(R$id.iv, 6);
        sparseIntArray.put(R$id.tv_search_content, 7);
        sparseIntArray.put(R$id.iv_clear, 8);
        sparseIntArray.put(R$id.title_iv_task_image, 9);
        sparseIntArray.put(R$id.sl_root, 10);
        sparseIntArray.put(R$id.ll_type, 11);
        sparseIntArray.put(R$id.kd_tabLayout, 12);
        sparseIntArray.put(R$id.iv_pin_dao, 13);
        sparseIntArray.put(R$id.ll_ad_view, 14);
        sparseIntArray.put(R$id.vp_book_city, 15);
        sparseIntArray.put(R$id.bubble_view, 16);
        sparseIntArray.put(R$id.ll_bottom_guide, 17);
        sparseIntArray.put(R$id.gtv_book_history_guide, 18);
        sparseIntArray.put(R$id.gtv_guide, 19);
        sparseIntArray.put(R$id.iv_gold_box, 20);
        sparseIntArray.put(R$id.ll_icon_view, 21);
        sparseIntArray.put(R$id.iv_close_icon, 22);
    }

    public FragmentBookCityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (BubbleView) objArr[16], (View) objArr[2], (GuideBookHistoryView) objArr[18], (GuideTaskView) objArr[19], (ImageView) objArr[6], (ImageView) objArr[1], (ImageView) objArr[8], (ImageView) objArr[22], (ImageView) objArr[20], (ImageView) objArr[13], (MagicIndicator) objArr[12], (LinearLayout) objArr[14], (LinearLayout) objArr[17], (LinearLayout) objArr[21], (LinearLayout) objArr[11], (RelativeLayout) objArr[5], (RelativeLayout) objArr[3], (RelativeLayout) objArr[4], (StateLayout) objArr[10], (ImageView) objArr[9], (TextView) objArr[7], (ViewPager2) objArr[15]);
        this.f28510l1Lll = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28511lL = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8471iILLL1(String str) {
        this.f28503L1iI1 = str;
    }
}
