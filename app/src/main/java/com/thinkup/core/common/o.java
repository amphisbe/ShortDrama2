package com.thinkup.core.common;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationBidManager;
import com.thinkup.core.api.TUAdInfo;
import com.thinkup.core.api.TUBaseAdAdapter;
import com.thinkup.core.common.on.o0mm;
import com.thinkup.core.common.on.o0mn;
import com.thinkup.core.common.on.o0mo;
import com.thinkup.core.common.on.o0o0;
import com.thinkup.core.common.on.on0;
import com.thinkup.core.common.on.ono;
import com.thinkup.core.common.ooo.m0m;
import com.thinkup.core.common.ooo.m0n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class o {
    private static volatile o o;
    private final String m = getClass().getSimpleName();
    private ConcurrentHashMap<String, List<com.thinkup.core.common.on.o>> n = new ConcurrentHashMap<>(2);
    private ConcurrentHashMap<String, o0mn> o0 = new ConcurrentHashMap<>(2);

    public static o o() {
        if (o == null) {
            synchronized (o.class) {
                try {
                    if (o == null) {
                        o = new o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public final void m(String str) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> list = this.n.get(str);
                if (list != null) {
                    Collections.sort(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(String str) {
        o(str, -1, true, 2);
    }

    private o() {
    }

    public final void m(com.thinkup.core.common.on.o oVar) {
        if (oVar == null) {
            return;
        }
        String strOomn = oVar.mo().oomn();
        synchronized (ooo.o().o(strOomn)) {
            try {
                List<com.thinkup.core.common.on.o> list = this.n.get(strOomn);
                if (list != null) {
                    list.remove(oVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static com.thinkup.core.common.on.o o(TUBaseAdAdapter tUBaseAdAdapter, long j) {
        com.thinkup.core.common.on.o oVar = new com.thinkup.core.common.on.o();
        oVar.o(tUBaseAdAdapter);
        oVar.n(System.currentTimeMillis());
        oVar.m(j);
        oVar.o(tUBaseAdAdapter.getUnitGroupInfo().mm0());
        return oVar;
    }

    private static boolean o(String str, int i, TUBaseAdAdapter tUBaseAdAdapter) {
        List<com.thinkup.core.common.on.o> listO;
        int size;
        if (i == -1 || (listO = o().o(str)) == null || listO.isEmpty() || (size = listO.size()) < i) {
            return true;
        }
        if (com.thinkup.core.common.ooo.mn.o(tUBaseAdAdapter.getUnitGroupInfo(), listO.get(size - 1).nn()) != -1) {
            return false;
        }
        int i2 = i - 2;
        Math.max(i2, -1);
        o().o(str, Math.max(i2, -1), false, 11);
        return true;
    }

    private static void m(String str, o0mm o0mmVar) {
        if (o0mmVar == null) {
            return;
        }
        o0mmVar.m0o();
        o0mmVar.om0();
        o0mmVar.nm();
        int iOm0 = o0mmVar.om0();
        if (iOm0 != 3) {
            if (iOm0 == 4) {
                com.thinkup.core.basead.m.o();
                Context contextOn = com.thinkup.core.common.n.o0n.m().on();
                com.thinkup.core.basead.m.o();
                com.thinkup.core.basead.m.o(contextOn, com.thinkup.core.basead.m.o(str, o0mmVar.m0o(), o0mmVar.nm()));
                return;
            }
            if (iOm0 != 7) {
                return;
            }
        }
        on0 on0VarN0n = o0mmVar.n0n();
        com.thinkup.core.common.o.n.o().o(str, o0mmVar.m0o());
        if (on0VarN0n == null || TextUtils.isEmpty(on0VarN0n.token)) {
            return;
        }
        com.thinkup.core.common.o.o.o().o(com.thinkup.core.common.n.o0n.m().on(), on0VarN0n.token);
    }

    private List<com.thinkup.core.common.on.o> o(String str, TUBaseAdAdapter tUBaseAdAdapter, List<? extends BaseAd> list, long j) {
        o0mm unitGroupInfo = tUBaseAdAdapter.getUnitGroupInfo();
        com.thinkup.core.common.on.n0 trackingInfo = tUBaseAdAdapter.getTrackingInfo();
        String strO = o(str, tUBaseAdAdapter.getUnitGroupInfo().m0o());
        o0mn o0mnVar = this.o0.get(strO);
        if (o0mnVar == null) {
            o0mnVar = new o0mn(str, unitGroupInfo.m0o());
            this.o0.put(strO, o0mnVar);
        }
        o0mnVar.o(unitGroupInfo.oo0n());
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (BaseAd baseAd : list) {
                baseAd.setTrackingInfo(tUBaseAdAdapter.getTrackingInfo().nmm());
                com.thinkup.core.common.on.o oVarO = o(tUBaseAdAdapter, j);
                oVarO.o(baseAd);
                arrayList.add(oVarO);
            }
            o0mnVar.o(trackingInfo.oon0(), new o0o0(trackingInfo.oon0(), arrayList));
        } else {
            arrayList.add(o(tUBaseAdAdapter, j));
            o0mnVar.o(trackingInfo.oon0(), new o0o0(trackingInfo.oon0(), arrayList));
        }
        if (arrayList.size() == 0) {
            return arrayList;
        }
        o(str, arrayList);
        return arrayList;
    }

    private void o(String str, List<com.thinkup.core.common.on.o> list) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> listSynchronizedList = this.n.get(str);
                if (listSynchronizedList == null) {
                    listSynchronizedList = Collections.synchronizedList(new ArrayList());
                    this.n.put(str, listSynchronizedList);
                }
                if (listSynchronizedList.size() == 0) {
                    listSynchronizedList.addAll(list);
                } else {
                    int i = 0;
                    o0mm unitGroupInfo = list.get(0).oo().getUnitGroupInfo();
                    while (true) {
                        if (i < listSynchronizedList.size()) {
                            o0mm unitGroupInfo2 = listSynchronizedList.get(i).oo().getUnitGroupInfo();
                            int iM = com.thinkup.core.common.ooo.mn.m(unitGroupInfo, unitGroupInfo2);
                            if (iM < 0) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            }
                            if (iM == 0 && unitGroupInfo.oo0o() < unitGroupInfo2.oo0o()) {
                                listSynchronizedList.addAll(i, list);
                                break;
                            } else {
                                if (i == listSynchronizedList.size() - 1) {
                                    listSynchronizedList.addAll(list);
                                    break;
                                }
                                i++;
                            }
                        } else {
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<com.thinkup.core.common.on.o> o(String str) {
        List<com.thinkup.core.common.on.o> list = this.n.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        Object objO = ooo.o().o(str);
        ArrayList arrayList = new ArrayList();
        synchronized (objO) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final com.thinkup.core.common.on.o o(Context context, String str) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> listO = o(context, str, false, false, false, (ono) null);
            if (listO == null || listO.size() <= 0) {
                return null;
            }
            return listO.get(0);
        }
    }

    public final com.thinkup.core.common.on.o o(Context context, String str, boolean z, boolean z2, ono onoVar) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> listO = o(context, str, z, z2, false, onoVar);
            if (listO == null || listO.size() <= 0) {
                return null;
            }
            return listO.get(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x030d A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034e A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0360 A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04f1 A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06ec A[Catch: all -> 0x0714, TRY_LEAVE, TryCatch #10 {all -> 0x0714, blocks: (B:273:0x06a9, B:275:0x06b1, B:277:0x06b5, B:279:0x06be, B:283:0x06ec, B:280:0x06de), top: B:341:0x06a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0701 A[PHI: r10 r11 r18 r31 r48
  0x0701: PHI (r10v8 java.util.Map<java.lang.String, java.lang.Object>) = (r10v10 java.util.Map<java.lang.String, java.lang.Object>), (r10v13 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:321:0x0701, B:249:0x0616] A[DONT_GENERATE, DONT_INLINE]
  0x0701: PHI (r11v5 java.lang.String) = (r11v7 java.lang.String), (r11v10 java.lang.String) binds: [B:321:0x0701, B:249:0x0616] A[DONT_GENERATE, DONT_INLINE]
  0x0701: PHI (r18v5 com.thinkup.core.common.on.m) = (r18v7 com.thinkup.core.common.on.m), (r18v1 com.thinkup.core.common.on.m) binds: [B:321:0x0701, B:249:0x0616] A[DONT_GENERATE, DONT_INLINE]
  0x0701: PHI (r31v10 com.thinkup.core.oo.n0) = (r31v12 com.thinkup.core.oo.n0), (r31v15 com.thinkup.core.oo.n0) binds: [B:321:0x0701, B:249:0x0616] A[DONT_GENERATE, DONT_INLINE]
  0x0701: PHI (r48v8 com.thinkup.core.common.om) = (r48v10 com.thinkup.core.common.om), (r48v13 com.thinkup.core.common.om) binds: [B:321:0x0701, B:249:0x0616] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01be A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dd A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02b4 A[Catch: all -> 0x0022, TryCatch #3 {all -> 0x0022, all -> 0x03c0, blocks: (B:7:0x001b, B:12:0x0029, B:15:0x0034, B:17:0x003b, B:19:0x004d, B:21:0x004f, B:23:0x0076, B:25:0x007c, B:26:0x0089, B:28:0x008f, B:30:0x0097, B:121:0x0376, B:31:0x00a4, B:35:0x00c5, B:37:0x00ce, B:38:0x00e3, B:42:0x00f6, B:44:0x0101, B:46:0x0116, B:48:0x011c, B:50:0x012a, B:54:0x0142, B:56:0x0148, B:58:0x0156, B:60:0x016a, B:62:0x0174, B:64:0x017f, B:66:0x0185, B:68:0x018b, B:70:0x0199, B:71:0x01ab, B:73:0x01be, B:75:0x01d0, B:77:0x01d4, B:79:0x01dd, B:81:0x01ff, B:85:0x020d, B:87:0x025d, B:90:0x0287, B:92:0x029d, B:94:0x02b0, B:97:0x02bb, B:99:0x02c1, B:101:0x02cb, B:102:0x02ea, B:95:0x02b4, B:104:0x02ec, B:107:0x030d, B:109:0x0336, B:111:0x033f, B:113:0x0345, B:114:0x0348, B:116:0x034e, B:117:0x0359, B:119:0x0360, B:120:0x036f, B:122:0x038a, B:136:0x03c5, B:140:0x03de, B:148:0x0410, B:150:0x0418, B:143:0x03f1, B:145:0x03f9, B:151:0x041b, B:154:0x0420, B:156:0x0433, B:158:0x0438, B:159:0x0465, B:163:0x0476, B:170:0x048a, B:172:0x04a8, B:174:0x04ae, B:177:0x04b7, B:180:0x04bf, B:182:0x04cd, B:183:0x04d1, B:185:0x04d7, B:187:0x04e3, B:192:0x04f1, B:194:0x04f9, B:202:0x052f, B:204:0x0535, B:299:0x0719, B:301:0x0720, B:305:0x074d, B:311:0x0775, B:312:0x0783, B:287:0x06fc, B:196:0x050e, B:198:0x0516, B:166:0x047f, B:125:0x039e, B:127:0x03a4, B:129:0x03b4, B:131:0x03bc), top: B:329:0x001b, outer: #5 }] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.thinkup.core.api.BaseAd, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.thinkup.core.common.on.o> o(android.content.Context r44, java.lang.String r45, boolean r46, boolean r47, boolean r48, com.thinkup.core.common.on.ono r49) {
        /*
            Method dump skipped, instruction units count: 1950
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o.o(android.content.Context, java.lang.String, boolean, boolean, boolean, com.thinkup.core.common.on.ono):java.util.List");
    }

    private static boolean o(JSONArray jSONArray, TUAdInfo tUAdInfo, com.thinkup.core.common.on.o oVar) {
        if (tUAdInfo != null && (tUAdInfo instanceof com.thinkup.core.common.n.mn)) {
            if (!o((com.thinkup.core.common.n.mn) tUAdInfo, oVar)) {
                o(jSONArray, -1, oVar.mo().mon(), oVar.mo().n0n(), "", false, 7);
                oVar.toString();
                return false;
            }
            oVar.mo().o0o0();
            oVar.toString();
        }
        return true;
    }

    private static boolean o(com.thinkup.core.common.on.o oVar, JSONArray jSONArray, List<String> list, List<String> list2, com.thinkup.core.common.on.o oVar2, TUAdInfo tUAdInfo) {
        com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        if (!com.thinkup.core.common.ooo.nn.o(list, "66")) {
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 5);
            return false;
        }
        if (com.thinkup.core.common.ooo.nn.m(list2, "66")) {
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 6);
            return false;
        }
        if (oVar2 != null) {
            if (TextUtils.equals(oVar2.mo().oon0(), n0VarMo.oon0()) && TextUtils.equals(oVar2.mo().mon(), n0VarMo.mon())) {
                n0VarMo.o0o0();
                oVar.toString();
                return true;
            }
            o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 7);
            oVar.toString();
            oVar2.toString();
            return false;
        }
        if (oVar2 != null || tUAdInfo == null || !(tUAdInfo instanceof com.thinkup.core.common.n.mn)) {
            return true;
        }
        if (o((com.thinkup.core.common.n.mn) tUAdInfo, oVar)) {
            n0VarMo.o0o0();
            tUAdInfo.toString();
            return true;
        }
        o(jSONArray, -1, n0VarMo.mon(), n0VarMo.n0n(), "", false, 7);
        oVar.toString();
        tUAdInfo.toString();
        return false;
    }

    private static boolean o(com.thinkup.core.common.n.mn mnVar, com.thinkup.core.common.on.o oVar) {
        if (mnVar != null && oVar != null) {
            String requestId = mnVar.getRequestId();
            String adsourceId = mnVar.getAdsourceId();
            com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
            if (TextUtils.equals(requestId, n0VarMo.oon0()) && TextUtils.equals(adsourceId, n0VarMo.mon())) {
                return true;
            }
        }
        return false;
    }

    private static void o(TUBaseAdAdapter tUBaseAdAdapter, String str, String str2, com.thinkup.core.oo.n0 n0Var, o0mm o0mmVar, Map<String, Object> map, ono onoVar) {
        Map<String, Object> mapM = ooo.o().m(str2);
        int[] iArr = {0};
        if (mapM.containsKey(o0mo.n0o)) {
            try {
                iArr[0] = ((Integer) mapM.get(o0mo.n0o)).intValue();
            } catch (Throwable unused) {
            }
        }
        com.thinkup.core.common.on.n0 n0VarO = m0m.o(str, str2, n0Var, 0, iArr[0], map, null, 0, onoVar != null ? onoVar.o0() : null);
        m0m.o(n0VarO, o0mmVar, 0, true);
        m0m.o(tUBaseAdAdapter, n0VarO, o0mmVar);
        n0VarO.oo0 = 3;
        n0VarO.no(m0n.o(o0mmVar, (TUBaseAdAdapter) null));
        tUBaseAdAdapter.setRefresh(false);
    }

    private static void o(JSONArray jSONArray, int i, String str, int i2, String str2, boolean z, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("priority", i);
            jSONObject.put("unit_id", str);
            jSONObject.put("nw_firm_id", i2);
            jSONObject.put("nw_ver", str2);
            jSONObject.put("result", z ? 1 : 0);
            if (i3 != -1) {
                jSONObject.put("reason", i3);
            }
        } catch (Throwable th) {
            o("checkCache failed in addCheckObjectInfo.", th);
        }
        jSONArray.put(jSONObject);
    }

    public final void o(com.thinkup.core.common.on.o oVar) {
        if (oVar == null) {
            return;
        }
        com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        m(n0VarMo.oomn(), oVar.oo().getUnitGroupInfo());
        o0mn o0mnVar = this.o0.get(o(n0VarMo.oomn(), n0VarMo.mon()));
        if (o0mnVar == null) {
            return;
        }
        o0mnVar.o(oVar);
    }

    public final void o(String str, o0mm o0mmVar, String str2) {
        synchronized (ooo.o().o(str)) {
            List<com.thinkup.core.common.on.o> list = this.n.get(str);
            if (list != null) {
                for (com.thinkup.core.common.on.o oVar : list) {
                    if (TextUtils.equals(oVar.mo().mon(), o0mmVar.m0o()) && TextUtils.equals(oVar.mo().oon0(), str2)) {
                        o(oVar);
                        m(oVar);
                        oVar.no();
                        return;
                    }
                }
            }
        }
    }

    private void o(String str, int i) {
        o(str, i, true, 7);
    }

    public final void o(String str, List<TUAdInfo> list, boolean z, int i) {
        if (TextUtils.isEmpty(str) || list == null || list.size() == 0) {
            return;
        }
        list.toString();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String sharedPlacementId = null;
        for (TUAdInfo tUAdInfo : list) {
            if (tUAdInfo != null) {
                if (tUAdInfo.getPlacementType() == 2) {
                    if (sharedPlacementId == null) {
                        sharedPlacementId = tUAdInfo.getSharedPlacementId();
                    }
                    if (z) {
                        arrayList.add(tUAdInfo);
                    }
                } else {
                    arrayList2.add(tUAdInfo);
                }
            }
        }
        if (arrayList2.size() > 0) {
            o(str, arrayList2, i);
        }
        if (arrayList.size() > 0) {
            o(sharedPlacementId, arrayList, i);
        }
    }

    private void o(String str, List<TUAdInfo> list, int i) {
        synchronized (ooo.o().o(str)) {
            try {
                List<com.thinkup.core.common.on.o> list2 = this.n.get(str);
                if (list2 == null) {
                    return;
                }
                com.thinkup.core.common.on.n0 n0Var = null;
                for (int size = list.size() - 1; size >= 0; size--) {
                    TUAdInfo tUAdInfo = list.get(size);
                    if (tUAdInfo instanceof com.thinkup.core.common.n.mn) {
                        com.thinkup.core.common.n.mn mnVar = (com.thinkup.core.common.n.mn) tUAdInfo;
                        String requestId = mnVar.getRequestId();
                        String adsourceId = mnVar.getAdsourceId();
                        if (!TextUtils.isEmpty(requestId) && !TextUtils.isEmpty(adsourceId)) {
                            int size2 = list2.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    com.thinkup.core.common.on.o oVar = list2.get(size2);
                                    com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
                                    if (n0Var == null) {
                                        n0Var = n0VarMo;
                                    }
                                    if (TextUtils.equals(adsourceId, n0VarMo.mon()) && TextUtils.equals(requestId, n0VarMo.oon0())) {
                                        oVar.toString();
                                        list2.remove(size2);
                                        com.thinkup.core.n.o0.n.o(oVar, i);
                                        o(oVar);
                                        oVar.no();
                                        break;
                                    }
                                    size2--;
                                }
                            }
                        }
                    }
                }
                com.thinkup.core.common.oo0.oo.o(n0Var, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o(final Context context, final com.thinkup.core.common.on.o oVar) {
        final TUBaseAdAdapter tUBaseAdAdapterOo = oVar.oo();
        final com.thinkup.core.common.on.n0 n0VarMo = oVar.mo();
        o0mm unitGroupInfo = tUBaseAdAdapterOo != null ? tUBaseAdAdapterOo.getUnitGroupInfo() : null;
        if (n0VarMo != null) {
            String strOomn = n0VarMo.oomn();
            String strOon0 = n0VarMo.oon0();
            om omVarO = ooo.o().o(strOomn, n0VarMo.oono());
            if (omVarO != null) {
                omVarO.o(strOon0, unitGroupInfo != null ? com.thinkup.core.common.ooo.nn.o(unitGroupInfo) : 0.0d, unitGroupInfo);
            } else {
                com.thinkup.core.common.oo0.oo.m("AdManage is null--Show", "Id:" + strOomn + "--format:" + n0VarMo.oono() + "--adsource:" + n0VarMo.mon(), com.thinkup.core.common.n.o0n.m().o0m());
            }
            ooo.o().o(strOomn, strOon0, o(strOomn));
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.core.common.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    com.thinkup.core.m.o.o(context);
                    com.thinkup.core.common.on.n0 n0Var = n0VarMo;
                    com.thinkup.core.m.o.o(n0Var, n0Var.oono(), n0VarMo.oomn(), n0VarMo.mon());
                    com.thinkup.core.m.o0.o();
                    n0VarMo.oomn();
                    com.thinkup.core.m.o0.o();
                    n0VarMo.oomn();
                    n0VarMo.mon();
                    o.this.o(oVar);
                    o.this.m(oVar);
                    MediationBidManager mediationBidManagerM = com.thinkup.core.n.n.o().m();
                    if (mediationBidManagerM != null) {
                        mediationBidManagerM.notifyWinnerDisplay(n0VarMo.oomn(), tUBaseAdAdapterOo.getUnitGroupInfo());
                    }
                }
            }, 2);
        }
    }

    public final o0mn o(String str, o0mm o0mmVar) {
        return this.o0.get(o(str, o0mmVar.m0o()));
    }

    private static String o(String str, String str2) {
        return str + str2;
    }

    private static void o(String str, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        sb.append(th.getMessage());
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString() + IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        com.thinkup.core.common.oo0.oo.m(str, sb.toString(), com.thinkup.core.common.n.o0n.m().o0m());
    }

    public final void o(String str, int i, boolean z, int i2) {
        List<TUAdInfo> listO;
        if (TextUtils.isEmpty(str) || com.thinkup.core.common.n.o0n.m().on() == null) {
            return;
        }
        com.thinkup.core.oo.n0 n0VarO = com.thinkup.core.oo.nm.o(com.thinkup.core.common.n.o0n.m().on()).o(str);
        String strValueOf = n0VarO != null ? String.valueOf(n0VarO.o00n()) : null;
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        synchronized (ooo.o().o(str)) {
            try {
                if (this.n.get(str) == null) {
                    return;
                }
                om omVarO = om.o(com.thinkup.core.common.n.o0n.m().on(), str, strValueOf);
                if (omVarO != null) {
                    if (z) {
                        listO = omVarO.o(com.thinkup.core.common.n.o0n.m().on());
                    } else {
                        listO = omVarO.o(com.thinkup.core.common.n.o0n.m().on(), (ono) null);
                    }
                    if (listO != null && listO.size() != 0) {
                        if (i >= listO.size() - 1) {
                            return;
                        }
                        List<TUAdInfo> arrayList = new ArrayList<>();
                        if (i >= 0) {
                            while (true) {
                                i++;
                                if (i >= listO.size()) {
                                    break;
                                } else {
                                    arrayList.add(listO.get(i));
                                }
                            }
                        } else {
                            arrayList.addAll(listO);
                        }
                        o(str, arrayList, z, i2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<com.thinkup.core.common.on.o> o(String str, TUBaseAdAdapter tUBaseAdAdapter, List<? extends BaseAd> list, long j, int i) {
        List<com.thinkup.core.common.on.o> listO;
        int size;
        if (i != -1 && (listO = o().o(str)) != null && !listO.isEmpty() && (size = listO.size()) >= i) {
            if (com.thinkup.core.common.ooo.mn.o(tUBaseAdAdapter.getUnitGroupInfo(), listO.get(size - 1).nn()) == -1) {
                int i2 = i - 2;
                Math.max(i2, -1);
                o().o(str, Math.max(i2, -1), false, 11);
            } else {
                com.thinkup.core.common.on.o oVarO = o(tUBaseAdAdapter, j);
                oVarO.no();
                com.thinkup.core.n.o0.n.o(oVarO, 11);
                com.thinkup.core.common.oo0.oo.m(oVarO.mo(), "2");
                return new ArrayList();
            }
        }
        return o(str, tUBaseAdAdapter, list, j);
    }
}
