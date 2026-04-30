package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.a6.b;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView;
import com.smartdigimkt.w5.g;
import com.smartdigimkt.w6.f;
import java.util.HashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LetterHalfScreenATView extends HalfScreenATView {
    com.smartdigimkt.s3.a E1;
    int F1;
    int G1;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LetterHalfScreenATView.this.a(1, 7);
        }
    }

    public class b implements b.a {
        public b() {
        }

        @Override // com.smartdigimkt.a6.b.a
        public void a(int i, int i2) {
            LetterHalfScreenATView.this.a(i, i2);
        }
    }

    public LetterHalfScreenATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView
    public int h0() {
        return 9;
    }

    public LetterHalfScreenATView(Context context, com.smartdigimkt.v6.a aVar, f fVar, String str, int i, int i2) {
        super(context, aVar, fVar, str, i, i2);
        if (this.s0 != null) {
            HashMap map = new HashMap();
            map.put(g.a.a, 1);
            this.s0.a(map);
        }
    }

    private void l0() {
        this.E1.a(this.g0, this.f0, new b());
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView, com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void P() {
        BasePlayerView basePlayerViewC = this.r0.c();
        if (basePlayerViewC != null) {
            this.e1.setPadding(basePlayerViewC.getPaddingLeft(), basePlayerViewC.getPaddingTop(), basePlayerViewC.getPaddingRight(), basePlayerViewC.getPaddingBottom());
        }
        super.P();
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView, com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public boolean b(int i) {
        if (this.g0.v0()) {
            return false;
        }
        return (TextUtils.isEmpty(this.g0.w()) && TextUtils.isEmpty(this.g0.g0()) && TextUtils.isEmpty(this.g0.r())) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void d0() {
        if (b(this.N0)) {
            super.d0();
        } else {
            getPanelView().setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView, com.smartdigimkt.sdk.basead.ui.BaseScreenATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        int i = (this.G1 * 2) / 3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView
    public void k0() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d1.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c1.getLayoutParams();
        BasePlayerView basePlayerViewC = this.r0.c();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) basePlayerViewC.getLayoutParams();
        int i = this.E0;
        int i2 = (i - layoutParams2.leftMargin) - layoutParams2.rightMargin;
        int i3 = this.F1 * 2;
        int i4 = i2 - i3;
        this.G0 = i4;
        this.H0 = i4;
        this.E1.a(i - i3);
        int iD = this.E1.d();
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        this.c1.setLayoutParams(layoutParams2);
        layoutParams3.width = this.G0;
        layoutParams3.height = this.H0;
        basePlayerViewC.setLayoutParams(layoutParams3);
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = this.H0;
        layoutParams.bottomMargin = this.E1.c();
        this.d1.setLayoutParams(layoutParams);
        PanelView panelView = this.d1;
        panelView.setPadding(panelView.getPaddingLeft(), this.d1.getPaddingTop(), this.d1.getPaddingRight(), (iD - this.E1.c()) + h.a(getContext(), 9.0f));
        if (!b(this.N0)) {
            layoutParams3.bottomMargin = this.E1.c();
            layoutParams3.height = (this.H0 + this.E1.d()) - (this.E1.c() * 2);
            basePlayerViewC.setLayoutParams(layoutParams3);
            basePlayerViewC.setPadding(basePlayerViewC.getPaddingLeft(), basePlayerViewC.getPaddingTop(), basePlayerViewC.getPaddingRight(), this.E1.d() - (this.E1.c() * 2));
        }
        this.G1 = layoutParams3.height;
        this.E1.a(this.c1);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView, com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void G() {
        com.smartdigimkt.w6.g gVar;
        super.G();
        com.smartdigimkt.v6.a aVar = this.f0;
        if (aVar != null && (gVar = aVar.t) != null && gVar.T() == 0) {
            this.c1.setOnClickListener(new a());
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void L() {
        super.L();
        com.smartdigimkt.s3.a aVar = this.E1;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.HalfScreenATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public void d() {
        this.F1 = h.a(getContext(), 38.0f);
        LayoutInflater.from(getContext()).inflate(h.a(getContext(), "myoffer_half_screen_letter_vertical", "layout"), this);
        int i = this.F1;
        setPadding(i, 0, i, 0);
        setBackgroundResource(h.a(getContext(), "dailog_background_color", "color"));
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseScreenATView
    public void w() {
        super.w();
        com.smartdigimkt.s3.a aVar = new com.smartdigimkt.s3.a(getContext());
        this.E1 = aVar;
        aVar.a((RelativeLayout) this.c1.getParent(), this.c1.getId());
        this.q0 = this.E1.b();
        l0();
    }
}
