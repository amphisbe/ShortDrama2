package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.PageRefreshLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.CircleImageView;
import com.paradoxie.autoscrolltextview.VerticalTextview;
import com.robinhood.ticker.TickerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class FragmentMeBindingImpl extends FragmentMeBinding {

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public static final ViewDataBinding.IncludedLayouts f11485iI1LI = null;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public static final SparseIntArray f114861;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public final LinearLayout f28556LL;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public long f11487i1I1I1l;

    public FragmentMeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 33, f11485iI1LI, f114861));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f11487i1I1I1l = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f11487i1I1I1l != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f11487i1I1I1l = 2L;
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
        m8483iILLL1((String) obj);
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f114861 = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.ll_ad_view, 2);
        sparseIntArray.put(R$id.fl_content, 3);
        sparseIntArray.put(R$id.prl_root, 4);
        sparseIntArray.put(R$id.ll_notice, 5);
        sparseIntArray.put(R$id.vt_notice_text, 6);
        sparseIntArray.put(R$id.civ_userphoto, 7);
        sparseIntArray.put(R$id.ll_my_login, 8);
        sparseIntArray.put(R$id.tv_choose_login, 9);
        sparseIntArray.put(R$id.tv_login_now, 10);
        sparseIntArray.put(R$id.ll_my_username, 11);
        sparseIntArray.put(R$id.ll_to_userinfo, 12);
        sparseIntArray.put(R$id.tv_usernickname, 13);
        sparseIntArray.put(R$id.tv_invitation_code, 14);
        sparseIntArray.put(R$id.iv_me_vip, 15);
        sparseIntArray.put(R$id.rl_read, 16);
        sparseIntArray.put(R$id.iv_card, 17);
        sparseIntArray.put(R$id.tv_use_time, 18);
        sparseIntArray.put(R$id.tv_tips, 19);
        sparseIntArray.put(R$id.ll_user_integral, 20);
        sparseIntArray.put(R$id.tiv_my_balance, 21);
        sparseIntArray.put(R$id.tv_income_today, 22);
        sparseIntArray.put(R$id.tv_cumulative_income, 23);
        sparseIntArray.put(R$id.ll_mrec_ad_view, 24);
        sparseIntArray.put(R$id.iv_his_more, 25);
        sparseIntArray.put(R$id.tv_no_his, 26);
        sparseIntArray.put(R$id.rcv_his, 27);
        sparseIntArray.put(R$id.ll_menu, 28);
        sparseIntArray.put(R$id.rcv_home, 29);
        sparseIntArray.put(R$id.iv_gold_box, 30);
        sparseIntArray.put(R$id.ll_icon_view, 31);
        sparseIntArray.put(R$id.iv_close_icon, 32);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FragmentMeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        CircleImageView circleImageView = (CircleImageView) objArr[7];
        FrameLayout frameLayout = (FrameLayout) objArr[3];
        ImageView imageView = (ImageView) objArr[17];
        ImageView imageView2 = (ImageView) objArr[32];
        ImageView imageView3 = (ImageView) objArr[30];
        ImageView imageView4 = (ImageView) objArr[25];
        ImageView imageView5 = (ImageView) objArr[15];
        LinearLayout linearLayout = (LinearLayout) objArr[2];
        LinearLayout linearLayout2 = (LinearLayout) objArr[31];
        LinearLayout linearLayout3 = (LinearLayout) objArr[28];
        LinearLayout linearLayout4 = (LinearLayout) objArr[24];
        LinearLayout linearLayout5 = (LinearLayout) objArr[8];
        LinearLayout linearLayout6 = (LinearLayout) objArr[11];
        LinearLayout linearLayout7 = (LinearLayout) objArr[5];
        LinearLayout linearLayout8 = (LinearLayout) objArr[12];
        LinearLayout linearLayout9 = (LinearLayout) objArr[20];
        PageRefreshLayout pageRefreshLayout = (PageRefreshLayout) objArr[4];
        RecyclerView recyclerView = (RecyclerView) objArr[27];
        RecyclerView recyclerView2 = (RecyclerView) objArr[29];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[16];
        TickerView tickerView = (TickerView) objArr[21];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, circleImageView, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, pageRefreshLayout, recyclerView, recyclerView2, relativeLayout, tickerView, obj != null ? UicompTitleBarWhiteBgHomeBinding.bind((View) obj) : null, (TextView) objArr[9], (TextView) objArr[23], (TextView) objArr[22], (TextView) objArr[14], (TextView) objArr[10], (TextView) objArr[26], (TextView) objArr[19], (TextView) objArr[18], (TextView) objArr[13], (VerticalTextview) objArr[6]);
        this.f11487i1I1I1l = -1L;
        LinearLayout linearLayout10 = (LinearLayout) objArr[0];
        this.f28556LL = linearLayout10;
        linearLayout10.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8483iILLL1(String str) {
        this.f28549Liil1L1l = str;
    }
}
