package com.bytedance.sdk.openadsdk.core.Rct.ax;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.Rct.gb.pFY;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.jK;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class gq {
    public static final List<String> gb = Arrays.asList("video/mp4", "video/3gpp");
    private static final ConcurrentHashMap<String, Boolean> pFY = new ConcurrentHashMap<>();

    private static double pFY(String str) {
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1664118616) {
            return (iHashCode == 1331848029 && str.equals("video/mp4")) ? 1.5d : 1.0d;
        }
        str.equals("video/3gpp");
        return 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(bwT bwt, File file, jK.gb gbVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK(ZMn.gb(), 0, 0);
        com.bytedance.sdk.openadsdk.core.Rct.gb gbVarGb = jKVar.gb((String) null, file, new ArrayList());
        if (gbVarGb != null) {
            gbVar.gb(gbVarGb.gb());
            gbVar.gb(gbVarGb.Db());
        }
        pFY(bwt, gbVar.ax(), true, j);
        gb(bwt, "vast_url", gbVarGb, jElapsedRealtime, jKVar.cHk);
        pFY();
    }

    public static double gb(int i, double d, int i2, int i3, int i4, @Nullable String str) {
        double dGb = gb(i, d, i2, i3);
        return pFY(str) * (1.0d / ((dGb + 1.0d) + gb(i4)));
    }

    private static double gb(int i, double d, int i2, int i3) {
        return (d > 0.0d ? Math.abs(d - (i3 > 0 ? ((double) i2) / ((double) i3) : 0.0d)) : 0.0d) + (i > 0 ? Math.abs((i - i2) / i) : 0.0d);
    }

    private static double gb(int i) {
        int iMax = Math.max(i, 0);
        if (700 > iMax || iMax > 1500) {
            return Math.min(Math.abs(700 - iMax) / 700.0f, Math.abs(1500 - iMax) / 1500.0f);
        }
        return 0.0d;
    }

    private static void pFY() {
        File[] fileArrListFiles;
        File fileGb = gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax());
        if (fileGb == null || (fileArrListFiles = fileGb.listFiles()) == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gq.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
            public int compare(File file, File file2) {
                if (file.lastModified() < file2.lastModified()) {
                    return -1;
                }
                if (file.lastModified() > file2.lastModified()) {
                    return 1;
                }
                return 0;
            }
        });
        int length = fileArrListFiles.length - 5;
        for (int i = 0; i < fileArrListFiles.length && i < length; i++) {
            File file = fileArrListFiles[i];
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void gb(bwT bwt) {
        jK jKVarOhY;
        ArrayList<jK.gb> arrayListGb;
        bwT bwt2;
        if (bwt == null || !jK.gb(bwt) || (jKVarOhY = bwt.OhY()) == null || (arrayListGb = jKVarOhY.gb()) == null || arrayListGb.isEmpty()) {
            return;
        }
        for (jK.gb gbVar : arrayListGb) {
            String strGq = gbVar.gq();
            if (TextUtils.isEmpty(strGq)) {
                bwt2 = bwt;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK jKVar = new com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK(ZMn.gb(), 0, 0);
                com.bytedance.sdk.openadsdk.core.Rct.gb gbVarGb = jKVar.gb(strGq, (File) null, new ArrayList());
                if (gbVarGb != null) {
                    gbVar.gb(gbVarGb.gb());
                    gbVar.gb(gbVarGb.Db());
                }
                bwt2 = bwt;
                gb(bwt2, "vast_content", gbVarGb, jElapsedRealtime, jKVar.cHk);
            }
            gb(bwt2, gbVar);
            bwt = bwt2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(bwT bwt, final String str, final boolean z, final long j) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(System.currentTimeMillis(), bwt, bwt.gq(), "track_url_request_result", new com.bytedance.sdk.openadsdk.kf.ax.gb() { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gq.3
            @Override // com.bytedance.sdk.openadsdk.kf.ax.gb
            public JSONObject gb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", str);
                    jSONObject2.put("duration", j);
                    jSONObject2.put("success", z);
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void pFY(final bwT bwt, final String str, final com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, final long j, final pFY.gb gbVar2) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(new Ofk("vast_parser2") { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gq.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    com.bytedance.sdk.openadsdk.core.Rct.gb gbVar3 = gbVar;
                    String str2 = "load_vast_fail";
                    if (gbVar3 == null) {
                        pFY.gb gbVar4 = gbVar2;
                        if (gbVar4 != null) {
                            jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, gbVar4.gb);
                        }
                    } else if (TextUtils.isEmpty(gbVar3.id()) || TextUtils.isEmpty(gbVar.cHk()) || gbVar.Ofk() <= 0.0d) {
                        jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, -3);
                    } else {
                        str2 = "load_vast_success";
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.Rct.gb gbVar5 = gbVar;
                    if (gbVar5 == null || gbVar5.pFY() == null || !TextUtils.isEmpty(gbVar.pFY().cHk())) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, 1000);
                        jSONObject2.put("description", "1000:Image url is null");
                    } catch (Throwable unused) {
                    }
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt, str, "load_vast_icon_fail", jSONObject2);
                    gbVar.gb((com.bytedance.sdk.openadsdk.core.Rct.pFY) null);
                } catch (Exception unused2) {
                }
            }
        });
    }

    public static void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        List<bwT> listGq = gbVar.gq();
        if (listGq != null) {
            Iterator<bwT> it = listGq.iterator();
            while (it.hasNext()) {
                gb(it.next());
            }
        }
    }

    private static void gb(final bwT bwt, final jK.gb gbVar) {
        File fileGb;
        String strAx = gbVar.ax();
        if (TextUtils.isEmpty(strAx)) {
            return;
        }
        final String str = strAx + bwt.fx();
        ConcurrentHashMap<String, Boolean> concurrentHashMap = pFY;
        if (concurrentHashMap.containsKey(str) || (fileGb = gb(str)) == null) {
            return;
        }
        if (fileGb.exists() && fileGb.length() > 0) {
            pFY(bwt, fileGb, gbVar, 0L);
            return;
        }
        concurrentHashMap.put(str, Boolean.TRUE);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
        gbVarGq.pFY(strAx);
        gbVarGq.gb(fileGb.getParent(), fileGb.getName());
        gbVarGq.ax(strAx);
        gbVarGq.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gq.1
            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                if (pfy.cHk() && pfy.jK() != null && pfy.jK().exists()) {
                    gq.pFY(bwt, pfy.jK(), gbVar, SystemClock.elapsedRealtime() - jElapsedRealtime);
                } else {
                    gq.pFY(bwt, gbVar.ax(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                gq.pFY.remove(str);
            }

            @Override // com.bytedance.sdk.component.Czi.gb.gb
            public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                gq.pFY(bwt, gbVar.ax(), false, SystemClock.elapsedRealtime() - jElapsedRealtime);
                gq.pFY.remove(str);
            }
        });
    }

    public static File gb(String str) {
        String strGb = com.bytedance.sdk.component.utils.jK.gb(str);
        if (strGb == null) {
            return null;
        }
        return Czi.gb(ZMn.gb(), com.bytedance.sdk.openadsdk.multipro.pFY.ax(), new File(CacheDirFactory.getRootDir()).getName() + "/vast/", strGb);
    }

    private static File gb(Context context, boolean z) {
        return Czi.gb(context, z, new File(CacheDirFactory.getRootDir()).getName() + "/vast/");
    }

    public static void gb(final bwT bwt, final String str, final com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, final long j, final pFY.gb gbVar2) {
        com.bytedance.sdk.openadsdk.gq.ax.gb(new Ofk("vast_parser1") { // from class: com.bytedance.sdk.openadsdk.core.Rct.ax.gq.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", SystemClock.elapsedRealtime() - j);
                    jSONObject.put(TypedValues.TransitionType.S_FROM, str);
                    if (gbVar != null) {
                        bwT bwt2 = bwt;
                        com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt2, bwt2.gq(), "track_load_vast_success", jSONObject);
                        return;
                    }
                    pFY.gb gbVar3 = gbVar2;
                    if (gbVar3 != null) {
                        jSONObject.put(NativeProtocol.BRIDGE_ARG_ERROR_CODE, gbVar3.gb);
                    }
                    bwT bwt3 = bwt;
                    com.bytedance.sdk.openadsdk.gq.ax.pFY(bwt3, bwt3.gq(), "track_load_vast_fail", jSONObject);
                } catch (Exception unused) {
                }
            }
        });
    }
}
