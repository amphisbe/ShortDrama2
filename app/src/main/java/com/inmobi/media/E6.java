package com.inmobi.media;

import com.google.android.gms.measurement.AppMeasurement;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.media.E6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class E6 implements InterfaceC2454va {
    public CrashConfig a;
    public C2416t4 b;
    public final U5 c;
    public final D6 d;

    public final void a(T5 t5) {
        R5 r5C = Nc.c();
        long eventTTL = this.a.getEventTTL();
        r5C.getClass();
        r5C.a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (eventTTL * ((long) 1000)))});
        Intrinsics.checkNotNullExpressionValue("r4", "TAG");
        R5 r5C2 = Nc.c();
        r5C2.getClass();
        int iA = (T1.a(r5C2, null, null, 63) + 1) - this.a.getMaxEventsToPersist();
        if (iA > 0) {
            Nc.c().a(iA);
        }
        Nc.c().a(t5);
    }

    public final void b(T5 incident) {
        Intrinsics.checkNotNullParameter(incident, "incident");
        if (Ie.a(incident)) {
            CrashConfig.ANRConfig aNRConfig = this.a.getAnr();
            if ((incident instanceof C2157d1) && L3.a.z() && aNRConfig.getAppExitReason().getUseForReporting() && this.c.d.a()) {
                Intrinsics.checkNotNullParameter("ANREvent", "<set-?>");
                incident.a = "ANREvent";
                a(incident);
            } else if ((incident instanceof mf) && aNRConfig.getWatchdog().getUseForReporting() && this.c.c.a()) {
                a(incident);
            } else {
                if (!(incident instanceof C2304m3)) {
                    return;
                }
                if (this.a.getCrashConfig().getEnabled() && this.c.a.a()) {
                    a(incident);
                }
            }
            Runnable runnable = new Runnable() { // from class: i丨l.ii丨丨LL
                @Override // java.lang.Runnable
                public final void run() {
                    E6.b(this.f16349ill);
                }
            };
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Ie.a.execute(runnable);
        }
    }

    public E6(CrashConfig crashConfig) {
        Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
        this.a = crashConfig;
        this.c = new U5(crashConfig);
        this.d = new D6(this);
    }

    public final void c() {
        Runnable runnable = new Runnable() { // from class: i丨l.Lil丨I丨
            @Override // java.lang.Runnable
            public final void run() {
                E6.a(this.f16257ill);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Ie.a.execute(runnable);
        Uc.f().a(new int[]{2, 1, 152, 150, 151}, this.d);
    }

    public static final void a(E6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b = new C2416t4(Nc.c(), this$0, this$0.a.getEventConfig(), null);
        R5 r5C = Nc.c();
        r5C.getClass();
        if (T1.a(r5C, null, null, 63) > 0) {
            this$0.b();
        }
    }

    public final void a(final C2191f2 incident) {
        Intrinsics.checkNotNullParameter(incident, "incident");
        if (this.a.getCatchConfig().getEnabled() && this.c.b.a()) {
            Runnable runnable = new Runnable() { // from class: i丨l.iL1丨1ll
                @Override // java.lang.Runnable
                public final void run() {
                    E6.a(this.f16314ill, incident);
                }
            };
            ScheduledExecutorService scheduledExecutorService = Ie.a;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            Ie.a.execute(runnable);
        }
    }

    public static final void a(E6 this$0, C2191f2 incident) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(incident, "$incident");
        this$0.a((T5) incident);
        this$0.b();
    }

    public static final void b(E6 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b();
    }

    @Override // com.inmobi.media.InterfaceC2454va
    public final C2400s4 a() {
        int iA;
        String string;
        int iP = L3.a.p();
        int i = 1;
        if (iP == 0 || iP != 1) {
            iA = this.a.getMobileConfig().a();
        } else {
            iA = this.a.getWifiConfig().a();
        }
        ArrayList<T5> arrayListB = Nc.c().b(iA);
        if (arrayListB.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((T5) it.next()).c));
        }
        try {
            HashMap map = new HashMap(L3.a.a(false));
            map.put("im-accid", Uc.b());
            map.put("version", "2.0.0");
            map.put("component", AppMeasurement.CRASH_ORIGIN);
            map.put("mk-version", Vc.a());
            map.putAll(C2174e1.e);
            map.put("tp", Vc.d());
            String strF = Vc.f();
            if (strF == null) {
                strF = "";
            }
            map.put("tpVer", strF);
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (T5 t5 : arrayListB) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", t5.e);
                jSONObject2.put("eventType", t5.a);
                String strA = t5.a();
                int length = strA.length() - i;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = Intrinsics.compare((int) strA.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                if (strA.subSequence(i2, length + 1).toString().length() > 0) {
                    jSONObject2.put("crash_report", t5.a());
                }
                jSONObject2.put("ts", t5.b);
                jSONArray.put(jSONObject2);
                i = 1;
            }
            jSONObject.put(AppMeasurement.CRASH_ORIGIN, jSONArray);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = null;
        }
        if (string != null) {
            return new C2400s4(arrayList, string);
        }
        return null;
    }

    public final void b() {
        Unit unit;
        C2369q4 eventConfig = this.a.getEventConfig();
        eventConfig.k = this.a.getUrl();
        C2416t4 c2416t4 = this.b;
        if (c2416t4 != null) {
            Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
            c2416t4.i = eventConfig;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.b = new C2416t4(Nc.c(), this, eventConfig, null);
        }
        C2416t4 c2416t42 = this.b;
        if (c2416t42 != null) {
            C2369q4 c2369q4 = c2416t42.i;
            if (c2416t42.f.get() || c2369q4 == null) {
                return;
            }
            c2416t42.a(c2369q4.c, false);
        }
    }
}
