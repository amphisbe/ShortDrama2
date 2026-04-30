package com.bytedance.sdk.openadsdk.mediation.gq.gq.gb;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import com.bytedance.sdk.openadsdk.mediation.gb.ax.gq;
import com.bytedance.sdk.openadsdk.mediation.gb.jK;
import com.bytedance.sdk.openadsdk.mediation.gq.Czi.Is;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.Rct;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.cHk;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.gq.cHk.Czi;
import com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK;
import com.bytedance.sdk.openadsdk.mediation.pFY.ax;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.pFY.pFY;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class gb extends com.bytedance.sdk.openadsdk.mediation.gq.gq.gb {
    private static volatile gb Ofk;
    private final String[] gb = {"unity"};
    private final Map<String, Integer> pFY = new HashMap();
    private final Map<String, Integer> ax = new HashMap();
    private final Map<String, CopyOnWriteArrayList<jK>> gq = new ConcurrentHashMap();
    private final Map<String, kf> jK = new HashMap();
    private final Map<String, String> cHk = new HashMap();
    private final Map<String, Integer> Czi = new HashMap();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb$gb, reason: collision with other inner class name */
    public class C0343gb implements jK.gb {
        private ax pFY;

        @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
        public void gb() {
        }

        public C0343gb(ax axVar) {
            this.pFY = axVar;
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
        public void gb(com.bytedance.sdk.openadsdk.mediation.ax.ax axVar, cHk chk) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(axVar);
            gb(arrayList, chk);
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
        public void gb(List<com.bytedance.sdk.openadsdk.mediation.ax.ax> list, cHk chk) {
            cHk chk2;
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (com.bytedance.sdk.openadsdk.mediation.ax.ax axVar : list) {
                if (axVar != null) {
                    axVar.gb(SystemClock.elapsedRealtime());
                    chk2 = chk;
                    arrayList.add(new com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK(axVar, chk2, 0L, this.pFY));
                } else {
                    chk2 = chk;
                }
                chk = chk2;
            }
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.ax.ax axVar2 = ((com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK) arrayList.get(0)).gb;
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising replication: SHOW, the advertising cache is successful when the show-" + axVar2.BPf() + ", adType: " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(axVar2.cP(), axVar2.Is()) + ", adslotid:" + axVar2.lw() + ", number ad:" + arrayList.size());
                gb.this.gb(axVar2.lw(), arrayList);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.mediation.gb.jK.gb
        public void gb(com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar, cHk chk) {
            if (gbVar == null || chk == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising replication: SHOW, the pre-required advertising cache fails-" + chk.Is() + ", " + chk.Db() + ", " + com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(chk.pFY(), chk.gb()) + ", errCode: " + gbVar.ax + ",msg=" + gbVar.gq);
        }
    }

    public void ax(String str, String str2, int i) {
        this.pFY.put(str + "_" + str2, Integer.valueOf(i));
    }

    public boolean gq(String str, String str2, int i) {
        if (i == 2) {
            return false;
        }
        Integer num = this.pFY.get(str + "_" + str2);
        return num != null && num.intValue() == 1;
    }

    public void jK(String str, String str2, int i) {
        this.ax.put(str + "_" + str2, Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int pFY(String str, ax axVar, boolean z) {
        int i;
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> copyOnWriteArrayList = this.gq.get(str);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising reuse: There is no advertising cache at present ----- adnslotid:".concat(String.valueOf(str)));
            return 1;
        }
        String strKf = axVar != null ? axVar.kf() : "";
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar = null;
        byte b = false;
        for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2 : copyOnWriteArrayList) {
            PAGMBaseAd.AdIsReadyStatus adIsReadyStatusJtD = jKVar2.gb.jtD();
            if (adIsReadyStatusJtD == PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY ? gb(strKf, jKVar2.gb) : adIsReadyStatusJtD != PAGMBaseAd.AdIsReadyStatus.AD_IS_READY) {
                copyOnWriteArrayList.remove(jKVar2);
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising repeated: The advertisement has expired -------" + jKVar2.gb.BPf() + ", adSlotId: " + str);
                i = 5;
            } else if (com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb(jKVar2.ax(), axVar, jKVar2.gb)) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising reuse: successful reuse: -------" + jKVar2.gb.BPf() + ", adSlotId: " + str);
                b = true;
            } else {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising: adslot does not meet -------" + jKVar2.gb.BPf() + ", adSlotId: " + str);
                i = 6;
            }
            if (jKVar == null) {
                jKVar = jKVar2;
            }
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb();
            gbVar.gq(jKVar2.gb.td());
            gbVar.jK(jKVar2.gb.we());
            gbVar.pFY(jKVar2.gb.lw());
            gbVar.pFY(i);
            gbVar.gb(jKVar2.gb.kf() ? 1 : 0);
            arrayList.add(gbVar);
        }
        if (b == true) {
            return 3;
        }
        if (!z || jKVar == null) {
            return 2;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, jKVar.gb, gb(arrayList));
        return 2;
    }

    public boolean ax(String str, String str2) {
        Integer num = this.ax.get(str + "_" + str2);
        return num != null && num.intValue() == 1;
    }

    public kf jK(String str, String str2) {
        return this.jK.get(str + "_" + str2);
    }

    private gb() {
    }

    public static gb gb() {
        if (Ofk == null) {
            synchronized (gb.class) {
                try {
                    if (Ofk == null) {
                        Ofk = new gb();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Ofk;
    }

    public void gq(String str, String str2) {
        this.cHk.put(str, str2);
    }

    public void gb(String str, String str2, kf kfVar, int i) {
        if (kfVar != null) {
            this.jK.put(str + "_" + str2, kfVar);
        }
        this.Czi.put(str2, Integer.valueOf(i));
    }

    public String gb(String str) {
        return this.cHk.get(str);
    }

    public void gb(final String str, final ax axVar, final Map<String, Object> map, final boolean z, final com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK jKVar, final Rct rct, final Context context, final pFY pfy) {
        gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb.1
            @Override // java.lang.Runnable
            public void run() {
                String strBPf;
                String strGb;
                com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2;
                List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> list = (List) gb.this.gq.get(str);
                ArrayList arrayList = new ArrayList();
                if (list != null && list.size() > 0) {
                    for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar3 : list) {
                        if (jKVar3 != null && jKVar3.gb.kf()) {
                            list.remove(jKVar3);
                            arrayList.add(jKVar3);
                        }
                    }
                }
                if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                    if (arrayList.size() <= 0 || (jKVar2 = (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK) arrayList.get(0)) == null) {
                        strBPf = "";
                        strGb = strBPf;
                    } else {
                        strGb = com.bytedance.sdk.openadsdk.mediation.ax.gb.gb(jKVar2.gb.cP(), jKVar2.gb.Is());
                        strBPf = jKVar2.gb.BPf();
                    }
                    StringBuilder sb = new StringBuilder("--==-- ad reuse: cache removal during show -----:");
                    sb.append(strBPf);
                    sb.append(", ");
                    sb.append(strGb);
                    sb.append(", ");
                    sb.append(str);
                    sb.append(arrayList.size() > 0 ? ", size: " + arrayList.size() : "The number of removed ads is 0");
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, sb.toString());
                }
                ax axVar2 = axVar;
                String strKf = axVar2 != null ? axVar2.kf() : "";
                ax axVar3 = axVar;
                boolean z2 = axVar3 == null || axVar3.ixo() == 1;
                if (z && !z2 && gb.this.ax(strKf, str)) {
                    gb.this.gb(str, axVar, map, context, jKVar, rct, pfy);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ad reuse: pre-request canceled during show,Because: waterfall preloading has been initiated, or there are many ads in the feed, or adn preloading is not enabled, or banner rotation --: " + str);
            }
        });
    }

    public void gb(String str, List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> copyOnWriteArrayList = this.gq.get(str);
        if (copyOnWriteArrayList != null) {
            for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar : list) {
                if (!gb(copyOnWriteArrayList, jKVar)) {
                    copyOnWriteArrayList.add(jKVar);
                }
            }
            return;
        }
        this.gq.put(str, new CopyOnWriteArrayList<>(list));
    }

    private boolean gb(List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> list, com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar) {
        for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2 : list) {
            if (jKVar2 != null && jKVar != null && jKVar2.gb == jKVar.gb) {
                return true;
            }
        }
        return false;
    }

    public synchronized List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> gb(String str, ax axVar) {
        try {
            CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> copyOnWriteArrayList = this.gq.get(str);
            if (copyOnWriteArrayList == null) {
                return null;
            }
            int iEo = axVar != null ? axVar.eo() : 1;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; arrayList.size() < iEo && i < copyOnWriteArrayList.size(); i++) {
                if (!copyOnWriteArrayList.get(i).pFY() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb(copyOnWriteArrayList.get(i).ax(), axVar, copyOnWriteArrayList.get(i).gb)) {
                    arrayList.add(copyOnWriteArrayList.get(i));
                }
            }
            for (int i2 = 0; arrayList.size() < iEo && i2 < copyOnWriteArrayList.size(); i2++) {
                if (copyOnWriteArrayList.get(i2).pFY() && com.bytedance.sdk.openadsdk.mediation.gq.gq.gb.gb(copyOnWriteArrayList.get(i2).ax(), axVar, copyOnWriteArrayList.get(i2).gb)) {
                    arrayList.add(copyOnWriteArrayList.get(i2));
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK) it.next()).gb(true);
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int gb(String str, ax axVar, boolean z) {
        String strKf;
        if (axVar != null) {
            try {
                strKf = axVar.kf();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            strKf = "";
        }
        if (pFY(strKf, str) == 0) {
            return pFY(str, axVar, z);
        }
        CopyOnWriteArrayList<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK> copyOnWriteArrayList = this.gq.get(str);
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar = null;
            ArrayList arrayList = z ? new ArrayList() : null;
            boolean z2 = false;
            for (com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.jK jKVar2 : copyOnWriteArrayList) {
                int iGb = gb(jKVar2, jKVar2.ax(), axVar, "Advertising Reuse");
                if (iGb == -1) {
                    z2 = true;
                } else {
                    if (iGb != 6) {
                        copyOnWriteArrayList.remove(jKVar2);
                    }
                    if (z) {
                        if (jKVar == null) {
                            jKVar = jKVar2;
                        }
                        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb();
                        gbVar.gq(jKVar2.gb.td());
                        gbVar.jK(jKVar2.gb.we());
                        gbVar.pFY(jKVar2.gb.lw());
                        gbVar.pFY(iGb);
                        gbVar.gb(jKVar2.gb.kf() ? 1 : 0);
                        arrayList.add(gbVar);
                    }
                }
            }
            if (z2) {
                return 3;
            }
            if (z && jKVar != null) {
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, jKVar.gb, gb(arrayList));
            }
            return 2;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "------ ad reuse: currently no ad cache -------adnSlotId: ".concat(String.valueOf(str)));
        return 1;
    }

    private String gb(List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb> list) {
        if (list.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).gb());
                if (i == list.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(",");
                }
            }
            try {
                return new JSONArray(sb.toString()).toString();
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ad reuse: adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return list.size() > 0 ? "json error" : "[]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(String str, ax axVar, Map<String, Object> map, Context context, com.bytedance.sdk.openadsdk.mediation.pFY.gq.jK jKVar, Rct rct, pFY pfy) {
        if (axVar == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising: pre-required cancellation when show, Adslot is empty -------:".concat(String.valueOf(str)));
            return;
        }
        if (context == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "-==-Advertising: pre-required cancellation when the show, context is null ---------:".concat(String.valueOf(str)));
            return;
        }
        kf kfVarJK = jK(axVar.kf(), str);
        for (String str2 : this.gb) {
            if (TextUtils.equals(str2, kfVarJK.pn())) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ad reuse: pre-request canceled during show," + str2 + "for singleton mode -------: " + str);
                return;
            }
        }
        int iIntValue = this.Czi.get(str) != null ? this.Czi.get(str).intValue() : -1;
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- ad reuse: pre-request starts during show -------: ".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.mediation.gb.jK jKVarGb = Czi.gb(str, kfVarJK);
        PAGMAdapter pAGMAdapterGb = com.bytedance.sdk.openadsdk.mediation.gb.gb.gb().gb(kfVarJK.pn());
        if (jKVarGb != null && pAGMAdapterGb != null) {
            com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVarJK, axVar, 4, 1);
            if (!Is.gb().ax(axVar.kf(), kfVarJK.YM())) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "ADN code bits are pre -required to trigger the number of times to intercept ...");
                Pair<String, String> pairGb = Is.gb().gb(axVar.kf(), kfVarJK.YM());
                if (pairGb != null) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY pfy2 = new com.bytedance.sdk.openadsdk.mediation.pFY.pFY.pFY(41041, com.bytedance.sdk.openadsdk.mediation.pFY.gb.gb(41041), (String) pairGb.second, (String) pairGb.first);
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(kfVarJK, axVar, gb().gb(kfVarJK.YM()), true, 2, iIntValue, 4, 1, (com.bytedance.sdk.openadsdk.mediation.pFY.gb) pfy2, -1L);
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(pfy2, axVar, kfVarJK, iIntValue, 4, 1, gb().gb(kfVarJK.YM()), 0L, (String) null, (String) null, (String) null);
                    return;
                }
                return;
            }
            String strKf = axVar.kf();
            com.bytedance.sdk.openadsdk.mediation.gq.Ofk.jK jKVarGb2 = TextUtils.isEmpty(strKf) ? com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().gb(strKf) : null;
            jKVarGb.gb(new C0343gb(axVar));
            jKVarGb.gb(context, kfVarJK, Czi.gb(kfVarJK, axVar, map, jKVar, 4, 1, true, -1L), axVar, rct, iIntValue, pfy, pAGMAdapterGb, jKVarGb2, null);
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- Advertisement multiplexing: the pre-request has been sent during the show -------: ".concat(String.valueOf(str)));
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.pFY(kfVarJK, axVar, 4, 1);
    }
}
