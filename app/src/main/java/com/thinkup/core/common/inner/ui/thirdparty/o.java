package com.thinkup.core.common.inner.ui.thirdparty;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.TextView;
import com.smartdigimkt.d2.a;
import com.thinkup.core.common.ooo.o.om;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class o {
    private long m;
    private InterfaceC0932o n;
    private Timer o;
    private View o0;
    private om.m om = new om.m(1);
    private String on;
    private TextView oo;

    /* JADX INFO: renamed from: com.thinkup.core.common.inner.ui.thirdparty.o$o, reason: collision with other inner class name */
    public interface InterfaceC0932o {
        void o(int i);
    }

    public static /* synthetic */ long m(o oVar, long j) {
        long j2 = oVar.m - j;
        oVar.m = j2;
        return j2;
    }

    private void n() {
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
    }

    private static TextView o(Context context) {
        TextView textView = new TextView(context);
        textView.setHeight(o(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(o(context, 14.0f), 0, o(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fO = o(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fO);
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public o(Context context, View view, long j, InterfaceC0932o interfaceC0932o) {
        String str;
        this.on = "";
        this.o0 = view;
        TextView textView = new TextView(context);
        textView.setHeight(o(context, 24.0f));
        textView.setGravity(17);
        textView.setPadding(o(context, 14.0f), 0, o(context, 11.0f), 0);
        textView.setTextColor(Color.parseColor("#FFFFFF"));
        textView.setTextSize(1, 12.0f);
        int color = Color.parseColor("#99000000");
        float fO = o(context, 20.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setCornerRadius(fO);
        textView.setBackground(gradientDrawable);
        this.oo = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.thinkup.core.common.inner.ui.thirdparty.o.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                o.o(o.this, 2);
            }
        });
        this.n = interfaceC0932o;
        this.m = j;
        if (Locale.getDefault().getLanguage().equals(a.S)) {
            str = "跳过";
        } else {
            str = "Skip";
        }
        this.on = str;
    }

    private static boolean o0() {
        return Locale.getDefault().getLanguage().equals(a.S);
    }

    public final void m() {
        if (this.o == null) {
            Timer timer = new Timer();
            this.o = timer;
            timer.schedule(new TimerTask() { // from class: com.thinkup.core.common.inner.ui.thirdparty.o.2
                final /* synthetic */ long o = 1000;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    o.this.o0.post(new Runnable() { // from class: com.thinkup.core.common.inner.ui.thirdparty.o.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (o.this.o0.getParent() != null && (o.this.o0.getParent() instanceof View) && o.this.om.o((View) o.this.o0.getParent(), o.this.o0, 80, 0)) {
                                if (o.this.m <= 0) {
                                    o.o(o.this, 3);
                                } else {
                                    o oVar = o.this;
                                    o.o(oVar, oVar.m);
                                }
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                o.m(o.this, anonymousClass2.o);
                            }
                        }
                    });
                }
            }, 1000L, 1000L);
            this.o0.post(new Runnable() { // from class: com.thinkup.core.common.inner.ui.thirdparty.o.3
                final /* synthetic */ long o = 1000;

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar = o.this;
                    o.o(oVar, oVar.m);
                    o.m(o.this, this.o);
                }
            });
        }
    }

    public final TextView o() {
        return this.oo;
    }

    private void o(long j) {
        int i = (int) (j / 1000);
        TextView textView = this.oo;
        if (textView != null) {
            textView.setText(i + "s | " + this.on);
        }
    }

    private void o(int i) {
        InterfaceC0932o interfaceC0932o = this.n;
        if (interfaceC0932o != null) {
            interfaceC0932o.o(i);
        }
        TextView textView = this.oo;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
    }

    private static int o(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static /* synthetic */ void o(o oVar, int i) {
        InterfaceC0932o interfaceC0932o = oVar.n;
        if (interfaceC0932o != null) {
            interfaceC0932o.o(i);
        }
        TextView textView = oVar.oo;
        if (textView != null) {
            textView.setVisibility(8);
        }
        Timer timer = oVar.o;
        if (timer != null) {
            timer.cancel();
            oVar.o = null;
        }
    }

    public static /* synthetic */ void o(o oVar, long j) {
        int i = (int) (j / 1000);
        TextView textView = oVar.oo;
        if (textView != null) {
            textView.setText(i + "s | " + oVar.on);
        }
    }
}
