package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.novelah.page.read.BackGroundView;
import com.novelah.page.read.FontSettingMenu;
import com.novelah.storyon.R$id;
import com.novelah.widget.AdSupportCreationView;
import com.novelah.widget.CircularProgressBar;
import com.novelah.widget.RoundImageView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ActivityReadBindingImpl extends ActivityReadBinding {

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28321li = null;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public static final SparseIntArray f10405IillIi;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public long f28322lI1I1;

    public ActivityReadBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 43, f28321li, f10405IillIi));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28322lI1I1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28322lI1I1 != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28322lI1I1 = 1L;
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
        f10405IillIi = sparseIntArray;
        sparseIntArray.put(R$id.reader_menu_top_layout, 3);
        sparseIntArray.put(R$id.ll_bottom_menu, 4);
        sparseIntArray.put(R$id.rl_content, 5);
        sparseIntArray.put(R$id.cursor_left, 6);
        sparseIntArray.put(R$id.cursor_right, 7);
        sparseIntArray.put(R$id.ll_read_pv_content, 8);
        sparseIntArray.put(R$id.rl_container, 9);
        sparseIntArray.put(R$id.v_top, 10);
        sparseIntArray.put(R$id.v_bottom, 11);
        sparseIntArray.put(R$id.bgd_view, 12);
        sparseIntArray.put(R$id.bookViewPager, 13);
        sparseIntArray.put(R$id.bookViewPagerHorizontal, 14);
        sparseIntArray.put(R$id.ll_ad_view, 15);
        sparseIntArray.put(R$id.rl_read_reward, 16);
        sparseIntArray.put(R$id.layout_right, 17);
        sparseIntArray.put(R$id.progress_bar_task, 18);
        sparseIntArray.put(R$id.tv_point_total, 19);
        sparseIntArray.put(R$id.iv_coins2, 20);
        sparseIntArray.put(R$id.circularProgressBar, 21);
        sparseIntArray.put(R$id.tv_animation_point, 22);
        sparseIntArray.put(R$id.iv_box, 23);
        sparseIntArray.put(R$id.ll_indic_tips, 24);
        sparseIntArray.put(R$id.iv_indic, 25);
        sparseIntArray.put(R$id.tv_read_minute_tips, 26);
        sparseIntArray.put(R$id.fr_guide, 27);
        sparseIntArray.put(R$id.rl_guide, 28);
        sparseIntArray.put(R$id.rl_guide2, 29);
        sparseIntArray.put(R$id.bottomVwNavigationBar, 30);
        sparseIntArray.put(R$id.read_FontSettingMenu, 31);
        sparseIntArray.put(R$id.view_support_creation, 32);
        sparseIntArray.put(R$id.shadowView, 33);
        sparseIntArray.put(R$id.fl_content, 34);
        sparseIntArray.put(R$id.ll_leftmenu, 35);
        sparseIntArray.put(R$id.tvmenu, 36);
        sparseIntArray.put(R$id.ivmenupx, 37);
        sparseIntArray.put(R$id.rl_read, 38);
        sparseIntArray.put(R$id.iv_img, 39);
        sparseIntArray.put(R$id.view, 40);
        sparseIntArray.put(R$id.tv_book_name, 41);
        sparseIntArray.put(R$id.rc_menu, 42);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityReadBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        BackGroundView backGroundView = (BackGroundView) objArr[12];
        RecyclerView recyclerView = (RecyclerView) objArr[13];
        ViewPager2 viewPager2 = (ViewPager2) objArr[14];
        View view2 = (View) objArr[30];
        CircularProgressBar circularProgressBar = (CircularProgressBar) objArr[21];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArr[6];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArr[7];
        FrameLayout frameLayout = (FrameLayout) objArr[34];
        FrameLayout frameLayout2 = (FrameLayout) objArr[27];
        ImageView imageView = (ImageView) objArr[23];
        ImageView imageView2 = (ImageView) objArr[20];
        RoundImageView roundImageView = (RoundImageView) objArr[39];
        ImageView imageView3 = (ImageView) objArr[25];
        ImageView imageView4 = (ImageView) objArr[37];
        RelativeLayout relativeLayout = (RelativeLayout) objArr[17];
        LinearLayout linearLayout = (LinearLayout) objArr[15];
        Object obj = objArr[4];
        ReaderMenuBottomLayoutBinding readerMenuBottomLayoutBindingBind = obj != null ? ReaderMenuBottomLayoutBinding.bind((View) obj) : null;
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[24];
        LinearLayout linearLayout2 = (LinearLayout) objArr[35];
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[8];
        ProgressBar progressBar = (ProgressBar) objArr[18];
        RecyclerView recyclerView2 = (RecyclerView) objArr[42];
        LinearLayout linearLayout3 = (LinearLayout) objArr[1];
        DrawerLayout drawerLayout = (DrawerLayout) objArr[0];
        FontSettingMenu fontSettingMenu = (FontSettingMenu) objArr[31];
        LinearLayout linearLayout4 = (LinearLayout) objArr[2];
        Object obj2 = objArr[3];
        super(dataBindingComponent, view, 0, backGroundView, recyclerView, viewPager2, view2, circularProgressBar, appCompatImageView, appCompatImageView2, frameLayout, frameLayout2, imageView, imageView2, roundImageView, imageView3, imageView4, relativeLayout, linearLayout, readerMenuBottomLayoutBindingBind, relativeLayout2, linearLayout2, relativeLayout3, progressBar, recyclerView2, linearLayout3, drawerLayout, fontSettingMenu, linearLayout4, obj2 != null ? ReaderTopBarLayoutBinding.bind((View) obj2) : null, (RelativeLayout) objArr[9], (RelativeLayout) objArr[5], (RelativeLayout) objArr[28], (RelativeLayout) objArr[29], (RelativeLayout) objArr[38], (RelativeLayout) objArr[16], (ImageView) objArr[33], (TextView) objArr[22], (TextView) objArr[41], (TextView) objArr[19], (TextView) objArr[26], (TextView) objArr[36], (View) objArr[11], (View) objArr[10], (View) objArr[40], (AdSupportCreationView) objArr[32]);
        this.f28322lI1I1 = -1L;
        this.f28307L1iI1.setTag(null);
        this.f28320lL.setTag(null);
        this.f28305I1IILIIL.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
