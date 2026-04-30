package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.d7.e;
import com.smartdigimkt.j7.c;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class SimpleMediaATView extends FrameLayout {
    private int e0;
    private int f0;
    private int g0;
    ImageView h0;
    ImageView i0;
    private Bitmap j0;

    public class a implements b.f {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.SimpleMediaATView$a$a, reason: collision with other inner class name */
        public class RunnableC0868a implements Runnable {
            final /* synthetic */ Bitmap X;

            /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.SimpleMediaATView$a$a$a, reason: collision with other inner class name */
            public class C0869a implements b.InterfaceC0831b {
                @Override // com.smartdigimkt.o8.b.InterfaceC0831b
                public void a() {
                }

                public C0869a() {
                }

                @Override // com.smartdigimkt.o8.b.InterfaceC0831b
                public void a(Bitmap bitmap) {
                    SimpleMediaATView.this.i0.setImageBitmap(bitmap);
                    SimpleMediaATView.this.i0.setVisibility(0);
                }
            }

            public RunnableC0868a(Bitmap bitmap) {
                this.X = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                SimpleMediaATView.this.j0 = this.X;
                SimpleMediaATView.this.a(this.X);
                SimpleMediaATView.this.h0.setImageBitmap(this.X);
                SimpleMediaATView.this.h0.setVisibility(0);
                com.smartdigimkt.o8.b.a(SimpleMediaATView.this.getContext(), this.X, new C0869a());
            }
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
        }

        public a(String str) {
            this.a = str;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, this.a)) {
                SimpleMediaATView.this.post(new RunnableC0868a(bitmap));
            }
        }
    }

    public SimpleMediaATView(Context context) {
        this(context, null);
    }

    public SimpleMediaATView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bitmap bitmap) {
        int[] iArrA = c.a(this.e0, this.f0, bitmap.getWidth() / bitmap.getHeight());
        ViewGroup.LayoutParams layoutParams = this.h0.getLayoutParams();
        layoutParams.width = iArrA[0];
        layoutParams.height = iArrA[1];
        this.h0.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            int i = layoutParams2.width == -2 ? iArrA[0] : this.e0;
            int i2 = layoutParams2.height == -2 ? iArrA[1] : this.f0;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!childAt.equals(this.h0)) {
                    b(childAt, i);
                    a(childAt, i2);
                }
            }
        }
    }

    private void b(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public SimpleMediaATView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void initView(f fVar) {
        LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_simple_media_ad_view", "layout"), this);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.g0 = iMax;
        this.e0 = iMax;
        this.f0 = iMax;
        this.i0 = (ImageView) findViewById(h.a(getContext(), "myoffer_simple_background", "id"));
        ImageView imageView = (ImageView) findViewById(h.a(getContext(), "myoffer_simple_main_image", "id"));
        this.h0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        String strS = fVar.s();
        try {
            com.smartdigimkt.d7.b.a(getContext()).a(new e(1, strS), new a(strS));
        } catch (Throwable unused) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.j0;
        if (bitmap == null) {
            if (size != 0 && size < this.e0) {
                this.e0 = size;
            }
            if (size2 != 0 && size2 < this.f0) {
                this.f0 = size2;
                return;
            }
            return;
        }
        if (size != 0 && size < this.e0) {
            this.e0 = size;
            z = true;
        } else {
            z = false;
        }
        if (size2 != 0 && size2 < this.f0) {
            this.f0 = size2;
        } else if (!z) {
            return;
        }
        a(bitmap);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0031 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setLayoutParams(android.view.ViewGroup.LayoutParams r6) {
        /*
            r5 = this;
            super.setLayoutParams(r6)
            int r0 = r6.width
            r1 = 1
            r2 = -2
            r3 = -1
            if (r0 == r3) goto L15
            if (r0 != r2) goto Ld
            goto L15
        Ld:
            int r4 = r5.e0
            if (r4 == r0) goto L19
            r5.e0 = r0
            r0 = r1
            goto L1a
        L15:
            int r0 = r5.g0
            r5.e0 = r0
        L19:
            r0 = 0
        L1a:
            int r6 = r6.height
            if (r6 == r3) goto L28
            if (r6 != r2) goto L21
            goto L28
        L21:
            int r2 = r5.f0
            if (r2 == r6) goto L2c
            r5.f0 = r6
            goto L2d
        L28:
            int r6 = r5.g0
            r5.f0 = r6
        L2c:
            r1 = r0
        L2d:
            android.graphics.Bitmap r6 = r5.j0
            if (r6 == 0) goto L36
            if (r1 == 0) goto L36
            r5.a(r6)
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.basead.ui.SimpleMediaATView.setLayoutParams(android.view.ViewGroup$LayoutParams):void");
    }

    private void a(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }
}
