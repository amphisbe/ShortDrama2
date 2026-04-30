package com.mbridge.msdk.mbnative.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.k;
import com.mbridge.msdk.foundation.same.c;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.nativex.view.MBMediaView;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.j;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.network.g;
import com.smartdigimkt.m6.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class d extends com.mbridge.msdk.mbnative.controller.b {
    private static final String r = "d";
    private static Map<String, Map<Long, Object>> s = new HashMap();
    private static Map<String, Boolean> t = new HashMap();
    private static Map<String, k> u = new HashMap();
    private static Map<String, Integer> v = new HashMap();
    private static Map<String, Integer> w = new HashMap();
    private static d x = null;
    private static int y = -1;
    private static int z = -2;
    private j b;
    private com.mbridge.msdk.click.a c;
    private l d;
    private String e;
    private Map<String, Object> i;
    private List<Integer> j;
    protected List<Integer> k;
    private List<Integer> l;
    private boolean m;
    private boolean n;
    private int o;
    private int p;
    Queue<Integer> f = null;
    Queue<Long> g = null;
    private int h = 0;
    private com.mbridge.msdk.foundation.same.task.b q = new com.mbridge.msdk.foundation.same.task.b(com.mbridge.msdk.foundation.controller.c.m().d());

    public class a extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
        }

        public a() {
        }
    }

    public class b extends com.mbridge.msdk.mbnative.service.net.b implements com.mbridge.msdk.foundation.same.task.d {
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private Runnable j;
        private com.mbridge.msdk.preload.listenter.a l;
        private List<String> h = null;
        private boolean i = false;
        private boolean k = true;

        public class a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                if (com.mbridge.msdk.util.b.a()) {
                    d.this.a(this.a);
                }
                if (d.s.containsKey("0_" + b.this.unitId)) {
                    d.s.remove("0_" + b.this.unitId);
                }
                if (b.this.g > 0) {
                    if (this.a.ads.size() > b.this.g) {
                        b bVar2 = b.this;
                        bVar2.d = bVar2.g;
                    } else {
                        b.this.d = this.a.ads.size();
                    }
                } else if (b.this.g == -1) {
                    b.this.d = 0;
                } else if (b.this.g == -3) {
                    b.this.d = this.a.ads.size();
                } else if (b.this.g == -2) {
                    if (this.a.getTemplate() == 3) {
                        if (b.this.f != 0) {
                            b bVar3 = b.this;
                            bVar3.d = bVar3.f;
                        }
                    } else if (b.this.e != 0) {
                        b bVar4 = b.this;
                        bVar4.d = bVar4.e;
                    }
                    if (b.this.d <= 0) {
                        b.this.d = ((Integer) d.v.get(b.this.unitId)).intValue();
                    }
                }
                if (this.a.ads.size() < b.this.d) {
                    b.this.d = this.a.ads.size();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a(com.smartdigimkt.q0.b.e, 42);
                if (TextUtils.isEmpty(b.this.b())) {
                    eVar.a("hb", 0);
                } else {
                    eVar.a("hb", 1);
                }
                com.mbridge.msdk.foundation.same.report.metrics.c cVarA = com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, b.this.b(), eVar, this.a.getAds().get(0), b.this.unitId);
                for (int i = 0; i < this.a.ads.size(); i++) {
                    CampaignEx campaignEx = this.a.ads.get(i);
                    campaignEx.setLocalRequestId(cVarA.o());
                    campaignEx.setCampaignUnitId(b.this.unitId);
                    boolean zC = u0.c(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx.getPackageName());
                    d.this.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
                    if (arrayList.size() < b.this.d && campaignEx.getOfferType() != 99) {
                        if (u0.c(campaignEx)) {
                            campaignEx.setRtinsType(zC ? 1 : 2);
                        }
                        if (com.mbridge.msdk.foundation.same.c.b(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx)) {
                            arrayList.add(campaignEx);
                            if (!TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) {
                                arrayList2.add(campaignEx);
                            }
                        } else {
                            u0.a(b.this.unitId, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                        }
                        b.this.a(campaignEx, null, null);
                    }
                    d dVar = d.this;
                    dVar.a(dVar.m, campaignEx);
                }
                b bVar5 = b.this;
                d.this.a(arrayList2, bVar5.unitId);
                com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA = com.mbridge.msdk.mbnative.cache.c.a(this.a.getAds().get(0) != null ? this.a.getAds().get(0).getType() : 1);
                if (bVarA != null) {
                    bVarA.a(b.this.unitId, arrayList);
                }
                d.a(b.this.c, b.this.unitId);
                if (Looper.myLooper() != null && z) {
                    Looper.loop();
                }
                if (this.a.getAds().get(0) != null) {
                    com.mbridge.msdk.click.c.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.a.getAds().get(0).getMaitve(), this.a.getAds().get(0).getMaitve_src());
                }
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$b, reason: collision with other inner class name */
        public class C0552b extends c.a {
            final /* synthetic */ CampaignEx a;
            final /* synthetic */ Context b;

            public C0552b(CampaignEx campaignEx, Context context, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
                this.a = campaignEx;
                this.b = context;
            }

            @Override // com.mbridge.msdk.foundation.same.c.a
            public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
                com.mbridge.msdk.mbnative.report.a.a(str, cVar, this.a, this.b, (com.mbridge.msdk.foundation.same.report.metrics.callback.a) null);
            }
        }

        public class c implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;

            public c(String str, int i) {
                this.a = str;
                this.b = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i) {
                    if (b.this.j != null) {
                        b bVar = b.this;
                        d.this.a.removeCallbacks(bVar.j);
                    }
                    if (b.this.a() == 1 || b.this.k) {
                        b bVar2 = b.this;
                        d dVar = d.this;
                        String str = this.a;
                        int iA = bVar2.a();
                        b bVar3 = b.this;
                        dVar.a(str, iA, bVar3.unitId, bVar3.placementId, bVar3.l);
                    }
                } else if (b.this.k) {
                    b bVar4 = b.this;
                    d dVar2 = d.this;
                    String str2 = this.a;
                    int iA2 = bVar4.a();
                    b bVar5 = b.this;
                    dVar2.a(str2, iA2, bVar5.unitId, bVar5.placementId, bVar5.l);
                }
                if (this.b == -1) {
                    d.b(b.this.c, b.this.unitId);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.controller.d$b$d, reason: collision with other inner class name */
        public class RunnableC0553d implements Runnable {
            final /* synthetic */ List a;

            public RunnableC0553d(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                if (MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD && Looper.myLooper() == null) {
                    Looper.prepare();
                    z = true;
                } else {
                    z = false;
                }
                if (!b.this.i && b.this.j != null) {
                    b bVar = b.this;
                    d.this.a.removeCallbacks(bVar.j);
                }
                List list = this.a;
                if (list != null && list.size() > 0) {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        for (CampaignEx campaignEx : ((Frame) it.next()).getCampaigns()) {
                            d dVar = d.this;
                            dVar.a(dVar.m, campaignEx);
                        }
                    }
                    HashMap map = new HashMap();
                    map.put(Long.valueOf(System.currentTimeMillis()), this.a);
                    if (d.s.containsKey("1_" + b.this.unitId)) {
                        d.s.remove("1_" + b.this.unitId);
                    }
                    d.s.put("1_" + b.this.unitId, map);
                }
                if (Looper.myLooper() == null || !z) {
                    return;
                }
                Looper.loop();
            }
        }

        public b(int i) {
            this.c = i;
        }

        public void b(List<String> list) {
            this.h = list;
        }

        public void c(int i) {
            this.e = i;
        }

        public void d(int i) {
            this.d = i;
        }

        public void e(int i) {
            this.f = i;
        }

        public void b(int i) {
            this.g = i;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.l = aVar;
        }

        public void b(boolean z) {
            this.k = z;
        }

        @Override // com.mbridge.msdk.foundation.same.task.d
        public void a(boolean z) {
            this.i = z;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<g> list, CampaignUnit campaignUnit) {
            d.this.n = true;
            d.this.a(true, this.l, (String) null);
            d.this.a(new Thread(new a(campaignUnit)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
            try {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                com.mbridge.msdk.foundation.same.c.a(campaignEx, contextD, cVar, new C0552b(campaignEx, contextD, aVar));
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(int i, String str) {
            d.this.a(new Thread(new c(str, i)));
        }

        public void a(Runnable runnable) {
            this.j = runnable;
        }

        @Override // com.mbridge.msdk.mbnative.service.net.b
        public void a(List<Frame> list) {
            d.this.a(new Thread(new RunnableC0553d(list)));
        }
    }

    public class c implements Runnable {
        private int a;
        private com.mbridge.msdk.foundation.same.task.d b;
        private int c;
        private String d;
        private String e;
        private com.mbridge.msdk.preload.listenter.a f;
        private boolean g = false;

        public void a(boolean z) {
            this.g = z;
        }

        public c(int i, com.mbridge.msdk.foundation.same.task.d dVar, int i2, String str, String str2) {
            this.a = i;
            this.b = dVar;
            this.c = i2;
            this.d = str;
            this.e = str2;
        }

        public void a(com.mbridge.msdk.preload.listenter.a aVar) {
            this.f = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(true);
            int i = this.a;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
            } else {
                d.this.n = true;
                if (this.g || this.c == 1) {
                    d.this.a("REQUEST_TIMEOUT", this.c, this.d, this.e, this.f);
                }
            }
        }

        public void a(String str) {
            this.d = str;
        }
    }

    public static void b(int i, String str) {
        if (u.containsKey(str)) {
            k kVar = u.get(str);
            if (i == 1) {
                kVar.a(0);
            } else if (i == 2) {
                kVar.b(0);
            }
            u.put(str, kVar);
        }
    }

    public static Map<String, Integer> c() {
        return v;
    }

    public static Map<String, Integer> d() {
        return w;
    }

    public static Map<String, k> e() {
        return u;
    }

    public static Map<String, Map<Long, Object>> f() {
        return s;
    }

    public static Map<String, Boolean> g() {
        return t;
    }

    public d() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.a = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.Map<java.lang.String, java.lang.Object> r27, int r28) {
        /*
            Method dump skipped, instruction units count: 992
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(java.util.Map, int):void");
    }

    private int a(String str) {
        if (str == null) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.opt(i);
                    if (2 == jSONObject.optInt("id", 0)) {
                        return jSONObject.optInt("ad_num");
                    }
                }
            }
        } catch (Exception e) {
            p0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
        }
        return 0;
    }

    public List<Campaign> a(String str, int i) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        l lVarE = h.b().e("", str);
        this.d = lVarE;
        if (lVarE == null) {
            this.d = l.i(str);
        }
        List<Integer> listB = this.d.b();
        this.j = listB;
        if (listB == null || listB.size() <= 0 || !this.j.contains(1) || (bVarA = com.mbridge.msdk.mbnative.cache.c.a(1)) == null) {
            return null;
        }
        return bVarA.a(str, i);
    }

    public void a(int i, l lVar, String str, String str2, com.mbridge.msdk.preload.listenter.a aVar) {
        Queue<Integer> queue = this.f;
        if (queue == null || queue.size() <= 0) {
            return;
        }
        try {
            int iIntValue = this.f.poll().intValue();
            long jLongValue = MBridgeConstans.REQUEST_TIME_OUT;
            Queue<Long> queue2 = this.g;
            if (queue2 != null && queue2.size() > 0) {
                jLongValue = this.g.poll().longValue();
            }
            p0.c(r, "preload start queue adsource = " + iIntValue);
            a(iIntValue, jLongValue, str, str2, this.i, i, lVar, aVar);
        } catch (Throwable unused) {
            p0.b(r, "queue poll exception");
        }
    }

    public void a(int i, long j, String str, String str2, Map<String, Object> map, int i2, l lVar, com.mbridge.msdk.preload.listenter.a aVar) {
        com.mbridge.msdk.mbnative.cache.b<String, List<Campaign>> bVarA;
        List<Campaign> listA;
        if (i != 1 && (bVarA = com.mbridge.msdk.mbnative.cache.c.a(i)) != null && (listA = bVarA.a(str, this.p)) != null && listA.size() > 0) {
            a(true, aVar, (String) null);
            return;
        }
        if (i == 1) {
            a(i, j, i2, lVar, str, str2, true, aVar);
        } else if (i != 2) {
            a(i, j, i2, lVar, str, str2, aVar, false);
        } else {
            a(2, j, i2, lVar, str, str2, aVar, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0296 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a5 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02cb A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0310 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x035f A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036c A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x039e A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f9 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0428 A[Catch: Exception -> 0x0092, TryCatch #2 {Exception -> 0x0092, blocks: (B:3:0x0016, B:6:0x005f, B:8:0x0065, B:10:0x006d, B:12:0x0075, B:14:0x007d, B:16:0x0087, B:19:0x0095, B:21:0x009f, B:22:0x00a9, B:24:0x00b3, B:26:0x00bd, B:28:0x00c3, B:29:0x00cc, B:31:0x00e5, B:32:0x00ec, B:34:0x00f2, B:35:0x00f7, B:37:0x011e, B:38:0x0123, B:45:0x013f, B:48:0x0147, B:50:0x014f, B:52:0x0155, B:54:0x015a, B:56:0x015e, B:61:0x016b, B:63:0x0173, B:65:0x0179, B:70:0x0185, B:71:0x0197, B:73:0x019b, B:75:0x01b6, B:77:0x01be, B:79:0x01cd, B:80:0x01e5, B:84:0x01f6, B:86:0x01fc, B:88:0x0210, B:90:0x0216, B:95:0x021f, B:97:0x0225, B:102:0x0235, B:109:0x0257, B:117:0x026d, B:119:0x0296, B:120:0x029d, B:122:0x02a5, B:124:0x02b7, B:125:0x02c0, B:127:0x02cb, B:133:0x02db, B:137:0x02eb, B:142:0x02f8, B:146:0x0324, B:148:0x035f, B:149:0x0364, B:151:0x036c, B:153:0x0376, B:154:0x0396, B:156:0x039e, B:158:0x03a8, B:159:0x03c8, B:163:0x03fc, B:165:0x0428, B:169:0x045c, B:168:0x0445, B:162:0x03f9, B:145:0x0310, B:134:0x02e0, B:135:0x02e5, B:108:0x024a, B:111:0x025e, B:170:0x0462), top: B:178:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x043c  */
    @Override // com.mbridge.msdk.mbnative.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r26, long r27, int r29, com.mbridge.msdk.setting.l r30, java.lang.String r31, java.lang.String r32, com.mbridge.msdk.preload.listenter.a r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 1148
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.controller.d.a(int, long, int, com.mbridge.msdk.setting.l, java.lang.String, java.lang.String, com.mbridge.msdk.preload.listenter.a, boolean):void");
    }

    public static void a(int i, String str) {
        k kVar;
        if (u.containsKey(str)) {
            kVar = u.get(str);
        } else {
            kVar = new k();
        }
        int iIntValue = v.get(str).intValue();
        int iIntValue2 = d().containsKey(str) ? d().get(str).intValue() : 1;
        if (i == 1) {
            int iA = iIntValue + kVar.a();
            kVar.a(iA <= iIntValue2 ? iA : 0);
        } else if (i == 2) {
            int iB = iIntValue + kVar.b();
            kVar.b(iB <= iIntValue2 ? iB : 0);
        }
        u.put(str, kVar);
    }

    public void a(String str, int i, String str2, String str3, com.mbridge.msdk.preload.listenter.a aVar) {
        try {
            Queue<Integer> queue = this.f;
            if (queue == null || queue.size() > 0) {
                if (this.f != null) {
                    a(i, this.d, str2, str3, aVar);
                    return;
                }
            }
            a(false, aVar, str);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void a(String str, String str2, String str3) {
        if (this.b == null) {
            this.b = new j();
        }
        this.b.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, str2, str3);
    }

    public void a(boolean z2, com.mbridge.msdk.preload.listenter.a aVar, String str) {
        if (z2) {
            if (aVar == null || aVar.a()) {
                return;
            }
            aVar.a(true);
            aVar.onPreloadSucceed();
            return;
        }
        if (aVar == null || aVar.a()) {
            return;
        }
        aVar.a(true);
        aVar.onPreloadFaild(str);
    }

    public void a(boolean z2, Campaign campaign) {
        if (campaign == null) {
            return;
        }
        if (z2 && campaign.getIconDrawable() == null) {
            campaign.loadIconUrlAsyncWithBlock(null);
        }
        if (z2 && campaign.getBigDrawable() == null) {
            campaign.loadImageUrlAsyncWithBlock(null);
        }
    }

    public void a(Thread thread) {
        if (!MBridgeConstans.PRELOAD_RESULT_IN_SUBTHREAD) {
            thread.run();
        } else {
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<CampaignEx> list, String str) {
        if (list != null) {
            try {
            } catch (Exception e) {
                p0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
            }
            if (list.size() > 0) {
                try {
                    int i = MBMediaView.p0;
                    Object objInvoke = com.mbridge.msdk.videocommon.download.b.class.getMethod("getInstance", null).invoke(null, null);
                    if (objInvoke != null) {
                        com.mbridge.msdk.videocommon.download.b.class.getMethod("createUnitCache", Context.class, String.class, CopyOnWriteArrayList.class, Integer.TYPE, com.mbridge.msdk.videocommon.listener.a.class).invoke(objInvoke, com.mbridge.msdk.foundation.controller.c.m().d(), str, new CopyOnWriteArrayList(list), 1, null);
                        com.mbridge.msdk.videocommon.download.b.class.getMethod(a.r.v, String.class).invoke(objInvoke, str);
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    p0.b(r, "please import the videocommon aar");
                    return;
                }
                p0.b(r, com.mbridge.msdk.mbnative.common.a.a(e));
            }
        }
    }
}
