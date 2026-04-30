package com.thinkup.core.common.no.m.o.n;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.webkit.ProxyConfig;
import com.thinkup.core.common.no.m.m00;
import com.thinkup.core.common.no.m.nm;
import com.thinkup.core.common.no.m.no;
import com.thinkup.core.common.no.m.onm;
import com.thinkup.core.common.no.m.oom;
import com.thinkup.core.common.no.m.ooo;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class oo {
    private static final com.thinkup.core.common.no.n.om o = com.thinkup.core.common.no.n.om.o("\"\\");
    private static final com.thinkup.core.common.no.n.om m = com.thinkup.core.common.no.n.om.o("\t ,=");

    public static boolean m(m00 m00Var) {
        return n(m00Var.om()).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    private static Set<String> n(ooo oooVar) {
        Set<String> treeSet = Collections.EMPTY_SET;
        int iO = oooVar.o();
        for (int i = 0; i < iO; i++) {
            if ("Vary".equalsIgnoreCase(oooVar.o(i))) {
                String strM = oooVar.m(i);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    public static long o(m00 m00Var) {
        return o(m00Var.om().o(RtspHeaders.CONTENT_LENGTH));
    }

    private static String o0(com.thinkup.core.common.no.n.n nVar) {
        try {
            long jN = nVar.n(m);
            if (jN == -1) {
                jN = nVar.m();
            }
            if (jN != 0) {
                return nVar.oo(jN);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    private oo() {
    }

    private static boolean m(ooo oooVar) {
        return n(oooVar).contains(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    private static long o(ooo oooVar) {
        return o(oooVar.o(RtspHeaders.CONTENT_LENGTH));
    }

    private static Set<String> oo(m00 m00Var) {
        return n(m00Var.om());
    }

    private static int m(com.thinkup.core.common.no.n.n nVar) {
        int i = 0;
        while (!nVar.on() && nVar.n(0L) == 61) {
            i++;
            nVar.mn();
        }
        return i;
    }

    private static long o(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static ooo o(ooo oooVar, ooo oooVar2) {
        Set<String> setN = n(oooVar2);
        if (setN.isEmpty()) {
            return com.thinkup.core.common.no.m.o.n.n;
        }
        ooo.o oVar = new ooo.o();
        int iO = oooVar.o();
        for (int i = 0; i < iO; i++) {
            String strO = oooVar.o(i);
            if (setN.contains(strO)) {
                oVar.o(strO, oooVar.m(i));
            }
        }
        return oVar.o();
    }

    public static boolean o0(m00 m00Var) {
        if (m00Var.o().m().equals("HEAD")) {
            return false;
        }
        int iN = m00Var.n();
        return (((iN >= 100 && iN < 200) || iN == 204 || iN == 304) && o(m00Var) == -1 && !"chunked".equalsIgnoreCase(m00Var.o("Transfer-Encoding"))) ? false : true;
    }

    public static int m(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static ooo n(m00 m00Var) {
        ooo oooVarN = m00Var.mo().o().n();
        Set<String> setN = n(m00Var.om());
        if (setN.isEmpty()) {
            return com.thinkup.core.common.no.m.o.n.n;
        }
        ooo.o oVar = new ooo.o();
        int iO = oooVarN.o();
        for (int i = 0; i < iO; i++) {
            String strO = oooVarN.o(i);
            if (setN.contains(strO)) {
                oVar.o(strO, oooVarN.m(i));
            }
        }
        return oVar.o();
    }

    public static List<com.thinkup.core.common.no.m.m0> o(ooo oooVar, String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < oooVar.o(); i++) {
            if (str.equalsIgnoreCase(oooVar.o(i))) {
                o(arrayList, new com.thinkup.core.common.no.n.n().m(oooVar.m(i)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void o(java.util.List<com.thinkup.core.common.no.m.m0> r7, com.thinkup.core.common.no.n.n r8) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.n.oo.o(java.util.List, com.thinkup.core.common.no.n.n):void");
    }

    private static String n(com.thinkup.core.common.no.n.n nVar) {
        if (nVar.mn() == 34) {
            com.thinkup.core.common.no.n.n nVar2 = new com.thinkup.core.common.no.n.n();
            while (true) {
                long jN = nVar.n(o);
                if (jN == -1) {
                    return null;
                }
                if (nVar.n(jN) == 34) {
                    nVar2.o(nVar, jN);
                    nVar.mn();
                    return nVar2.ooo();
                }
                if (nVar.m() == jN + 1) {
                    return null;
                }
                nVar2.o(nVar, jN);
                nVar.mn();
                nVar2.o(nVar, 1L);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    private static boolean o(com.thinkup.core.common.no.n.n nVar) {
        boolean z = false;
        while (!nVar.on()) {
            byte bN = nVar.n(0L);
            if (bN != 44) {
                if (bN != 32 && bN != 9) {
                    break;
                }
                nVar.mn();
            } else {
                nVar.mn();
                z = true;
            }
        }
        return z;
    }

    private static String o(int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, '=');
        return new String(cArr);
    }

    public static void o(nm nmVar, oom oomVar, ooo oooVar) {
        if (nmVar == nm.o) {
            return;
        }
        no.o(oomVar, oooVar).isEmpty();
    }

    public static int o(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int o(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static boolean o(m00 m00Var, ooo oooVar, onm onmVar) {
        for (String str : n(m00Var.om())) {
            if (!Objects.equals(oooVar.m(str), onmVar.m(str))) {
                return false;
            }
        }
        return true;
    }
}
