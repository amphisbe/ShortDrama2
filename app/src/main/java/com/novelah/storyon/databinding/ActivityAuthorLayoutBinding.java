package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.novelah.storyon.R$layout;
import com.novelah.widget.RoundImageView;
import com.novelah.widget.expandText.ExpandTextView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class ActivityAuthorLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28224I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public String f28225I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10139I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10140IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f10141ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final RelativeLayout f10142I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final RoundImageView f10143L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final TextView f28226L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final RelativeLayout f10144LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28227LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10145LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final RelativeLayout f10146LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final RecyclerView f28228i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final RelativeLayout f28229iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final RelativeLayout f10147iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final NestedScrollView f28230iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10148iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10149iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final RelativeLayout f10150ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final FrameLayout f10151ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final TextView f28231l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final ExpandTextView f28232lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10152lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final RelativeLayout f10153li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final TextView f10154i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10155;

    public static ActivityAuthorLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityAuthorLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_author_layout, null, false, obj);
    }

    @NonNull
    public static ActivityAuthorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityAuthorLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityAuthorLayoutBinding(Object obj, View view, int i, FrameLayout frameLayout, ImageView imageView, RoundImageView roundImageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, RelativeLayout relativeLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout2, NestedScrollView nestedScrollView, RecyclerView recyclerView, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, RelativeLayout relativeLayout6, RelativeLayout relativeLayout7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ExpandTextView expandTextView, TextView textView6) {
        super(obj, view, i);
        this.f10151ill = frameLayout;
        this.f10155 = imageView;
        this.f10143L11 = roundImageView;
        this.f10145LlIl = imageView2;
        this.f10140IIiI = imageView3;
        this.f10152lliiI1 = imageView4;
        this.f28227LLL = linearLayout;
        this.f10147iI1iI = relativeLayout;
        this.f10139I1L11L = linearLayout2;
        this.f10141ILLIi = linearLayout3;
        this.f10153li11 = relativeLayout2;
        this.f28230iIilII1 = nestedScrollView;
        this.f28228i1 = recyclerView;
        this.f10150ili11 = relativeLayout3;
        this.f10144LIl = relativeLayout4;
        this.f28229iI = relativeLayout5;
        this.f10146LlLiLL = relativeLayout6;
        this.f10142I = relativeLayout7;
        this.f10149iiIIi11 = textView;
        this.f10148iILilI = textView2;
        this.f28224I1 = textView3;
        this.f10154i11i = textView4;
        this.f28226L1iI1 = textView5;
        this.f28232lL = expandTextView;
        this.f28231l1Lll = textView6;
    }

    public static ActivityAuthorLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityAuthorLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_author_layout, viewGroup, z, obj);
    }

    public static ActivityAuthorLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityAuthorLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_author_layout);
    }

    public static ActivityAuthorLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
