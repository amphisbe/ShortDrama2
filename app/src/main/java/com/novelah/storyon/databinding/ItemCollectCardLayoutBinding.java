package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ItemCollectCardLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final FrameLayout f11718L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final FrameLayout f11719LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f11720ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Button f11721;

    @NonNull
    public static ItemCollectCardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemCollectCardLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_collect_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f11720ill;
    }

    public ItemCollectCardLayoutBinding(FrameLayout frameLayout, Button button, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.f11720ill = frameLayout;
        this.f11721 = button;
        this.f11718L11 = frameLayout2;
        this.f11719LlIl = frameLayout3;
    }

    @NonNull
    public static ItemCollectCardLayoutBinding bind(@NonNull View view) {
        int i = R$id.bt_open_all;
        Button button = (Button) ViewBindings.findChildViewById(view, R$id.bt_open_all);
        if (button != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, R$id.overlay);
            if (frameLayout2 != null) {
                return new ItemCollectCardLayoutBinding(frameLayout, button, frameLayout, frameLayout2);
            }
            i = 2131363292;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
