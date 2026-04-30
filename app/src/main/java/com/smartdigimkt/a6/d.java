package com.smartdigimkt.a6;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.BaseSdkSplashATView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w6.g;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d {
    public static final int m = -100;
    public static final int n = -101;
    public static final int o = -102;
    private final com.smartdigimkt.w6.f<?> a;
    private final g b;
    private int c;
    private View d;
    private View e;
    private View f;
    private View g;
    private View h;
    private View i;
    private View j;
    private View k;
    private com.smartdigimkt.y5.a l;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.l != null) {
                d.this.l.a(10, 14);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.this.l != null) {
                d.this.l.a(10, 14);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.i != null) {
                d.this.i.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.a6.d$d, reason: collision with other inner class name */
    public class RunnableC0705d implements Runnable {
        public RunnableC0705d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.i != null) {
                d.this.i.setVisibility(0);
            }
        }
    }

    private void b(Context context) {
        if (this.f == null) {
            this.f = this.d.findViewById(h.a(context, "myoffer_splash_ad_cta_layout", "id"));
        }
        if (this.g == null) {
            this.g = this.d.findViewById(h.a(context, "myoffer_shake_view", "id"));
        }
        if (BaseSdkSplashATView.isSinglePicture(this.a, this.b)) {
            this.i.setPadding(0, a(context, 26.0f), 0, 0);
            a(context, this.f, 100.0f);
            a(context, this.g, 100.0f);
        } else if (this.b.D1() == 2) {
            this.i.setPadding(0, 0, 0, 0);
            View view = this.j;
            if (view != null && view.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
                layoutParams.height = a(context, 46.0f);
                this.j.setLayoutParams(layoutParams);
                this.j.setPadding(a(context, 31.0f), a(context, 13.0f), a(context, 33.0f), a(context, 13.0f));
                this.j.setBackgroundResource(h.a(context, "myoffer_invalid_button_shape_radius_24", k.d));
            }
            View view2 = this.k;
            if (view2 != null && view2.getLayoutParams() != null) {
                ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                    layoutParams3.addRule(0, h.a(context, "myoffer_fl_invalid_btn", "id"));
                    layoutParams3.rightMargin = a(context, 10.0f);
                    this.k.setLayoutParams(layoutParams3);
                }
                this.k.setPadding(0, 0, 0, 0);
            }
        } else {
            this.i.setPadding(0, a(context, 26.0f), 0, 0);
            View view3 = this.e;
            if (view3 != null) {
                view3.setPadding(0, a(context, 25.0f), 0, 0);
            }
        }
        this.i.setVisibility(0);
        a(false);
    }

    public d a(int i) {
        this.c = i;
        return this;
    }

    public d(com.smartdigimkt.w6.f<?> fVar, g gVar) {
        this.a = fVar;
        this.b = gVar;
    }

    public d a(com.smartdigimkt.y5.a aVar) {
        this.l = aVar;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r17, android.view.View r18) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.a6.d.a(android.content.Context, android.view.View):void");
    }

    private void b(Context context, View view, float f) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).topMargin = a(context, f);
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).topMargin = a(context, f);
        }
    }

    public void b() {
        com.smartdigimkt.l7.b.a().e(new RunnableC0705d());
    }

    private void a(Context context) {
        View viewFindViewById = this.d.findViewById(h.a(context, "myoffer_include_invalid_button_full_screen", "id"));
        this.i = viewFindViewById;
        if (viewFindViewById == null) {
            this.i = this.d.findViewById(h.a(context, "myoffer_fl_invalid_btn", "id"));
        }
        this.e = this.d.findViewById(h.a(context, "myoffer_splash_ad_bottom_container", "id"));
        this.h = this.d.findViewById(h.a(context, "myoffer_ll_top_content", "id"));
        this.f = this.d.findViewById(h.a(context, "myoffer_panel_cta_layout", "id"));
        this.g = this.d.findViewById(h.a(context, "myoffer_shake_hint_text", "id"));
        this.k = this.d.findViewById(h.a(context, "myoffer_ll_title_desc_container", "id"));
        View view = this.i;
        if (view != null) {
            this.j = view.findViewById(h.a(context, "myoffer_invalid_btn", "id"));
        }
    }

    private void a(boolean z) {
        View view;
        if (z && (view = this.j) != null) {
            view.setOnClickListener(new a());
            return;
        }
        View view2 = this.i;
        if (view2 == null) {
            return;
        }
        view2.setOnClickListener(new b());
    }

    private void a(Context context, View view, float f) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = a(context, f);
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = a(context, f);
        }
    }

    private int a(Context context, float f) {
        return h.a(context, f);
    }

    public void a() {
        com.smartdigimkt.l7.b.a().e(new c());
    }
}
