package com.bytedance.sdk.openadsdk.id;

import android.content.Context;
import com.bytedance.sdk.component.jK.CJb;
import com.bytedance.sdk.component.jK.ax.jK;
import com.bytedance.sdk.component.jK.eo;
import com.bytedance.sdk.component.jK.gq.ax.jK;
import com.bytedance.sdk.component.jK.kf;
import com.bytedance.sdk.component.pFY.gb.Is;
import com.bytedance.sdk.component.pFY.gb.Rct;
import com.bytedance.sdk.component.pFY.gb.cHk;
import com.bytedance.sdk.component.pFY.gb.pn;
import com.bytedance.sdk.component.utils.LQ;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.fw;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.vA;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class gq {

    public static final class gb {
        private static final kf pFY = gb(ZMn.gb());
        public static boolean gb = true;
        private static int ax = 10;
        private static int gq = 15;
        private static int jK = 30;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.id.gq$gb$gb, reason: collision with other inner class name */
        public static class C0288gb implements com.bytedance.sdk.component.jK.gq {
            private C0288gb() {
            }

            private Map<String, String> gb(com.bytedance.sdk.component.jK.jK jKVar, pn pnVar) {
                if (!jKVar.pFY()) {
                    return null;
                }
                cHk chkCzi = pnVar.Czi();
                HashMap map = new HashMap();
                int iGb = chkCzi.gb();
                for (int i = 0; i < iGb; i++) {
                    String strGb = chkCzi.gb(i);
                    String strPFY = chkCzi.pFY(i);
                    if (strGb != null) {
                        map.put(strGb, strPFY);
                    }
                }
                return map;
            }

            @Override // com.bytedance.sdk.component.jK.gq
            /* JADX INFO: renamed from: pFY, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.component.jK.pFY.ax gb(com.bytedance.sdk.component.jK.jK jKVar) {
                com.bytedance.sdk.component.jK.pFY.gq gqVar;
                Is isCHk = com.bytedance.sdk.openadsdk.fw.pFY.pFY().ax().cHk();
                Rct rctPFY = new Rct.gb().pFY(jKVar.gb()).gb().pFY();
                pn pnVarPFY = null;
                if (jKVar.ax()) {
                    gqVar = new com.bytedance.sdk.component.jK.pFY.gq();
                } else {
                    gqVar = null;
                }
                if (gqVar != null) {
                    gqVar.gb(System.currentTimeMillis());
                }
                try {
                    pnVarPFY = isCHk.gb(rctPFY).pFY();
                    if (gqVar != null) {
                        gqVar.pFY(System.currentTimeMillis());
                    }
                    return new com.bytedance.sdk.component.jK.pFY.ax(pnVarPFY.ax(), pnVarPFY.cHk().gq(), "", gb(jKVar, pnVarPFY));
                } catch (Throwable th) {
                    try {
                        return gb(gqVar, th);
                    } finally {
                        LQ.gb(pnVarPFY);
                    }
                }
            }

            private com.bytedance.sdk.component.jK.pFY.ax gb(com.bytedance.sdk.component.jK.pFY.gq gqVar, Throwable th) {
                th.getMessage();
                if (gqVar != null) {
                    gqVar.ax(System.currentTimeMillis());
                }
                com.bytedance.sdk.component.jK.pFY.ax axVar = new com.bytedance.sdk.component.jK.pFY.ax(98765, th, "net failed");
                axVar.gb(gqVar);
                return axVar;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.jK.LQ pFY(String str) {
            return gb(pFY.gb(str).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())));
        }

        public static void gb() {
            gb = com.bytedance.sdk.openadsdk.eo.gb.gb("image_config", "use_new_img", 1) == 1;
            ax = com.bytedance.sdk.openadsdk.eo.gb.gb("image_config", "bitmap_cache_count", 10);
            gq = com.bytedance.sdk.openadsdk.eo.gb.gb("image_config", "data_cache_count", 15);
            jK = com.bytedance.sdk.openadsdk.eo.gb.gb("image_config", "disk_cache_count", 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.jK.LQ pFY(fw fwVar) {
            return gb(pFY.gb(fwVar.gb()).gb(fwVar.pFY()).pFY(fwVar.ax()).jK(Lb.jK(ZMn.gb())).gq(Lb.ax(ZMn.gb())).gb(fwVar.Czi()));
        }

        private static kf gb(Context context) {
            gb();
            if (gb) {
                return com.bytedance.sdk.component.jK.gq.ax.pFY.gb(context, new jK.gb().gb(new com.bytedance.sdk.component.jK.gq.ax.gb.pFY(0, ax, gq, jK, new File(CacheDirFactory.getImageCacheDir("image_p")))).gb(com.bytedance.sdk.openadsdk.multipro.pFY.ax()).gb(new CJb() { // from class: com.bytedance.sdk.openadsdk.id.gq.gb.2
                    @Override // com.bytedance.sdk.component.jK.CJb
                    public ExecutorService gb() {
                        return UF.pFY();
                    }

                    @Override // com.bytedance.sdk.component.jK.CJb
                    public ExecutorService pFY() {
                        return UF.ax();
                    }
                }).gb(new eo() { // from class: com.bytedance.sdk.openadsdk.id.gq.gb.1
                    @Override // com.bytedance.sdk.component.jK.eo
                    public void gb(int i, String str) {
                        com.bytedance.sdk.openadsdk.kf.ax.gb(str, true);
                    }
                }).gb(new C0288gb()).gb());
            }
            return com.bytedance.sdk.component.jK.ax.pFY.gb(context, new jK.gb().gb(new com.bytedance.sdk.component.jK.ax.gb.gb(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 83886080), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir("image")))).gb(com.bytedance.sdk.openadsdk.multipro.pFY.ax()).gb(new CJb() { // from class: com.bytedance.sdk.openadsdk.id.gq.gb.4
                @Override // com.bytedance.sdk.component.jK.CJb
                public ExecutorService pFY() {
                    return null;
                }

                @Override // com.bytedance.sdk.component.jK.CJb
                public ExecutorService gb() {
                    return UF.pFY();
                }
            }).gb(new eo() { // from class: com.bytedance.sdk.openadsdk.id.gq.gb.3
                @Override // com.bytedance.sdk.component.jK.eo
                public void gb(int i, String str) {
                    com.bytedance.sdk.openadsdk.kf.ax.gb(str, false);
                }
            }).gb(new C0288gb()).gb());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream pFY(String str, String str2) {
            return pFY.gb(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean pFY(String str, String str2, String str3) {
            return pFY.gb(str, str2, str3);
        }

        private static com.bytedance.sdk.component.jK.LQ gb(com.bytedance.sdk.component.jK.LQ lq) {
            return vA.gb() ? lq.gb(new jK()) : lq;
        }
    }

    public static com.bytedance.sdk.component.jK.LQ gb(String str) {
        return gb.pFY(str);
    }

    public static com.bytedance.sdk.component.jK.LQ gb(fw fwVar) {
        return gb.pFY(fwVar);
    }

    public static boolean pFY() {
        return gb.gb;
    }

    public static InputStream gb(String str, String str2) {
        return gb.pFY(str, str2);
    }

    public static boolean gb(String str, String str2, String str3) {
        return gb.pFY(str, str2, str3);
    }

    public static kf gb() {
        return gb.pFY;
    }
}
