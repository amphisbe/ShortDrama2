package com.smartdigimkt.t5;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.a6.b;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.CountDownView;
import com.smartdigimkt.sdk.basead.ui.component.emdcardimprove.SecondEndCardView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.d;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class d extends com.smartdigimkt.t5.a {
    SecondEndCardView q;
    com.smartdigimkt.a6.a r;
    int s;
    boolean t;
    boolean u;
    private View v;

    public class a implements View.OnClickListener {
        final /* synthetic */ ViewGroup X;

        /* JADX INFO: renamed from: com.smartdigimkt.t5.d$a$a, reason: collision with other inner class name */
        public class C0889a implements b.a {
            public C0889a() {
            }

            @Override // com.smartdigimkt.a6.b.a
            public void a(int i, int i2) {
                switch (i2) {
                    case 36:
                        break;
                    case 37:
                        if (d.this.s < 2) {
                            return;
                        }
                        break;
                    case 38:
                        if (d.this.s < 3) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                c.a aVar = d.this.f;
                if (aVar != null) {
                    aVar.a(i, i2);
                }
            }
        }

        public a(ViewGroup viewGroup) {
            this.X = viewGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CountDownView countDownView;
            d.a aVar = d.this.i;
            if (aVar != null) {
                aVar.a(true);
            }
            SecondEndCardView secondEndCardView = d.this.q;
            if (secondEndCardView != null && secondEndCardView.getParent() == null) {
                d dVar = d.this;
                if (dVar.t) {
                    ViewGroup viewGroup = dVar.h;
                    if (viewGroup != null) {
                        viewGroup.setVisibility(4);
                        if (d.this.h.getParent() instanceof ViewGroup) {
                            ((ViewGroup) d.this.h.getParent()).addView(d.this.q, -1, -1);
                        }
                    }
                } else {
                    this.X.addView(dVar.q, -1, -1);
                }
                d dVar2 = d.this;
                dVar2.v = dVar2.q;
                d dVar3 = d.this;
                dVar3.r = new com.smartdigimkt.a6.a(dVar3.c, dVar3.d);
                d dVar4 = d.this;
                dVar4.r.a(dVar4.q);
                d.this.q.setSecondECClickListener(new C0889a());
            }
            d dVar5 = d.this;
            dVar5.b(dVar5.d.t.Z0());
            d dVar6 = d.this;
            if (dVar6.t && (countDownView = dVar6.o) != null) {
                com.smartdigimkt.j7.c.a(countDownView);
                ViewGroup.LayoutParams layoutParams = d.this.o.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
                layoutParams2.addRule(11);
                layoutParams2.setMargins(0, h.a(d.this.b, 8.0f), h.a(d.this.b, 8.0f), 0);
                d dVar7 = d.this;
                dVar7.q.addCloseView(dVar7.o, layoutParams2);
            }
            d.this.a(true);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            if (dVar.u || dVar.s != 4) {
                d.a aVar = dVar.i;
                if (aVar != null) {
                    aVar.b();
                    return;
                }
                return;
            }
            c.a aVar2 = dVar.f;
            if (aVar2 != null) {
                aVar2.a(1, 39);
            }
        }
    }

    @Override // com.smartdigimkt.t5.a
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        this.v = this.h;
        this.s = this.d.t.Y0();
        SecondEndCardView secondEndCardView = new SecondEndCardView(this.b);
        this.q = secondEndCardView;
        secondEndCardView.setAdTitle(this.c.g0());
        this.q.setAdDesc(this.c.r());
        if (TextUtils.isEmpty(this.c.w())) {
            this.q.setAdIcon(this.c.s());
        } else {
            this.q.setAdIcon(this.c.w());
        }
        if (TextUtils.isEmpty(this.c.n())) {
            SecondEndCardView secondEndCardView2 = this.q;
            Context context = this.b;
            secondEndCardView2.setCTAText(context.getString(i.a(context, this.c)));
        } else {
            this.q.setCTAText(this.c.n());
        }
        boolean z = this.g != 1;
        this.t = z;
        this.q.addApkComplianceElements(!z);
        if (!this.t) {
            this.q.setBackgroundColor(Color.parseColor("#CC000000"));
        }
        View viewD = d();
        if (viewD == null) {
            viewD = c();
        }
        if (viewD != null) {
            if ((viewD instanceof TextView) && TextUtils.isEmpty(this.d.t.F1())) {
                ((TextView) viewD).setText(h.a(this.b, "myoffer_sub_close_default_skip_text", "string"));
            }
            if (viewD instanceof ImageView) {
                viewD.setBackgroundResource(h.a(this.b, "myoffer_base_skip_icon", k.d));
            }
            viewD.setOnClickListener(new a(viewGroup));
        }
        this.u = false;
    }

    @Override // com.smartdigimkt.t5.a
    public View e() {
        return this.v;
    }

    public d(Context context, f fVar, com.smartdigimkt.v6.a aVar, c.a aVar2, int i, ViewGroup viewGroup) {
        super(context, fVar, aVar, aVar2, i, viewGroup);
        this.s = 1;
    }

    @Override // com.smartdigimkt.t5.a
    public void b() {
        super.b();
        this.u = true;
    }

    @Override // com.smartdigimkt.t5.a
    public void a(long j) {
        super.a(j);
        if (this.m >= this.n) {
            com.smartdigimkt.a6.b.a(this.o, true, this.d, false);
            this.o.setOnClickListener(new b());
        }
    }
}
