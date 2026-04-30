package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewItemHotBookBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12962IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RecyclerView f12963L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12964LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12965ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final LinearLayout f12966;

    @NonNull
    public static ViewItemHotBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewItemHotBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.view_item_hot_book, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12965ill;
    }

    public ViewItemHotBookBinding(LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, RelativeLayout relativeLayout, TextView textView) {
        this.f12965ill = linearLayout;
        this.f12966 = linearLayout2;
        this.f12963L11 = recyclerView;
        this.f12964LlIl = relativeLayout;
        this.f12962IIiI = textView;
    }

    @NonNull
    public static ViewItemHotBookBinding bind(@NonNull View view) {
        int i = R$id.ll_more;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_more);
        if (linearLayout != null) {
            i = R$id.recycler_view_hot;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.recycler_view_hot);
            if (recyclerView != null) {
                i = R$id.rl;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl);
                if (relativeLayout != null) {
                    i = R$id.tv_title;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                    if (textView != null) {
                        return new ViewItemHotBookBinding((LinearLayout) view, linearLayout, recyclerView, relativeLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
