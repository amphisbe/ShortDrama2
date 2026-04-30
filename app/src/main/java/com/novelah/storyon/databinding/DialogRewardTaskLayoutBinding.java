package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.TaskReadBookOrVideoEarnPoinsView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogRewardTaskLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f11145I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TaskReadBookOrVideoEarnPoinsView f11146IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f11147ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11148L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28482LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f11149LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f11150iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f11151ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TaskReadBookOrVideoEarnPoinsView f11152lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f11153li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11154;

    @NonNull
    public static DialogRewardTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogRewardTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_reward_task_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f11151ill;
    }

    public DialogRewardTaskLayoutBinding(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout2, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView, TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3) {
        this.f11151ill = linearLayout;
        this.f11154 = imageView;
        this.f11148L11 = relativeLayout;
        this.f11149LlIl = linearLayout2;
        this.f11146IIiI = taskReadBookOrVideoEarnPoinsView;
        this.f11152lliiI1 = taskReadBookOrVideoEarnPoinsView2;
        this.f28482LLL = relativeLayout2;
        this.f11150iI1iI = relativeLayout3;
        this.f11145I1L11L = textView;
        this.f11147ILLIi = textView2;
        this.f11153li11 = textView3;
    }

    @NonNull
    public static DialogRewardTaskLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_dismiss_down;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_dismiss_down);
        if (imageView != null) {
            i = R$id.ll_all;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_all);
            if (relativeLayout != null) {
                i = R$id.ll_user_integral;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_user_integral);
                if (linearLayout != null) {
                    i = R$id.readBookView;
                    TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView = (TaskReadBookOrVideoEarnPoinsView) ViewBindings.findChildViewById(view, R$id.readBookView);
                    if (taskReadBookOrVideoEarnPoinsView != null) {
                        i = R$id.readVideoView;
                        TaskReadBookOrVideoEarnPoinsView taskReadBookOrVideoEarnPoinsView2 = (TaskReadBookOrVideoEarnPoinsView) ViewBindings.findChildViewById(view, R$id.readVideoView);
                        if (taskReadBookOrVideoEarnPoinsView2 != null) {
                            i = R$id.rl_go_task;
                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_go_task);
                            if (relativeLayout2 != null) {
                                i = R$id.rl_top_title;
                                RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_top_title);
                                if (relativeLayout3 != null) {
                                    i = R$id.tiv_my_balance;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tiv_my_balance);
                                    if (textView != null) {
                                        i = R$id.tv_go_redeem;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_go_redeem);
                                        if (textView2 != null) {
                                            i = R$id.tv_income_today;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_income_today);
                                            if (textView3 != null) {
                                                return new DialogRewardTaskLayoutBinding((LinearLayout) view, imageView, relativeLayout, linearLayout, taskReadBookOrVideoEarnPoinsView, taskReadBookOrVideoEarnPoinsView2, relativeLayout2, relativeLayout3, textView, textView2, textView3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
