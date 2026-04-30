package com.smartdigimkt.b5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.smartdigimkt.k3.d;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.ui.OwnNativeATView;
import com.smartdigimkt.sdk.basead.ui.SimpleMediaATView;
import com.smartdigimkt.sdk.basead.ui.SimplePlayerMediaView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w5.g;
import com.smartdigimkt.w6.l;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b extends com.smartdigimkt.b5.a {
    FrameLayout H;

    public class a implements View.OnClickListener {
        final /* synthetic */ Context X;

        /* JADX INFO: renamed from: com.smartdigimkt.b5.b$a$a, reason: collision with other inner class name */
        public class C0712a implements d.a {
            @Override // com.smartdigimkt.k3.d.a
            public void a() {
            }

            @Override // com.smartdigimkt.k3.d.a
            public void b() {
            }

            public C0712a() {
            }
        }

        public a(Context context) {
            this.X = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.smartdigimkt.k3.d dVar = new com.smartdigimkt.k3.d();
            Context context = this.X;
            b bVar = b.this;
            dVar.a(context, bVar.c, bVar.d, new C0712a());
        }
    }

    @Override // com.smartdigimkt.b5.a
    public View d() {
        View[] viewArr = new View[1];
        a(this.s, viewArr);
        if (viewArr[0] == null) {
            return this.s;
        }
        this.t = new WeakReference<>(viewArr[0]);
        return viewArr[0];
    }

    private void a(View view, View[] viewArr) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a(viewGroup.getChildAt(i), viewArr);
            }
            return;
        }
        if ((view instanceof TextView) && TextUtils.equals(((TextView) view).getText().toString(), this.c.n())) {
            viewArr[0] = view;
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public View generateShakeViewContainer() {
        if (!i.a(this.d)) {
            return null;
        }
        if (this.H == null) {
            FrameLayout frameLayout = new FrameLayout(this.b.getApplicationContext());
            this.H = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            this.B.put(g.a.b, this.H);
        }
        return this.H;
    }

    @Override // com.smartdigimkt.y4.a
    public View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        com.smartdigimkt.w6.g gVar;
        if (this.i == 1 && !TextUtils.isEmpty(this.c.k0())) {
            SimplePlayerMediaView simplePlayerMediaView = new SimplePlayerMediaView(context);
            a(simplePlayerMediaView, sDMNativeAdMediaViewListener);
            return simplePlayerMediaView;
        }
        if (TextUtils.isEmpty(this.c.s())) {
            return null;
        }
        SimpleMediaATView simpleMediaATView = new SimpleMediaATView(context);
        simpleMediaATView.initView(this.c);
        com.smartdigimkt.v6.a aVar = this.d;
        if (aVar != null && (gVar = aVar.t) != null && gVar.T() != 1) {
            simpleMediaATView.setOnClickListener(this.F);
        }
        return simpleMediaATView;
    }

    public b(Context context, l lVar, com.smartdigimkt.v6.a aVar, boolean z) {
        super(context, lVar, aVar, z);
    }

    @Override // com.smartdigimkt.y4.a
    public ViewGroup getCustomAdContainer() {
        OwnNativeATView ownNativeATViewE = e();
        this.s = ownNativeATViewE;
        return ownNativeATViewE;
    }

    @Override // com.smartdigimkt.b5.a, com.smartdigimkt.y4.a
    public void registerAdView(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
        l lVar;
        Context context;
        super.registerAdView(view, list, list2, layoutParams, view2);
        if (this.s != null && (lVar = this.c) != null && this.d != null && !TextUtils.isEmpty(lVar.z()) && (context = this.s.getContext()) != null) {
            ImageView imageView = new ImageView(context);
            int iA = h.a(context, 5.0f);
            int iA2 = h.a(context, 24.0f);
            int iA3 = h.a(context, 4.0f);
            imageView.setPadding(iA, iA, iA, iA);
            imageView.setBackgroundResource(h.a(context, "myoffer_bg_feedback_button", k.d));
            imageView.setImageResource(h.a(context, "myoffer_feedback_icon", k.d));
            if (layoutParams != null) {
                layoutParams.width = iA2;
                layoutParams.height = iA2;
            } else {
                layoutParams = new FrameLayout.LayoutParams(iA2, iA2);
                layoutParams.gravity = 83;
                layoutParams.bottomMargin = iA3;
                layoutParams.leftMargin = iA3;
            }
            imageView.setOnClickListener(new a(context));
            this.s.addView(imageView, layoutParams);
        }
    }
}
