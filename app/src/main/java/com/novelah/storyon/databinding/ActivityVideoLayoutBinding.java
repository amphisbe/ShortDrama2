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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.drake.statelayout.StateLayout;
import com.novelah.storyon.R$layout;
import com.novelah.widget.AdSupportCreationView;
import com.novelah.widget.LockableViewPager2Overlay;
import com.novelah.widget.MaxHeightRelativeLayout;
import com.novelah.widget.PlayGalleryView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class ActivityVideoLayoutBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final RelativeLayout f28378I1;

    /* JADX INFO: renamed from: I1IILIIL, reason: collision with root package name */
    public final TextView f28379I1IILIIL;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final MaxHeightRelativeLayout f10553I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ImageView f10554IIiI;

    /* JADX INFO: renamed from: ILI1Ll, reason: collision with root package name */
    public final View f28380ILI1Ll;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final LinearLayout f10555ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final LinearLayout f10556I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10557L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final StateLayout f28381L1iI1;

    /* JADX INFO: renamed from: LI11, reason: collision with root package name */
    public final TextView f28382LI11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final LinearLayout f10558LIl;

    /* JADX INFO: renamed from: LL, reason: collision with root package name */
    public final TextView f28383LL;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final ImageView f28384LLL;

    /* JADX INFO: renamed from: LiL1, reason: collision with root package name */
    public final TextView f28385LiL1;

    /* JADX INFO: renamed from: Liil1L1l, reason: collision with root package name */
    public final TextView f28386Liil1L1l;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ImageView f10559LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final LinearLayout f10560LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final LinearLayout f28387i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final LinearLayout f28388iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final ImageView f10561iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final LinearLayout f28389iIilII1;

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public final TextView f10562iIl1il;

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public final ImageView f10563iI1LI;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final PlayGalleryView f10564iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final LockableViewPager2Overlay f10565iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final ConstraintLayout f10566ili11;

    /* JADX INFO: renamed from: ill1LI1l, reason: collision with root package name */
    public final TextView f28390ill1LI1l;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final RelativeLayout f10567ill;

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public final View f10568i1I1I1l;

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public final View f10569iILiiLl;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public final TextView f28391l1Lll;

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public final TextView f10570lIIiIlL;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public final TextView f28392lL;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public final ViewPager2 f10571l;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final ImageView f10572lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final LinearLayout f10573li11;

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public final TextView f105741;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final AdSupportCreationView f105751iIl;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final RelativeLayout f10576i11i;

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public final TextView f10577i11LL;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ImageView f10578;

    public static ActivityVideoLayoutBinding Ilil(LayoutInflater layoutInflater, Object obj) {
        return (ActivityVideoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_video_layout, null, false, obj);
    }

    @NonNull
    public static ActivityVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return I1I(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVideoLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return Ilil(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    public ActivityVideoLayoutBinding(Object obj, View view, int i, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, MaxHeightRelativeLayout maxHeightRelativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ConstraintLayout constraintLayout, LinearLayout linearLayout5, LinearLayout linearLayout6, LinearLayout linearLayout7, LinearLayout linearLayout8, LockableViewPager2Overlay lockableViewPager2Overlay, PlayGalleryView playGalleryView, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, StateLayout stateLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, View view2, ImageView imageView8, TextView textView12, View view3, View view4, ViewPager2 viewPager2, AdSupportCreationView adSupportCreationView) {
        super(obj, view, i);
        this.f10567ill = relativeLayout;
        this.f10578 = imageView;
        this.f10557L11 = imageView2;
        this.f10559LlIl = imageView3;
        this.f10554IIiI = imageView4;
        this.f10572lliiI1 = imageView5;
        this.f28384LLL = imageView6;
        this.f10561iI1iI = imageView7;
        this.f10553I1L11L = maxHeightRelativeLayout;
        this.f10555ILLIi = linearLayout;
        this.f10573li11 = linearLayout2;
        this.f28389iIilII1 = linearLayout3;
        this.f28387i1 = linearLayout4;
        this.f10566ili11 = constraintLayout;
        this.f10558LIl = linearLayout5;
        this.f28388iI = linearLayout6;
        this.f10560LlLiLL = linearLayout7;
        this.f10556I = linearLayout8;
        this.f10565iiIIi11 = lockableViewPager2Overlay;
        this.f10564iILilI = playGalleryView;
        this.f28378I1 = relativeLayout2;
        this.f10576i11i = relativeLayout3;
        this.f28381L1iI1 = stateLayout;
        this.f28392lL = textView;
        this.f28391l1Lll = textView2;
        this.f28379I1IILIIL = textView3;
        this.f28390ill1LI1l = textView4;
        this.f10570lIIiIlL = textView5;
        this.f10577i11LL = textView6;
        this.f10562iIl1il = textView7;
        this.f28382LI11 = textView8;
        this.f28385LiL1 = textView9;
        this.f28386Liil1L1l = textView10;
        this.f28383LL = textView11;
        this.f10568i1I1I1l = view2;
        this.f10563iI1LI = imageView8;
        this.f105741 = textView12;
        this.f10569iILiiLl = view3;
        this.f28380ILI1Ll = view4;
        this.f10571l = viewPager2;
        this.f105751iIl = adSupportCreationView;
    }

    public static ActivityVideoLayoutBinding I1I(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (ActivityVideoLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R$layout.activity_video_layout, viewGroup, z, obj);
    }

    public static ActivityVideoLayoutBinding IL1Iii(View view, Object obj) {
        return (ActivityVideoLayoutBinding) ViewDataBinding.bind(obj, view, R$layout.activity_video_layout);
    }

    public static ActivityVideoLayoutBinding bind(@NonNull View view) {
        return IL1Iii(view, DataBindingUtil.getDefaultComponent());
    }
}
