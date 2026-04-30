package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ItemGiftRewardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11807IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11808L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final View f28599LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11809LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11810ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11811lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f11812;

    @NonNull
    public static ItemGiftRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemGiftRewardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_gift_reward_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11810ill;
    }

    public ItemGiftRewardLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, View view) {
        this.f11810ill = relativeLayout;
        this.f11812 = imageView;
        this.f11808L11 = relativeLayout2;
        this.f11809LlIl = relativeLayout3;
        this.f11807IIiI = textView;
        this.f11811lliiI1 = textView2;
        this.f28599LLL = view;
    }

    @NonNull
    public static ItemGiftRewardLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_gift_box;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_gift_box);
        if (imageView != null) {
            i = R$id.rl_gift_box;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_gift_box);
            if (relativeLayout != null) {
                i = R$id.rl_gift_top;
                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_gift_top);
                if (relativeLayout2 != null) {
                    i = R$id.tv_gift_gold;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_gift_gold);
                    if (textView != null) {
                        i = R$id.tv_gift_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_gift_title);
                        if (textView2 != null) {
                            i = R$id.v_gift_line;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_gift_line);
                            if (viewFindChildViewById != null) {
                                return new ItemGiftRewardLayoutBinding((RelativeLayout) view, imageView, relativeLayout, relativeLayout2, textView, textView2, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
