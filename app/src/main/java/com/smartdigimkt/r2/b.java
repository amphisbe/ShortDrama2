package com.smartdigimkt.r2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkFramLayout;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkLevelLayoutView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkRelativeLayout;
import com.smartdigimkt.expressad.video.module.AnythinkClickCTAView;
import com.smartdigimkt.expressad.video.widget.SoundImageView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.v;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class b {
    private String a = "sdm_top_play_bg";
    private String b = "sdm_top_finger_bg";
    private String c = "sdm_bottom_play_bg";
    private String d = "sdm_bottom_finger_bg";
    private String e = "sdm_tv_count";
    private String f = "sdm_sound_switch";
    private String g = "sdm_top_control";
    private String h = "sdm_tv_title";
    private String i = "sdm_tv_desc";
    private String j = "sdm_tv_install";
    private String k = "sdm_sv_starlevel";
    private String l = "sdm_sv_heat_count_level";
    private String m = "sdm_tv_cta";
    private String n = "sdm_native_ec_controller";
    private String o = "sdm_reward_shape_choice_rl";
    private String p = "#FFFFFF";
    private String q = "#FF000000";
    private String r = "#40000000";
    private String s = "#CAEF79";
    private String t = "#2196F3";
    private String u = "#402196F3";
    private String v = "#8FC31F";
    private String w = "#03A9F4";
    private String x = "#FF89C120";
    private String y = "#FF2BAE5D";
    private boolean z = false;

    public class a implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public a() {
        }
    }

    private void b(Context context, View view, com.smartdigimkt.c2.c cVar) {
        SoundImageView soundImageView = (SoundImageView) view.findViewById(b(this.f));
        int iA = v.a(context, 60.0f);
        int iA2 = v.a(context, 10.0f);
        if (soundImageView != null) {
            cVar.i();
            ((FrameLayout.LayoutParams) soundImageView.getLayoutParams()).setMargins(iA2, 0, 0, iA);
        }
    }

    public void a(View view, com.smartdigimkt.c2.c cVar) {
    }

    public void a(View view, Map<String, Object> map) {
        if (view == null || !(view instanceof AnyThinkFramLayout)) {
            return;
        }
        AnyThinkFramLayout anyThinkFramLayout = (AnyThinkFramLayout) view;
        AnimatorSet animatorSet = new AnimatorSet();
        if (view.getContext() != null) {
            this.z = false;
            ImageView imageView = (ImageView) view.findViewById(b(this.a));
            ImageView imageView2 = (ImageView) view.findViewById(b(this.b));
            ImageView imageView3 = (ImageView) view.findViewById(b(this.c));
            ImageView imageView4 = (ImageView) view.findViewById(b(this.d));
            ObjectAnimator objectAnimatorC = imageView != null ? new com.smartdigimkt.l2.b().c(imageView) : null;
            ObjectAnimator objectAnimatorD = imageView2 != null ? new com.smartdigimkt.l2.b().d(imageView2) : null;
            ObjectAnimator objectAnimatorC2 = imageView3 != null ? new com.smartdigimkt.l2.b().c(imageView3) : null;
            ObjectAnimator objectAnimatorD2 = imageView4 != null ? new com.smartdigimkt.l2.b().d(imageView4) : null;
            if (objectAnimatorC == null || objectAnimatorC2 == null || objectAnimatorD == null || objectAnimatorD2 == null) {
                return;
            }
            animatorSet.playTogether(objectAnimatorC, objectAnimatorC2, objectAnimatorD, objectAnimatorD2);
            anyThinkFramLayout.setAnimatorSet(animatorSet);
        }
    }

    public void b(View view, com.smartdigimkt.c2.c cVar) {
        Context context;
        int iA;
        if (view == null || cVar == null || (context = view.getContext()) == null) {
            return;
        }
        if (cVar.i() == 1) {
            view.setBackgroundDrawable(context.getResources().getDrawable(k.a(context, this.o, k.d)));
            TextView textView = (TextView) view.findViewById(b(this.h));
            if (textView != null) {
                textView.setTextColor(Color.parseColor(this.q));
            }
            TextView textView2 = (TextView) view.findViewById(b(this.i));
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(this.q));
            }
            iA = v.a(context, 2.0f);
        } else {
            iA = v.a(context, 10.0f);
            view.getBackground().setAlpha(100);
        }
        int iA2 = v.a(context, 8.0f);
        View viewFindViewById = view.findViewById(b(this.j));
        if (viewFindViewById != null) {
            if (cVar.j() != null && (cVar.j() instanceof AnythinkClickCTAView)) {
                ((AnythinkClickCTAView) cVar.j()).setObjectAnimator(new com.smartdigimkt.l2.b().a(viewFindViewById));
            }
            if (viewFindViewById instanceof TextView) {
                TextView textView3 = (TextView) viewFindViewById;
                textView3.setTextColor(Color.parseColor(this.p));
                textView3.setTextSize(15.0f);
                String str = this.v;
                String str2 = this.s;
                com.smartdigimkt.o2.a.a(textView3, 1.0f, 5.0f, str2, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
        }
        if (view.getLayoutParams() == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(iA, iA, iA, iA2);
            layoutParams.height = v.a(context, 60.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.View r11, com.smartdigimkt.c2.c r12, java.util.Map<java.lang.String, java.lang.Object> r13) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.r2.b.a(android.view.View, com.smartdigimkt.c2.c, java.util.Map):void");
    }

    public void b(View view, com.smartdigimkt.c2.c cVar, Map<String, Object> map) {
        if (view == null || cVar == null) {
            return;
        }
        Context context = view.getContext();
        if (context != null) {
            this.z = false;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(b(this.k));
            View viewFindViewById = view.findViewById(b(this.m));
            if (linearLayout != null && (linearLayout instanceof AnyThinkLevelLayoutView)) {
                if (cVar.i() == 1) {
                    linearLayout.setOrientation(1);
                } else {
                    linearLayout.setOrientation(0);
                }
            }
            a(context, view, cVar);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof TextView) {
                    TextView textView = (TextView) viewFindViewById;
                    textView.setTextColor(Color.parseColor(this.p));
                    textView.setTextSize(22.0f);
                    com.smartdigimkt.o2.a.a(viewFindViewById, 1.0f, cVar.m() == 1302 ? 25 : 5, this.s, new String[]{this.x, this.y}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
                int iM = cVar.m();
                if (iM == 404 || iM == 704 || iM == 1402) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(new com.smartdigimkt.l2.b().a(viewFindViewById));
                    animatorSet.addListener(new a());
                    if (view instanceof AnyThinkFramLayout) {
                        ((AnyThinkFramLayout) view).setAnimatorSet(animatorSet);
                    }
                    if (view instanceof AnyThinkRelativeLayout) {
                        ((AnyThinkRelativeLayout) view).setAnimatorSet(animatorSet);
                    }
                }
            }
        }
        new com.smartdigimkt.l2.b().a(view, 500L);
    }

    private void a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(b(this.g));
        if (relativeLayout != null) {
            if (com.smartdigimkt.d2.b.a == 0 && com.smartdigimkt.d2.b.b == 0 && com.smartdigimkt.d2.b.c == 0 && com.smartdigimkt.d2.b.d == 0) {
                return;
            }
            relativeLayout.setVisibility(4);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
            alphaAnimation.setDuration(200L);
            relativeLayout.startAnimation(alphaAnimation);
            relativeLayout.setVisibility(0);
        }
    }

    private void a(Context context, View view, com.smartdigimkt.c2.c cVar) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(b(this.n));
        if (relativeLayout != null) {
            if (cVar.i() == 1) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(layoutParams.leftMargin + com.smartdigimkt.d2.b.a, layoutParams.topMargin + com.smartdigimkt.d2.b.c, layoutParams.rightMargin + com.smartdigimkt.d2.b.b, layoutParams.bottomMargin + com.smartdigimkt.d2.b.d);
                relativeLayout.setLayoutParams(layoutParams);
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.setMargins(layoutParams2.leftMargin + com.smartdigimkt.d2.b.a, layoutParams2.topMargin + com.smartdigimkt.d2.b.c, layoutParams2.rightMargin + com.smartdigimkt.d2.b.b, layoutParams2.bottomMargin + com.smartdigimkt.d2.b.d);
            relativeLayout.setLayoutParams(layoutParams2);
        }
    }

    public int b(String str) {
        return k.a(com.smartdigimkt.m6.b.p().k(), str, "id");
    }

    public int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }
}
