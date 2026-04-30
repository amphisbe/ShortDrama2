package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.BookView;
import com.novelah.page.read.view.CommentView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ViewCommentHorizontalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final CommentView f12776L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12777LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12778ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final BookView f12779;

    @NonNull
    public static ViewCommentHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewCommentHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_comment_horizontal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12778ill;
    }

    public ViewCommentHorizontalBinding(RelativeLayout relativeLayout, BookView bookView, CommentView commentView, RelativeLayout relativeLayout2) {
        this.f12778ill = relativeLayout;
        this.f12779 = bookView;
        this.f12776L11 = commentView;
        this.f12777LlIl = relativeLayout2;
    }

    @NonNull
    public static ViewCommentHorizontalBinding bind(@NonNull View view) {
        int i = R$id.bookView;
        BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
        if (bookView != null) {
            i = R$id.commentView;
            CommentView commentView = (CommentView) ViewBindings.findChildViewById(view, R$id.commentView);
            if (commentView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new ViewCommentHorizontalBinding(relativeLayout, bookView, commentView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
