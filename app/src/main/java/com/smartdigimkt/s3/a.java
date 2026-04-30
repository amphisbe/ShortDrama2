package com.smartdigimkt.s3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.a6.b;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.component.CTAButtonLayout;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a {
    CTAButtonLayout a;
    ImageView b;
    View c;
    View d;
    Context e;
    ValueAnimator f;
    boolean g;
    boolean h;
    int i;
    int j;

    /* JADX INFO: renamed from: com.smartdigimkt.s3.a$a, reason: collision with other inner class name */
    public class C0848a implements b.f {
        final /* synthetic */ Context a;

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public C0848a(Context context) {
            this.a = context;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            Context context;
            View viewFindViewById;
            View view = a.this.c;
            if (view == null || (context = this.a) == null || (viewFindViewById = view.findViewById(h.a(context, "myoffer_letter_top", "id"))) == null) {
                return;
            }
            viewFindViewById.setBackground(new BitmapDrawable(this.a.getResources(), bitmap));
        }
    }

    public class b implements b.f {
        final /* synthetic */ Context a;

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public b(Context context) {
            this.a = context;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            ImageView imageView = a.this.b;
            if (imageView == null || this.a == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
        }
    }

    public class c implements b.a {
        final /* synthetic */ b.a a;

        public c(b.a aVar) {
            this.a = aVar;
        }

        @Override // com.smartdigimkt.a6.b.a
        public void a(int i, int i2) {
            b.a aVar = this.a;
            if (aVar != null) {
                aVar.a(i, i2);
            }
        }
    }

    public class d implements View.OnClickListener {
        final /* synthetic */ b.a X;

        public d(b.a aVar) {
            this.X = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.a aVar = this.X;
            if (aVar != null) {
                aVar.a(1, 1);
            }
        }
    }

    public class e implements Runnable {
        final /* synthetic */ View X;

        /* JADX INFO: renamed from: com.smartdigimkt.s3.a$e$a, reason: collision with other inner class name */
        public class C0849a implements ValueAnimator.AnimatorUpdateListener {
            public C0849a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                double dSin = Math.sin(Math.toRadians(((Float) valueAnimator.getAnimatedValue()).floatValue())) * Math.pow(((valueAnimator.getDuration() * 2) - valueAnimator.getCurrentPlayTime()) / (valueAnimator.getDuration() * 2.0f), 2.0d);
                e eVar = e.this;
                eVar.X.setTranslationY(-((float) (((double) a.this.j) * dSin)));
            }
        }

        public e(View view) {
            this.X = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f = ValueAnimator.ofFloat(0.0f, 720.0f);
            a.this.f.setDuration(2000L);
            a.this.f.addUpdateListener(new C0849a());
            if (a.this.f.isStarted()) {
                return;
            }
            a.this.f.start();
        }
    }

    public void a(RelativeLayout relativeLayout, int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, i);
        this.c.setLayoutParams(layoutParams);
        relativeLayout.addView(this.c, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(8, this.c.getId());
        layoutParams2.addRule(5, this.c.getId());
        layoutParams2.addRule(7, this.c.getId());
        relativeLayout.addView(this.d, 0, layoutParams2);
    }

    public View b() {
        return this.a;
    }

    public int c() {
        return this.j;
    }

    public int d() {
        return this.i;
    }

    public a(Context context) {
        this.e = context;
        this.c = LayoutInflater.from(context).inflate(h.a(context, "myoffer_letter_top_layout", "layout"), (ViewGroup) null);
        View view = new View(context);
        this.d = view;
        view.setBackgroundResource(h.a(context, "myoffer_letter_bottom", k.d));
        this.a = (CTAButtonLayout) this.c.findViewById(h.a(context, "myoffer_panel_cta_layout", "id"));
        this.b = (ImageView) this.c.findViewById(h.a(context, "myoffer_letter_icon", "id"));
        String strC = com.smartdigimkt.j5.a.a().c("letter_bg");
        String strC2 = com.smartdigimkt.j5.a.a().c("letter_icon");
        if (!TextUtils.isEmpty(strC)) {
            com.smartdigimkt.d7.b.a(com.smartdigimkt.m6.b.p().k()).a(new com.smartdigimkt.d7.e(3, strC), new C0848a(context));
        }
        if (!TextUtils.isEmpty(strC2)) {
            com.smartdigimkt.d7.b.a(com.smartdigimkt.m6.b.p().k()).a(new com.smartdigimkt.d7.e(3, strC2), new b(context));
        }
    }

    public void a(f fVar, com.smartdigimkt.v6.a aVar, b.a aVar2) {
        if (!TextUtils.isEmpty(fVar.k())) {
            this.a.initSetting(fVar, aVar, false, new c(aVar2));
            this.a.setOnClickListener(new d(aVar2));
            this.b.setVisibility(8);
            this.a.setVisibility(0);
        } else {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
        }
        new com.smartdigimkt.a6.a(fVar, aVar).a(this.c);
    }

    public void a(int i) {
        this.i = (i * 111) / 300;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = this.i;
        this.c.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.width = i;
        layoutParams2.height = (layoutParams.height * 200) / 111;
        this.d.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams3.height = (layoutParams.height * 48) / 126;
        layoutParams3.bottomMargin = (this.i / 129) * 35;
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        int i2 = this.i;
        layoutParams4.bottomMargin = (i2 / 129) * 35;
        this.j = i2 / 3;
    }

    public void a(View view) {
        if (this.g || this.h) {
            return;
        }
        this.g = true;
        view.postDelayed(new e(view), 2000L);
    }

    public void a() {
        this.h = true;
        try {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f.cancel();
        } catch (Throwable unused) {
        }
    }
}
