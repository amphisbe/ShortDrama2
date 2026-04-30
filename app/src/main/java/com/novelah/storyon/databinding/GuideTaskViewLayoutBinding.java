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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class GuideTaskViewLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11608IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f11609L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28579LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11610LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11611ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11612lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11613;

    @NonNull
    public static GuideTaskViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GuideTaskViewLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.guide_task_view_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11611ill;
    }

    public GuideTaskViewLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f11611ill = relativeLayout;
        this.f11613 = imageView;
        this.f11609L11 = linearLayout;
        this.f11610LlIl = relativeLayout2;
        this.f11608IIiI = textView;
        this.f11612lliiI1 = textView2;
        this.f28579LLL = textView3;
    }

    @NonNull
    public static GuideTaskViewLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_close_guide;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_guide);
        if (imageView != null) {
            i = R$id.ll_go_task;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_go_task);
            if (linearLayout != null) {
                i = R$id.ll_guide_task;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.ll_guide_task);
                if (relativeLayout != null) {
                    i = R$id.tv_go_task;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_go_task);
                    if (textView != null) {
                        i = R$id.tv_task_gold;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_gold);
                        if (textView2 != null) {
                            i = R$id.tv_task_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_task_title);
                            if (textView3 != null) {
                                return new GuideTaskViewLayoutBinding((RelativeLayout) view, imageView, linearLayout, relativeLayout, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
