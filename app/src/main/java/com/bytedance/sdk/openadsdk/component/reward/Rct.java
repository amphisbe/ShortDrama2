package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.common.gb;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.ixo;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.File;
import java.io.FileFilter;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Rct {
    private static volatile Rct gb;
    private final gb.C0242gb ax;
    private final Context pFY;

    public void gb(String str, bwT bwt) {
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new").gb(str, bwt);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strAx = this.ax.ax(str);
        String strFx = bwt != null ? bwt.fx() : "";
        if (TextUtils.isEmpty(strAx) || TextUtils.isEmpty(strFx) || strAx.equals(strFx)) {
            this.ax.Ofk(str);
        }
    }

    public com.bytedance.sdk.openadsdk.core.model.gb pFY(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.model.gb gbVarPFY;
        long jGq = this.ax.gq(str);
        boolean zJK = this.ax.jK(str);
        boolean zCzi = this.ax.Czi(str);
        int iPFY = jK.pFY();
        if (System.currentTimeMillis() - jGq < 10500000 && !zJK && (!z || iPFY != 2 || !zCzi)) {
            try {
                String strPFY = this.ax.pFY(str);
                if (!TextUtils.isEmpty(strPFY)) {
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strPFY);
                    if (jSONObjectJsonObjectInit.has("cypher")) {
                        jSONObjectJsonObjectInit = ZMn.ax().gb(jSONObjectJsonObjectInit);
                    }
                    if (jSONObjectJsonObjectInit.has("creatives")) {
                        gbVarPFY = com.bytedance.sdk.openadsdk.core.model.gb.pFY(jSONObjectJsonObjectInit);
                    } else {
                        bwT bwtGb = com.bytedance.sdk.openadsdk.core.pFY.gb(jSONObjectJsonObjectInit);
                        com.bytedance.sdk.openadsdk.core.model.gb gbVar = new com.bytedance.sdk.openadsdk.core.model.gb();
                        gbVar.gb(bwtGb);
                        gbVarPFY = gbVar;
                    }
                    if (gbVarPFY != null && gbVarPFY.jK()) {
                        Iterator<bwT> it = gbVarPFY.gq().iterator();
                        while (it.hasNext()) {
                            if (!gb(it.next())) {
                                it.remove();
                            }
                        }
                        if (gbVarPFY.jK() && gbVarPFY.cHk() != null) {
                            if (gbVarPFY.cHk().MIe() != null) {
                                return gbVarPFY;
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private Rct(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = ZMn.gb();
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.pFY = applicationContext;
        this.ax = new gb.C0242gb("sp_reward_video");
    }

    public void gb() {
        File[] fileArrListFiles;
        String str;
        File file;
        File[] fileArrListFiles2;
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new").gb();
            return;
        }
        try {
            int i = Build.VERSION.SDK_INT;
            boolean zCzi = com.bytedance.sdk.openadsdk.core.id.Czi("sp_reward_video");
            if (zCzi) {
                str = FileUploadManager.i;
            } else {
                str = "shared_prefs";
            }
            if (i >= 24) {
                file = new File(this.pFY.getDataDir(), str);
            } else {
                file = new File(this.pFY.getDatabasePath("1").getParentFile().getParentFile(), str);
            }
            if (file.exists() && file.isDirectory() && (fileArrListFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.Rct.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_reward_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : fileArrListFiles2) {
                    if (zCzi) {
                        try {
                            com.bytedance.sdk.component.utils.Czi.ax(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String strReplace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.pFY.deleteSharedPreferences(strReplace);
                        } else {
                            this.pFY.getSharedPreferences(strReplace, 0).edit().clear().apply();
                            com.bytedance.sdk.component.utils.Czi.ax(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.pFY.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.Rct.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("reward_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.Czi.ax(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public void gb(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        bwT bwtCHk;
        if (gbVar == null || gbVar.cHk() == null || !gbVar.cHk().Hb()) {
            if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
                com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new").gb(adSlot, gbVar);
                return;
            }
            if (gbVar == null || gbVar.Ofk() || adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm()) || (bwtCHk = gbVar.cHk()) == null || bwtCHk.kVA() == 2) {
                return;
            }
            String strPFY = gbVar.pFY();
            synchronized (gbVar) {
                try {
                    if (!gbVar.Ofk()) {
                        try {
                            this.ax.gb(adSlot, gbVar.Db().toString(), strPFY);
                        } catch (Throwable unused) {
                            gbVar.id();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Rct gb(Context context) {
        if (gb == null) {
            synchronized (Rct.class) {
                try {
                    if (gb == null) {
                        gb = new Rct(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public String gb(String str, boolean z) {
        com.bytedance.sdk.openadsdk.common.gb gbVarGb = com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new");
        String strGb = gbVarGb.gb(str, 10500000L);
        if (z && !TextUtils.isEmpty(strGb) && jK.pFY() == 2 && gbVarGb.gq(str)) {
            return null;
        }
        return strGb;
    }

    public boolean gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        return com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new").gb(gbVar, true);
    }

    private boolean gb(bwT bwt) {
        if (bwt != null) {
            return ixo.ax(bwt) || bwt.hZZ() != null;
        }
        return false;
    }

    public void gb(String str) {
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            com.bytedance.sdk.openadsdk.common.gb.gb("sp_reward_video_new").ax(str);
        } else {
            this.ax.cHk(str);
        }
    }
}
