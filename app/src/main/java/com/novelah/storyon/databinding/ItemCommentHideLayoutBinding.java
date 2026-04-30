package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ItemCommentHideLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RelativeLayout f11774L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11775LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11776ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ProgressBar f11777;

    @NonNull
    public static ItemCommentHideLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCommentHideLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_comment_hide_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11776ill;
    }

    public ItemCommentHideLayoutBinding(FrameLayout frameLayout, ProgressBar progressBar, RelativeLayout relativeLayout, TextView textView) {
        this.f11776ill = frameLayout;
        this.f11777 = progressBar;
        this.f11774L11 = relativeLayout;
        this.f11775LlIl = textView;
    }

    @NonNull
    public static ItemCommentHideLayoutBinding bind(@NonNull View view) {
        int i = R$id.hide_pb;
        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R$id.hide_pb);
        if (progressBar != null) {
            i = R$id.hide_sub_floor_content;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.hide_sub_floor_content);
            if (relativeLayout != null) {
                i = R$id.hide_text;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.hide_text);
                if (textView != null) {
                    return new ItemCommentHideLayoutBinding((FrameLayout) view, progressBar, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
