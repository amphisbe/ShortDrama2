package com.thinkup.core.common.ooo;

import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.api.TUAdFilter;
import com.thinkup.core.api.TUAdRequest;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.mnn;
import com.thinkup.core.common.on.o00m;
import com.thinkup.core.common.on.o00o;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0nn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ono {
    private static final String m = "PlacementPrepareUtils";
    static Random o = new Random();

    public static void m(o00m o00mVar, List<o0mm> list) {
        List<o0mm> listO0 = o00mVar.o0();
        List<o0mm> listOo = o00mVar.oo();
        List<o0mm> listOm = o00mVar.om();
        List<o0mm> listOn = o00mVar.on();
        o(listO0, listOo, o00mVar.n(), list);
        o(listO0, listOm, o00mVar.n(), list);
        o(listO0, listOn, o00mVar.n(), list);
    }

    public static final o00m o(com.thinkup.core.oo.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2) {
        List<o0mm> listO;
        List<o0mm> listO2;
        List<o0mm> listN;
        List<o0mm> listO0;
        List<o0mm> listOo;
        if (n0Var == null) {
            return null;
        }
        TUAdRequest tUAdRequestO = n0Var2.o();
        if (tUAdRequestO != null) {
            n0Var.o(tUAdRequestO);
        }
        if (n0Var2.nno()) {
            n0Var2.oomn();
            n0Var2.no0();
            listO = new ArrayList<>();
            listO2 = com.thinkup.core.oo.ooo.o(n0Var, n0Var.n0n());
            listN = new ArrayList<>();
            listO0 = new ArrayList<>();
            listOo = new ArrayList<>();
        } else {
            n0Var2.oomn();
            n0Var2.no0();
            listO = o(n0Var2, n0Var, com.thinkup.core.oo.ooo.m(n0Var));
            n0Var2.oomn();
            n0Var2.no0();
            listO2 = com.thinkup.core.oo.ooo.o(n0Var);
            listN = com.thinkup.core.oo.ooo.n(n0Var);
            com.thinkup.core.o0.o.o().o(n0Var2, listO, n0Var);
            com.thinkup.core.o0.o.o().o(n0Var2, listN, n0Var);
            listO0 = com.thinkup.core.oo.ooo.o0(n0Var);
            listOo = com.thinkup.core.oo.ooo.oo(n0Var);
        }
        o00m o00mVar = new o00m(n0Var, n0Var2, listO.size() + listO2.size() + listN.size() + listO0.size() + listOo.size());
        o00mVar.o(listO);
        o00mVar.m(listO2);
        o00mVar.oo(listN);
        o00mVar.n(listO0);
        o00mVar.o0(listOo);
        m(n0Var, o00mVar.n(), listO);
        m(n0Var, o00mVar.n(), listO2);
        m(n0Var, o00mVar.n(), listN);
        m(n0Var, o00mVar.n(), listO0);
        m(n0Var, o00mVar.n(), listOo);
        return o00mVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6  */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m(com.thinkup.core.oo.n0 r19, com.thinkup.core.common.on.n0 r20, java.util.List<com.thinkup.core.common.on.o0mm> r21) {
        /*
            Method dump skipped, instruction units count: 1052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.ono.m(com.thinkup.core.oo.n0, com.thinkup.core.common.on.n0, java.util.List):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x012e, code lost:
    
        r16.oomn();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.List<com.thinkup.core.common.on.o0mm> o(com.thinkup.core.common.on.n0 r16, com.thinkup.core.oo.n0 r17, java.util.List<com.thinkup.core.common.on.o0mm> r18) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.ono.o(com.thinkup.core.common.on.n0, com.thinkup.core.oo.n0, java.util.List):java.util.List");
    }

    private static boolean o(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static List<o0mm> o(final o00m o00mVar, List<o0mm> list) {
        return nn.o(list, new com.thinkup.core.common.mm.om() { // from class: com.thinkup.core.common.ooo.ono.1
            @Override // com.thinkup.core.common.mm.om
            public final void o(o0mm o0mmVar, int i, int i2) {
                o0mmVar.mom(i);
                if (i2 >= 0) {
                    o0mmVar.moo(i2);
                    o0mn o0mnVarO = com.thinkup.core.common.o.o().o(o00mVar.n().oomn(), o0mmVar);
                    if (o0mnVarO != null) {
                        o0mnVarO.m(o0mmVar.oo0o());
                    }
                }
            }
        });
    }

    private static void o(List<o0mm> list, List<o0mm> list2, com.thinkup.core.common.on.n0 n0Var, List<o0mm> list3) {
        String strOomn = n0Var.oomn();
        if (list == null || list2 == null) {
            return;
        }
        boolean z = false;
        for (int size = list2.size() - 1; size >= 0; size--) {
            o0mm o0mmVar = list2.get(size);
            if (o0mmVar.o0m0()) {
                list3.add(o0mmVar);
            }
            if (!o(strOomn, o0mmVar)) {
                o0mn o0mnVarO = com.thinkup.core.common.o.o().o(strOomn, o0mmVar);
                o0mm o0mmVar2 = null;
                com.thinkup.core.common.on.o oVarO = o0mnVarO != null ? o0mnVarO.o((com.thinkup.core.common.on.on0) null).o() : null;
                if (oVarO != null) {
                    o0mmVar.o(oVarO.oo().getUnitGroupInfo(), 0, 3, 1);
                    nn.o(o0mmVar);
                    o0mmVar.toString();
                    o0mmVar2 = o0mmVar;
                }
                if (o0mmVar2 == null) {
                    try {
                        com.thinkup.core.common.on.on0 on0VarO = com.thinkup.core.n.n.o().o(strOomn, o0mmVar);
                        if (on0VarO != null && !on0VarO.o()) {
                            o0mmVar.o(on0VarO, 0, 2, 1);
                            o0mmVar2 = o0mmVar;
                        } else if (on0VarO != null) {
                            com.thinkup.core.n.o0.n.o(on0VarO, new mnn(1, o0mmVar, n0Var), true, 25);
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (o0mmVar2 != null) {
                    try {
                        if (o0mmVar.om0() == 7) {
                            z = true;
                        }
                        list2.remove(size);
                        nn.o(list, o0mmVar);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (z) {
            for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
                if (list2.get(size2).om0() == 7) {
                    list2.remove(size2);
                }
            }
        }
    }

    public static void o(com.thinkup.core.oo.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, List<o0mm> list) {
        int i;
        Iterator<o0mm> it = list.iterator();
        while (it.hasNext()) {
            o0mm next = it.next();
            com.thinkup.core.common.on.n0 n0VarNmm = n0Var2.nmm();
            String strOomn = n0Var2.oomn();
            m0m.o(n0VarNmm, next, 0, false);
            o00o.o oVarO = com.thinkup.core.m.o.o(com.thinkup.core.common.n.o0n.m().on()).o(strOomn, next.m0o(), n0Var.o00n());
            int i2 = oVarO != null ? oVarO.oo : 0;
            int i3 = oVarO != null ? oVarO.o0 : 0;
            AdError adErrorO = o(0, n0VarNmm, next, (com.thinkup.core.common.on.om0) null);
            if (adErrorO != null) {
                String code = adErrorO.getCode();
                code.getClass();
                switch (code) {
                    case "2032":
                        i = 29;
                        break;
                    case "2033":
                        i = 30;
                        break;
                    case "2034":
                        i = 31;
                        break;
                    default:
                        i = 9;
                        break;
                }
                int i4 = i;
                next.m0(adErrorO.getPlatformMSG());
                n0VarNmm.nn(next.m0om());
                n0VarNmm.onm(next.m0on());
                com.thinkup.core.common.on.n0 n0Var3 = n0Var2;
                omn.o(strOomn, n0Var3, adErrorO.getPlatformMSG(), next, i2, i3);
                com.thinkup.core.common.oo0.oo.o(n0VarNmm, i4, adErrorO);
                next.no();
                it.remove();
                n0Var2 = n0Var3;
            }
        }
    }

    private static boolean o(com.thinkup.core.oo.n0 n0Var, com.thinkup.core.common.on.n0 n0Var2, o0mm o0mmVar) {
        int i;
        com.thinkup.core.common.on.n0 n0VarNmm = n0Var2.nmm();
        String strOomn = n0Var2.oomn();
        m0m.o(n0VarNmm, o0mmVar, 0, false);
        o00o.o oVarO = com.thinkup.core.m.o.o(com.thinkup.core.common.n.o0n.m().on()).o(strOomn, o0mmVar.m0o(), n0Var.o00n());
        int i2 = oVarO != null ? oVarO.oo : 0;
        int i3 = oVarO != null ? oVarO.o0 : 0;
        AdError adErrorO = o(0, n0VarNmm, o0mmVar, (com.thinkup.core.common.on.om0) null);
        if (adErrorO == null) {
            return false;
        }
        String code = adErrorO.getCode();
        code.getClass();
        switch (code) {
            case "2032":
                i = 29;
                break;
            case "2033":
                i = 30;
                break;
            case "2034":
                i = 31;
                break;
            default:
                i = 9;
                break;
        }
        int i4 = i;
        o0mmVar.m0(adErrorO.getPlatformMSG());
        n0VarNmm.nn(o0mmVar.m0om());
        n0VarNmm.onm(o0mmVar.m0on());
        omn.o(strOomn, n0Var2, adErrorO.getPlatformMSG(), o0mmVar, i2, i3);
        com.thinkup.core.common.oo0.oo.o(n0VarNmm, i4, adErrorO);
        return true;
    }

    public static AdError o(int i, com.thinkup.core.common.on.n0 n0Var, o0mm o0mmVar, com.thinkup.core.common.on.om0 om0Var) {
        Map<String, TUAdFilter> mapNom;
        TUAdFilter tUAdFilter;
        if (n0Var == null || o0mmVar == null || (mapNom = com.thinkup.core.common.n.o0n.m().nom()) == null || mapNom.isEmpty() || (tUAdFilter = mapNom.get(n0Var.oomn())) == null) {
            return null;
        }
        int iOo = nn.oo(o0mmVar.mn());
        String strO = m0n.o(o0mmVar, (TUBaseAdAdapter) null);
        double dO = nn.o(o0mmVar);
        if (om0Var != null) {
            dO = om0Var.getSortPrice();
        }
        return tUAdFilter.doFilter(new o0nn(i, String.valueOf(o0mmVar.nm()), String.valueOf(iOo), dO, strO, o0mmVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean o(int r18, com.thinkup.core.oo.n0 r19, com.thinkup.core.common.on.n0 r20, com.thinkup.core.common.on.o0mm r21) {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.ooo.ono.o(int, com.thinkup.core.oo.n0, com.thinkup.core.common.on.n0, com.thinkup.core.common.on.o0mm):boolean");
    }

    private static boolean o(String str, o0mm o0mmVar) {
        com.thinkup.core.common.on.o oVarO;
        if (m0n.m(o0mmVar)) {
            com.thinkup.core.common.on.on0 on0VarO = com.thinkup.core.n.n.o().o(str, o0mmVar);
            if (on0VarO != null && !on0VarO.o() && on0VarO.o0m()) {
                return false;
            }
            o0mn o0mnVarO = com.thinkup.core.common.o.o().o(str, o0mmVar);
            if (o0mnVarO != null && (oVarO = o0mnVarO.o((com.thinkup.core.common.on.on0) null).o()) != null && oVarO.oo() != null && oVarO.oo().getUnitGroupInfo() != null && TextUtils.equals(oVarO.oo().getUnitGroupInfo().m0o(), o0mmVar.m0o()) && oVarO.oo().getUnitGroupInfo().m000()) {
                return false;
            }
            Boolean boolO = com.thinkup.core.common.o.mo.o(com.thinkup.core.common.n.o0n.m().on()).o(o0mmVar);
            if (boolO != null) {
                return boolO.booleanValue();
            }
        }
        return o0mmVar.omo() == 2;
    }
}
