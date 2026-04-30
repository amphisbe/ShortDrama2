package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.page.read.view.AnswerView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ViewAnswerVerticalBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final LinearLayout f12749L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12750ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AnswerView f12751;

    @NonNull
    public static ViewAnswerVerticalBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAnswerVerticalBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_answer_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12750ill;
    }

    public ViewAnswerVerticalBinding(LinearLayout linearLayout, AnswerView answerView, LinearLayout linearLayout2) {
        this.f12750ill = linearLayout;
        this.f12751 = answerView;
        this.f12749L11 = linearLayout2;
    }

    @NonNull
    public static ViewAnswerVerticalBinding bind(@NonNull View view) {
        AnswerView answerView = (AnswerView) ViewBindings.findChildViewById(view, R$id.answerView);
        if (answerView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            return new ViewAnswerVerticalBinding(linearLayout, answerView, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R$id.answerView)));
    }
}
