package com.bytedance.sdk.component.adexpress.gb.pFY;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.adexpress.gb.ax.gb;
import com.bytedance.sdk.component.adexpress.gq.id;
import com.smartdigimkt.b0.a;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class pFY {
    static Object gb = new Object();

    public static String ax() {
        return cHk.ax();
    }

    private static String cHk() {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGq = gq();
        if (gbVarGq == null) {
            return null;
        }
        return gbVarGq.gq();
    }

    public static void gb() {
        jK.pFY();
    }

    public static com.bytedance.sdk.component.adexpress.gb.ax.gb gq() {
        return jK.pFY().cHk();
    }

    public static boolean jK() {
        return jK.pFY().jK();
    }

    public static void pFY() {
        try {
            Ofk.gq();
            File fileOfk = jK.Ofk();
            if (fileOfk == null || !fileOfk.exists()) {
                return;
            }
            if (fileOfk.getParentFile() != null) {
                com.bytedance.sdk.component.utils.Czi.ax(fileOfk.getParentFile());
            } else {
                com.bytedance.sdk.component.utils.Czi.ax(fileOfk);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.bytedance.sdk.component.adexpress.gb.ax.pFY ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.component.adexpress.gb.ax.pFY pfyGb = Czi.gb().gb(str);
        if (pfyGb != null) {
            pfyGb.gb(Long.valueOf(System.currentTimeMillis()));
            gb(pfyGb);
        }
        return pfyGb;
    }

    public static com.bytedance.sdk.component.adexpress.gb.ax.pFY gb(String str) {
        return Czi.gb().gb(str);
    }

    public static String gq(String str) {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar;
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGq = gq();
        if (gbVarGq == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return cHk();
        }
        Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb = gbVarGq.gb();
        if (mapGb == null || mapGb.size() <= 0 || (gbVar = mapGb.get(str)) == null) {
            return null;
        }
        return gbVar.gq();
    }

    private static boolean jK(String str) {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGq;
        List<gb.C0217gb> listCHk;
        if (!jK() || (gbVarGq = gq()) == null || (listCHk = gbVarGq.cHk()) == null) {
            return false;
        }
        for (gb.C0217gb c0217gb : listCHk) {
            if (c0217gb != null && TextUtils.equals(str, c0217gb.gb())) {
                return true;
            }
        }
        return false;
    }

    private static File Czi(String str) {
        List<Pair<String, String>> listPFY;
        gb.pFY pfyJK = gq().jK();
        if (pfyJK != null && (listPFY = pfyJK.pFY()) != null && listPFY.size() > 0) {
            for (Pair<String, String> pair : listPFY) {
                Object obj = pair.second;
                if (obj != null && ((String) obj).equals(str)) {
                    return new File(jK.Ofk(), (String) pair.first);
                }
            }
        }
        return null;
    }

    private static File cHk(String str) {
        if (jK()) {
            Iterator<gb.C0217gb> it = gq().cHk().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                gb.C0217gb next = it.next();
                if (next.gb() != null && next.gb().equals(str)) {
                    File file = new File(jK.Ofk(), com.bytedance.sdk.component.utils.jK.gb(next.gb()));
                    String strGb = com.bytedance.sdk.component.utils.jK.gb(file);
                    if (next.pFY() == null || !next.pFY().equals(strGb)) {
                        break;
                    }
                    return file;
                }
            }
        }
        return null;
    }

    public static void gb(com.bytedance.sdk.component.adexpress.gb.ax.gq gqVar) {
        Czi.gb().gb(gqVar, gqVar.cHk);
    }

    private static void gb(final com.bytedance.sdk.component.adexpress.gb.ax.pFY pfy) {
        com.bytedance.sdk.component.adexpress.gq.gq.gb(new com.bytedance.sdk.component.Ofk.Ofk("updateTmplTime") { // from class: com.bytedance.sdk.component.adexpress.gb.pFY.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (pFY.gb) {
                    cHk.gb().gb(pfy, true);
                }
            }
        }, 10);
    }

    public static gb gb(String str, id.gb gbVar, String str2, String str3) {
        File fileCHk;
        gb gbVar2 = new gb();
        if (TextUtils.isEmpty(str3)) {
            fileCHk = null;
        } else {
            fileCHk = pFY(str3, str);
            if (fileCHk != null) {
                gbVar2.gb(1);
            }
        }
        if (fileCHk == null && (fileCHk = Czi(str)) != null) {
            gbVar2.gb(3);
        }
        if (fileCHk == null && (fileCHk = cHk(str)) != null) {
            gbVar2.gb(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!gb(str, str3)) {
                gbVar2.gb(4);
            }
        } else if (!jK(str)) {
            gbVar2.gb(6);
        }
        gbVar2.pFY();
        if (fileCHk != null) {
            try {
                gbVar2.gb(new WebResourceResponse(gbVar.gb(), a.R1, new FileInputStream(fileCHk)));
            } catch (Throwable unused) {
            }
        }
        return gbVar2;
    }

    public static Set<String> pFY(String str) {
        return Czi.gb().pFY(str);
    }

    private static File pFY(String str, String str2) {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar;
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGq = gq();
        if (gbVarGq != null && jK()) {
            Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb = gbVarGq.gb();
            if (mapGb.size() != 0 && (gbVar = mapGb.get(str)) != null) {
                Iterator<gb.C0217gb> it = gbVar.cHk().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    gb.C0217gb next = it.next();
                    if (next.gb() != null && next.gb().equals(str2)) {
                        File file = new File(jK.Ofk(), com.bytedance.sdk.component.utils.jK.gb(next.gb()));
                        String strGb = com.bytedance.sdk.component.utils.jK.gb(file);
                        if (next.pFY() == null || !next.pFY().equals(strGb)) {
                            break;
                        }
                        return file;
                    }
                }
            }
        }
        return null;
    }

    public static boolean pFY(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }

    private static boolean gb(String str, String str2) {
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVarGq;
        com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar;
        if (!jK() || (gbVarGq = gq()) == null) {
            return false;
        }
        Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb = gbVarGq.gb();
        if (mapGb.size() == 0 || (gbVar = mapGb.get(str2)) == null) {
            return false;
        }
        for (gb.C0217gb c0217gb : gbVar.cHk()) {
            if (c0217gb != null && TextUtils.equals(str, c0217gb.gb())) {
                return true;
            }
        }
        return false;
    }

    public static boolean gb(JSONObject jSONObject) {
        Object objOpt;
        return (jSONObject == null || (objOpt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(objOpt.toString())) ? false : true;
    }
}
