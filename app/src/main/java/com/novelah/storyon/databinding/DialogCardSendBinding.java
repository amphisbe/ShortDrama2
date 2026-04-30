package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class DialogCardSendBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10696I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10697IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final TextView f10698ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10699L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28425LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final LinearLayout f10700LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10701iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10702ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10703lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f10704;

    @NonNull
    public static DialogCardSendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCardSendBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_card_send, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10702ill;
    }

    public DialogCardSendBinding(LinearLayout linearLayout, EditText editText, ImageView imageView, LinearLayout linearLayout2, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f10702ill = linearLayout;
        this.f10704 = editText;
        this.f10699L11 = imageView;
        this.f10700LlIl = linearLayout2;
        this.f10697IIiI = imageView2;
        this.f10703lliiI1 = textView;
        this.f28425LLL = textView2;
        this.f10701iI1iI = textView3;
        this.f10696I1L11L = textView4;
        this.f10698ILLIi = textView5;
    }

    @NonNull
    public static DialogCardSendBinding bind(@NonNull View view) {
        int i = R$id.et_invite_code;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, R$id.et_invite_code);
        if (editText != null) {
            i = R$id.iv_book_cover;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_book_cover);
            if (imageView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i = R$id.redpacket_close;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.redpacket_close);
                if (imageView2 != null) {
                    i = R$id.tv_card_id;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_card_id);
                    if (textView != null) {
                        i = R$id.tv_original_info;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_original_info);
                        if (textView2 != null) {
                            i = R$id.tv_send;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_send);
                            if (textView3 != null) {
                                i = R$id.tv_title;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                if (textView4 != null) {
                                    i = R$id.tv_word_name;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_word_name);
                                    if (textView5 != null) {
                                        return new DialogCardSendBinding(linearLayout, editText, imageView, linearLayout, imageView2, textView, textView2, textView3, textView4, textView5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
