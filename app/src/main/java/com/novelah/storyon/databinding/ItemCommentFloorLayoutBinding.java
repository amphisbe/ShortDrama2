package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ItemCommentFloorLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11767IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11768L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28596LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11769LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final View f11770iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11771ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11772lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11773;

    @NonNull
    public static ItemCommentFloorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCommentFloorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_comment_floor_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11771ill;
    }

    public ItemCommentFloorLayoutBinding(FrameLayout frameLayout, ImageView imageView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.f11771ill = frameLayout;
        this.f11773 = imageView;
        this.f11768L11 = relativeLayout;
        this.f11769LlIl = textView;
        this.f11767IIiI = textView2;
        this.f11772lliiI1 = textView3;
        this.f28596LLL = textView4;
        this.f11770iI1iI = view;
    }

    @NonNull
    public static ItemCommentFloorLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_sub_floor_praise;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_sub_floor_praise);
        if (imageView != null) {
            i = R$id.show_sub_floor_content;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.show_sub_floor_content);
            if (relativeLayout != null) {
                i = R$id.tv_sub_floor_content;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_sub_floor_content);
                if (textView != null) {
                    i = R$id.tv_sub_floor_num;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_sub_floor_num);
                    if (textView2 != null) {
                        i = R$id.tv_sub_floor_praise_count;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_sub_floor_praise_count);
                        if (textView3 != null) {
                            i = R$id.tv_sub_floor_username;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_sub_floor_username);
                            if (textView4 != null) {
                                i = R$id.v_bottom_flooe_line;
                                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_bottom_flooe_line);
                                if (viewFindChildViewById != null) {
                                    return new ItemCommentFloorLayoutBinding((FrameLayout) view, imageView, relativeLayout, textView, textView2, textView3, textView4, viewFindChildViewById);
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
