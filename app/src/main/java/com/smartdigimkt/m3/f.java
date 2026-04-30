package com.smartdigimkt.m3;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class f {
    public static final int A = 27;
    public static final int B = 28;
    public static final int C = 29;
    public static final int D = 30;
    public static final int E = 31;
    public static final int F = 32;
    public static final int G = 33;
    public static final int H = 34;
    public static final int I = 35;
    public static final int J = 36;
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 9;
    public static final int j = 10;
    public static final int k = 11;
    public static final int l = 12;
    public static final int m = 13;
    public static final int n = 14;
    public static final int o = 15;
    public static final int p = 16;
    public static final int q = 17;
    public static final int r = 18;
    public static final int s = 19;
    public static final int t = 20;
    public static final int u = 21;
    public static final int v = 22;
    public static final int w = 23;
    public static final int x = 24;
    public static final int y = 25;
    public static final int z = 26;

    public class a implements Runnable {
        final /* synthetic */ com.smartdigimkt.w6.f X;
        final /* synthetic */ Context Y;

        public a(com.smartdigimkt.w6.f fVar, Context context) {
            this.X = fVar;
            this.Y = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.X instanceof com.smartdigimkt.w6.l) {
                l.a(this.Y).a();
                l.a(this.Y).a(this.X.L(), this.X);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ com.smartdigimkt.w6.f Y;
        final /* synthetic */ com.smartdigimkt.v3.l Z;

        public b(int i, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v3.l lVar) {
            this.X = i;
            this.Y = fVar;
            this.Z = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zA;
            Thread.currentThread().getName();
            com.smartdigimkt.w6.f fVar = this.Y;
            if (fVar instanceof com.smartdigimkt.z6.a) {
                com.smartdigimkt.z6.a aVar = (com.smartdigimkt.z6.a) fVar;
                if (fVar.i() != null) {
                    zA = f.a(this.X, this.Y.i());
                } else {
                    zA = false;
                }
                if (this.X == 8) {
                    String strH0 = aVar.H0();
                    if (!TextUtils.isEmpty(strH0)) {
                        new com.smartdigimkt.b8.j(strH0, this.Z.b, zA).a(0, (com.smartdigimkt.w7.c) null);
                    }
                }
                com.smartdigimkt.b8.i iVar = new com.smartdigimkt.b8.i(this.X, aVar, this.Z.b);
                if (!TextUtils.isEmpty(iVar.k())) {
                    iVar.a(this.Z.d);
                    iVar.a(0, (com.smartdigimkt.w7.c) null);
                }
            } else {
                com.smartdigimkt.q3.e.a(this.X, (com.smartdigimkt.w6.l) fVar, this.Z);
            }
            if (this.X == 21) {
                f.a(this.Y);
            }
        }
    }

    public static boolean a(Context context, com.smartdigimkt.v6.a aVar, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v3.g gVar, String str, com.smartdigimkt.c7.b bVar) {
        try {
            com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
            String str2 = (gVar == null || TextUtils.isEmpty(gVar.c)) ? "" : gVar.c;
            if (cVarB != null && cVarB.a()) {
                Context applicationContext = context.getApplicationContext();
                cVarB.handleOfferClick(applicationContext, aVar, fVar, str, str2, new a(fVar, applicationContext), bVar);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean b(Context context, com.smartdigimkt.w6.f fVar) {
        if (fVar != null && !TextUtils.isEmpty(fVar.q()) && com.smartdigimkt.q3.d.a(context, fVar.q(), fVar.b(), fVar.M(), fVar.t0())) {
            return true;
        }
        if (fVar == null || TextUtils.isEmpty(fVar.X())) {
            return false;
        }
        return com.smartdigimkt.q3.d.a(context, fVar.X());
    }

    public static void a(int i2, com.smartdigimkt.w6.f fVar, @NonNull com.smartdigimkt.v3.l lVar) {
        if (fVar.w0()) {
            return;
        }
        com.smartdigimkt.l7.b.a().c(new b(i2, fVar, lVar));
    }

    public static boolean a(int i2, com.smartdigimkt.w6.g gVar) {
        if (i2 != 9 && i2 != 14) {
            if (gVar.r0() != 1) {
                return false;
            }
        } else if (gVar.H() != 1) {
            return false;
        }
        return true;
    }

    public static boolean a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.w6.g gVar) {
        return !(fVar instanceof com.smartdigimkt.w6.d) ? !((fVar instanceof com.smartdigimkt.z6.a) && ((com.smartdigimkt.z6.a) fVar).C0() == 1) : !((gVar instanceof com.smartdigimkt.w6.m) && ((com.smartdigimkt.w6.m) gVar).S1() == 1);
    }

    public static boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void a(Context context, com.smartdigimkt.w6.f fVar) {
        com.smartdigimkt.s6.c cVarB;
        if (context == null || fVar == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(fVar.X()) || (cVarB = com.smartdigimkt.m6.b.p().b()) == null || !cVarB.a()) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            if (fVar instanceof com.smartdigimkt.w6.l) {
                l.a(applicationContext).a();
                l.a(applicationContext).a(fVar.L(), fVar);
            }
            cVarB.registerMarketReceiver(fVar);
        } catch (Throwable unused) {
        }
    }

    public static void a(com.smartdigimkt.w6.f fVar) {
        if (fVar instanceof com.smartdigimkt.w6.d) {
            com.smartdigimkt.w6.d dVar = (com.smartdigimkt.w6.d) fVar;
            if (dVar.X0() == 1) {
                if (com.smartdigimkt.n8.h.b(com.smartdigimkt.m6.b.p().k().getApplicationContext(), dVar.X())) {
                    dVar.K0();
                    dVar.X();
                    com.smartdigimkt.p6.d.b().a(dVar);
                } else {
                    dVar.K0();
                    dVar.X();
                }
            }
        }
    }
}
