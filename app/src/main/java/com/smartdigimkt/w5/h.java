package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView;
import com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.CountDownSkipIncentiveTaskView;
import com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.QAIncentiveTaskView;
import com.smartdigimkt.w5.c;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class h extends c {
    com.smartdigimkt.h7.c l;
    BaseIncentiveTaskView m;
    private long n;
    private long o;
    private boolean p;
    private int q;
    private final int i = 1;
    private final int j = 2;
    private final int k = 3;
    private int r = 3;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c();
        }
    }

    public class b implements BaseIncentiveTaskView.c {
        @Override // com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.c
        public void a(long j) {
            c.a aVar = h.this.h;
            if (aVar instanceof c.b) {
                ((c.b) aVar).a(j);
            }
        }

        public b() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.c
        public void onClose() {
            h hVar = h.this;
            com.smartdigimkt.i7.d.a(hVar.c, hVar.b, hVar.o, h.this.p, h.this.n, h.this.r);
            h.this.b();
        }

        @Override // com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.c
        public void a() {
            h.this.p = true;
            h hVar = h.this;
            c.a aVar = hVar.h;
            if (aVar != null) {
                aVar.a(16, hVar.q == 3 ? 42 : 13);
            }
        }

        @Override // com.smartdigimkt.sdk.basead.ui.improveclick.incentivetask.BaseIncentiveTaskView.c
        public void a(int i) {
            h.this.r = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        BaseIncentiveTaskView baseIncentiveTaskView = this.m;
        if (baseIncentiveTaskView != null) {
            com.smartdigimkt.j7.c.a(baseIncentiveTaskView);
            c.a aVar = this.h;
            if (aVar instanceof c.b) {
                ((c.b) aVar).b();
            }
            this.m.release();
            this.m = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        int iM0 = this.c.t.m0();
        this.q = iM0;
        if (iM0 == 2) {
            this.m = new QAIncentiveTaskView(this.a);
        } else if (iM0 == 3) {
            this.m = new CountDownSkipIncentiveTaskView(this.a);
        }
        if (this.m != null) {
            this.o = System.currentTimeMillis();
            this.m.initSetting(this.b, this.c.t, this.n, new b());
            if (this.f != null) {
                this.f.addView(this.m, new RelativeLayout.LayoutParams(-1, -1));
                c.a aVar = this.h;
                if (aVar instanceof c.b) {
                    ((c.b) aVar).a();
                }
            }
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        Object obj;
        if (i != 107 && i != 108) {
            if (i == 114) {
                if (this.l == null) {
                    this.l = new com.smartdigimkt.h7.c(this.c.t.k0(), new a(), true);
                }
                if (map != null && (obj = map.get("video_length")) != null && (obj instanceof Long)) {
                    this.n = ((Long) obj).longValue();
                }
                com.smartdigimkt.h7.c cVar = this.l;
                if (cVar != null) {
                    cVar.b();
                    return;
                }
                return;
            }
            if (i != 120) {
                switch (i) {
                    case 110:
                        com.smartdigimkt.h7.c cVar2 = this.l;
                        if (cVar2 != null) {
                            cVar2.b();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView = this.m;
                        if (baseIncentiveTaskView != null) {
                            baseIncentiveTaskView.onResume();
                        }
                        break;
                    case 111:
                        com.smartdigimkt.h7.c cVar3 = this.l;
                        if (cVar3 != null) {
                            cVar3.a();
                        }
                        BaseIncentiveTaskView baseIncentiveTaskView2 = this.m;
                        if (baseIncentiveTaskView2 != null) {
                            baseIncentiveTaskView2.onPause();
                        }
                        break;
                }
                return;
            }
        }
        a();
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
        com.smartdigimkt.h7.c cVar = this.l;
        if (cVar != null) {
            cVar.c();
            this.l = null;
        }
        b();
    }
}
