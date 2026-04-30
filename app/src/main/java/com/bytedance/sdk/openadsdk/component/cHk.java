package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.openvk.gb.gb.gb.jK.gb;
import com.bytedance.sdk.component.jK.Is;
import com.bytedance.sdk.component.jK.LQ;
import com.bytedance.sdk.component.jK.Ofk;
import com.bytedance.sdk.component.jK.YM;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.component.utils.fw;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.gb;
import com.bytedance.sdk.openadsdk.core.ED;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.eo;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.core.model.lK;
import com.bytedance.sdk.openadsdk.core.model.pst;
import com.bytedance.sdk.openadsdk.core.pn;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.Xia;
import com.bytedance.sdk.openadsdk.utils.ZMn;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class cHk {
    private static volatile cHk ax = null;
    private static String gb = "/openad_image_cache";
    private static String pFY = "openad_image_cache";
    private final Map<String, AtomicInteger> Czi = new ConcurrentHashMap();
    private final Context cHk;
    private final com.bytedance.sdk.openadsdk.pFY.pFY gq;
    private final ED<com.bytedance.sdk.openadsdk.gq.gb> jK;

    public interface ax {
        void gb(Object obj);
    }

    public interface gb {
        void gb();

        void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy);
    }

    public interface pFY {
        void gb();

        void gb(int i, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(AdSlot adSlot) {
        AtomicInteger atomicInteger = this.Czi.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        } else {
            atomicInteger.decrementAndGet();
        }
        this.Czi.put(adSlot.getCodeId(), atomicInteger);
    }

    public String ax(int i) {
        String strPFY = com.bytedance.sdk.openadsdk.common.gb.gb("tt_openad_materialMeta_new").pFY(String.valueOf(i));
        long jGb = com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jGb) {
            return strPFY;
        }
        if (jGb == -1) {
            return null;
        }
        cHk(i);
        gb(strPFY);
        return null;
    }

    public bwT jK(int i) {
        String strPFY = com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tt_openad_materialMeta", "material".concat(String.valueOf(i)), null);
        if (!TextUtils.isEmpty(strPFY)) {
            try {
                JSONObject jSONObjectGb = ZMn.ax().gb(PangleNetworkBridge.jsonObjectInit(strPFY));
                if (jSONObjectGb == null || !jSONObjectGb.has("creatives")) {
                    return com.bytedance.sdk.openadsdk.core.pFY.gb(jSONObjectGb);
                }
                return null;
            } catch (Exception e) {
                CJb.ax("TTAppOpenAdCacheManager", e.getMessage());
            }
        }
        return null;
    }

    private cHk(Context context) {
        if (context != null) {
            this.cHk = context.getApplicationContext();
        } else {
            this.cHk = ZMn.gb();
        }
        this.gq = new com.bytedance.sdk.openadsdk.pFY.pFY(10, 8, true);
        this.jK = ZMn.ax();
        if (com.bytedance.sdk.openadsdk.id.gq.pFY()) {
            gb += "_p";
            pFY += "_p";
        }
        com.bytedance.sdk.openadsdk.common.gb.gb("tt_openad_materialMeta_new", new gb.C0242gb("tt_openad_materialMeta_new") { // from class: com.bytedance.sdk.openadsdk.component.cHk.1
            @Override // com.bytedance.sdk.openadsdk.common.gb.C0242gb
            public String gb(String str) {
                return "tt_openad_materialMeta_new";
            }

            @Override // com.bytedance.sdk.openadsdk.common.gb.C0242gb
            public void gb(AdSlot adSlot, String str, String str2) {
                com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta_new", "material".concat(String.valueOf(adSlot.getCodeId())), str);
            }

            @Override // com.bytedance.sdk.openadsdk.common.gb.C0242gb
            public String pFY(String str) {
                return com.bytedance.sdk.openadsdk.multipro.gq.gq.pFY("tt_openad_materialMeta_new", "material".concat(String.valueOf(str)), null);
            }
        });
    }

    public static cHk gb(Context context) {
        if (ax == null) {
            synchronized (cHk.class) {
                try {
                    if (ax == null) {
                        ax = new cHk(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ax;
    }

    public void cHk(int i) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta_new", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta", "material".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "material_expiration_time".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "video_has_cached".concat(String.valueOf(i)));
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "image_has_cached".concat(String.valueOf(i)));
    }

    public bwT gq(int i) {
        bwT bwtJK = jK(i);
        long jGb = com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "material_expiration_time".concat(String.valueOf(i)), -1L);
        if (System.currentTimeMillis() / 1000 < jGb && bwtJK != null) {
            return bwtJK;
        }
        if (bwtJK != null || jGb != -1) {
            cHk(i);
            if (bwtJK != null) {
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(bwtJK);
                return null;
            }
            return null;
        }
        return null;
    }

    private void pFY(final bwT bwt, final AdSlot adSlot, final pst pstVar, final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        final int iItR = bwt.ItR();
        gb(bwt, pstVar, new gb() { // from class: com.bytedance.sdk.openadsdk.component.cHk.10
            @Override // com.bytedance.sdk.openadsdk.component.cHk.gb
            public void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
                com.bytedance.sdk.openadsdk.component.jK.gb gbVar2 = new com.bytedance.sdk.openadsdk.component.jK.gb(iItR, bwt, gbVar);
                cHk.this.gb(gbVar2);
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(gbVar2.pFY(), 1, pstVar);
                cHk.this.pFY(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.cHk.gb
            public void gb() {
                cHk.this.pFY(adSlot);
            }
        });
    }

    public void pFY(int i) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "image_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    private int ax(AdSlot adSlot) {
        StringBuilder sb = new StringBuilder("material_expiration_time");
        sb.append(adSlot.getCodeId());
        return com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", sb.toString(), -1L) == -1 ? 0 : 1;
    }

    public String pFY() {
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (com.bytedance.sdk.openadsdk.multipro.pFY.ax()) {
            return name + "/" + pFY + "/";
        }
        return name + "/" + gb + "/";
    }

    public static void gb(bwT bwt, ax axVar) {
        gb(bwt, axVar, 0);
    }

    public static void gb(bwT bwt, final ax axVar, final int i) {
        String strLQ = bwt.hZZ().LQ();
        if (TextUtils.isEmpty(strLQ)) {
            return;
        }
        LQ lqGq = com.bytedance.sdk.openadsdk.id.gq.gb(strLQ).gb(bwt.hZZ().ax()).pFY(bwt.hZZ().pFY()).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb()));
        if (i > 0 && Build.VERSION.SDK_INT >= 26) {
            lqGq.ax(2).gb(new Ofk() { // from class: com.bytedance.sdk.openadsdk.component.cHk.5
                @Override // com.bytedance.sdk.component.jK.Ofk
                public Bitmap gb(Bitmap bitmap) {
                    return com.bytedance.sdk.component.adexpress.gq.gb.gb(ZMn.gb(), bitmap, i);
                }
            });
        } else {
            lqGq.ax(1);
        }
        lqGq.gb(new com.bytedance.sdk.openadsdk.id.pFY(bwt, strLQ, new YM() { // from class: com.bytedance.sdk.openadsdk.component.cHk.6
            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(int i2, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.jK.YM
            public void gb(Is is) {
                ax axVar2;
                if (is == null || is.pFY() == null || is.ax() == null || (axVar2 = axVar) == null) {
                    return;
                }
                axVar2.gb(is.pFY());
            }
        }));
    }

    public void gb(final AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        AtomicInteger atomicInteger = this.Czi.get(adSlot.getCodeId());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
        }
        if (atomicInteger.get() + ax(adSlot) > 0) {
            return;
        }
        atomicInteger.incrementAndGet();
        this.Czi.put(adSlot.getCodeId(), atomicInteger);
        final pst pstVar = new pst();
        pstVar.gb(Xia.pFY());
        lK lKVar = new lK();
        lKVar.Is = pstVar;
        lKVar.gq = 2;
        lKVar.id = 2;
        if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
            this.jK.gb(adSlot, lKVar, 3, (com.bytedance.sdk.openadsdk.core.CJb) new eo() { // from class: com.bytedance.sdk.openadsdk.component.cHk.7
                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    cHk.this.pFY(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.eo, com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                    cHk.this.gb(gbVar, axVar, adSlot, pstVar);
                }
            });
        } else {
            this.jK.gb(adSlot, lKVar, 3, new ED.gb() { // from class: com.bytedance.sdk.openadsdk.component.cHk.8
                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(int i, String str) {
                    cHk.this.pFY(adSlot);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ED.gb
                public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar) {
                    cHk.this.gb(gbVar, axVar, adSlot, pstVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(com.bytedance.sdk.openadsdk.core.model.gb gbVar, com.bytedance.sdk.openadsdk.core.model.ax axVar, AdSlot adSlot, pst pstVar) {
        if (gbVar != null && gbVar.gq() != null && !gbVar.gq().isEmpty()) {
            bwT bwt = gbVar.gq().get(0);
            if (bwt != null && bwt.lw()) {
                com.bytedance.sdk.openadsdk.component.jK.gb gbVar2 = new com.bytedance.sdk.openadsdk.component.jK.gb(bwt.ItR(), bwt, gbVar);
                gb(gbVar2);
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(gbVar2.pFY(), 1, pstVar);
                pFY(adSlot);
                return;
            }
            if (bwT.jK(bwt)) {
                gb(bwt, adSlot, pstVar, gbVar);
                return;
            } else {
                pFY(bwt, adSlot, pstVar, gbVar);
                return;
            }
        }
        axVar.gb(-3);
        axVar.ax(2);
        com.bytedance.sdk.openadsdk.core.model.ax.gb(axVar);
    }

    private void gb(final bwT bwt, final AdSlot adSlot, final pst pstVar, final com.bytedance.sdk.openadsdk.core.model.gb gbVar) {
        final int iItR = bwt.ItR();
        gb(bwt, adSlot, pstVar, new pFY() { // from class: com.bytedance.sdk.openadsdk.component.cHk.9
            @Override // com.bytedance.sdk.openadsdk.component.cHk.pFY
            public void gb() {
                com.bytedance.sdk.openadsdk.component.jK.gb gbVar2 = new com.bytedance.sdk.openadsdk.component.jK.gb(iItR, bwt, gbVar);
                cHk.this.gb(gbVar2);
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(gbVar2.pFY(), 1, pstVar);
                cHk.this.pFY(adSlot);
            }

            @Override // com.bytedance.sdk.openadsdk.component.cHk.pFY
            public void gb(int i, String str) {
                cHk.this.pFY(adSlot);
            }
        });
    }

    public void gb(final bwT bwt, AdSlot adSlot, final pst pstVar, final pFY pfy) {
        final Xia xiaPFY = Xia.pFY();
        final int iItR = bwt.ItR();
        com.bykv.vk.openvk.gb.gb.gb.ax.pFY pfyHZZ = bwt.hZZ();
        String strIs = pfyHZZ.Is();
        String strPn = pfyHZZ.pn();
        if (TextUtils.isEmpty(strPn)) {
            strPn = com.bytedance.sdk.component.utils.jK.gb(strIs);
        }
        final File fileGb = com.bytedance.sdk.openadsdk.component.Czi.gb.gb(strPn);
        if (fileGb.exists()) {
            com.bytedance.sdk.openadsdk.component.Czi.gb.gb(fileGb);
            gb(iItR);
            long jGq = xiaPFY.gq();
            if (pstVar != null) {
                pstVar.gb(jGq);
                pstVar.gb(1);
            }
            pfy.gb();
            gb(bwt, (ax) null);
            return;
        }
        if (ZMn.gq().Wm(String.valueOf(iItR)) && !fw.gq(ZMn.gb())) {
            pfy.gb(100, "OnlyWifi");
            return;
        }
        com.bytedance.sdk.openadsdk.core.Db.gb.pFY pfyGb = bwT.gb(fileGb.getParent(), bwt);
        pfyGb.gb("material_meta", bwt);
        pfyGb.gb("ad_slot", adSlot);
        com.bytedance.sdk.openadsdk.core.Db.jK.gb.gb(pfyGb, new gb.InterfaceC0186gb() { // from class: com.bytedance.sdk.openadsdk.component.cHk.11
            @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
                cHk.this.gb(iItR);
                long jGq2 = xiaPFY.gq();
                com.bytedance.sdk.openadsdk.component.gq.gb.pFY(bwt, jGq2, true);
                pst pstVar2 = pstVar;
                if (pstVar2 != null) {
                    pstVar2.gb(jGq2);
                    pstVar.gb(2);
                }
                pfy.gb();
                cHk.gb(bwt, (ax) null);
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
            public void pFY(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i) {
            }

            @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
            public void gb(com.bykv.vk.openvk.gb.gb.gb.ax.ax axVar, int i, String str) {
                long jGq2 = xiaPFY.gq();
                com.bytedance.sdk.openadsdk.component.gq.gb.pFY(bwt, jGq2, false);
                pst pstVar2 = pstVar;
                if (pstVar2 != null) {
                    pstVar2.gb(jGq2);
                }
                pfy.gb(i, str);
                try {
                    if (fileGb.exists() && fileGb.isFile()) {
                        com.bytedance.sdk.component.utils.Czi.ax(fileGb);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void gb(final bwT bwt, final pst pstVar, final gb gbVar) {
        final Xia xiaPFY = Xia.pFY();
        final int iItR = bwt.ItR();
        com.bytedance.sdk.openadsdk.core.model.fw fwVar = bwt.lbW().get(0);
        String strCzi = fwVar.Czi();
        String strGb = fwVar.gb();
        int iPFY = fwVar.pFY();
        int iAx = fwVar.ax();
        String strGb2 = TextUtils.isEmpty(strCzi) ? com.bytedance.sdk.component.utils.jK.gb(strGb) : strCzi;
        if (TextUtils.isEmpty(strGb2)) {
            if (gbVar != null) {
                gbVar.gb();
                return;
            }
            return;
        }
        File filePFY = com.bytedance.sdk.openadsdk.component.Czi.gb.pFY(strGb2);
        if (gb(strGb, strCzi)) {
            pFY(iItR);
            long jGq = xiaPFY.gq();
            if (pstVar != null) {
                pstVar.gb(jGq);
                pstVar.gb(1);
            }
            gbVar.gb(null);
            return;
        }
        com.bytedance.sdk.openadsdk.utils.ZMn.gb(new com.bytedance.sdk.openadsdk.fw.gb(strGb, fwVar.Czi()), iPFY, iAx, new ZMn.gb() { // from class: com.bytedance.sdk.openadsdk.component.cHk.12
            @Override // com.bytedance.sdk.openadsdk.utils.ZMn.gb
            public void gb(com.bytedance.sdk.openadsdk.fw.gb.pFY pfy) {
                if (!pfy.jK()) {
                    com.bytedance.sdk.openadsdk.component.gq.gb.gb(bwt, xiaPFY.gq(), false);
                    gbVar.gb();
                    return;
                }
                cHk.this.pFY(iItR);
                long jGq2 = xiaPFY.gq();
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(bwt, jGq2, true);
                pst pstVar2 = pstVar;
                if (pstVar2 != null) {
                    pstVar2.gb(jGq2);
                    pstVar.gb(2);
                }
                gbVar.gb(pfy);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ZMn.gb
            public void gb() {
                com.bytedance.sdk.openadsdk.component.gq.gb.gb(bwt, xiaPFY.gq(), false);
                gbVar.gb();
            }
        }, filePFY.getParent());
    }

    public void gb(int i) {
        com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "video_has_cached".concat(String.valueOf(i)), Boolean.TRUE);
    }

    public void gb(final com.bytedance.sdk.openadsdk.component.jK.gb gbVar) {
        pn.pFY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.cHk.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (gbVar.pFY() == null || bwT.Czi(gbVar.pFY()) || gbVar.pFY().Hb()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad", "material_expiration_time" + gbVar.gb(), Long.valueOf(gbVar.pFY().vc()));
                    if (com.bytedance.sdk.openadsdk.utils.pFY.gb()) {
                        com.bytedance.sdk.openadsdk.common.gb.gb("tt_openad_materialMeta_new").gb(gbVar.pFY().MIe(), gbVar.ax());
                        return;
                    }
                    com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta", "material" + gbVar.gb(), com.bytedance.sdk.component.utils.gb.gb(gbVar.pFY().pp()).toString());
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void gb(final String str) {
        UF.gb(new com.bytedance.sdk.component.Ofk.Ofk("opencache") { // from class: com.bytedance.sdk.openadsdk.component.cHk.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.model.gb gbVarPFY;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(str);
                    if (jSONObjectJsonObjectInit.has("cypher")) {
                        jSONObjectJsonObjectInit = com.bytedance.sdk.openadsdk.core.ZMn.ax().gb(jSONObjectJsonObjectInit);
                    }
                    if (jSONObjectJsonObjectInit == null || !jSONObjectJsonObjectInit.has("creatives") || (gbVarPFY = com.bytedance.sdk.openadsdk.core.model.gb.pFY(jSONObjectJsonObjectInit)) == null || !gbVarPFY.jK()) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.gq.gb.gb(gbVarPFY.cHk());
                } catch (Throwable unused) {
                }
            }
        });
    }

    public String gb(bwT bwt) {
        if (bwt != null && bwt.hZZ() != null && !TextUtils.isEmpty(bwt.hZZ().Is())) {
            String strIs = bwt.hZZ().Is();
            String strPn = bwt.hZZ().pn();
            if (TextUtils.isEmpty(strPn)) {
                strPn = com.bytedance.sdk.component.utils.jK.gb(strIs);
            }
            File fileGb = com.bytedance.sdk.openadsdk.component.Czi.gb.gb(strPn);
            if (fileGb.exists() && fileGb.isFile()) {
                return fileGb.getAbsolutePath();
            }
        }
        return null;
    }

    public boolean gb(String str, String str2) {
        boolean z;
        File file;
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = com.bytedance.sdk.component.utils.jK.gb(str);
            }
            File filePFY = com.bytedance.sdk.openadsdk.component.Czi.gb.pFY(str2);
            InputStream inputStreamGb = com.bytedance.sdk.openadsdk.id.gq.gb(str, str2);
            if (inputStreamGb != null) {
                try {
                    inputStreamGb.close();
                } catch (IOException e) {
                    CJb.ax("TTAppOpenAdCacheManager", e.getMessage());
                }
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (com.bytedance.sdk.openadsdk.id.gq.gb(str, str2, filePFY.getParent())) {
                    return true;
                }
                if (com.bytedance.sdk.openadsdk.id.gq.pFY()) {
                    file = new File(filePFY.getPath());
                } else {
                    file = new File(filePFY.getPath() + ".0");
                }
                if (file.exists()) {
                    return true;
                }
            }
            return z;
        } catch (Exception e2) {
            CJb.ax("TTAppOpenAdCacheManager", e2.getMessage());
            return false;
        }
    }

    public void gb() {
        File[] fileArrListFiles;
        try {
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta");
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad_materialMeta_new");
            com.bytedance.sdk.openadsdk.multipro.gq.gq.gb("tt_openad");
        } catch (Throwable unused) {
        }
        try {
            File cacheDir = this.cHk.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (fileArrListFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.cHk.4
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file == null) {
                        return false;
                    }
                    String name = file.getName();
                    return name.contains(cHk.pFY) || name.contains("openad_video_cache");
                }
            })) == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    com.bytedance.sdk.component.utils.Czi.ax(file);
                } catch (Throwable unused2) {
                }
            }
        } catch (Throwable unused3) {
        }
    }
}
