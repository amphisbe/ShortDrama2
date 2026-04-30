package com.smartdigimkt.m3;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class i {
    public static int a(Context context, com.smartdigimkt.w6.f fVar) {
        int iJ = fVar.j();
        return (iJ == 1 || iJ == 4) ? com.smartdigimkt.n8.h.a(context, "myoffer_cta_install_now", "string") : com.smartdigimkt.n8.h.a(context, "myoffer_cta_learn_more", "string");
    }

    public static boolean b(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if (fVar == null || aVar == null) {
            return false;
        }
        String strValueOf = String.valueOf(aVar.b);
        strValueOf.getClass();
        if (strValueOf.equals("3")) {
            return !g(fVar, aVar);
        }
        return false;
    }

    public static boolean c(com.smartdigimkt.w6.f fVar) {
        return fVar != null && fVar.v0();
    }

    public static boolean d(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if (aVar == null || fVar == null) {
            return false;
        }
        String strValueOf = String.valueOf(aVar.b);
        strValueOf.getClass();
        if (strValueOf.equals("1")) {
            return !TextUtils.isEmpty(fVar.k0());
        }
        if (strValueOf.equals("3")) {
            return g(fVar, aVar);
        }
        return false;
    }

    public static boolean e(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if (fVar != null && aVar != null) {
            String strValueOf = String.valueOf(aVar.b);
            strValueOf.getClass();
            if (strValueOf.equals("4") && (fVar instanceof com.smartdigimkt.w6.l)) {
                boolean z = 1 == ((com.smartdigimkt.w6.l) fVar).B0();
                if (aVar.t.D1() == 1 && ((!z && aVar.t.m() == 2) || (z && aVar.t.r1() == 2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if (fVar != null && aVar != null) {
            String strValueOf = String.valueOf(aVar.b);
            strValueOf.getClass();
            if (strValueOf.equals("4") && aVar.t.A1() > 0 && (!TextUtils.isEmpty(fVar.s()) || !TextUtils.isEmpty(fVar.w()))) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if (fVar != null && aVar != null) {
            String strValueOf = String.valueOf(aVar.b);
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (!fVar.v0() && fVar.r0() && com.smartdigimkt.r3.d.a(fVar, aVar.t)) {
                        return true;
                    }
                    break;
                case "1":
                    return true;
                case "3":
                    return fVar.h0() == 1 && fVar.r0();
                default:
                    return false;
            }
        }
        return false;
    }

    public static int h(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        com.smartdigimkt.w6.g gVar;
        boolean z = false;
        if (aVar != null && (gVar = aVar.t) != null && fVar != null) {
            int i = aVar.b;
            int i2 = 4;
            if ((i != 3 && i != 4) || !gVar.d()) {
                String strK = fVar.k();
                if (aVar.t.P() == 1) {
                    boolean zIsEmpty = TextUtils.isEmpty(strK);
                    int i3 = zIsEmpty ? 2 : 1;
                    boolean z2 = !zIsEmpty;
                    if (!zIsEmpty && !strK.startsWith("http")) {
                        z2 = false;
                        i3 = 3;
                    }
                    if (!z2 || fVar.j() == 2 || fVar.j() == 3) {
                        i2 = i3;
                        z = z2;
                    }
                    if (z && TextUtils.isEmpty(fVar.q())) {
                        return 5;
                    }
                    return i2;
                }
            }
        }
        return 0;
    }

    public static boolean c(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        com.smartdigimkt.w6.g gVar;
        if (aVar != null && (gVar = aVar.t) != null) {
            String strValueOf = String.valueOf(gVar.Z());
            strValueOf.getClass();
            switch (strValueOf) {
                case "0":
                case "2":
                case "4":
                    if (fVar != null && fVar.r0()) {
                        return true;
                    }
                    break;
                default:
                    return false;
            }
        }
        return false;
    }

    public static boolean b(com.smartdigimkt.w6.f fVar) {
        return fVar != null && fVar.I() == 42;
    }

    public static int a(Context context, int i) {
        if (i != 1 && i != 4) {
            return com.smartdigimkt.n8.h.a(context, "myoffer_shake_full_title", "string");
        }
        return com.smartdigimkt.n8.h.a(context, "myoffer_shake_full_title_download_type", "string");
    }

    public static boolean a(com.smartdigimkt.w6.f fVar) {
        return (TextUtils.isEmpty(fVar.w()) && TextUtils.isEmpty(fVar.g0()) && TextUtils.isEmpty(fVar.r())) ? false : true;
    }

    public static boolean a(com.smartdigimkt.v6.a aVar) {
        return (aVar == null || aVar.t == null || com.smartdigimkt.m6.b.p().a("sensor_deny") || !com.smartdigimkt.t4.a.a().c() || aVar.t.l1() != 1) ? false : true;
    }

    public static int a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar) {
        if ((!(fVar instanceof com.smartdigimkt.w6.d) || TextUtils.isEmpty(((com.smartdigimkt.w6.d) fVar).W0())) && fVar != null && aVar != null) {
            boolean zR0 = fVar.r0();
            boolean z = (TextUtils.isEmpty(fVar.s()) && TextUtils.isEmpty(fVar.a(fVar.i()))) ? false : true;
            int iN = fVar.N();
            if (iN == 3) {
                return zR0 ? 7 : 8;
            }
            if (iN == 2) {
                return zR0 ? 6 : 5;
            }
            if (zR0 && z) {
                return 3;
            }
            if (zR0) {
                return 2;
            }
            if (z) {
                return 1;
            }
        }
        return 0;
    }

    public static int a(com.smartdigimkt.v6.a aVar, Context context) {
        if (aVar == null) {
            return 1;
        }
        com.smartdigimkt.w6.g gVar = aVar.t;
        if (gVar != null && aVar.b == 4) {
            return gVar.D1();
        }
        return com.smartdigimkt.n8.c.K(context);
    }

    public static boolean a(com.smartdigimkt.w6.f fVar, com.smartdigimkt.w6.g gVar, com.smartdigimkt.v3.l lVar, int i) {
        int i2;
        if (fVar == null || gVar == null || lVar == null || lVar.i == null) {
            return false;
        }
        int iJ = fVar.j();
        if (gVar.h() != 1 || i != iJ) {
            return false;
        }
        com.smartdigimkt.v3.a aVar = lVar.i;
        int i3 = i == 4 ? gVar.i() : 0;
        if (i == 1) {
            i3 = gVar.v0();
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return false;
                }
                if (aVar.n == 0 && ((i2 = aVar.o) == 1 || i2 == 5 || i2 == 6 || i2 == 24 || i2 == 25 || i2 == 40 || i2 == 41)) {
                    return false;
                }
            }
        } else if (aVar.n != 2) {
            return false;
        }
        return true;
    }
}
