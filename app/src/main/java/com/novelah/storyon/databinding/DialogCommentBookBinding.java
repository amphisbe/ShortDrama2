package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MyRatingBar;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class DialogCommentBookBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f10717IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageButton f10718L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final TextView f28426LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final MyRatingBar f10719LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final TextView f10720iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10721ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f10722lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final EditText f10723;

    @NonNull
    public static DialogCommentBookBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogCommentBookBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_comment_book, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f10721ill;
    }

    public DialogCommentBookBinding(RelativeLayout relativeLayout, EditText editText, ImageButton imageButton, MyRatingBar myRatingBar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f10721ill = relativeLayout;
        this.f10723 = editText;
        this.f10718L11 = imageButton;
        this.f10719LlIl = myRatingBar;
        this.f10717IIiI = textView;
        this.f10722lliiI1 = textView2;
        this.f28426LLL = textView3;
        this.f10720iI1iI = textView4;
    }

    @NonNull
    public static DialogCommentBookBinding bind(@NonNull View view) {
        int i = R$id.edit_comment;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, R$id.edit_comment);
        if (editText != null) {
            i = R$id.ibt_close;
            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, R$id.ibt_close);
            if (imageButton != null) {
                i = R$id.star_bar;
                MyRatingBar myRatingBar = (MyRatingBar) ViewBindings.findChildViewById(view, R$id.star_bar);
                if (myRatingBar != null) {
                    i = R$id.ttt;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.ttt);
                    if (textView != null) {
                        i = R$id.tv_edit_limit;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_edit_limit);
                        if (textView2 != null) {
                            i = R$id.tv_point;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_point);
                            if (textView3 != null) {
                                i = R$id.tv_publish;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_publish);
                                if (textView4 != null) {
                                    return new DialogCommentBookBinding((RelativeLayout) view, editText, imageButton, myRatingBar, textView, textView2, textView3, textView4);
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
