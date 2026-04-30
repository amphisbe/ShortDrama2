package com.bytedance.sdk.openadsdk.mediation.Rct.gq;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Ofk.Ofk;
import com.bytedance.sdk.openadsdk.api.PAGMPreloadRequestInfo;
import com.bytedance.sdk.openadsdk.api.PAGMUserInfoForSegment;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.mediation.Rct.LQ.jK;
import com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.Is;
import com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    private static volatile pFY gb;
    private List<String> Czi;
    private int cHk;
    private boolean gq;
    private int jK;
    private final Map<String, ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax>> pFY = new HashMap();
    private final Map<String, Boolean> ax = new ConcurrentHashMap();
    private int Ofk = 20;

    public class gb {
        private int Czi;
        private final int ax;
        private int cHk;
        private final int gq;
        private final List<PAGMPreloadRequestInfo> jK;
        private final Context pFY;

        public gb(Context context, List<PAGMPreloadRequestInfo> list, int i, int i2) {
            this.pFY = context;
            this.jK = list;
            this.ax = i;
            this.gq = i2;
            this.cHk = list.size();
            this.Czi = list.size();
        }

        public static /* synthetic */ int ax(gb gbVar) {
            int i = gbVar.Czi;
            gbVar.Czi = i - 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void gb() {
            PAGMPreloadRequestInfo pAGMPreloadRequestInfoRemove;
            for (int i = 0; i < this.ax; i++) {
                jK.gb(PAGMUserInfoForSegment.TAG, ": parallel request index:".concat(String.valueOf(i)));
                if (!this.jK.isEmpty() && (pAGMPreloadRequestInfoRemove = this.jK.remove(0)) != null) {
                    String str = pAGMPreloadRequestInfoRemove.getSlotIds().get(0);
                    Is isGb = pFY.this.gb(pAGMPreloadRequestInfoRemove.getPagRequest(), str);
                    if (isGb == null) {
                        jK.gb(PAGMUserInfoForSegment.TAG, "The GMAdSlotBase passed in by preload is empty, the slot: ".concat(String.valueOf(str)));
                    } else if (isGb.Is() == 1) {
                        jK.gb(PAGMUserInfoForSegment.TAG, "The PAGMPreloadRequestInfo passed in by preload is of Banner type, which does not support preloading of this type, slot: ".concat(String.valueOf(str)));
                    } else {
                        pFY.this.gb(5, new InterfaceC0315pFY() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.InterfaceC0315pFY
                            public void gb(String str2, boolean z) {
                                gb.pFY(gb.this);
                                if (!z) {
                                    gb.ax(gb.this);
                                }
                                jK.gb(PAGMUserInfoForSegment.TAG, "--==-- pendingLoadNum: " + gb.this.cHk);
                                if (gb.this.cHk <= 0) {
                                    jK.gb(PAGMUserInfoForSegment.TAG, "--==-- preloadCompleted");
                                }
                            }
                        }, isGb);
                    }
                }
            }
            if (this.jK.isEmpty()) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.gb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_load_preload") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.gb.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            gb.this.gb();
                        }
                    });
                }
            }, ((long) this.gq) * 1000);
        }

        public static /* synthetic */ int pFY(gb gbVar) {
            int i = gbVar.cHk;
            gbVar.cHk = i - 1;
            return i;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY$pFY, reason: collision with other inner class name */
    public interface InterfaceC0315pFY {
        void gb(String str, boolean z);
    }

    public int ax() {
        return this.jK;
    }

    public int gq() {
        return this.cHk;
    }

    public void pFY(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        final Is isGq = axVar.gq();
        if (isGq.pn() == 2 || !(isGq.Is() == 8 || isGq.Is() == 7 || isGq.Is() == 3)) {
            jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), " start pre request in show listen");
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.gq gqVarBPf = isGq.BPf();
        String str = "pagm_preload";
        if (gqVarBPf.QLD()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk(str) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.2
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(isGq, 1);
                }
            });
        } else {
            if (gqVarBPf.eo() != 2) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk(str) { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.3
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(2, (InterfaceC0315pFY) null, isGq);
                }
            });
        }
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

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar) {
        String strGb = gbVar.gb();
        if (TextUtils.isEmpty(strGb)) {
            return;
        }
        synchronized (this.pFY) {
            try {
                ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax> arrayList = this.pFY.get(strGb);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.pFY.put(strGb, arrayList);
                }
                com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax axVarCHk = gbVar.cHk();
                if (!arrayList.contains(axVarCHk)) {
                    arrayList.add(axVarCHk);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<String> pFY() {
        return this.Czi;
    }

    public com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax gb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.pFY) {
            try {
                ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax> arrayList = this.pFY.get(str);
                if (arrayList == null || arrayList.isEmpty()) {
                    return null;
                }
                Iterator<com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!it.next().Czi()) {
                        it.remove();
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return arrayList.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void gb(com.bytedance.sdk.openadsdk.mediation.Rct.Ofk.ax axVar) {
        final Is isGq = axVar.gq();
        if (isGq.pn() == 2 || !(isGq.Is() == 8 || isGq.Is() == 7)) {
            jK.gb(PAGMUserInfoForSegment.TAG, isGq.jK(), " start pre request in show api");
        } else {
            if (isGq.BPf().eo() != 3) {
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_preload") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.1
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(6, (InterfaceC0315pFY) null, isGq);
                }
            });
        }
    }

    public void gb(final Is is) {
        if (is.BPf().QLD()) {
            com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_preload") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.4
                @Override // java.lang.Runnable
                public void run() {
                    pFY.this.gb(is, 1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(Is is, final int i) {
        jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "startPreloadByGlobalCache preLoadNum: ", Integer.valueOf(i));
        if (i > 2 || !gq.gb().pFY(is)) {
            jK.gb(PAGMUserInfoForSegment.TAG, is.jK(), "don't need preload");
            return;
        }
        final String strJK = is.jK();
        Boolean bool = this.ax.get(strJK);
        if (bool != null && bool.booleanValue()) {
            jK.gb(PAGMUserInfoForSegment.TAG, strJK, " has started global cache preload, return");
            return;
        }
        this.ax.put(strJK, Boolean.TRUE);
        final Is isGb = is.gb(7);
        final com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb(com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gq.gb(is.Is()), isGb);
        gbVar.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.5
            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                pFY.this.ax.put(strJK, Boolean.FALSE);
                jK.gb(PAGMUserInfoForSegment.TAG, strJK, "global cache preload error");
                pFY.this.gb(isGb, i + 1);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
            public void gb() {
                boolean zGb = gq.gb().gb(isGb, gbVar);
                jK.gb(PAGMUserInfoForSegment.TAG, strJK, "global cache preload success , need continue preload: ", Boolean.valueOf(zGb));
                pFY.this.ax.put(strJK, Boolean.FALSE);
                if (zGb) {
                    pFY.this.gb(isGb, i + 1);
                }
            }
        });
    }

    public void gb(final Context context, final List<PAGMPreloadRequestInfo> list, final int i, final int i2) {
        com.bytedance.sdk.openadsdk.mediation.Rct.id.gb.jK(new Ofk("pagm_preload") { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.6
            @Override // java.lang.Runnable
            public void run() {
                List list2;
                if (pFY.this.gq || (list2 = list) == null || list2.isEmpty()) {
                    return;
                }
                pFY.this.gq = true;
                pFY.this.jK = i;
                pFY.this.cHk = i2;
                pFY.this.Czi = new ArrayList();
                for (PAGMPreloadRequestInfo pAGMPreloadRequestInfo : list) {
                    if (pAGMPreloadRequestInfo != null && pAGMPreloadRequestInfo.getSlotIds() != null) {
                        pFY.this.Czi.addAll(pAGMPreloadRequestInfo.getSlotIds());
                    }
                }
                int i3 = i;
                int i4 = (i3 <= 0 || i3 > 20) ? 2 : i3;
                int i5 = i2;
                int i6 = (i5 <= 0 || i5 > 10) ? 2 : i5;
                List listGb = pFY.this.gb((List<PAGMPreloadRequestInfo>) list);
                if (listGb.isEmpty()) {
                    return;
                }
                pFY.this.new gb(context, listGb, i4, i6).gb();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<PAGMPreloadRequestInfo> gb(List<PAGMPreloadRequestInfo> list) {
        ArrayList arrayList = new ArrayList();
        int i = this.Ofk;
        HashSet hashSet = new HashSet();
        for (PAGMPreloadRequestInfo pAGMPreloadRequestInfo : list) {
            if (arrayList.size() >= i) {
                break;
            }
            if (pAGMPreloadRequestInfo != null && pAGMPreloadRequestInfo.getSlotIds() != null) {
                for (String str : pAGMPreloadRequestInfo.getSlotIds()) {
                    if (arrayList.size() < i) {
                        if (!TextUtils.isEmpty(str) && !hashSet.contains(str)) {
                            hashSet.add(str);
                            ArrayList arrayList2 = new ArrayList(1);
                            arrayList2.add(str);
                            arrayList.add(new PAGMPreloadRequestInfo(pAGMPreloadRequestInfo.getPagRequest(), arrayList2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public void gb(int i) {
        this.Ofk = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Is gb(PAGRequest pAGRequest, String str) {
        if (pAGRequest instanceof PAGAppOpenRequest) {
            return new Is(pAGRequest, str, 3);
        }
        if (pAGRequest instanceof PAGRewardedRequest) {
            return new Is(pAGRequest, str, 7);
        }
        if (pAGRequest instanceof PAGInterstitialRequest) {
            return new Is(pAGRequest, str, 8);
        }
        if (pAGRequest instanceof PAGBannerRequest) {
            return new Is(pAGRequest, str, 1);
        }
        if (pAGRequest instanceof PAGNativeRequest) {
            return new Is(pAGRequest, str, 5);
        }
        return null;
    }

    public void gb(int i, final InterfaceC0315pFY interfaceC0315pFY, Is is) {
        final String strJK = is.jK();
        Boolean bool = this.ax.get(strJK);
        ArrayList<com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.ax> arrayList = this.pFY.get(strJK);
        boolean z = bool != null && bool.booleanValue();
        boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (!z && !z2) {
            this.ax.put(strJK, Boolean.TRUE);
            final com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb gbVar = new com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb(com.bytedance.sdk.openadsdk.mediation.Rct.LQ.gq.gb(is.Is()), is.gb(i));
            gbVar.gb(new gb.InterfaceC0306gb() { // from class: com.bytedance.sdk.openadsdk.mediation.Rct.gq.pFY.7
                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb(@NonNull com.bytedance.sdk.openadsdk.mediation.pFY.gb gbVar2) {
                    pFY.this.ax.put(strJK, Boolean.FALSE);
                    InterfaceC0315pFY interfaceC0315pFY2 = interfaceC0315pFY;
                    if (interfaceC0315pFY2 != null) {
                        interfaceC0315pFY2.gb(strJK, true);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.Rct.gb.ax.gb.InterfaceC0306gb
                public void gb() {
                    pFY.this.gb(gbVar);
                    pFY.this.ax.put(strJK, Boolean.FALSE);
                    InterfaceC0315pFY interfaceC0315pFY2 = interfaceC0315pFY;
                    if (interfaceC0315pFY2 != null) {
                        interfaceC0315pFY2.gb(strJK, true);
                    }
                }
            });
        } else {
            jK.gb(PAGMUserInfoForSegment.TAG, strJK, " has started preload, return");
            if (interfaceC0315pFY != null) {
                interfaceC0315pFY.gb(strJK, false);
            }
        }
    }
}
