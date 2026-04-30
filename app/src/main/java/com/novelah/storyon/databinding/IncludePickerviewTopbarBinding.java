package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IncludePickerviewTopbarBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11627IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final Button f11628L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final RelativeLayout f11629LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f11630ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Button f11631;

    @NonNull
    public static IncludePickerviewTopbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static IncludePickerviewTopbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558680, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f11630ill;
    }

    public IncludePickerviewTopbarBinding(RelativeLayout relativeLayout, Button button, Button button2, RelativeLayout relativeLayout2, TextView textView) {
        this.f11630ill = relativeLayout;
        this.f11631 = button;
        this.f11628L11 = button2;
        this.f11629LlIl = relativeLayout2;
        this.f11627IIiI = textView;
    }

    @NonNull
    public static IncludePickerviewTopbarBinding bind(@NonNull View view) {
        int i = R$id.btnCancel;
        Button button = (Button) ViewBindings.findChildViewById(view, R$id.btnCancel);
        if (button != null) {
            i = R$id.btnSubmit;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R$id.btnSubmit);
            if (button2 != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = 2131364344;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131364344);
                if (textView != null) {
                    return new IncludePickerviewTopbarBinding(relativeLayout, button, button2, relativeLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
