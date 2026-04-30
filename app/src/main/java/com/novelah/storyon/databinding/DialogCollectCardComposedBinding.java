package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class DialogCollectCardComposedBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f10709L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f10710LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10711ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final RecyclerView f10712;

    @NonNull
    public static DialogCollectCardComposedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCollectCardComposedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_collect_card_composed, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10711ill;
    }

    public DialogCollectCardComposedBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.f10711ill = relativeLayout;
        this.f10712 = recyclerView;
        this.f10709L11 = textView;
        this.f10710LlIl = textView2;
    }

    @NonNull
    public static DialogCollectCardComposedBinding bind(@NonNull View view) {
        int i = R$id.rv_words;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_words);
        if (recyclerView != null) {
            i = R$id.tv_card_id;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_id);
            if (textView != null) {
                i = R$id.tv_compose_words;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_compose_words);
                if (textView2 != null) {
                    return new DialogCollectCardComposedBinding((RelativeLayout) view, recyclerView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
