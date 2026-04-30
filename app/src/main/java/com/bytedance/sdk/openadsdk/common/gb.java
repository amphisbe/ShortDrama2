package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.eo;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import java.io.File;
import java.io.FileFilter;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gb {
    private static final HashMap<String, gb> gb = new HashMap<>();
    private static final HashMap<String, C0242gb> pFY = new HashMap<>();
    private final Context ax;
    private final Map<bwT, Long> cHk = Collections.synchronizedMap(new HashMap());
    private final C0242gb gq;
    private final String jK;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.gb$gb, reason: collision with other inner class name */
    public static class C0242gb {
        protected final String gb;
        private final HashSet<String> Czi = new HashSet<>();
        String pFY = "material_data";
        String ax = "has_played";
        String gq = "create_time";
        String jK = "in_use_process";
        String cHk = "req_id";

        public String ax(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY(gb(str), this.cHk, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public String gb(String str) {
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.gb + "_cache_" + str;
        }

        public boolean jK(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(gb(str), this.ax, true);
            } catch (Throwable unused) {
                return true;
            }
        }

        public String pFY(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY(gb(str), this.pFY, null);
            } catch (Throwable unused) {
                return null;
            }
        }

        public boolean Czi(String str) {
            try {
                String strGb = gb(str);
                String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY(strGb, this.jK, "");
                if (TextUtils.isEmpty(strPFY)) {
                    return false;
                }
                if (strPFY.equals(eo.pFY(com.bytedance.sdk.openadsdk.core.ZMn.gb())) && !this.Czi.contains(str)) {
                    com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.jK, "");
                    return false;
                }
            } catch (Throwable unused) {
            }
            return true;
        }

        public long gq(String str) {
            try {
                return com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(gb(str), this.gq, 0L);
            } catch (Throwable unused) {
                return 0L;
            }
        }

        public C0242gb(String str) {
            this.gb = TextUtils.isEmpty(str) ? "" : str;
        }

        public void Ofk(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(gb(str));
                this.Czi.remove(str);
            } catch (Throwable unused) {
            }
        }

        public void cHk(String str) {
            try {
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(gb(str), this.jK, eo.pFY(com.bytedance.sdk.openadsdk.core.ZMn.gb()));
                this.Czi.add(str);
            } catch (Throwable unused) {
            }
        }

        public void gb(AdSlot adSlot, String str, String str2) {
            try {
                String codeId = adSlot.getCodeId();
                String strGb = gb(codeId);
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.ax, Boolean.FALSE);
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.gq, Long.valueOf(System.currentTimeMillis()));
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.pFY, str);
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.jK, "");
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb(strGb, this.cHk, str2);
                this.Czi.remove(codeId);
            } catch (Throwable unused) {
            }
        }
    }

    public String pFY(String str) {
        try {
            String strPFY = this.gq.pFY(str);
            if (TextUtils.isEmpty(strPFY)) {
                return null;
            }
            return strPFY;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static gb gb(String str) {
        gb gbVar;
        HashMap<String, gb> map = gb;
        gb gbVar2 = map.get(str);
        if (gbVar2 != null) {
            return gbVar2;
        }
        synchronized (gb.class) {
            try {
                gbVar = map.get(str);
                if (gbVar == null) {
                    gbVar = new gb(com.bytedance.sdk.openadsdk.core.ZMn.gb(), str);
                    map.put(str, gbVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gbVar;
    }

    public void ax(String str) {
        this.gq.cHk(str);
    }

    public boolean gq(String str) {
        return this.gq.Czi(str);
    }

    private gb(Context context, String str) {
        this.ax = context;
        C0242gb c0242gb = pFY.get(str);
        this.gq = c0242gb == null ? new C0242gb(str) : c0242gb;
        this.jK = str;
    }

    private String pFY() {
        return CacheDirFactory.getICacheDir(0).gb();
    }

    public static void gb(String str, C0242gb c0242gb) {
        pFY.put(str, c0242gb);
    }

    public void gb(String str, bwT bwt) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strAx = this.gq.ax(str);
        String strFx = bwt != null ? bwt.fx() : "";
        if (TextUtils.isEmpty(strAx) || TextUtils.isEmpty(strFx) || strAx.equals(strFx)) {
            this.gq.Ofk(str);
        }
    }

    public void gb() {
        String str;
        File file;
        File[] fileArrListFiles;
        try {
            int i = Build.VERSION.SDK_INT;
            boolean zCzi = com.bytedance.sdk.openadsdk.core.id.Czi(this.jK);
            if (zCzi) {
                str = FileUploadManager.i;
            } else {
                str = "shared_prefs";
            }
            if (i >= 24) {
                file = new File(this.ax.getDataDir(), str);
            } else {
                file = new File(this.ax.getDatabasePath("1").getParentFile().getParentFile(), str);
            }
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.common.gb.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains(gb.this.jK);
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles) {
                    if (zCzi) {
                        try {
                            com.bytedance.sdk.component.utils.Czi.ax(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String strReplace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.ax.deleteSharedPreferences(strReplace);
                        } else {
                            this.ax.getSharedPreferences(strReplace, 0).edit().clear().apply();
                            com.bytedance.sdk.component.utils.Czi.ax(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File file3 = new File(pFY());
            if (file3.exists() && file3.isDirectory()) {
                com.bytedance.sdk.component.utils.Czi.ax(file3);
            }
        } catch (Throwable unused3) {
        }
    }

    public void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        bwT bwtCHk;
        if ((gbVar != null && gbVar.cHk() != null && gbVar.cHk().Hb()) || gbVar == null || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (bwtCHk = gbVar.cHk()) == null || bwtCHk.kVA() == 2) {
            return;
        }
        try {
            this.gq.gb(adSlot, gbVar.pn(), gbVar.pFY());
        } catch (Throwable unused) {
        }
    }

    public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, boolean z) {
        if (gbVar == null || !gbVar.jK()) {
            return false;
        }
        if (z) {
            Iterator<bwT> it = gbVar.gq().iterator();
            while (it.hasNext()) {
                if (!gb(it.next())) {
                    it.remove();
                }
            }
        }
        return gbVar.jK();
    }

    public String gb(String str, long j) {
        long jGq = this.gq.gq(str);
        boolean zJK = this.gq.jK(str);
        if (System.currentTimeMillis() - jGq >= j || zJK) {
            return null;
        }
        return pFY(str);
    }

    private boolean gb(bwT bwt) {
        if (bwt != null) {
            return ixo.ZMn(bwt) || bwt.hZZ() != null;
        }
        return false;
    }
}
