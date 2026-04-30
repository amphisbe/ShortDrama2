package com.smartdigimkt.r5;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.a6.b;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.ScanningAnimButton;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class b extends com.smartdigimkt.r5.a {

    public class a implements View.OnClickListener {
        final /* synthetic */ b.a X;

        public a(b.a aVar) {
            this.X = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.a aVar = this.X;
            if (aVar != null) {
                aVar.a(-100, 13);
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.r5.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0845b implements View.OnClickListener {
        final /* synthetic */ b.a X;

        public ViewOnClickListenerC0845b(b.a aVar) {
            this.X = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.X.a(1, 1);
        }
    }

    @Override // com.smartdigimkt.r5.d
    public void a(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(h.a(viewGroup.getContext(), "myoffer_close_cta_button_layout", "layout"), viewGroup);
        this.a = (ScanningAnimButton) viewGroup.findViewById(h.a(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.b = (ScanningAnimButton) viewGroup.findViewById(h.a(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    @Override // com.smartdigimkt.r5.d
    public void c(ViewGroup viewGroup) {
    }

    @Override // com.smartdigimkt.r5.a, com.smartdigimkt.r5.d
    public void b(ViewGroup viewGroup) {
        super.b(viewGroup);
        ScanningAnimButton scanningAnimButton = this.b;
        if (scanningAnimButton != null) {
            scanningAnimButton.setEnabled(true);
            Context context = viewGroup.getContext();
            this.b.setBackgroundResource(h.a(context, "myoffer_splash_bg_rectangle_btn_cta_close_minor_active", k.d));
            this.b.setTextColor(context.getResources().getColor(h.a(context, "color_cta_text", "color")));
        }
    }

    @Override // com.smartdigimkt.r5.d
    public void a(ViewGroup viewGroup, f fVar, com.smartdigimkt.v6.a aVar, boolean z, b.a aVar2) {
        if (this.b != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            int i = layoutParams.width;
            if (i > 0 && i < h.a(viewGroup.getContext(), 240.0f)) {
                layoutParams.width = h.a(viewGroup.getContext(), 296.0f);
                viewGroup.setLayoutParams(layoutParams);
            }
            this.b.setVisibility(0);
            if (!TextUtils.isEmpty(aVar.t.F1())) {
                this.b.setText(aVar.t.F1());
            }
            this.b.setOnClickListener(new a(aVar2));
            this.b.setEnabled(false);
        }
        if (this.a != null) {
            if (!TextUtils.isEmpty(fVar.n())) {
                this.a.setText(fVar.n());
            } else {
                this.a.setText(i.a(viewGroup.getContext(), fVar));
            }
            if (viewGroup.getParent() != null && (viewGroup.getParent() instanceof ViewGroup)) {
                ((ViewGroup) viewGroup.getParent()).setClipChildren(false);
            }
            if (fVar.i() != null) {
                this.a.startAnimation(fVar.i().L());
            }
            if (aVar2 != null) {
                this.a.setOnClickListener(new ViewOnClickListenerC0845b(aVar2));
            }
        }
    }
}
