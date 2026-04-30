package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class UicompMessageDialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f12635IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Button f12636L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28793LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final View f12637LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f12638ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f12639lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Button f12640;

    @NonNull
    public static UicompMessageDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UicompMessageDialogBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.uicomp_message_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f12638ill;
    }

    public UicompMessageDialogBinding(LinearLayout linearLayout, Button button, Button button2, View view, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.f12638ill = linearLayout;
        this.f12640 = button;
        this.f12636L11 = button2;
        this.f12637LlIl = view;
        this.f12635IIiI = textView;
        this.f12639lliiI1 = textView2;
        this.f28793LLL = linearLayout2;
    }

    @NonNull
    public static UicompMessageDialogBinding bind(@NonNull View view) {
        int i = R$id.button_meesagedialog_cancel;
        Button button = (Button) ViewBindings.findChildViewById(view, R$id.button_meesagedialog_cancel);
        if (button != null) {
            i = R$id.button_meesagedialog_ok;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R$id.button_meesagedialog_ok);
            if (button2 != null) {
                i = R$id.meesagedialog_btn_line;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.meesagedialog_btn_line);
                if (viewFindChildViewById != null) {
                    i = R$id.textView_messagedialog_message;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.textView_messagedialog_message);
                    if (textView != null) {
                        i = R$id.textView_messagedialog_title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.textView_messagedialog_title);
                        if (textView2 != null) {
                            i = R$id.uicomp_ll_dialog_bg;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.uicomp_ll_dialog_bg);
                            if (linearLayout != null) {
                                return new UicompMessageDialogBinding((LinearLayout) view, button, button2, viewFindChildViewById, textView, textView2, linearLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
