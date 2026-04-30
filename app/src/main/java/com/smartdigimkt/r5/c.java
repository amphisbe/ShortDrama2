package com.smartdigimkt.r5;

import android.graphics.Color;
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
public class c extends com.smartdigimkt.r5.a {

    public class a implements View.OnClickListener {
        final /* synthetic */ boolean X;
        final /* synthetic */ b.a Y;

        public a(boolean z, b.a aVar) {
            this.X = z;
            this.Y = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.X) {
                this.Y.a(1, 40);
            } else {
                this.Y.a(1, 24);
            }
        }
    }

    public class b implements View.OnClickListener {
        final /* synthetic */ boolean X;
        final /* synthetic */ b.a Y;

        public b(boolean z, b.a aVar) {
            this.X = z;
            this.Y = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.X) {
                this.Y.a(1, 41);
            } else {
                this.Y.a(1, 25);
            }
        }
    }

    @Override // com.smartdigimkt.r5.d
    public void a(ViewGroup viewGroup) {
        LayoutInflater.from(viewGroup.getContext()).inflate(h.a(viewGroup.getContext(), "myoffer_cta_button_layout", "layout"), viewGroup);
        this.a = (ScanningAnimButton) viewGroup.findViewById(h.a(viewGroup.getContext(), "myoffer_cta_button_major", "id"));
        this.b = (ScanningAnimButton) viewGroup.findViewById(h.a(viewGroup.getContext(), "myoffer_cta_button_minor", "id"));
    }

    @Override // com.smartdigimkt.r5.d
    public void c(ViewGroup viewGroup) {
        ScanningAnimButton scanningAnimButton = this.b;
        if (scanningAnimButton != null) {
            scanningAnimButton.setTextColor(Color.parseColor("#FFFFFF"));
            this.b.setBackgroundResource(h.a(viewGroup.getContext(), "myoffer_splash_bg_rectangle_btn_cta_asseblem_minor_white", k.d));
        }
    }

    @Override // com.smartdigimkt.r5.d
    public void a(ViewGroup viewGroup, f fVar, com.smartdigimkt.v6.a aVar, boolean z, b.a aVar2) {
        boolean zA = a(fVar, z);
        ScanningAnimButton scanningAnimButton = this.b;
        if (scanningAnimButton != null) {
            if (zA) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                int i = layoutParams.width;
                if (i > 0 && i < h.a(viewGroup.getContext(), 240.0f)) {
                    layoutParams.width = h.a(viewGroup.getContext(), 296.0f);
                    viewGroup.setLayoutParams(layoutParams);
                }
                this.b.setVisibility(0);
                if (!TextUtils.isEmpty(aVar.t.J())) {
                    this.b.setText(aVar.t.J());
                }
                if (aVar2 != null) {
                    this.b.setOnClickListener(new a(z, aVar2));
                }
            } else {
                scanningAnimButton.setVisibility(8);
            }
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
            if (aVar2 == null || !zA) {
                return;
            }
            this.a.setOnClickListener(new b(z, aVar2));
        }
    }

    public boolean a(f fVar, boolean z) {
        if (fVar == null) {
            return false;
        }
        int iK = fVar.i().K();
        return iK != 2 ? iK != 3 ? iK == 4 : !z : z;
    }
}
