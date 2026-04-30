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

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogCommentParagraphBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final TextView f10734I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final RelativeLayout f10735IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final View f10736ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10737L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28427LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10738LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10739iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10740ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final RelativeLayout f10741lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f10742;

    @NonNull
    public static DialogCommentParagraphBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCommentParagraphBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_comment_paragraph, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10740ill;
    }

    public DialogCommentParagraphBinding(RelativeLayout relativeLayout, EditText editText, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView, TextView textView2, TextView textView3, View view) {
        this.f10740ill = relativeLayout;
        this.f10742 = editText;
        this.f10737L11 = imageView;
        this.f10738LlIl = imageView2;
        this.f10735IIiI = relativeLayout2;
        this.f10741lliiI1 = relativeLayout3;
        this.f28427LLL = textView;
        this.f10739iI1iI = textView2;
        this.f10734I1L11L = textView3;
        this.f10736ILLIi = view;
    }

    @NonNull
    public static DialogCommentParagraphBinding bind(@NonNull View view) {
        int i = R$id.et_comment_content;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, R$id.et_comment_content);
        if (editText != null) {
            i = R$id.iv_clear;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_clear);
            if (imageView != null) {
                i = R$id.iv_edit;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_edit);
                if (imageView2 != null) {
                    i = R$id.rl_comment;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R$id.rl_comment);
                    if (relativeLayout != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) view;
                        i = R$id.tv_paragraph_content;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_paragraph_content);
                        if (textView != null) {
                            i = R$id.tv_send;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_send);
                            if (textView2 != null) {
                                i = R$id.tv_user_protocol;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_user_protocol);
                                if (textView3 != null) {
                                    i = R$id.v_line;
                                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.v_line);
                                    if (viewFindChildViewById != null) {
                                        return new DialogCommentParagraphBinding(relativeLayout2, editText, imageView, imageView2, relativeLayout, relativeLayout2, textView, textView2, textView3, viewFindChildViewById);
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
