package com.smartdigimkt.l5;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.v0.k;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class c {
    private ViewGroup a;
    private ImageView b;
    private int c;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (c.this.a instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(c.this.c, c.this.c);
                    layoutParams.addRule(13);
                    c.this.a.addView(c.this.b, layoutParams);
                } else if (c.this.a instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(c.this.c, c.this.c);
                    layoutParams2.gravity = 17;
                    c.this.a.addView(c.this.b, layoutParams2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.b.setAlpha(1.0f);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setInterpolator(new LinearInterpolator());
                rotateAnimation.setRepeatCount(-1);
                c.this.b.startAnimation(rotateAnimation);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.l5.c$c, reason: collision with other inner class name */
    public class RunnableC0797c implements Runnable {
        public RunnableC0797c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.b.clearAnimation();
                c.this.b.setAlpha(0.0f);
                c.this.a.removeView(c.this.b);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(int i) {
        this.c = (int) TypedValue.applyDimension(1, i, this.a.getResources().getDisplayMetrics());
    }

    public void b() {
        if (this.b != null) {
            this.a.post(new RunnableC0797c());
        }
    }

    public void c() {
        a();
        this.b.post(new b());
    }

    public c(ViewGroup viewGroup) {
        this.a = viewGroup;
        ImageView imageView = new ImageView(this.a.getContext());
        this.b = imageView;
        imageView.setId(h.a(this.a.getContext(), "myoffer_loading_id", "id"));
        this.b.setImageResource(h.a(this.a.getContext(), "myoffer_loading", k.d));
        this.c = (int) TypedValue.applyDimension(1, 50.0f, this.a.getResources().getDisplayMetrics());
    }

    private void a() {
        ImageView imageView = this.b;
        if (imageView != null) {
            this.a.removeView(imageView);
        }
        this.a.post(new a());
    }
}
