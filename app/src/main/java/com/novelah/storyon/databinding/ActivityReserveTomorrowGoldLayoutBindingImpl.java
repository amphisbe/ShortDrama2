package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$id;
import com.novelah.widget.CapsuleTextView;
import com.novelah.widget.LightingAnimationView;
import com.youth.banner.Banner;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ActivityReserveTomorrowGoldLayoutBindingImpl extends ActivityReserveTomorrowGoldLayoutBinding {

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28338ill1LI1l = null;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public static final SparseIntArray f10457lIIiIlL;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public long f28339I1IILIIL;

    public ActivityReserveTomorrowGoldLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, f28338ill1LI1l, f10457lIIiIlL));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28339I1IILIIL = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28339I1IILIIL != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28339I1IILIIL = 1L;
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
        f10457lIIiIlL = sparseIntArray;
        sparseIntArray.put(R$id.top_title_view, 1);
        sparseIntArray.put(R$id.sl_root, 2);
        sparseIntArray.put(R$id.nestedScrollView, 3);
        sparseIntArray.put(R$id.banner, 4);
        sparseIntArray.put(R$id.ctv_tomorrow, 5);
        sparseIntArray.put(R$id.cl_gold_count, 6);
        sparseIntArray.put(R$id.tv_gold_count, 7);
        sparseIntArray.put(R$id.iv_gift_box, 8);
        sparseIntArray.put(R$id.tv_btn, 9);
        sparseIntArray.put(R$id.lighting_animation_view, 10);
        sparseIntArray.put(R$id.tv_next_round, 11);
        sparseIntArray.put(R$id.view_next_round, 12);
        sparseIntArray.put(R$id.cl_bubble, 13);
        sparseIntArray.put(R$id.tv_collect_tomorrow, 14);
        sparseIntArray.put(R$id.cl_round_collect_tomorrow, 15);
        sparseIntArray.put(R$id.iv_reminder_collect, 16);
        sparseIntArray.put(R$id.tv_reminder_collect, 17);
        sparseIntArray.put(R$id.iv_receive_gift_box, 18);
        sparseIntArray.put(R$id.iv_alarm_clock, 19);
        sparseIntArray.put(R$id.ic_check_receive_gift_box, 20);
        sparseIntArray.put(R$id.v_check_calendar, 21);
        sparseIntArray.put(R$id.ic_check_calendar, 22);
        sparseIntArray.put(R$id.v_alarm_clock, 23);
        sparseIntArray.put(R$id.ic_alarm_clock, 24);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityReserveTomorrowGoldLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        Banner banner = (Banner) objArr[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[13];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[6];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[15];
        CapsuleTextView capsuleTextView = (CapsuleTextView) objArr[5];
        ImageView imageView = (ImageView) objArr[24];
        ImageView imageView2 = (ImageView) objArr[22];
        ImageView imageView3 = (ImageView) objArr[20];
        ImageView imageView4 = (ImageView) objArr[19];
        ImageView imageView5 = (ImageView) objArr[8];
        ImageView imageView6 = (ImageView) objArr[18];
        ImageView imageView7 = (ImageView) objArr[16];
        LightingAnimationView lightingAnimationView = (LightingAnimationView) objArr[10];
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[3];
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        StateLayout stateLayout = (StateLayout) objArr[2];
        Object obj = objArr[1];
        super(dataBindingComponent, view, 0, banner, constraintLayout, constraintLayout2, constraintLayout3, capsuleTextView, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, lightingAnimationView, nestedScrollView, linearLayout, stateLayout, obj != null ? UicompTitleBarWhiteBgBinding.bind((View) obj) : null, (TextView) objArr[9], (TextView) objArr[14], (CapsuleTextView) objArr[7], (TextView) objArr[11], (TextView) objArr[17], (View) objArr[23], (View) objArr[21], (View) objArr[12]);
        this.f28339I1IILIIL = -1L;
        this.f10445LIl.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
