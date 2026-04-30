package com.novelah.storyon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.widget.MaxHeightScrollView;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class DialogInviteAskCardBinding implements ViewBinding {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public final View f28452I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final LinearLayout f10937I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final LinearLayout f10938IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final MagicIndicator f10939ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public final TextView f10940I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ImageView f10941L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public final View f28453L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public final TextView f10942LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public final LinearLayout f28454LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final ItemAskCardWordBinding f10943LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public final TextView f10944LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final RecyclerView f28455i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public final TextView f28456iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final LinearLayout f10945iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final RecyclerView f28457iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final TextView f10946iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public final TextView f10947iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final TextView f10948ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final LinearLayout f10949ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public final LinearLayout f10950lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final MaxHeightScrollView f10951li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public final View f10952i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final HorizontalScrollView f10953;

    @NonNull
    public static DialogInviteAskCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogInviteAskCardBinding bind(@NonNull View view) {
        int i = R$id.hs_more_get;
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ViewBindings.findChildViewById(view, R$id.hs_more_get);
        if (horizontalScrollView != null) {
            i = R$id.iv_close_dialog;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R$id.iv_close_dialog);
            if (imageView != null) {
                i = R$id.layout_one_word;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R$id.layout_one_word);
                if (viewFindChildViewById != null) {
                    ItemAskCardWordBinding itemAskCardWordBindingBind = ItemAskCardWordBinding.bind(viewFindChildViewById);
                    i = R$id.ll_ask_card;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_ask_card);
                    if (linearLayout != null) {
                        i = R$id.ll_copy_value;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_copy_value);
                        if (linearLayout2 != null) {
                            i = R$id.ll_lucky_draw;
                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_lucky_draw);
                            if (linearLayout3 != null) {
                                i = 2131362811;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, 2131362811);
                                if (linearLayout4 != null) {
                                    i = R$id.ll_sign;
                                    LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R$id.ll_sign);
                                    if (linearLayout5 != null) {
                                        i = R$id.magic_indicator;
                                        MagicIndicator magicIndicator = (MagicIndicator) ViewBindings.findChildViewById(view, R$id.magic_indicator);
                                        if (magicIndicator != null) {
                                            i = R$id.mhsv_temp;
                                            MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) ViewBindings.findChildViewById(view, R$id.mhsv_temp);
                                            if (maxHeightScrollView != null) {
                                                i = R$id.rv_card;
                                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_card);
                                                if (recyclerView != null) {
                                                    i = R$id.rv_share_type;
                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R$id.rv_share_type);
                                                    if (recyclerView2 != null) {
                                                        i = R$id.tv_copy_value;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R$id.tv_copy_value);
                                                        if (textView != null) {
                                                            i = R$id.tv_get_cards;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_get_cards);
                                                            if (textView2 != null) {
                                                                i = R$id.tv_more_method;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_more_method);
                                                                if (textView3 != null) {
                                                                    i = R$id.tv_share_content;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_content);
                                                                    if (textView4 != null) {
                                                                        i = R$id.tv_share_explain;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_share_explain);
                                                                        if (textView5 != null) {
                                                                            i = R$id.tv_tips;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_tips);
                                                                            if (textView6 != null) {
                                                                                i = R$id.tv_title;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, R$id.tv_title);
                                                                                if (textView7 != null) {
                                                                                    i = R$id.v_temp_1;
                                                                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R$id.v_temp_1);
                                                                                    if (viewFindChildViewById2 != null) {
                                                                                        i = R$id.v_temp_2;
                                                                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R$id.v_temp_2);
                                                                                        if (viewFindChildViewById3 != null) {
                                                                                            i = R$id.v_temp_3;
                                                                                            View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R$id.v_temp_3);
                                                                                            if (viewFindChildViewById4 != null) {
                                                                                                return new DialogInviteAskCardBinding((LinearLayout) view, horizontalScrollView, imageView, itemAskCardWordBindingBind, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, magicIndicator, maxHeightScrollView, recyclerView, recyclerView2, textView, textView2, textView3, textView4, textView5, textView6, textView7, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    @NonNull
    public static DialogInviteAskCardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.dialog_invite_ask_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f10949ill;
    }

    public DialogInviteAskCardBinding(LinearLayout linearLayout, HorizontalScrollView horizontalScrollView, ImageView imageView, ItemAskCardWordBinding itemAskCardWordBinding, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, LinearLayout linearLayout6, MagicIndicator magicIndicator, MaxHeightScrollView maxHeightScrollView, RecyclerView recyclerView, RecyclerView recyclerView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, View view, View view2, View view3) {
        this.f10949ill = linearLayout;
        this.f10953 = horizontalScrollView;
        this.f10941L11 = imageView;
        this.f10943LlIl = itemAskCardWordBinding;
        this.f10938IIiI = linearLayout2;
        this.f10950lliiI1 = linearLayout3;
        this.f28454LLL = linearLayout4;
        this.f10945iI1iI = linearLayout5;
        this.f10937I1L11L = linearLayout6;
        this.f10939ILLIi = magicIndicator;
        this.f10951li11 = maxHeightScrollView;
        this.f28457iIilII1 = recyclerView;
        this.f28455i1 = recyclerView2;
        this.f10948ili11 = textView;
        this.f10942LIl = textView2;
        this.f28456iI = textView3;
        this.f10944LlLiLL = textView4;
        this.f10940I = textView5;
        this.f10947iiIIi11 = textView6;
        this.f10946iILilI = textView7;
        this.f28452I1 = view;
        this.f10952i11i = view2;
        this.f28453L1iI1 = view3;
    }
}
