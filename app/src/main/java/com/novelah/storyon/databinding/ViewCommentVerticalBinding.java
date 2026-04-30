package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.view.CommentView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewCommentVerticalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12783L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12784ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final CommentView f12785;

    @NonNull
    public static ViewCommentVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewCommentVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_comment_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12784ill;
    }

    public ViewCommentVerticalBinding(LinearLayout linearLayout, CommentView commentView, LinearLayout linearLayout2) {
        this.f12784ill = linearLayout;
        this.f12785 = commentView;
        this.f12783L11 = linearLayout2;
    }

    @NonNull
    public static ViewCommentVerticalBinding bind(@NonNull View view) {
        CommentView commentView = (CommentView) ViewBindings.findChildViewById(view, R$id.commentView);
        if (commentView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new ViewCommentVerticalBinding(linearLayout, commentView, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.commentView)));
    }
}
