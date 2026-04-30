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
import com.novelah.page.read.view.AnswerView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewAnswerHorizontalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final BookView f12740L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12741LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12742ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AnswerView f12743;

    @NonNull
    public static ViewAnswerHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAnswerHorizontalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_answer_horizontal, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12742ill;
    }

    public ViewAnswerHorizontalBinding(RelativeLayout relativeLayout, AnswerView answerView, BookView bookView, RelativeLayout relativeLayout2) {
        this.f12742ill = relativeLayout;
        this.f12743 = answerView;
        this.f12740L11 = bookView;
        this.f12741LlIl = relativeLayout2;
    }

    @NonNull
    public static ViewAnswerHorizontalBinding bind(@NonNull View view) {
        int i = R$id.answerView;
        AnswerView answerView = (AnswerView) ViewBindings.findChildViewById(view, R$id.answerView);
        if (answerView != null) {
            i = R$id.bookView;
            BookView bookView = (BookView) ViewBindings.findChildViewById(view, R$id.bookView);
            if (bookView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new ViewAnswerHorizontalBinding(relativeLayout, answerView, bookView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
