package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MaxHeightRelativeLayout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ItemCollectCardComposedBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11712IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f11713L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RecyclerView f11714LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11715ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11716lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final MaxHeightRelativeLayout f11717;

    @NonNull
    public static ItemCollectCardComposedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCollectCardComposedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_collect_card_composed, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11715ill;
    }

    public ItemCollectCardComposedBinding(RelativeLayout relativeLayout, MaxHeightRelativeLayout maxHeightRelativeLayout, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.f11715ill = relativeLayout;
        this.f11717 = maxHeightRelativeLayout;
        this.f11713L11 = frameLayout;
        this.f11714LlIl = recyclerView;
        this.f11712IIiI = textView;
        this.f11716lliiI1 = textView2;
    }

    @NonNull
    public static ItemCollectCardComposedBinding bind(@NonNull View view) {
        int i = R$id.mhrl_temp;
        MaxHeightRelativeLayout maxHeightRelativeLayout = (MaxHeightRelativeLayout) ViewBindings.findChildViewById(view, R$id.mhrl_temp);
        if (maxHeightRelativeLayout != null) {
            i = R$id.overlay;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R$id.overlay);
            if (frameLayout != null) {
                i = R$id.rv_words;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_words);
                if (recyclerView != null) {
                    i = R$id.tv_card_id;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_id);
                    if (textView != null) {
                        i = R$id.tv_compose_words;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_compose_words);
                        if (textView2 != null) {
                            return new ItemCollectCardComposedBinding((RelativeLayout) view, maxHeightRelativeLayout, frameLayout, recyclerView, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
