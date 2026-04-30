package com.bytedance.sdk.component.adexpress.gb.pFY;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.component.adexpress.gb.ax.gb;
import com.bytedance.sdk.component.utils.OR;
import com.safedk.android.internal.partials.PangleFilesBridge;
import com.smartdigimkt.b0.a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ax {
    public void ax(List<gb.C0217gb> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<gb.C0217gb> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(gb(), com.bytedance.sdk.component.utils.jK.gb(it.next().gb()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public abstract File gb();

    public boolean gb(Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar = map.get(it.next());
            if (gbVar != null && !gb(gbVar.cHk())) {
                return false;
            }
        }
        return true;
    }

    public List<gb.C0217gb> pFY(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (gbVar2 == null || gbVar2.cHk().isEmpty()) {
            arrayList2.addAll(gbVar.cHk());
        } else if (gbVar.cHk().isEmpty()) {
            arrayList.addAll(gbVar2.cHk());
        } else {
            for (gb.C0217gb c0217gb : gbVar.cHk()) {
                if (!gbVar2.cHk().contains(c0217gb) && c0217gb != null && c0217gb.gb() != null && c0217gb.pFY() != null) {
                    arrayList2.add(c0217gb);
                }
            }
            for (gb.C0217gb c0217gb2 : gbVar2.cHk()) {
                if (!gbVar.cHk().contains(c0217gb2)) {
                    arrayList.add(c0217gb2);
                }
            }
        }
        if (gb(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public boolean gb(List<gb.C0217gb> list) {
        if (list == null || list.size() <= 0 || gb() == null) {
            return false;
        }
        for (gb.C0217gb c0217gb : list) {
            String strGb = com.bytedance.sdk.component.utils.jK.gb(c0217gb.gb());
            if (TextUtils.isEmpty(strGb)) {
                return false;
            }
            File file = new File(gb(), strGb);
            String strGb2 = com.bytedance.sdk.component.utils.jK.gb(file);
            if (!file.exists() || !file.isFile() || c0217gb.pFY() == null || !c0217gb.pFY().equals(strGb2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean ax(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar2) {
        if (gbVar != null) {
            try {
                if (!TextUtils.isEmpty(gbVar.ax())) {
                    if (gbVar2 == null) {
                        return false;
                    }
                    String strCzi = gbVar.Czi();
                    String strCzi2 = gbVar2.Czi();
                    if ((!TextUtils.isEmpty(strCzi2) && !strCzi2.equals(strCzi)) || gb(gbVar.ax(), gbVar2.ax())) {
                        return true;
                    }
                    Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb = gbVar.gb();
                    Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb2 = gbVar2.gb();
                    if (mapGb.isEmpty()) {
                        return !mapGb2.isEmpty();
                    }
                    if (mapGb2.isEmpty()) {
                        return false;
                    }
                    return gb(mapGb, mapGb2);
                }
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
        }
        return true;
    }

    public boolean gb(gb.pFY pfy) {
        if (pfy == null || gb() == null) {
            return false;
        }
        List<Pair<String, String>> listPFY = pfy.pFY();
        if (listPFY == null || listPFY.size() <= 0) {
            return true;
        }
        Iterator<Pair<String, String>> it = listPFY.iterator();
        while (it.hasNext()) {
            File file = new File(gb(), (String) it.next().first);
            if (!file.exists() || !file.isFile()) {
                return false;
            }
        }
        return true;
    }

    public void pFY(List<gb.C0217gb> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<gb.C0217gb> it = list.iterator();
        while (it.hasNext()) {
            File file = new File(gb(), com.bytedance.sdk.component.utils.jK.gb(it.next().gb()));
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public List<gb.C0217gb> gb(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar2) {
        Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb = gbVar.gb();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (mapGb.size() == 0) {
            if (gbVar2 != null && gbVar2.gb().size() != 0) {
                Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb2 = gbVar2.gb();
                Iterator<String> it = mapGb2.keySet().iterator();
                while (it.hasNext()) {
                    com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar3 = mapGb2.get(it.next());
                    if (gbVar3 != null) {
                        arrayList.addAll(gbVar3.cHk());
                    }
                }
            }
        } else if (gbVar2 != null && gbVar2.gb().size() != 0) {
            Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> mapGb3 = gbVar2.gb();
            for (String str : mapGb.keySet()) {
                com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar4 = mapGb.get(str);
                com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar5 = mapGb3.get(str);
                if (gbVar5 == null && gbVar4 != null) {
                    arrayList2.addAll(gbVar4.cHk());
                } else if (gbVar4 == null && gbVar5 != null) {
                    arrayList.addAll(gbVar5.cHk());
                } else if (gbVar4 != null) {
                    for (gb.C0217gb c0217gb : gbVar4.cHk()) {
                        if (c0217gb != null && !gbVar5.cHk().contains(c0217gb) && c0217gb.pFY() != null && c0217gb.gb() != null) {
                            arrayList2.add(c0217gb);
                        }
                    }
                    for (gb.C0217gb c0217gb2 : gbVar5.cHk()) {
                        if (c0217gb2 != null && !gbVar4.cHk().contains(c0217gb2)) {
                            arrayList.add(c0217gb2);
                        }
                    }
                }
            }
        } else if (mapGb.size() != 0) {
            Iterator<String> it2 = mapGb.keySet().iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar6 = mapGb.get(it2.next());
                if (gbVar6 != null) {
                    arrayList2.addAll(gbVar6.cHk());
                }
            }
        }
        if (gb(arrayList2, arrayList3)) {
            return arrayList;
        }
        return null;
    }

    public static void pFY(File file, com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, String str) {
        if (gbVar == null || file == null) {
            return;
        }
        try {
            new File(file, str).delete();
        } catch (Throwable unused) {
        }
        if (gbVar.cHk() != null) {
            Iterator<gb.C0217gb> it = gbVar.cHk().iterator();
            while (it.hasNext()) {
                try {
                    new File(file, com.bytedance.sdk.component.utils.jK.gb(it.next().gb())).delete();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    private boolean gb(List<gb.C0217gb> list, List<gb.C0217gb> list2) {
        for (gb.C0217gb c0217gb : list) {
            String strGb = c0217gb.gb();
            String strGb2 = com.bytedance.sdk.component.utils.jK.gb(strGb);
            File file = new File(gb(), strGb2);
            File file2 = new File(file + ".tmp");
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Throwable unused) {
                }
            }
            if (file2.exists()) {
                try {
                    file2.delete();
                } catch (Throwable unused2) {
                }
            }
            com.bytedance.sdk.component.Czi.pFY.gb gbVarCHk = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().cHk();
            gbVarCHk.pFY(strGb);
            gbVarCHk.gb(gb().getAbsolutePath(), strGb2);
            com.bytedance.sdk.component.Czi.pFY pfyGb = gbVarCHk.gb();
            list2.add(c0217gb);
            if (pfyGb == null || !pfyGb.cHk() || pfyGb.jK() == null || !pfyGb.jK().exists()) {
                ax(list2);
                return false;
            }
        }
        return true;
    }

    public boolean gb(String str) {
        String strGb = com.bytedance.sdk.component.utils.jK.gb(str);
        File file = new File(gb().getAbsoluteFile(), strGb + ".zip");
        com.bytedance.sdk.component.Czi.pFY.gb gbVarCHk = com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().ax().cHk();
        gbVarCHk.pFY(str);
        gbVarCHk.gb(file.getParent(), file.getName());
        com.bytedance.sdk.component.Czi.pFY pfyGb = gbVarCHk.gb();
        if (pfyGb.cHk() && pfyGb.jK() != null && pfyGb.jK().exists()) {
            File fileJK = pfyGb.jK();
            try {
                OR.gb(fileJK.getAbsolutePath(), file.getParent());
                if (!fileJK.exists()) {
                    return true;
                }
                fileJK.delete();
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public void gb(int i) {
        if (com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gq() != null) {
            com.bytedance.sdk.component.adexpress.gb.gb.gb.gb().gq().gb(i);
        }
    }

    public static void gb(File file, com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, String str) {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        if (gbVar == null) {
            return;
        }
        String strLQ = gbVar.LQ();
        if (TextUtils.isEmpty(strLQ)) {
            return;
        }
        File file2 = new File(file, str);
        File file3 = new File(file2 + ".tmp");
        if (file3.exists()) {
            file3.delete();
        }
        try {
            try {
                fileOutputStreamFileOutputStreamCtor = PangleFilesBridge.fileOutputStreamCtor(file3);
            } catch (Throwable unused) {
                fileOutputStreamFileOutputStreamCtor = null;
            }
            try {
                fileOutputStreamFileOutputStreamCtor.write(strLQ.getBytes(a.R1));
                if (file2.exists()) {
                    file2.delete();
                }
                file3.renameTo(file2);
                fileOutputStreamFileOutputStreamCtor.close();
            } catch (Throwable unused2) {
                if (fileOutputStreamFileOutputStreamCtor != null) {
                    fileOutputStreamFileOutputStreamCtor.close();
                }
            }
        } catch (IOException unused3) {
        }
    }

    private static boolean gb(Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> map, Map<String, com.bytedance.sdk.component.adexpress.gb.ax.gb> map2) {
        if (map.size() != map2.size()) {
            return true;
        }
        for (String str : map2.keySet()) {
            com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar = map.get(str);
            if (gbVar == null) {
                return true;
            }
            com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar2 = map2.get(str);
            if (gbVar2 == null) {
                return false;
            }
            if (gb(gbVar.ax(), gbVar2.ax())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean gb(java.lang.String r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = r7.split(r0)
            java.lang.String[] r6 = r6.split(r0)
            int r0 = r7.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L12:
            if (r2 >= r0) goto L42
            r3 = r7[r2]
            int r3 = r3.length()
            r4 = r6[r2]
            int r4 = r4.length()
            int r3 = r3 - r4
            r4 = 1
            if (r3 != 0) goto L3f
            r3 = r7[r2]
            r5 = r6[r2]
            int r3 = r3.compareTo(r5)
            if (r3 <= 0) goto L2f
            return r4
        L2f:
            if (r3 >= 0) goto L32
            return r1
        L32:
            int r3 = r0 + (-1)
            if (r2 != r3) goto L3c
            int r7 = r7.length
            int r6 = r6.length
            if (r7 <= r6) goto L3b
            return r4
        L3b:
            return r1
        L3c:
            int r2 = r2 + 1
            goto L12
        L3f:
            if (r3 <= 0) goto L42
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.gb.pFY.ax.gb(java.lang.String, java.lang.String):boolean");
    }

    public static boolean gb(com.bytedance.sdk.component.adexpress.gb.ax.gb gbVar, String str) {
        if (gbVar == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(gbVar.ax())) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return gb(gbVar.ax(), str);
        } catch (Throwable unused) {
            return false;
        }
    }
}
