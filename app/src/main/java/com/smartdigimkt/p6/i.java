package com.smartdigimkt.p6;

import android.content.Context;
import com.smartdigimkt.g8.b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class i {
    private static String f = "i";
    private static i g;
    private Context a;
    private final String d = "rpr_";
    private final String e = "bid_";
    private final Map<String, a> b = new ConcurrentHashMap();
    private final Map<String, Long> c = new ConcurrentHashMap(5);

    public static class a {
        public long a;
        public int b;
        public long c;
    }

    public static i a(Context context) {
        if (g == null) {
            synchronized (i.class) {
                try {
                    if (g == null) {
                        g = new i(context);
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public Boolean c(String str) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            String.format("isInBidFailInterval, no adx ctrl, return. adSourceId=%s", str);
            return null;
        }
        long j = aVar.c;
        if (j <= 0) {
            String.format("isInBidFailInterval, adxBidFailInterval <= 0, return. adSourceId=%s", str);
            return Boolean.FALSE;
        }
        long jA = com.smartdigimkt.p6.a.a().a(str);
        if (jA <= 0) {
            String.format("isInBidFailInterval, adx has not bid failed yet <= 0, return. adSourceId=%s", str);
            return Boolean.FALSE;
        }
        if (System.currentTimeMillis() - jA > j) {
            return Boolean.FALSE;
        }
        String.format("isInBidFailInterval, during the bid fail interval, no bid can be initiated. adSourceId=%s", str);
        return Boolean.TRUE;
    }

    public boolean d(String str) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            String.format("isInBidInterval, no adx ctrl, return. adSourceId=%s", str);
            return false;
        }
        long j = aVar.a;
        if (j <= 0) {
            String.format("isInBidInterval, adxBidInterval <= 0, return. adSourceId=%s", str);
            return false;
        }
        Long l = this.c.get(str);
        if (l == null) {
            String.format("isInBidInterval, adx has not initiated a bid yet, return. adSourceId=%s", str);
            return false;
        }
        if (System.currentTimeMillis() - l.longValue() > j) {
            return false;
        }
        String.format("isInBidInterval, during the bid interval, no bid can be initiated. adSourceId=%s", str);
        return true;
    }

    private String b(String str) {
        return "bid_" + str;
    }

    private i(Context context) {
        this.a = context.getApplicationContext();
    }

    public void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            String.format("handleAdxCtrl, no adx ctrl, remove setting, adSourceId=%s", str);
            this.b.remove(str);
            com.smartdigimkt.n8.p.a(this.a, b.C0763b.o, a(str));
            com.smartdigimkt.n8.p.a(this.a, b.C0763b.o, b(str));
            return;
        }
        this.b.put(str, a(jSONObject));
        String string = jSONObject.toString();
        String.format("handleAdxCtrl, save setting, adSourceId=%s, setting=%s", str, string);
        com.smartdigimkt.n8.p.b(this.a, b.C0763b.o, a(str), string);
    }

    private String a(String str) {
        return "rpr_" + str;
    }

    private a a(JSONObject jSONObject) {
        a aVar = new a();
        aVar.a = jSONObject.optLong("bid_inr", 0L);
        aVar.b = jSONObject.optInt("bid_pl_sw", 2);
        aVar.c = jSONObject.optLong("bid_fail_interval", 0L);
        return aVar;
    }

    public void a() {
        try {
            Map<String, ?> mapB = com.smartdigimkt.n8.p.b(this.a, b.C0763b.o);
            if (mapB == null || mapB.size() <= 0) {
                return;
            }
            for (Map.Entry<String, ?> entry : mapB.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    if (key.startsWith("rpr_")) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            try {
                                a aVarA = a(new JSONObject((String) value));
                                this.b.put(key.replace("rpr_", ""), aVarA);
                            } catch (Throwable unused) {
                            }
                        }
                    } else if (key.startsWith("bid_")) {
                        Object value2 = entry.getValue();
                        if (value2 instanceof Long) {
                            this.c.put(key.replace("bid_", ""), (Long) value2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public void a(String str, long j) {
        String.format("recordAdxStartBidTime, adSourceId=%s", str);
        this.c.put(str, Long.valueOf(j));
        com.smartdigimkt.n8.p.b(this.a, b.C0763b.o, b(str), j);
    }

    public Boolean a(com.smartdigimkt.l8.f fVar) {
        String strH = fVar.h();
        a aVar = this.b.get(strH);
        if (aVar == null) {
            String.format("isBidRealtimeSwitchOn, no adx ctrl, return. adSourceId=%s", strH);
            return null;
        }
        if (aVar.b == 2) {
            String.format("isBidRealtimeSwitchOn, need real time bid. adSourceId=%s", strH);
            return Boolean.TRUE;
        }
        String.format("isBidRealtimeSwitchOn, switch is off. adSourceId=%s", strH);
        return Boolean.FALSE;
    }
}
