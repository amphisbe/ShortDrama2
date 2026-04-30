package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.BubbleView;
import com.novelah.widget.GuideBookHistoryView;
import com.novelah.widget.GuideTaskView;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class FragmentBookCityBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final TextView f28502I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final ImageView f11321I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f11322IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final ImageView f11323ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final RelativeLayout f11324I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final GuideBookHistoryView f11325L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public String f28503L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final LinearLayout f11326LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28504LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final GuideTaskView f11327LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final RelativeLayout f11328LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final LinearLayout f28505i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final RelativeLayout f28506iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ImageView f11329iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final LinearLayout f28507iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final ImageView f11330iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final StateLayout f11331iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinearLayout f11332ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final BubbleView f11333ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f11334lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final MagicIndicator f11335li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final ViewPager2 f11336i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final View f11337;

    public FragmentBookCityBinding(Object obj, View view, int i, BubbleView bubbleView, View view2, GuideBookHistoryView guideBookHistoryView, GuideTaskView guideTaskView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, MagicIndicator magicIndicator, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, StateLayout stateLayout, ImageView imageView7, TextView textView, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.f11333ill = bubbleView;
        this.f11337 = view2;
        this.f11325L11 = guideBookHistoryView;
        this.f11327LlIl = guideTaskView;
        this.f11322IIiI = imageView;
        this.f11334lliiI1 = imageView2;
        this.f28504LLL = imageView3;
        this.f11329iI1iI = imageView4;
        this.f11321I1L11L = imageView5;
        this.f11323ILLIi = imageView6;
        this.f11335li11 = magicIndicator;
        this.f28507iIilII1 = linearLayout;
        this.f28505i1 = linearLayout2;
        this.f11332ili11 = linearLayout3;
        this.f11326LIl = linearLayout4;
        this.f28506iI = relativeLayout;
        this.f11328LlLiLL = relativeLayout2;
        this.f11324I = relativeLayout3;
        this.f11331iiIIi11 = stateLayout;
        this.f11330iILilI = imageView7;
        this.f28502I1 = textView;
        this.f11336i11i = viewPager2;
    }

    public static FragmentBookCityBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBookCityBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_book_city, null, false, obj);
    }

    @NonNull
    public static FragmentBookCityBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentBookCityBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public static FragmentBookCityBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentBookCityBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.fragment_book_city, viewGroup, z, obj);
    }

    public static FragmentBookCityBinding IL1Iii(View view, Object obj) {
        return (FragmentBookCityBinding) ViewDataBinding.bind(obj, view, R$layout.fragment_book_city);
    }

    public static FragmentBookCityBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
