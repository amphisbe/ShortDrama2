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
public final class NotifyShortBigLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12569IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f12570L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28787LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f12571LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f12572ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12573lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f12574;

    @NonNull
    public static NotifyShortBigLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotifyShortBigLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.notify_short_big_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f12572ill;
    }

    public NotifyShortBigLayoutBinding(RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.f12572ill = relativeLayout;
        this.f12574 = imageView;
        this.f12570L11 = imageView2;
        this.f12571LlIl = relativeLayout2;
        this.f12569IIiI = textView;
        this.f12573lliiI1 = textView2;
        this.f28787LLL = textView3;
    }

    @NonNull
    public static NotifyShortBigLayoutBinding bind(@NonNull View view) {
        int i = R$id.iv_notify_small;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_notify_small);
        if (imageView != null) {
            i = R$id.iv_tag;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_tag);
            if (imageView2 != null) {
                i = R$id.rl_content;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_content);
                if (relativeLayout != null) {
                    i = R$id.tv_go;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_go);
                    if (textView != null) {
                        i = R$id.tv_notify_content_small;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_content_small);
                        if (textView2 != null) {
                            i = R$id.tv_notify_title_small;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_notify_title_small);
                            if (textView3 != null) {
                                return new NotifyShortBigLayoutBinding((RelativeLayout) view, imageView, imageView2, relativeLayout, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
