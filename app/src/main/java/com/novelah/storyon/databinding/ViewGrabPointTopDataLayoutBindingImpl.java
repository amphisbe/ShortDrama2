package com.novelah.storyon.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.novelah.storyon.R$id;
import com.novelah.widget.CapsuleTextView;
import com.novelah.widget.FastCountingTextView;
import com.novelah.widget.LeftLoopScrollView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ViewGrabPointTopDataLayoutBindingImpl extends ViewGrabPointTopDataLayoutBinding {

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public static final ViewDataBinding.IncludedLayouts f28836lI1I1 = null;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public static final SparseIntArray f28837li;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public final ConstraintLayout f28838LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public long f28839LIlLi;

    public ViewGrabPointTopDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 42, f28836lI1I1, f28837li));
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.f28839LIlLi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.f28839LIlLi != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28839LIlLi = 1L;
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
        f28837li = sparseIntArray;
        sparseIntArray.put(R$id.ctv_title, 1);
        sparseIntArray.put(R$id.tv_subtitle, 2);
        sparseIntArray.put(R$id.iv_task_info, 3);
        sparseIntArray.put(R$id.iv_prize_pool_bg, 4);
        sparseIntArray.put(R$id.tv_issue_number, 5);
        sparseIntArray.put(R$id.tiv_total_points, 6);
        sparseIntArray.put(R$id.tv_join_number, 7);
        sparseIntArray.put(R$id.rl_invested_points, 8);
        sparseIntArray.put(R$id.tv_invested_gold, 9);
        sparseIntArray.put(R$id.rl_join, 10);
        sparseIntArray.put(R$id.tv_join, 11);
        sparseIntArray.put(R$id.tv_invested_more, 12);
        sparseIntArray.put(R$id.left_loop_scroll, 13);
        sparseIntArray.put(R$id.tv_task_intro, 14);
        sparseIntArray.put(R$id.tv_estimated_revenue, 15);
        sparseIntArray.put(R$id.cl_step, 16);
        sparseIntArray.put(R$id.tv_three_steps, 17);
        sparseIntArray.put(R$id.ll_remind_me, 18);
        sparseIntArray.put(R$id.tv_remind_me, 19);
        sparseIntArray.put(R$id.iv_switch, 20);
        sparseIntArray.put(R$id.ll_step_one, 21);
        sparseIntArray.put(R$id.iv_step_one, 22);
        sparseIntArray.put(R$id.tv_step_one_do, 23);
        sparseIntArray.put(R$id.tv_step_one_time, 24);
        sparseIntArray.put(R$id.iv_step_triangle_one, 25);
        sparseIntArray.put(R$id.ll_step_two, 26);
        sparseIntArray.put(R$id.iv_step_two, 27);
        sparseIntArray.put(R$id.tv_step_two_do, 28);
        sparseIntArray.put(R$id.tv_step_two_time, 29);
        sparseIntArray.put(R$id.iv_step_triangle_two, 30);
        sparseIntArray.put(R$id.ll_step_three, 31);
        sparseIntArray.put(R$id.iv_step_three, 32);
        sparseIntArray.put(R$id.tv_step_three_do, 33);
        sparseIntArray.put(R$id.tv_step_three_time, 34);
        sparseIntArray.put(R$id.cl_watch_video, 35);
        sparseIntArray.put(R$id.tv_watch_time, 36);
        sparseIntArray.put(R$id.tv_watch_task_info, 37);
        sparseIntArray.put(R$id.tv_go_watch, 38);
        sparseIntArray.put(R$id.tv_countdown, 39);
        sparseIntArray.put(R$id.iv_ripple, 40);
        sparseIntArray.put(R$id.iv_finger, 41);
    }

    public ViewGrabPointTopDataLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[35], (CapsuleTextView) objArr[1], (ImageView) objArr[41], (ImageView) objArr[4], (ImageView) objArr[40], (ImageView) objArr[22], (ImageView) objArr[32], (ImageView) objArr[25], (ImageView) objArr[30], (ImageView) objArr[27], (ImageView) objArr[20], (ImageView) objArr[3], (LeftLoopScrollView) objArr[13], (LinearLayout) objArr[18], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[31], (ConstraintLayout) objArr[26], (LinearLayout) objArr[8], (RelativeLayout) objArr[10], (FastCountingTextView) objArr[6], (TextView) objArr[39], (TextView) objArr[15], (TextView) objArr[38], (TextView) objArr[9], (TextView) objArr[12], (TextView) objArr[5], (TextView) objArr[11], (TextView) objArr[7], (TextView) objArr[19], (TextView) objArr[23], (TextView) objArr[24], (TextView) objArr[33], (TextView) objArr[34], (TextView) objArr[28], (TextView) objArr[29], (TextView) objArr[2], (TextView) objArr[14], (TextView) objArr[17], (TextView) objArr[37], (TextView) objArr[36]);
        this.f28839LIlLi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28838LII = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
