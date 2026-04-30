package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ItemReadEarnPointBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final View f12157IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f12158L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final View f28703LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f12159LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12160ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final View f12161lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12162;

    public static ItemReadEarnPointBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemReadEarnPointBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_read_earn_point, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12160ill;
    }

    public ItemReadEarnPointBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2, View view, View view2, View view3) {
        this.f12160ill = relativeLayout;
        this.f12162 = imageView;
        this.f12158L11 = textView;
        this.f12159LlIl = textView2;
        this.f12157IIiI = view;
        this.f12161lliiI1 = view2;
        this.f28703LLL = view3;
    }

    public static ItemReadEarnPointBinding bind(View view) {
        int i = R$id.iv_new_task_state;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_new_task_state);
        if (imageView != null) {
            i = R$id.tv_new_task_gold;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_new_task_gold);
            if (textView != null) {
                i = R$id.tv_new_task_name;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_new_task_name);
                if (textView2 != null) {
                    i = R$id.v_left_new_task;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_left_new_task);
                    if (viewFindChildViewById != null) {
                        i = R$id.v_new_task_triangle;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v_new_task_triangle);
                        if (viewFindChildViewById2 != null) {
                            i = R$id.v_right_new_task;
                            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.v_right_new_task);
                            if (viewFindChildViewById3 != null) {
                                return new ItemReadEarnPointBinding((RelativeLayout) view, imageView, textView, textView2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
