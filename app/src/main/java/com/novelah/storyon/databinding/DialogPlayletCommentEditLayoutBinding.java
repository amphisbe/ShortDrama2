package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class DialogPlayletCommentEditLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f11020IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f11021L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28464LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11022LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11023ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11024lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f11025;

    @NonNull
    public static DialogPlayletCommentEditLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogPlayletCommentEditLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_playlet_comment_edit_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11023ill;
    }

    public DialogPlayletCommentEditLayoutBinding(RelativeLayout relativeLayout, EditText editText, ImageView imageView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2) {
        this.f11023ill = relativeLayout;
        this.f11025 = editText;
        this.f11021L11 = imageView;
        this.f11022LlIl = relativeLayout2;
        this.f11020IIiI = relativeLayout3;
        this.f11024lliiI1 = textView;
        this.f28464LLL = textView2;
    }

    @NonNull
    public static DialogPlayletCommentEditLayoutBinding bind(@NonNull View view) {
        int i = R$id.et_comment_content;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, R$id.et_comment_content);
        if (editText != null) {
            i = R$id.iv_edit;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_edit);
            if (imageView != null) {
                i = R$id.rl_comment;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_comment);
                if (relativeLayout != null) {
                    RelativeLayout relativeLayout2 = (RelativeLayout) view;
                    i = R$id.tv_send;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_send);
                    if (textView != null) {
                        i = R$id.tv_user_protocol;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_user_protocol);
                        if (textView2 != null) {
                            return new DialogPlayletCommentEditLayoutBinding(relativeLayout2, editText, imageView, relativeLayout, relativeLayout2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
