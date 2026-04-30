package com.smartdigimkt.a6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.k3.d;
import com.smartdigimkt.sdk.basead.ui.RoundCornerRelativeLayout;
import com.smartdigimkt.v0.k;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    View a;
    private final com.smartdigimkt.w6.f<?> b;
    private final com.smartdigimkt.v6.a c;
    private com.smartdigimkt.w6.g d;
    private FrameLayout e;
    private View f;
    ImageView g;
    TextView h;
    TextView i;
    TextView j;
    TextView k;
    TextView l;
    TextView m;
    RoundCornerRelativeLayout n;
    ImageView o;

    /* JADX INFO: renamed from: com.smartdigimkt.a6.a$a, reason: collision with other inner class name */
    public class ViewTreeObserverOnGlobalLayoutListenerC0702a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View X;

        public ViewTreeObserverOnGlobalLayoutListenerC0702a(View view) {
            this.X = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.X.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int height = this.X.getHeight();
            int width = this.X.getWidth();
            int iA = com.smartdigimkt.n8.h.a(this.X.getContext(), 8.0f);
            ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
            layoutParams.height = iA;
            if (width <= 0 || height <= 0) {
                layoutParams.width = iA;
            } else {
                layoutParams.width = (iA * width) / height;
            }
            this.X.setLayoutParams(layoutParams);
        }
    }

    public class b implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        public b() {
        }
    }

    public class c implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        public c() {
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.smartdigimkt.o8.c.a(com.smartdigimkt.m6.b.p().k(), a.this.b.Z());
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.smartdigimkt.o8.c.a(com.smartdigimkt.m6.b.p().k(), a.this.b.W());
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.smartdigimkt.o8.c.a(com.smartdigimkt.m6.b.p().k(), a.this.b.u());
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.smartdigimkt.o8.c.a(com.smartdigimkt.m6.b.p().k(), a.this.c.t.M0());
        }
    }

    public class h implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }

        public h() {
        }
    }

    public class i implements b.f {

        /* JADX INFO: renamed from: com.smartdigimkt.a6.a$i$a, reason: collision with other inner class name */
        public class RunnableC0703a implements Runnable {
            public RunnableC0703a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.c != null && a.this.b.w0() && a.this.c.j == 28) {
                    a.this.g.setBackgroundColor(Color.parseColor("#66999999"));
                }
            }
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public i() {
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, a.this.b.c())) {
                a.this.g.setScaleType(ImageView.ScaleType.FIT_XY);
                a.this.g.setImageBitmap(bitmap);
                a.this.g.setVisibility(0);
                a.this.g.post(new RunnableC0703a());
            }
        }
    }

    public class j implements View.OnClickListener {
        final /* synthetic */ Context X;

        /* JADX INFO: renamed from: com.smartdigimkt.a6.a$j$a, reason: collision with other inner class name */
        public class C0704a implements d.a {
            @Override // com.smartdigimkt.k3.d.a
            public void a() {
            }

            @Override // com.smartdigimkt.k3.d.a
            public void b() {
            }

            public C0704a() {
            }
        }

        public j(Context context) {
            this.X = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            new com.smartdigimkt.k3.d().a(this.X, a.this.b, a.this.c, new C0704a());
        }
    }

    private void b(View view) {
        Context context = view.getContext();
        this.e = (FrameLayout) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_ad_logo_container", "id"));
        this.g = (ImageView) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_ad_logo", "id"));
        this.n = (RoundCornerRelativeLayout) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_banner_ad_logo_container", "id"));
        this.o = (ImageView) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_banner_self_ad_logo_label", "id"));
        if (this.g == null) {
            this.g = (ImageView) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_banner_self_ad_logo", "id"));
        }
        if (c(this.f)) {
            return;
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.g.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.g.setOnClickListener(new h());
            this.g.setImageResource(com.smartdigimkt.n8.h.a(context, "myoffer_ad_logo_default", k.d));
            if (!TextUtils.isEmpty(this.b.c())) {
                int iA = com.smartdigimkt.n8.h.a(context, 100.0f);
                com.smartdigimkt.d7.b.a(context).a(new com.smartdigimkt.d7.e(3, this.b.c()), iA, iA, new i());
            } else if (this.b.d() != null) {
                Bitmap bitmapD = this.b.d();
                ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
                int i2 = layoutParams.height;
                layoutParams.width = (int) (i2 * ((bitmapD.getWidth() * 1.0f) / bitmapD.getHeight()));
                layoutParams.height = i2;
                this.g.setLayoutParams(layoutParams);
                this.g.setScaleType(ImageView.ScaleType.FIT_XY);
                this.g.setImageBitmap(bitmapD);
                this.g.setImageBitmap(this.b.d());
                this.g.setVisibility(0);
            } else if (this.b.w0()) {
                this.g.setVisibility(4);
            }
        }
        if (this.n != null) {
            com.smartdigimkt.w6.f<?> fVar = this.b;
            if (fVar == null || TextUtils.isEmpty(fVar.z()) || this.o == null) {
                this.n.setRadius(0);
                return;
            }
            this.n.setRadius(2);
            this.o.setVisibility(0);
            this.g.setClickable(false);
            this.n.setOnClickListener(new j(context));
        }
    }

    private boolean c(View view) {
        if (this.e == null || view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        this.e.removeAllViews();
        this.e.addView(view);
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0702a(view));
        return true;
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        b(view);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_four_element_container", "id"));
        this.a = viewGroup;
        if (viewGroup == null) {
            return;
        }
        this.h = (TextView) viewGroup.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_publisher_name", "id"));
        this.j = (TextView) this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_privacy_agreement", "id"));
        this.k = (TextView) this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_permission_manage", "id"));
        this.i = (TextView) this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_version_name", "id"));
        this.l = (TextView) this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_function_manage", "id"));
        this.m = (TextView) this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_disclaimer", "id"));
        View viewFindViewById = view.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_four_element_container_bg", "id"));
        View viewFindViewById2 = this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_center_line1", "id"));
        if (viewFindViewById2 == null) {
            viewFindViewById2 = this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_banner_center_line", "id"));
        }
        View viewFindViewById3 = this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_center_line2", "id"));
        if (viewFindViewById3 == null) {
            viewFindViewById3 = this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_banner_center_line2", "id"));
        }
        View viewFindViewById4 = this.a.findViewById(com.smartdigimkt.n8.h.a(context, "myoffer_center_line3", "id"));
        if (this.b.q0()) {
            this.a.setVisibility(0);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            TextView textView = this.h;
            if (textView != null) {
                textView.setVisibility(0);
                this.h.setText(this.b.b0());
                this.h.setOnClickListener(new b());
            }
            TextView textView2 = this.i;
            if (textView2 != null) {
                textView2.setVisibility(0);
                this.i.setText(context.getResources().getString(com.smartdigimkt.n8.h.a(context, "myoffer_panel_version", "string"), this.b.h()));
                this.i.setOnClickListener(new c());
            }
            if (this.j != null) {
                if (TextUtils.isEmpty(this.b.Z())) {
                    this.j.setVisibility(8);
                } else {
                    this.j.setVisibility(0);
                    this.j.setOnClickListener(new d());
                }
            }
            if (this.k != null) {
                if (TextUtils.isEmpty(this.b.W())) {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    this.k.setVisibility(8);
                } else {
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    this.k.setVisibility(0);
                    this.k.setOnClickListener(new e());
                }
            }
            if (this.l != null) {
                if (TextUtils.isEmpty(this.b.u())) {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                    this.l.setVisibility(8);
                } else {
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                    this.l.setVisibility(0);
                    this.l.setOnClickListener(new f());
                }
            }
        } else {
            if (this.a != null && !TextUtils.equals(String.valueOf(this.d.Z()), "2")) {
                this.a.setVisibility(8);
            }
            TextView textView3 = this.i;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            TextView textView4 = this.h;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            TextView textView5 = this.j;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.k;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.l;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            if (viewFindViewById != null) {
                try {
                    viewFindViewById.setBackground(null);
                } catch (Throwable unused) {
                }
            }
        }
        if (this.m != null) {
            View view2 = this.a;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.m.setVisibility(0);
            if (viewFindViewById4 != null && this.b.q0()) {
                viewFindViewById4.setVisibility(0);
            }
            if (TextUtils.isEmpty(this.c.t.M0())) {
                return;
            }
            this.m.setOnClickListener(new g());
        }
    }

    public void d(View view) {
        this.f = view;
    }

    public a(com.smartdigimkt.w6.f<?> fVar, com.smartdigimkt.v6.a aVar) {
        this.b = fVar;
        this.c = aVar;
        if (fVar != null) {
            this.d = aVar.t;
        }
    }

    public void a() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void a(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }
}
