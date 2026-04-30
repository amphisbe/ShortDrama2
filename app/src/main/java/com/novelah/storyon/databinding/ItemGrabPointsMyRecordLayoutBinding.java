package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ItemGrabPointsMyRecordLayoutBinding implements ViewBinding {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final TextView f11817IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final TextView f11818L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final TextView f11819LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final ConstraintLayout f11820ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final TextView f11821lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f11822;

    @NonNull
    public static ItemGrabPointsMyRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemGrabPointsMyRecordLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.item_grab_points_my_record_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f11820ill;
    }

    public ItemGrabPointsMyRecordLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f11820ill = constraintLayout;
        this.f11822 = textView;
        this.f11818L11 = textView2;
        this.f11819LlIl = textView3;
        this.f11817IIiI = textView4;
        this.f11821lliiI1 = textView5;
    }

    @NonNull
    public static ItemGrabPointsMyRecordLayoutBinding bind(@NonNull View view) {
        int i = R$id.tv_earned;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_earned);
        if (textView != null) {
            i = R$id.tv_earned_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_earned_text);
            if (textView2 != null) {
                i = R$id.tv_invested;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_invested);
                if (textView3 != null) {
                    i = R$id.tv_issue_number;
                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_issue_number);
                    if (textView4 != null) {
                        i = R$id.tv_share_state;
                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_state);
                        if (textView5 != null) {
                            return new ItemGrabPointsMyRecordLayoutBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
