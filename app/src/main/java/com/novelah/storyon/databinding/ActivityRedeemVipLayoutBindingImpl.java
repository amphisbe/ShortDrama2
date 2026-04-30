package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ActivityRedeemVipLayoutBindingImpl extends ActivityRedeemVipLayoutBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final SparseIntArray f28329I1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f10438iILilI = null;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public long f10439iiIIi11;

    public ActivityRedeemVipLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, f10438iILilI, f28329I1));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f10439iiIIi11 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f10439iiIIi11 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f10439iiIIi11 = 2L;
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
        m8457iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28329I1 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 2);
        sparseIntArray.put(R$id.view_vip_info, 3);
        sparseIntArray.put(R$id.fl_content, 4);
        sparseIntArray.put(R$id.prl_root, 5);
        sparseIntArray.put(R$id.ll_my_point, 6);
        sparseIntArray.put(R$id.tv_my_point, 7);
        sparseIntArray.put(R$id.view_line, 8);
        sparseIntArray.put(R$id.rl_vip_top_desc, 9);
        sparseIntArray.put(R$id.tv_vip_rights_desc, 10);
        sparseIntArray.put(R$id.recyclerView, 11);
        sparseIntArray.put(R$id.tv_sub_desc, 12);
        sparseIntArray.put(R$id.tv_sub_desc1, 13);
        sparseIntArray.put(R$id.tv_sub_desc2, 14);
        sparseIntArray.put(R$id.tv_sub_desc3, 15);
        sparseIntArray.put(R$id.tv_sub_desc4, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityRedeemVipLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[4];
        LinearLayout linearLayout = (LinearLayout) objArr[6];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[5];
        RecyclerView recyclerView = (RecyclerView) objArr[11];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[1];
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[9];
        LinearLayout linearLayout2 = (LinearLayout) objArr[0];
        Object obj = objArr[2];
        UicompTitleBarWhiteBgHomeBinding uicompTitleBarWhiteBgHomeBindingBind = obj != null ? UicompTitleBarWhiteBgHomeBinding.bind((View) obj) : null;
        TextView textView = (TextView) objArr[7];
        TextView textView2 = (TextView) objArr[12];
        TextView textView3 = (TextView) objArr[13];
        TextView textView4 = (TextView) objArr[14];
        TextView textView5 = (TextView) objArr[15];
        TextView textView6 = (TextView) objArr[16];
        TextView textView7 = (TextView) objArr[10];
        View view2 = (View) objArr[8];
        Object obj2 = objArr[3];
        super(dataBindingComponent, view, 0, frameLayout, linearLayout, pageRefreshLayout, recyclerView, relativeLayout, relativeLayout2, linearLayout2, uicompTitleBarWhiteBgHomeBindingBind, textView, textView2, textView3, textView4, textView5, textView6, textView7, view2, obj2 != null ? ItemVipMemberBenefitsSubLayoutBinding.bind((View) obj2) : null);
        this.f10439iiIIi11 = -1L;
        this.f10425IIiI.setTag(null);
        this.f28325LLL.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8457iILLL1(String str) {
        this.f10427I = str;
    }
}
