package com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.gq.Ofk.kf;
import com.bytedance.sdk.openadsdk.mediation.pFY.gq.cHk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class pFY extends com.bytedance.sdk.openadsdk.mediation.gq.gq.gb {
    private static volatile pFY gb;
    private int Db;
    private List<String> Is;
    private int Rct;
    private final Map<String, Integer> pFY = new HashMap();
    private final Map<String, Long> ax = new HashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.pFY.ax> gq = new HashMap();
    private final Map<String, Map<String, List<jK>>> jK = new HashMap();
    private final Map<String, Map<String, com.bytedance.sdk.openadsdk.mediation.pFY.gb>> cHk = new HashMap();
    private final Map<String, Boolean> Czi = new HashMap();
    private final Map<String, com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax> Ofk = new HashMap();
    private boolean id = false;
    private int LQ = 20;

    public interface ax {
        void gb(String str, boolean z);
    }

    public class gb {
        private int Czi;
        private int Ofk;
        private final int ax;
        private final InterfaceC0344pFY cHk;
        private final int gq;
        private final List<cHk> jK;
        private final Context pFY;

        public gb(Context context, List<cHk> list, int i, int i2, InterfaceC0344pFY interfaceC0344pFY) {
            this.pFY = context;
            this.jK = list;
            this.ax = i;
            this.gq = i2;
            this.cHk = interfaceC0344pFY;
            this.Czi = list.size();
            this.Ofk = list.size();
        }

        public static /* synthetic */ int ax(gb gbVar) {
            int i = gbVar.Ofk;
            gbVar.Ofk = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb() {
            cHk chkRemove;
            for (int i = 0; i < this.ax; i++) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, ": parallel request index:".concat(String.valueOf(i)));
                if (this.jK.size() > 0 && (chkRemove = this.jK.remove(0)) != null) {
                    com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.pFY.gq.gb.gb.gb(chkRemove.gb());
                    String str = chkRemove.pFY().get(0);
                    if (axVarGb == null) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is empty, the slot: ".concat(String.valueOf(str)));
                    } else if (axVarGb.ixo() == 1) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Banner type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                    } else if (axVarGb.ixo() == 2) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Interstitial type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                    } else if (axVarGb.ixo() == 9) {
                        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is of Draw type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                    } else {
                        pFY.this.gb(str, axVarGb);
                        pFY.this.gb(this.pFY, str, 5, 0, new ax() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.ax
                            public void gb(String str2, boolean z) {
                                gb.pFY(gb.this);
                                if (!z) {
                                    gb.ax(gb.this);
                                }
                                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "--==-- pendingLoadNum: " + gb.this.Czi);
                                if (gb.this.Czi > 0 || gb.this.cHk == null) {
                                    return;
                                }
                                gb.this.cHk.gb(gb.this.Ofk <= 0);
                            }
                        });
                    }
                }
            }
            if (this.jK.size() > 0) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.gb.2
                    @Override // java.lang.Runnable
                    public void run() {
                        gb.this.gb();
                    }
                }, ((long) this.gq) * 1000);
            }
        }

        public static /* synthetic */ int pFY(gb gbVar) {
            int i = gbVar.Czi;
            gbVar.Czi = i - 1;
            return i;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY$pFY, reason: collision with other inner class name */
    public interface InterfaceC0344pFY {
        void gb(boolean z);
    }

    public List<jK> gq(String str) {
        ArrayList arrayList = new ArrayList();
        Map<String, List<jK>> map = this.jK.get(str);
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                List<jK> list = map.get(it.next());
                if (list != null && list.size() > 0) {
                    arrayList.addAll(list);
                }
            }
        }
        if (map != null) {
            map.clear();
        }
        Map<String, com.bytedance.sdk.openadsdk.mediation.pFY.gb> map2 = this.cHk.get(str);
        if (map2 != null) {
            map2.clear();
        }
        return arrayList;
    }

    public com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax ax(String str) {
        return this.Ofk.get(str);
    }

    public Map<String, List<jK>> jK(String str) {
        return this.jK.get(str);
    }

    private pFY() {
    }

    public void ax(final Context context, final String str, final int i) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.3
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.gb(context, str, 6, i, (ax) null);
            }
        });
    }

    public int ax() {
        return this.Rct;
    }

    public int pFY(String str, int i) {
        Integer num;
        if (i == 2 || (num = this.pFY.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static pFY gb() {
        if (gb == null) {
            synchronized (pFY.class) {
                try {
                    if (gb == null) {
                        gb = new pFY();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    public com.bytedance.sdk.openadsdk.mediation.pFY.ax pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.gq.get(str);
    }

    private void pFY(String str, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        Map<String, List<jK>> map = this.jK.get(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                List<jK> list = map.get(str2);
                if (list != null && list.size() > 0 && list.get(0) != null) {
                    jK jKVar = list.get(0);
                    if (gb(jKVar, jKVar.ax(), axVar, "polymerization pre -campaign") != -1) {
                        map.put(str2, null);
                    }
                }
            }
        }
    }

    public int gq() {
        return this.Db;
    }

    public void gb(String str, int i) {
        this.pFY.put(str, Integer.valueOf(i));
    }

    public void gb(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ax.put(str, Long.valueOf(j));
    }

    public Long gb(String str) {
        return this.ax.get(str);
    }

    public void pFY(final Context context, final String str, final int i) {
        if (gb().pFY(str, i) == 3) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.2
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.gb(context, str, 4, i, (ax) null);
            }
        });
    }

    public void gb(String str, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar) {
        if (axVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.gq.put(str, axVar);
    }

    public List<String> pFY() {
        return this.Is;
    }

    public void gb(String str, String str2, long j, com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar) {
        if (gb(str) == null || gb(str).longValue() == j) {
            Map<String, com.bytedance.sdk.openadsdk.mediation.pFY.gb> map = this.cHk.get(str);
            if (map == null) {
                map = new HashMap<>();
                this.cHk.put(str, map);
            }
            map.put(str2, gbVar);
        }
    }

    public void gb(String str, jK jKVar) {
        if (gb(str) == null || gb(str).longValue() == jKVar.gb()) {
            Map<String, List<jK>> map = this.jK.get(str);
            String strLw = jKVar.gb.lw();
            if (map == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jKVar);
                HashMap map2 = new HashMap();
                map2.put(strLw, arrayList);
                this.jK.put(str, map2);
                return;
            }
            List<jK> list = map.get(strLw);
            if (list == null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(jKVar);
                map.put(strLw, arrayList2);
                return;
            }
            list.add(jKVar);
        }
    }

    public boolean gb(String str, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, String str2) {
        this.Czi.put(str, Boolean.FALSE);
        com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax axVar2 = this.Ofk.get(str);
        boolean z = false;
        if (axVar2 != null) {
            List<kf> listCp = axVar2.Cp();
            if (com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.pFY()) {
                for (kf kfVar : listCp) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "waterfall: " + kfVar.pn() + ", loadSort: " + kfVar.ED() + ", showSort: " + kfVar.bwT() + ", eCpm: " + kfVar.eo());
                }
            }
            String strGb = gb(listCp, str, axVar, axVar2);
            pFY(str, axVar);
            Map<String, List<jK>> map = this.jK.get(str);
            if (map != null && axVar2.o_() == 2) {
                int i = 0;
                while (true) {
                    if (i >= listCp.size()) {
                        break;
                    }
                    List<jK> list = map.get(listCp.get(i).YM());
                    if (list != null && list.size() > 0) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
            if (strGb != null) {
                if (z) {
                    com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(this.gq.get(str), strGb, str2);
                    return z;
                }
                axVar.Ofk(3);
                com.bytedance.sdk.openadsdk.mediation.Ofk.cHk.gb(axVar, strGb, str2);
            }
        }
        return z;
    }

    private String gb(List<kf> list, String str, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax axVar2) {
        List<jK> list2;
        if (list.size() <= 0) {
            return null;
        }
        Map<String, List<jK>> map = this.jK.get(str);
        if (map != null && (list2 = map.get(list.get(0).YM())) != null && list2.size() > 0 && list2.get(0) != null) {
            jK jKVar = list2.get(0);
            if (gb(jKVar, jKVar.ax(), axVar, "Juggaining Pre -request") == -1) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "-==-Hit the best ads:" + jKVar.gb.BPf() + ", loadSort: " + jKVar.gb.td() + ", showSort: " + jKVar.gb.we());
                return null;
            }
        }
        List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb> listGb = gb(list, str, map, axVar, axVar2);
        if (listGb.size() > 0) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < listGb.size(); i++) {
                sb.append(listGb.get(i).gb());
                if (i == listGb.size() - 1) {
                    sb.append("]");
                } else {
                    sb.append(",");
                }
            }
            try {
                String string = new JSONArray(sb.toString()).toString();
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "adCannotUseInfo: " + string);
                return string;
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "adCannotUseInfo json err: " + e.getMessage());
            }
        }
        return null;
    }

    private List<com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb> gb(List<kf> list, String str, Map<String, List<jK>> map, com.bytedance.sdk.openadsdk.mediation.pFY.ax axVar, com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.ax axVar2) {
        com.bytedance.sdk.openadsdk.mediation.ax.ax axVar3;
        List<jK> list2;
        ArrayList arrayList = new ArrayList();
        int iAx = (axVar2.o_() == 2 && (axVar2 instanceof gq)) ? ((gq) axVar2).ax() : 0;
        for (int i = 0; i < list.size() && i < iAx; i++) {
            String strYM = list.get(i).YM();
            com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.gb();
            gbVar.pFY(strYM);
            gbVar.jK(list.get(i).bwT());
            gbVar.gq(list.get(i).ED());
            jK jKVar = (map == null || (list2 = map.get(strYM)) == null || list2.size() <= 0) ? null : list2.get(0);
            if (jKVar != null && (axVar3 = jKVar.gb) != null) {
                gbVar.gb(axVar3.kf() ? 1 : 0);
                int iGb = gb(jKVar, this.gq.get(str), axVar, "precaching");
                if (iGb != -1) {
                    gbVar.pFY(iGb);
                    arrayList.add(gbVar);
                }
            } else {
                Map<String, com.bytedance.sdk.openadsdk.mediation.pFY.gb> map2 = this.cHk.get(str);
                com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2 = map2 != null ? map2.get(strYM) : null;
                if (gbVar2 != null) {
                    gbVar.pFY(3);
                    gbVar.ax(gbVar2.ax);
                    gbVar.gb(gbVar2.gq);
                } else {
                    gbVar.pFY(4);
                }
                arrayList.add(gbVar);
            }
        }
        return arrayList;
    }

    public void gb(final Context context, final String str, final int i) {
        if (gb().pFY(str, i) == 3) {
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.1
            @Override // java.lang.Runnable
            public void run() {
                pFY.this.gb(context, str, 2, i, (ax) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Context context, String str, int i, int i2, ax axVar) {
        int iPFY = pFY(str, i2);
        if (iPFY != 2 && iPFY != 3 && i != 5) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "-==-Configure the pre-loading cache, reQ_type:" + iPFY);
            if (axVar != null) {
                axVar.gb(str, false);
                return;
            }
            return;
        }
        if (this.Czi.get(str) != null && this.Czi.get(str).booleanValue()) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "-==-has initiated pre-custard, not yet used, this time will not be initiated");
            if (axVar != null) {
                axVar.gb(str, true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.pFY.ax axVarGb = com.bytedance.sdk.openadsdk.mediation.gq.Ofk.pFY.gb(this.gq.get(str));
        if (axVarGb == null) {
            com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "--==-- pre-cache cancellation, adslot is null, rit: " + str);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.gb.ax.ax.gb(str) + "-==-Pre-deposit start request, reQ_type:" + iPFY);
        gq gqVar = new gq(context, str);
        this.Ofk.put(str, gqVar);
        this.Czi.put(str, Boolean.TRUE);
        axVarGb.Ofk(i);
        gqVar.gb(axVarGb, axVar);
    }

    public void gb(int i) {
        this.LQ = i;
    }

    public void gb(final Context context, final List<cHk> list, final int i, final int i2) {
        com.bytedance.sdk.openadsdk.mediation.gb.ax.gq.gb(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.4
            @Override // java.lang.Runnable
            public void run() {
                if (pFY.this.id) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "Note: pre -load Preload can only call once");
                    return;
                }
                if (context == null) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "pre -loaded the Activity passed in Preload cannot be null");
                    return;
                }
                List list2 = list;
                if (list2 == null || list2.size() <= 0) {
                    com.bytedance.sdk.openadsdk.mediation.gb.ax.gb.gb(PAGMUserInfoForSegment.TAG, "RequestInfos pre -loaded in Preloadinfos cannot be null or size 0");
                    return;
                }
                pFY.this.id = true;
                pFY.this.Rct = i;
                pFY.this.Db = i2;
                pFY.this.Is = new ArrayList();
                for (cHk chk : list) {
                    if (chk != null && chk.pFY() != null) {
                        pFY.this.Is.addAll(chk.pFY());
                    }
                }
                int i3 = i;
                int i4 = (i3 <= 0 || i3 > 20) ? 2 : i3;
                int i5 = i2;
                int i6 = (i5 <= 0 || i5 > 10) ? 2 : i5;
                List listGb = pFY.this.gb((List<cHk>) list);
                if (listGb.size() > 0) {
                    pFY.this.new gb(context, listGb, i4, i6, new InterfaceC0344pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.4.1
                        @Override // com.bytedance.sdk.openadsdk.mediation.gq.gq.pFY.pFY.InterfaceC0344pFY
                        public void gb(boolean z) {
                            if (z) {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.mediation.gq.Is.pFY.gb().gb(pFY.this.jK);
                        }
                    }).gb();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<cHk> gb(List<cHk> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.LQ;
        HashSet hashSet = new HashSet();
        for (cHk chk : list) {
            if (arrayList.size() >= i) {
                break;
            }
            if (chk != null && chk.pFY() != null) {
                for (String str : chk.pFY()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new cHk(chk.gb(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
