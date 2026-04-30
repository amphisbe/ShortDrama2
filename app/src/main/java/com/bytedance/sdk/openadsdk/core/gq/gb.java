package com.bytedance.sdk.openadsdk.core.gq;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.Czi;
import com.bytedance.sdk.component.utils.jK;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.Db.ax.ax;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.kf.gb.gq;
import com.bytedance.sdk.openadsdk.multipro.pFY;
import com.smartdigimkt.b0.a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class gb {
    private final List<String> gb = new CopyOnWriteArrayList();
    private final ax pFY = new ax(5, 5, true);
    private final ConcurrentHashMap<String, Long> ax = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.gq.gb$gb, reason: collision with other inner class name */
    public static class C0269gb {
        private static final gb gb = new gb();
    }

    private boolean ax(String str) {
        return !this.gb.contains(str);
    }

    public File pFY(String str) {
        String str2;
        String strGb = jK.gb(str);
        if (strGb == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (pFY.ax()) {
            str2 = name + "/music/";
        } else {
            str2 = name + "//music/";
        }
        return Czi.gb(ZMn.gb(), pFY.ax(), str2, strGb);
    }

    public void ax() {
        com.bytedance.sdk.openadsdk.kf.ax.gb("music_preload_start", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.gq.gb.2
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                gq gqVarGb = gq.pFY().gb("music_preload_start");
                gqVarGb.gb();
                return gqVarGb;
            }
        });
    }

    public static gb gb() {
        return C0269gb.gb;
    }

    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        List<bwT> listGq = gbVar.gq();
        if (listGq == null || listGq.size() == 0) {
            return;
        }
        for (int i = 0; i < listGq.size(); i++) {
            bwT bwt = listGq.get(i);
            if (bwt != null) {
                gb(bwt);
            }
        }
    }

    public InputStream gb(String str) {
        File filePFY = pFY(str);
        if (filePFY == null || !gb(filePFY)) {
            return null;
        }
        try {
            return new FileInputStream(filePFY);
        } catch (Exception e) {
            CJb.ax("MusicCacheManager", e.getMessage());
            return null;
        }
    }

    public void pFY() {
        File fileGb = gb(ZMn.gb(), pFY.ax());
        fileGb.getAbsolutePath();
        try {
            this.pFY.gb(fileGb);
        } catch (IOException e) {
            CJb.gb("MusicCacheManager", "trimFileCache fail", e);
        }
    }

    private void gb(bwT bwt) {
        bwT.gb gbVarPeT;
        String strId;
        if (bwt == null || (gbVarPeT = bwt.PeT()) == null || (strId = gbVarPeT.id()) == null || !strId.contains("music_url")) {
            return;
        }
        ax();
        String strPFY = gbVarPeT.pFY();
        if (TextUtils.isEmpty(strPFY)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e) {
                CJb.ax("MusicCacheManager", e.getMessage());
            }
            gb(0, -1L, 10001, "music url string is null");
            return;
        }
        File filePFY = pFY(strPFY);
        if (filePFY == null) {
            return;
        }
        filePFY.getPath();
        if (gb(filePFY)) {
            gb(2, -1L, -1, null);
        } else {
            gb(bwt, strPFY, filePFY);
        }
    }

    private boolean gb(File file) {
        return file.exists() && file.length() != 0;
    }

    private void gb(bwT bwt, String str, File file) {
        if (ax(str)) {
            this.ax.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.Czi.pFY.gb gbVarGq = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().gq();
            gbVarGq.pFY(str);
            gbVarGq.gb(file.getParent(), file.getName());
            gbVarGq.ax(str);
            this.gb.add(str);
            gbVarGq.gb(new com.bytedance.sdk.component.Czi.gb.gb() { // from class: com.bytedance.sdk.openadsdk.core.gq.gb.1
                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, com.bytedance.sdk.component.Czi.pFY pfy) {
                    pfy.ax();
                    pfy.gb();
                    String strAx = axVar.ax();
                    Long l = (Long) gb.this.ax.get(strAx);
                    if (pfy.cHk() && pfy.jK() != null && pfy.jK().exists()) {
                        pfy.jK();
                        if (l != null) {
                            gb.this.ax.remove(strAx);
                            gb.this.gb(1, SystemClock.elapsedRealtime() - l.longValue(), -1, null);
                        }
                        try {
                            Czi.pFY(pfy.jK());
                        } catch (IOException e) {
                            CJb.ax("MusicCacheManager", e.getMessage());
                        }
                    }
                    if (pfy.cHk() || l == null) {
                        return;
                    }
                    gb.this.gb(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.Czi.gb.gb
                public void gb(com.bytedance.sdk.component.Czi.pFY.ax axVar, IOException iOException) {
                    Long l = (Long) gb.this.ax.get(axVar.ax());
                    if (l != null) {
                        gb.this.gb(0, SystemClock.elapsedRealtime() - l.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File gb(Context context, boolean z) {
        String str;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (pFY.ax()) {
            str = name + "/music";
        } else {
            str = name + "//music";
        }
        return Czi.gb(context, z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(final int i, final long j, final int i2, final String str) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("music_preload_finish", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.gq.gb.3
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i);
                long j2 = j;
                if (j2 != -1) {
                    jSONObject.put(a.D0, j2);
                }
                gq gqVarPFY = gq.pFY().gb("music_preload_finish").pFY(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    gqVarPFY.pFY(i2);
                    gqVarPFY.cHk(str);
                }
                gqVarPFY.gb();
                return gqVarPFY;
            }
        });
    }

    public void gb(final boolean z) {
        com.bytedance.sdk.openadsdk.kf.ax.gb("music_cache", false, new com.bytedance.sdk.openadsdk.kf.pFY() { // from class: com.bytedance.sdk.openadsdk.core.gq.gb.4
            @Override // com.bytedance.sdk.openadsdk.kf.pFY
            public com.bytedance.sdk.openadsdk.kf.gb.ax getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z);
                gq gqVarPFY = gq.pFY().gb("music_cache").pFY(jSONObject.toString());
                gqVarPFY.gb();
                return gqVarPFY;
            }
        });
    }
}
