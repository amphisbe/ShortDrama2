package com.novelah.util;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.novelah.storyon.R$id;

/* JADX INFO: renamed from: com.novelah.util.iI1i丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class iI1iI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ImageView f28886I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ImageView f28887IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public LinearLayout f28888ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ImageView f28889ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ImageView f28890Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ImageView f13092IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public TextView f13093IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public Activity f13094Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TextView f13095L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public TextView f13096iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public View f13097lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TextView f13098lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public RelativeLayout f13099il;

    public iI1iI(Activity activity) {
        this.f13094Ll1 = activity;
        IL1Iii(activity);
    }

    public final void IL1Iii(Activity activity) {
        this.f28887IL1Iii = (ImageView) activity.findViewById(R$id.title_iv_left_image);
        this.f28890Ilil = (ImageView) activity.findViewById(R$id.iv_title_left_red_point);
        this.f28889ILil = (ImageView) activity.findViewById(R$id.title_iv_right_image);
        this.f13092IL = (ImageView) activity.findViewById(R$id.title_iv_title);
        this.f13098lLi1LL = (TextView) activity.findViewById(R$id.title_tv_left_text);
        this.f13096iILLL1 = (TextView) activity.findViewById(R$id.title_tv_right_text);
        this.f13093IiL = (TextView) activity.findViewById(R$id.title_tv_title);
        this.f28888ILL = (LinearLayout) activity.findViewById(R$id.uiComp_title_bar_white_bg_Relative_Layout);
        this.f28886I1I = (ImageView) activity.findViewById(R$id.uiComp_title_bar_white_bg_iv_message);
        this.f13095L11I = (TextView) activity.findViewById(R$id.uiComp_title_bar_white_bg_tv_review);
        this.f13099il = (RelativeLayout) activity.findViewById(R$id.title_rl_container);
        this.f13097lIiI = activity.findViewById(2131361998);
    }
}
