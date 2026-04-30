package com.bytedance.sdk.openadsdk.core.Db.jK;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.gb.gb.gb.ax.ax;
import com.bykv.vk.openvk.gb.gb.gb.jK.gb;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.component.pFY.gb.Czi;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.ZMn;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.Is;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.LQ;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.Rct;
import com.bytedance.sdk.openadsdk.gq.jK.pFY.id;
import com.bytedance.sdk.openadsdk.utils.UF;
import com.bytedance.sdk.openadsdk.utils.iwK;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class gb {
    public static final com.bykv.vk.openvk.gb.gb.gb.jK.gb gb = new com.bykv.vk.openvk.gb.gb.pFY.gb.pFY.gb();

    private static boolean gb(ax axVar) {
        return true;
    }

    private static void pFY(ax axVar, bwT bwt, AdSlot adSlot) {
        if (gb(axVar)) {
            com.bytedance.sdk.openadsdk.kf.ax.gb("load_video_start", new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwt, iwK.ax(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(bwt, (String) null, -1, axVar), new Is(axVar.YM(), axVar.Db() ? axVar.Rct() : axVar.cHk())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ax(ax axVar, bwT bwt, AdSlot adSlot) {
        if (!gb(axVar)) {
            return;
        }
        com.bytedance.sdk.openadsdk.gq.jK.gb.gb.pFY((com.bytedance.sdk.openadsdk.gq.jK.pFY.gb<id>) new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwt, iwK.ax(adSlot.getDurationSlotType()), com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(bwt, (String) null, -1, axVar), new id(axVar.YM(), axVar.cHk())));
    }

    public static void gb(final ax axVar, final gb.InterfaceC0186gb interfaceC0186gb) {
        bwT bwt;
        AdSlot adSlot;
        if ((axVar.cHk() > 0 || axVar.Db()) && axVar.fw() != -2) {
            if (axVar.fw() != 1) {
                axVar.jK(6000);
                axVar.cHk(6000);
                axVar.Czi(6000);
                boolean z = axVar.jK("material_meta") != null && (axVar.jK("material_meta") instanceof bwT);
                boolean z2 = axVar.jK("ad_slot") != null && (axVar.jK("ad_slot") instanceof AdSlot);
                if (z && z2) {
                    bwT bwt2 = (bwT) axVar.jK("material_meta");
                    AdSlot adSlot2 = (AdSlot) axVar.jK("ad_slot");
                    pFY(axVar, bwt2, adSlot2);
                    bwt = bwt2;
                    adSlot = adSlot2;
                } else {
                    bwt = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final AdSlot adSlot3 = adSlot;
                final bwT bwt3 = bwt;
                final gb.InterfaceC0186gb interfaceC0186gb2 = new gb.InterfaceC0186gb() { // from class: com.bytedance.sdk.openadsdk.core.Db.jK.gb.1
                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(ax axVar2, int i) {
                        gb.InterfaceC0186gb interfaceC0186gb3 = interfaceC0186gb;
                        if (interfaceC0186gb3 != null) {
                            interfaceC0186gb3.gb(axVar2, i);
                        }
                        if (bwt3 == null || adSlot3 == null) {
                            return;
                        }
                        gb.pFY(axVar, bwt3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void pFY(ax axVar2, int i) {
                        AdSlot adSlot4;
                        gb.InterfaceC0186gb interfaceC0186gb3 = interfaceC0186gb;
                        if (interfaceC0186gb3 != null) {
                            interfaceC0186gb3.gb(axVar2, i);
                        }
                        bwT bwt4 = bwt3;
                        if (bwt4 != null && (adSlot4 = adSlot3) != null) {
                            gb.ax(axVar, bwt4, adSlot4);
                        }
                        axVar.ZMn();
                    }

                    @Override // com.bykv.vk.openvk.gb.gb.gb.jK.gb.InterfaceC0186gb
                    public void gb(ax axVar2, int i, String str) {
                        gb.InterfaceC0186gb interfaceC0186gb3 = interfaceC0186gb;
                        if (interfaceC0186gb3 != null) {
                            interfaceC0186gb3.gb(axVar2, i, str);
                        }
                        if (bwt3 == null || adSlot3 == null) {
                            return;
                        }
                        gb.pFY(axVar, bwt3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                    }
                };
                if (!gb(axVar.YM())) {
                    if (interfaceC0186gb != null) {
                        interfaceC0186gb.gb(axVar, 404, "unexpected url: " + axVar.YM());
                    }
                    pFY(axVar, bwt3, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                }
                Ofk ofk = new Ofk("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.Db.jK.gb.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            gb.gb.gb(ZMn.gb(), axVar, interfaceC0186gb2);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (UF.cHk()) {
                    UF.pFY(ofk);
                    return;
                } else {
                    ofk.run();
                    return;
                }
            }
        }
        if (interfaceC0186gb != null) {
            interfaceC0186gb.gb(axVar, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(ax axVar, bwT bwt, AdSlot adSlot, long j, int i, String str) {
        if (gb(axVar)) {
            String strAx = iwK.ax(adSlot.getDurationSlotType());
            JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(bwt, (String) null, -1, axVar);
            LQ lq = new LQ();
            lq.gb(axVar.YM());
            lq.gb(axVar.cHk());
            lq.pFY(j);
            lq.gb(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            lq.pFY(str);
            lq.ax("");
            com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb((com.bytedance.sdk.openadsdk.gq.jK.pFY.gb<LQ>) new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwt, strAx, jSONObjectGb, lq));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(ax axVar, bwT bwt, AdSlot adSlot, long j) {
        if (gb(axVar)) {
            String strAx = iwK.ax(adSlot.getDurationSlotType());
            JSONObject jSONObjectGb = com.bytedance.sdk.openadsdk.gq.jK.gb.gb.gb(bwt, (String) null, -1, axVar);
            Rct rct = new Rct();
            rct.gb(axVar.YM());
            rct.gb(axVar.cHk());
            rct.pFY(j);
            if (axVar.ED() == 1) {
                rct.ax(1L);
            } else {
                rct.ax(0L);
            }
            com.bytedance.sdk.openadsdk.kf.ax.gb("load_video_success", new com.bytedance.sdk.openadsdk.gq.jK.pFY.gb(bwt, strAx, jSONObjectGb, rct));
        }
    }

    public static boolean gb(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str2 = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str2 = "https:" + str.substring(4);
        } else {
            str2 = str;
        }
        return Czi.ax(str2) != null;
    }
}
