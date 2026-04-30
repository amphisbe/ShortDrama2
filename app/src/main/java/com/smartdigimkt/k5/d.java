package com.smartdigimkt.k5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.sdk.basead.ui.BaseATView;
import com.smartdigimkt.w6.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class d {
    f b;
    com.smartdigimkt.v6.a c;
    b d;
    com.smartdigimkt.k5.a e;
    c f;
    private boolean i;
    private WeakReference<View> j;
    private List<WeakReference<View>> k;
    float l;
    float m;
    private final String a = d.class.getSimpleName();
    private boolean g = false;
    private boolean h = false;
    boolean n = false;
    boolean o = false;

    public class a implements Runnable {
        final /* synthetic */ View X;
        final /* synthetic */ int Y;

        public a(View view, int i) {
            this.X = view;
            this.Y = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            b bVar;
            View view;
            View view2;
            d dVar2 = d.this;
            if (dVar2.n || dVar2.o) {
                return;
            }
            Context contextK = com.smartdigimkt.m6.b.p().k();
            if (contextK == null) {
                contextK = com.smartdigimkt.k3.c.d().b();
            }
            if (contextK == null && (view2 = this.X) != null && (contextK = view2.getContext()) != null) {
                contextK = contextK.getApplicationContext();
            }
            String unused = d.this.a;
            int i = this.Y;
            try {
                switch (i) {
                    case 112:
                        d dVar3 = d.this;
                        b bVar2 = dVar3.d;
                        if (bVar2 != null) {
                            dVar3.o = true;
                            bVar2.a();
                            d.this.d = null;
                        }
                        break;
                    case 113:
                        d dVar4 = d.this;
                        c cVar = dVar4.f;
                        if (cVar != null && dVar4.d != null) {
                            cVar.h();
                            break;
                        }
                        break;
                    case 114:
                        if (d.this.h) {
                            break;
                        } else {
                            d.this.h = true;
                            if (!d.this.b()) {
                                boolean zIsEmpty = TextUtils.isEmpty(d.this.b.k0());
                                boolean z = !zIsEmpty;
                                d dVar5 = d.this;
                                b bVar3 = dVar5.d;
                                if (bVar3 != null && dVar5.e == null) {
                                    dVar5.e = bVar3.c();
                                }
                                d dVar6 = d.this;
                                com.smartdigimkt.k5.a aVar = dVar6.e;
                                if (aVar != null) {
                                    aVar.a(z);
                                    d.this.e.a();
                                } else {
                                    com.smartdigimkt.v6.a aVar2 = dVar6.c;
                                    String str = aVar2 != null ? aVar2.f : "";
                                    f fVar = dVar6.b;
                                    iN = fVar != null ? fVar.N() : 0;
                                    String unused2 = d.this.a;
                                    com.smartdigimkt.i7.d.a("Omsdk Exception", "create omsdkAdEvent fail:is empty,requestId:" + str + ",offerResourceType:" + iN, com.smartdigimkt.m6.b.p().q());
                                }
                                if (!zIsEmpty && (bVar = (dVar = d.this).d) != null && dVar.f == null) {
                                    dVar.f = bVar.b();
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        switch (i) {
                            case 201:
                                if (this.X != null) {
                                    if (!d.this.b()) {
                                        boolean z2 = !TextUtils.isEmpty(d.this.b.k0());
                                        d dVar7 = d.this;
                                        e eVarA = e.a();
                                        d dVar8 = d.this;
                                        dVar7.d = eVarA.a(contextK, z2, dVar8.b, dVar8.c);
                                    } else if (!(this.X instanceof WebView) || contextK == null) {
                                        d.this.a("2", "omsdkMeasureView is not webview");
                                    } else if (!TextUtils.isEmpty(d.this.b.K())) {
                                        d dVar9 = d.this;
                                        e eVarA2 = e.a();
                                        WebView webView = (WebView) this.X;
                                        d dVar10 = d.this;
                                        dVar9.d = eVarA2.a(contextK, webView, dVar10.b, dVar10.c);
                                    }
                                    d dVar11 = d.this;
                                    b bVar4 = dVar11.d;
                                    if (bVar4 == null) {
                                        dVar11.n = true;
                                    } else {
                                        bVar4.b(this.X);
                                        if (d.this.j != null && (view = (View) d.this.j.get()) != null) {
                                            d.this.d.a(view);
                                        }
                                        if (d.this.k != null && !d.this.k.isEmpty()) {
                                            ArrayList arrayList = new ArrayList();
                                            while (iN < d.this.k.size()) {
                                                View view3 = (View) ((WeakReference) d.this.k.get(iN)).get();
                                                if (view3 != null) {
                                                    arrayList.add(view3);
                                                }
                                                iN++;
                                            }
                                            d.this.d.a(arrayList);
                                        }
                                        d.this.d.start();
                                    }
                                } else {
                                    d.this.a("2", "omsdkMeasureView is empty");
                                    d.this.n = true;
                                }
                                break;
                            case 202:
                                d dVar12 = d.this;
                                c cVar2 = dVar12.f;
                                if (cVar2 != null && dVar12.d != null) {
                                    cVar2.a(dVar12.l, dVar12.m);
                                    break;
                                }
                                break;
                            case 203:
                                d dVar13 = d.this;
                                c cVar3 = dVar13.f;
                                if (cVar3 != null && dVar13.d != null) {
                                    cVar3.c();
                                    break;
                                }
                                break;
                            case 204:
                                d dVar14 = d.this;
                                c cVar4 = dVar14.f;
                                if (cVar4 != null && dVar14.d != null) {
                                    cVar4.e();
                                    break;
                                }
                                break;
                            case 205:
                                d dVar15 = d.this;
                                c cVar5 = dVar15.f;
                                if (cVar5 != null && dVar15.d != null) {
                                    cVar5.f();
                                    break;
                                }
                                break;
                            case 206:
                                d dVar16 = d.this;
                                c cVar6 = dVar16.f;
                                if (cVar6 != null && dVar16.d != null) {
                                    cVar6.d();
                                    break;
                                }
                                break;
                            case 207:
                                d dVar17 = d.this;
                                c cVar7 = dVar17.f;
                                if (cVar7 != null && dVar17.d != null) {
                                    cVar7.pause();
                                    break;
                                }
                                break;
                            case 208:
                                d dVar18 = d.this;
                                c cVar8 = dVar18.f;
                                if (cVar8 != null && dVar18.d != null) {
                                    cVar8.resume();
                                    break;
                                }
                                break;
                            case 209:
                                d dVar19 = d.this;
                                c cVar9 = dVar19.f;
                                if (cVar9 != null && dVar19.d != null) {
                                    cVar9.b();
                                    break;
                                }
                                break;
                            case 210:
                                d dVar20 = d.this;
                                c cVar10 = dVar20.f;
                                if (cVar10 != null && dVar20.d != null) {
                                    cVar10.g();
                                    break;
                                }
                                break;
                            case BaseATView.g.J /* 211 */:
                                d dVar21 = d.this;
                                c cVar11 = dVar21.f;
                                if (cVar11 != null && dVar21.d != null) {
                                    cVar11.a();
                                    break;
                                }
                                break;
                            case 212:
                                d dVar22 = d.this;
                                c cVar12 = dVar22.f;
                                if (cVar12 != null && dVar22.d != null) {
                                    cVar12.a(dVar22.m);
                                    break;
                                }
                                break;
                        }
                        break;
                }
            } catch (Throwable th) {
                if (com.smartdigimkt.m6.b.p().D()) {
                    th.printStackTrace();
                }
                String unused3 = d.this.a;
                th.getMessage();
                com.smartdigimkt.i7.d.a("Omsdk Exception", "handle:" + this.Y + " with throwable:" + th.getMessage(), com.smartdigimkt.m6.b.p().q());
            }
        }
    }

    public boolean b() {
        return !i.g(this.b, this.c) && this.b.v0();
    }

    public boolean c() {
        return e.a().c();
    }

    public d(f fVar, com.smartdigimkt.v6.a aVar) {
        this.b = fVar;
        this.c = aVar;
        boolean zF = com.smartdigimkt.j5.c.a().f();
        this.i = zF;
        if (!zF) {
            com.smartdigimkt.m6.b.p().D();
        }
    }

    public void a(int i, View view) {
        if (this.g || !this.i || !c() || this.n || this.o || TextUtils.isEmpty(this.b.S())) {
            return;
        }
        com.smartdigimkt.l7.b.a().e(new a(view, i));
    }

    public void b(View view) {
        if (view != null) {
            this.j = new WeakReference<>(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        String str3;
        if (!b()) {
            if (!TextUtils.isEmpty(this.b.k0())) {
                str3 = "3";
            } else {
                str3 = "2";
            }
        } else {
            str3 = "1";
        }
        com.smartdigimkt.i7.d.a(this.c, this.b, e.a().b(), str3, false, str, str2);
    }

    public void a(boolean z) {
        if (z) {
            this.m = 0.0f;
        } else {
            this.m = 1.0f;
        }
    }

    public void a(long j) {
        this.l = j;
    }

    public void a(View view) {
        if (view != null) {
            if (this.k == null) {
                this.k = new ArrayList();
            }
            this.k.add(new WeakReference<>(view));
        }
    }

    public void a() {
        this.g = true;
    }
}
