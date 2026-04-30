package com.smartdigimkt.h5;

import android.app.Activity;
import android.content.Context;
import com.smartdigimkt.f5.b;
import com.smartdigimkt.f5.j;
import com.smartdigimkt.sdk.basead.ui.BaseATActivity;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.v3.i;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class f extends c {
    public static final String j = "f";
    private com.smartdigimkt.f5.e i;

    public class a extends b.c {
        final /* synthetic */ String d;

        @Override // com.smartdigimkt.f5.b.c
        public void a(h hVar) {
            String str = f.j;
            hVar.c();
            if (f.this.i != null) {
                f.this.i.onShowFailed(hVar);
            }
        }

        public a(String str) {
            this.d = str;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void b(j jVar) {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onAdShow(jVar);
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void c() {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onAdClosed();
            }
            com.smartdigimkt.f5.b.a().b(this.d);
        }

        @Override // com.smartdigimkt.f5.b.c
        public void d() {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onRewarded();
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void e() {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onVideoAdPlayEnd();
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void f() {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onVideoAdPlayStart();
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(j jVar) {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onAdClick(jVar);
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(boolean z) {
            String str = f.j;
            if (f.this.i != null) {
                f.this.i.onDeeplinkCallback(z);
            }
        }
    }

    public void a(com.smartdigimkt.f5.e eVar) {
        this.i = eVar;
    }

    public f(Context context, com.smartdigimkt.v6.a aVar, String str, boolean z) {
        super(context, aVar, str, z);
    }

    @Override // com.smartdigimkt.h5.a
    public void a(Activity activity) {
        try {
            if (this.b == null) {
                com.smartdigimkt.f5.e eVar = this.i;
                if (eVar != null) {
                    eVar.onShowFailed(i.a("30001", "context = null!"));
                    return;
                }
                return;
            }
            String strA = com.smartdigimkt.n8.h.a(d(), "extra_scenario", "");
            String str = this.c.f;
            int iK = com.smartdigimkt.n8.c.K(activity);
            String str2 = this.c.a + this.d + System.currentTimeMillis();
            com.smartdigimkt.f5.b.a().a(str2, new a(str2));
            com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
            cVar.c = this.f;
            cVar.d = str2;
            cVar.a = 1;
            cVar.h = this.c;
            cVar.e = iK;
            cVar.b = strA;
            BaseATActivity.a(activity, cVar);
        } catch (Exception e) {
            e.printStackTrace();
            com.smartdigimkt.f5.e eVar2 = this.i;
            if (eVar2 != null) {
                eVar2.onShowFailed(i.a("-9999", e.getMessage()));
            }
        }
    }
}
