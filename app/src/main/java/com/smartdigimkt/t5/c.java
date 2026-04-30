package com.smartdigimkt.t5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.a6.b;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.sdk.basead.ui.CountDownView;
import com.smartdigimkt.sdk.basead.ui.component.emdcardimprove.RedPacketPage;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.d;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class c extends com.smartdigimkt.t5.a {
    private RedPacketPage q;
    com.smartdigimkt.a6.a r;
    int s;
    int t;

    public class a implements b.a {

        /* JADX INFO: renamed from: com.smartdigimkt.t5.c$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0888a implements View.OnClickListener {
            public ViewOnClickListenerC0888a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.a aVar = c.this.i;
                if (aVar != null) {
                    aVar.b();
                }
            }
        }

        @Override // com.smartdigimkt.a6.b.a
        public void a(int i, int i2) {
            boolean z;
            c.a aVar;
            boolean z2 = true;
            switch (i2) {
                case 27:
                    z = c.this.d.t.U0() == 2;
                    if (!z) {
                        c cVar = c.this;
                        com.smartdigimkt.a6.b.a(cVar.o, true, cVar.d, false);
                    }
                    z2 = z;
                    break;
                case 28:
                    if (c.this.s < 2) {
                        z = false;
                        z2 = z;
                    } else {
                        z = false;
                    }
                    break;
                case 29:
                    if (c.this.s < 1) {
                        z = false;
                        z2 = z;
                    } else {
                        z = false;
                    }
                    break;
                case 30:
                    z = false;
                    break;
                case 31:
                    if (c.this.t < 1) {
                        z = false;
                        z2 = z;
                    } else {
                        z = false;
                    }
                    break;
                default:
                    z = false;
                    z2 = z;
                    break;
            }
            if (z2 && (aVar = c.this.f) != null) {
                aVar.a(i, i2);
            }
            if (z) {
                if (c.this.q != null) {
                    com.smartdigimkt.j7.c.a(c.this.q);
                    d.a aVar2 = c.this.i;
                    if (aVar2 != null) {
                        aVar2.a(false);
                    }
                }
                c.this.o.setVisibility(0);
                c.this.o.setOnClickListener(new ViewOnClickListenerC0888a());
            }
        }

        public a() {
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.a aVar = c.this.i;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    @Override // com.smartdigimkt.t5.a
    public void a(ViewGroup viewGroup) {
        super.a(viewGroup);
        this.s = this.d.t.P0() / 10;
        this.t = this.d.t.P0() % 10;
        this.q = new RedPacketPage(this.b);
        com.smartdigimkt.a6.a aVar = new com.smartdigimkt.a6.a(this.c, this.d);
        this.r = aVar;
        aVar.a(this.q);
        this.q.setOpenIconClickClickAction(this.d.t.U0());
        this.q.setRedPacketClickListener(new a());
        f fVar = this.c;
        if (fVar != null) {
            String strG0 = fVar.g0();
            f fVar2 = this.c;
            if ((fVar2 instanceof com.smartdigimkt.w6.d) && !TextUtils.isEmpty(((com.smartdigimkt.w6.d) fVar2).z0())) {
                strG0 = ((com.smartdigimkt.w6.d) this.c).z0();
            }
            this.q.setAdTitle(TextUtils.isEmpty(strG0) ? "" : !TextUtils.isEmpty(this.d.t.O0()) ? this.d.t.O0().replace("{__sender__}", "") : this.b.getResources().getString(h.a(this.b, "myoffer_red_packet_title_text", "string"), strG0));
            this.q.setAdBless(this.d.t.K0());
            if (TextUtils.isEmpty(this.c.w())) {
                this.q.setAdIconUrl(this.c.s());
            } else {
                this.q.setAdIconUrl(this.c.w());
            }
            this.q.setAdNotice(this.d.t.N0(), this.c.j());
            this.q.setCTAText(this.d.t.L0());
        }
        viewGroup.addView(this.q, -1, -1);
        b(this.d.t.W());
        CountDownView countDownView = this.o;
        if (countDownView != null) {
            com.smartdigimkt.a6.b.a(countDownView, false, this.d, false);
        }
        d.a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a(true);
        }
    }

    public c(Context context, f fVar, com.smartdigimkt.v6.a aVar, c.a aVar2, int i, ViewGroup viewGroup) {
        super(context, fVar, aVar, aVar2, i, viewGroup);
    }

    @Override // com.smartdigimkt.t5.a
    public void f() {
        super.f();
        d.a aVar = this.i;
        if (aVar != null) {
            aVar.a(1);
        }
    }

    @Override // com.smartdigimkt.t5.a
    public void a(long j) {
        super.a(j);
        if (this.m >= this.n) {
            this.o.setOnClickListener(new b());
        }
    }
}
