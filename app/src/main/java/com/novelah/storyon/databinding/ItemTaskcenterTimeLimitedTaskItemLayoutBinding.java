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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ItemTaskcenterTimeLimitedTaskItemLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f12400I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12401IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12402ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12403L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f12404LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28754LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12405LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28755i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final View f28756iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f12406iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28757iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f12407ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12408ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12409lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12410li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12411;

    @NonNull
    public static ItemTaskcenterTimeLimitedTaskItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskcenterTimeLimitedTaskItemLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_task_item_down;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_task_item_down);
        if (imageView != null) {
            i = R$id.ll_down;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_down);
            if (linearLayout != null) {
                i = R$id.rl_task_gold;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_gold);
                if (relativeLayout != null) {
                    i = R$id.rl_task_item_name;
                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_item_name);
                    if (relativeLayout2 != null) {
                        i = R$id.rl_task_item_num;
                        RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_item_num);
                        if (relativeLayout3 != null) {
                            i = R$id.tv_countdown_hour;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_hour);
                            if (textView != null) {
                                i = R$id.tv_countdown_min;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_min);
                                if (textView2 != null) {
                                    i = R$id.tv_countdown_sec;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_countdown_sec);
                                    if (textView3 != null) {
                                        i = R$id.tv_task_item_do;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_do);
                                        if (textView4 != null) {
                                            i = R$id.tv_task_item_gold;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_gold);
                                            if (textView5 != null) {
                                                i = R$id.tv_task_item_info;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_info);
                                                if (textView6 != null) {
                                                    i = R$id.tv_task_item_name;
                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_name);
                                                    if (textView7 != null) {
                                                        i = R$id.tv_task_item_tag;
                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_tag);
                                                        if (textView8 != null) {
                                                            i = R$id.tv_task_time;
                                                            TextView textView9 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_time);
                                                            if (textView9 != null) {
                                                                i = R$id.v_item_bottom_line;
                                                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_item_bottom_line);
                                                                if (viewFindChildViewById != null) {
                                                                    return new ItemTaskcenterTimeLimitedTaskItemLayoutBinding((RelativeLayout) view, imageView, linearLayout, relativeLayout, relativeLayout2, relativeLayout3, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, viewFindChildViewById);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTaskcenterTimeLimitedTaskItemLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_taskcenter_time_limited_task_item_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12408ill;
    }

    public ItemTaskcenterTimeLimitedTaskItemLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, View view) {
        this.f12408ill = relativeLayout;
        this.f12411 = imageView;
        this.f12403L11 = linearLayout;
        this.f12405LlIl = relativeLayout2;
        this.f12401IIiI = relativeLayout3;
        this.f12409lliiI1 = relativeLayout4;
        this.f28754LLL = textView;
        this.f12406iI1iI = textView2;
        this.f12400I1L11L = textView3;
        this.f12402ILLIi = textView4;
        this.f12410li11 = textView5;
        this.f28757iIilII1 = textView6;
        this.f28755i1 = textView7;
        this.f12407ili11 = textView8;
        this.f12404LIl = textView9;
        this.f28756iI = view;
    }
}
