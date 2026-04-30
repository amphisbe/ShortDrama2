package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemTaskcenterTimeLimitedTaskLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final RecyclerView f12412I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f12413IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f12414ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f12415L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final RelativeLayout f28758LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12416LlIl;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final TextView f28759i1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RecyclerView f12417iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final TextView f28760iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final View f12418ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12419ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f12420lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final TextView f12421li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12422;

    @NonNull
    public static ItemTaskcenterTimeLimitedTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTaskcenterTimeLimitedTaskLayoutBinding bind(@NonNull View view) {
        int i = R$id.f28221ll;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.f28221ll);
        if (linearLayout != null) {
            i = R$id.rl_new_user_task;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_new_user_task);
            if (relativeLayout != null) {
                i = R$id.rl_new_user_task_one;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_new_user_task_one);
                if (relativeLayout2 != null) {
                    i = R$id.rl_task_item_num;
                    RelativeLayout relativeLayout3 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_item_num);
                    if (relativeLayout3 != null) {
                        i = R$id.rl_task_item_top;
                        RelativeLayout relativeLayout4 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_task_item_top);
                        if (relativeLayout4 != null) {
                            i = R$id.rl_time_task;
                            RelativeLayout relativeLayout5 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_time_task);
                            if (relativeLayout5 != null) {
                                i = R$id.rv_limited_task;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_limited_task);
                                if (recyclerView != null) {
                                    i = R$id.rv_new_user_task;
                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_new_user_task);
                                    if (recyclerView2 != null) {
                                        i = R$id.tv_task_item_do_new_task;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_do_new_task);
                                        if (textView != null) {
                                            i = R$id.tv_task_item_name_new_task;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_name_new_task);
                                            if (textView2 != null) {
                                                i = R$id.tv_task_item_num;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_item_num);
                                                if (textView3 != null) {
                                                    i = R$id.tv_task_time_new_task;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_time_new_task);
                                                    if (textView4 != null) {
                                                        i = R$id.view_line;
                                                        View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.view_line);
                                                        if (viewFindChildViewById != null) {
                                                            return new ItemTaskcenterTimeLimitedTaskLayoutBinding((RelativeLayout) view, linearLayout, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, relativeLayout5, recyclerView, recyclerView2, textView, textView2, textView3, textView4, viewFindChildViewById);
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
    public static ItemTaskcenterTimeLimitedTaskLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_taskcenter_time_limited_task_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12419ill;
    }

    public ItemTaskcenterTimeLimitedTaskLayoutBinding(RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f12419ill = relativeLayout;
        this.f12422 = linearLayout;
        this.f12415L11 = relativeLayout2;
        this.f12416LlIl = relativeLayout3;
        this.f12413IIiI = relativeLayout4;
        this.f12420lliiI1 = relativeLayout5;
        this.f28758LLL = relativeLayout6;
        this.f12417iI1iI = recyclerView;
        this.f12412I1L11L = recyclerView2;
        this.f12414ILLIi = textView;
        this.f12421li11 = textView2;
        this.f28760iIilII1 = textView3;
        this.f28759i1 = textView4;
        this.f12418ili11 = view;
    }
}
