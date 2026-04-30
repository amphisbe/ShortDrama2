package com.bytedance.sdk.openadsdk.CJb.gb;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.OR;
import com.bytedance.sdk.component.utils.YM;
import com.bytedance.sdk.openadsdk.CJb.pFY.gb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.core.settings.id;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.om.n;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ax {
    private static volatile ax gb;
    private String ax;
    private String gq;
    private final Set<String> jK = Collections.synchronizedSet(new HashSet());
    private String pFY;

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        UF.gb(new Ofk("pag_plb_res_check") { // from class: com.bytedance.sdk.openadsdk.CJb.gb.ax.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.CJb.pFY.gb gbVarPFY = com.bytedance.sdk.openadsdk.CJb.pFY.gb.pFY(com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("pag_plb_config", "model", ""));
                if (gbVarPFY != null) {
                    ax.this.gb(gbVarPFY, null, 0);
                }
            }
        });
    }

    public void pFY() {
        if (id.gb() && com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_enable", 0) == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("pag_plb_config", "last_update_time", 0L);
            final String strGb = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res", "");
            long jGb = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_fetch_interval", 3600000);
            if (jGb <= 0 || jGb > 259200000) {
                jGb = n.m;
            }
            if (jCurrentTimeMillis < jGb || TextUtils.isEmpty(strGb)) {
                return;
            }
            int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_delay_fetch_time", 0);
            if (iGb <= 0) {
                pFY(strGb);
            } else {
                pn.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.ax.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.pFY(strGb);
                    }
                }, iGb);
            }
        }
    }

    private static String ax(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(mo.ono);
        if (iLastIndexOf == -1) {
            return "";
        }
        return mo.ono + str.substring(iLastIndexOf + 1);
    }

    private String cHk() {
        if (TextUtils.isEmpty(this.gq)) {
            String str = gq() + File.separator + "pregames";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.gq = str;
        }
        return this.gq;
    }

    private String gq() {
        if (TextUtils.isEmpty(this.pFY)) {
            try {
                File file = new File(ZMn.gb().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.pFY = file.getAbsolutePath();
            } catch (Throwable th) {
                CJb.ax("PlayableResManager", "init root path error: ".concat(String.valueOf(th)));
            }
        }
        return this.pFY;
    }

    private String jK() {
        if (TextUtils.isEmpty(this.ax)) {
            String str = gq() + File.separator + "common";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            this.ax = str;
        }
        return this.ax;
    }

    public static ax gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(final String str) {
        UF.gb(new Ofk("pag_plb_update_config") { // from class: com.bytedance.sdk.openadsdk.CJb.gb.ax.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.Czi.pFY.pFY pfyAx = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().ax();
                try {
                    pfyAx.pFY(com.bytedance.sdk.openadsdk.Ofk.gq.gb(pfyAx, str));
                    com.bytedance.sdk.component.Czi.pFY pfyGb = pfyAx.gb();
                    if (pfyGb == null || !pfyGb.cHk()) {
                        return;
                    }
                    String strGq = pfyGb.gq();
                    com.bytedance.sdk.openadsdk.CJb.pFY.gb gbVarPFY = com.bytedance.sdk.openadsdk.CJb.pFY.gb.pFY(strGq);
                    com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("pag_plb_config", "last_update_time", Long.valueOf(System.currentTimeMillis()));
                    if (gbVarPFY != null) {
                        com.bytedance.sdk.openadsdk.CJb.pFY.gb gbVarPFY2 = com.bytedance.sdk.openadsdk.CJb.pFY.gb.pFY(com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("pag_plb_config", "model", ""));
                        if (gbVarPFY2 != null && gbVarPFY.gb().equals(gbVarPFY2.gb())) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("pag_plb_config", "model", strGq);
                        ax.this.gb(gbVarPFY, gbVarPFY2, 1);
                    }
                } catch (Exception e) {
                    CJb.ax("PlayableResManager", e.getMessage());
                }
            }
        });
    }

    public void gb(Map<String, String> map) {
        File[] fileArrListFiles;
        if (id.gb() && com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_enable", 0) == 1) {
            String strCHk = cHk();
            if (!TextUtils.isEmpty(strCHk)) {
                File file = new File(strCHk);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2 != null) {
                            try {
                                File fileGb = com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb(file2);
                                if (fileGb != null && fileGb.exists()) {
                                    map.put(file2.getName(), fileGb.getAbsolutePath());
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
            int iGb = com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_delay_fetch_time", 0);
            if (iGb <= 0) {
                ax();
            } else {
                pn.pFY().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.CJb.gb.ax.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ax.this.ax();
                    }
                }, iGb);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void gb(com.bytedance.sdk.openadsdk.CJb.pFY.gb gbVar, @Nullable com.bytedance.sdk.openadsdk.CJb.pFY.gb gbVar2, int i) {
        List<gb.C0235gb> listAx = null;
        gb(gbVar.pFY(), gbVar2 == null ? null : gbVar2.pFY(), 1, i);
        List<gb.C0235gb> listAx2 = gbVar.ax();
        if (gbVar2 != null) {
            listAx = gbVar2.ax();
        }
        gb(listAx2, listAx, 2, i);
    }

    private void gb(@Nullable List<gb.C0235gb> list, @Nullable List<gb.C0235gb> list2, int i, int i2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String strJK = i == 1 ? jK() : cHk();
        for (gb.C0235gb c0235gb : list) {
            String strGb = c0235gb.gb();
            String strGb2 = YM.gb(strGb);
            if (!TextUtils.isEmpty(strGb2)) {
                if (i == 1) {
                    strGb2 = strGb2 + ax(strGb);
                }
                String str = strGb2;
                File file = new File(strJK, str);
                boolean zExists = file.exists();
                if (i2 == 1) {
                    if (zExists && list2 != null && list2.contains(c0235gb)) {
                        com.bytedance.sdk.openadsdk.core.Db.ax.gb.ax(file);
                    } else {
                        int i3 = i;
                        gb(strGb, strJK, str, i3, file, zExists);
                        i = i3;
                    }
                } else if (!zExists) {
                    int i32 = i;
                    gb(strGb, strJK, str, i32, file, zExists);
                    i = i32;
                }
            }
        }
    }

    private void gb(final String str, final String str2, final String str3, final int i, final File file, final boolean z) {
        String strConcat;
        if (this.jK.contains(str)) {
            return;
        }
        if (i == 2) {
            strConcat = str3 + ".zip";
        } else {
            strConcat = z ? "tmp".concat(String.valueOf(str3)) : str3;
        }
        this.jK.add(str);
        com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
        gbVarGq.pFY(str);
        gbVarGq.gb(str2, strConcat);
        final com.bytedance.sdk.component.Czi.pFY pfyGb = gbVarGq.gb();
        this.jK.remove(str);
        if (pfyGb != null && pfyGb.cHk() && pfyGb.jK() != null && pfyGb.jK().exists()) {
            if (i == 2) {
                UF.pFY(new Ofk("downloadZip") { // from class: com.bytedance.sdk.openadsdk.CJb.gb.ax.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (z) {
                                file.delete();
                            }
                            String str4 = str2 + File.separator + str3;
                            OR.gb(pfyGb.jK().getAbsolutePath(), str4);
                            File file2 = new File(str4);
                            File fileGb = com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb(file2);
                            if (fileGb != null && fileGb.exists()) {
                                com.bytedance.sdk.openadsdk.core.Db.ax.gb.gb().ax().put(file2.getName(), fileGb.getAbsolutePath());
                            }
                            com.bytedance.sdk.openadsdk.core.Db.ax.gb.pFY(file2);
                        } catch (Throwable th) {
                            CJb.ax("PlayableResManager", "unzip error: ", th, "tp=", Integer.valueOf(i), ", url=", str);
                        }
                        try {
                            pfyGb.jK().delete();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return;
            } else {
                if (z) {
                    file.delete();
                    pfyGb.jK().renameTo(file);
                    return;
                }
                return;
            }
        }
        File file2 = new File(str2 + File.separator + str3 + ".tmp");
        if (file2.exists()) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
        }
    }

    public WebResourceResponse gb(String str) {
        if (id.gb() && com.bytedance.sdk.openadsdk.eo.gb.gb("plb_res_enable", 0) == 1) {
            String strGb = YM.gb(str);
            if (TextUtils.isEmpty(strGb)) {
                return null;
            }
            File file = new File(jK(), strGb + ax(str));
            if (file.exists()) {
                try {
                    String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
                    if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                        return null;
                    }
                    return new WebResourceResponse(mimeTypeFromExtension, "UTF-8", new FileInputStream(file));
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
