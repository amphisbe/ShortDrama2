package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.mbridge.msdk.tracker.m;
import com.mbridge.msdk.tracker.network.toolbox.i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class f {
    public void a(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        Map<String, String> mapE;
        HashMap map = new HashMap();
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            cVar.j(str);
            Map<String, String> mapC = c(str, cVar);
            if (mapC != null) {
                map.putAll(mapC);
            }
            Map<String, String> mapA = a(str, cVar.w(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            if (Arrays.asList(b.d).contains(str) && (mapE = e(str, cVar)) != null) {
                map.putAll(mapE);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            Map<String, String> mapB = b(str, cVar);
            if (mapB != null) {
                map.putAll(mapB);
            }
            if (!map.containsKey(com.smartdigimkt.q0.b.h) || TextUtils.isEmpty(map.get(com.smartdigimkt.q0.b.h))) {
                map.put(com.smartdigimkt.q0.b.h, cVar.o());
            }
            if (map.containsKey(com.smartdigimkt.q0.b.h)) {
                String str2 = map.get(com.smartdigimkt.q0.b.h);
                if (!TextUtils.isEmpty(str2) && str2.contains("label_second")) {
                    map.put(com.smartdigimkt.q0.b.h, str2.replace("label_second", ""));
                }
            }
            if (map.containsKey(com.smartdigimkt.q0.b.i)) {
                String str3 = map.get(com.smartdigimkt.q0.b.i);
                if (!TextUtils.isEmpty(str3) && str3.contains("label_second")) {
                    map.put(com.smartdigimkt.q0.b.i, str3.replace(com.smartdigimkt.q0.b.i, ""));
                }
            }
            Map<String, String> mapD = d(str, cVar);
            if (mapD != null) {
                map.putAll(mapD);
            }
            String str4 = "1";
            if (cVar.c() == null || !cVar.c().equals("1") || !Arrays.asList(b.b).contains(str) || cVar.a() == 296) {
                if (Arrays.asList(b.m).contains(str)) {
                    map.put("use_local_dns", i.b().e() ? "1" : "0");
                    if (!i.b().d()) {
                        str4 = "0";
                    }
                    map.put("local_dns_available", str4);
                }
                com.mbridge.msdk.tracker.e eVarA = a(str, map);
                if (mVar != null && eVarA != null) {
                    mVar.d(eVarA);
                }
                if (aVar != null) {
                    aVar.a();
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    public void b(String str, m mVar, c cVar, com.mbridge.msdk.foundation.same.report.metrics.callback.a aVar) {
        if (cVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            cVar.j(str);
            Map<String, String> mapA = a(str, cVar.w(), mVar);
            if (mapA != null) {
                map.putAll(mapA);
            }
            Map<String, String> mapA2 = a(str, cVar);
            if (mapA2 != null) {
                map.putAll(mapA2);
            }
            Map<String, String> mapB = b(str, cVar);
            if (mapB != null) {
                map.putAll(mapB);
            }
            Map<String, String> mapD = d(str, cVar);
            if (mapD != null) {
                map.putAll(mapD);
            }
            com.mbridge.msdk.tracker.e eVarA = a(str, map);
            if (mVar != null && eVarA != null) {
                mVar.d(eVarA);
            }
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x001f, B:5:0x002b, B:10:0x0035, B:12:0x0041, B:40:0x00ab, B:42:0x00b1, B:49:0x00cd, B:51:0x00d3, B:53:0x00d8, B:56:0x00fb, B:58:0x0101, B:65:0x0130, B:67:0x0134, B:68:0x0137, B:69:0x013b, B:71:0x0141, B:74:0x014a, B:76:0x0193, B:78:0x01f2, B:80:0x01fc, B:82:0x020f, B:83:0x0218, B:85:0x022b, B:87:0x023a, B:88:0x0248, B:91:0x0254, B:94:0x0283, B:96:0x0289, B:98:0x028f, B:99:0x02ad, B:100:0x02b8, B:102:0x02c2, B:104:0x02c8, B:107:0x02fb, B:109:0x0303, B:111:0x0309, B:112:0x0327, B:113:0x0332, B:115:0x033a, B:117:0x0340, B:118:0x035e, B:119:0x0369, B:121:0x0371, B:123:0x0377, B:124:0x0395, B:125:0x03a0, B:128:0x03b5, B:130:0x03bf, B:131:0x03c5, B:132:0x03ca, B:134:0x03d0, B:136:0x03de, B:139:0x03ef, B:141:0x03f5, B:148:0x043d, B:150:0x0447, B:153:0x0453, B:155:0x0459, B:156:0x0472, B:157:0x0476, B:159:0x047c, B:160:0x0495, B:161:0x0498, B:163:0x04a2, B:165:0x04b0, B:166:0x04d0, B:167:0x04d9, B:170:0x04e3, B:172:0x04e9, B:178:0x0528, B:182:0x0534, B:184:0x054a, B:186:0x056f, B:188:0x0575, B:190:0x059a, B:192:0x059e, B:194:0x05ae, B:195:0x05b4, B:197:0x05be, B:198:0x05c8, B:200:0x05ce, B:201:0x05db, B:203:0x05f9, B:205:0x0600, B:206:0x060e, B:208:0x0618, B:209:0x0621, B:211:0x0629, B:213:0x0630, B:214:0x063e, B:216:0x0648, B:217:0x0651, B:218:0x065e, B:220:0x0666, B:224:0x0675, B:227:0x0684, B:229:0x06ac, B:231:0x06b2, B:233:0x06b7, B:232:0x06b5, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:240:0x06d1, B:239:0x06cf, B:241:0x06d8, B:244:0x06e2, B:246:0x06ea, B:247:0x06f2, B:249:0x06fe, B:251:0x0704, B:253:0x0709, B:255:0x0719, B:257:0x071f, B:259:0x0724, B:263:0x0736, B:267:0x0757, B:269:0x0760, B:270:0x076d, B:266:0x0753, B:258:0x0722, B:252:0x0707, B:271:0x077b, B:273:0x0787, B:279:0x0796, B:281:0x07a2, B:283:0x07ac, B:289:0x07c3, B:291:0x07d6, B:293:0x07dc, B:295:0x07e1, B:294:0x07df, B:290:0x07cd, B:284:0x07b5, B:286:0x07bb, B:305:0x081c, B:296:0x07e9, B:298:0x07f7, B:300:0x080a, B:302:0x0810, B:304:0x0815, B:303:0x0813, B:299:0x0801, B:189:0x0593, B:185:0x0568, B:173:0x0502, B:174:0x0506, B:176:0x050c, B:177:0x0525, B:142:0x0410, B:143:0x0416, B:145:0x041e, B:146:0x0437, B:105:0x02e9, B:92:0x0274, B:84:0x0222, B:77:0x01d3, B:43:0x00b9, B:45:0x00bf, B:48:0x00ca, B:46:0x00c4, B:21:0x0065, B:25:0x0079, B:28:0x0084, B:30:0x008a, B:33:0x0095, B:35:0x009b, B:31:0x008f, B:37:0x00a1, B:20:0x005c, B:60:0x010f, B:62:0x012a, B:13:0x0046, B:15:0x004c), top: B:312:0x001f, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x001f, B:5:0x002b, B:10:0x0035, B:12:0x0041, B:40:0x00ab, B:42:0x00b1, B:49:0x00cd, B:51:0x00d3, B:53:0x00d8, B:56:0x00fb, B:58:0x0101, B:65:0x0130, B:67:0x0134, B:68:0x0137, B:69:0x013b, B:71:0x0141, B:74:0x014a, B:76:0x0193, B:78:0x01f2, B:80:0x01fc, B:82:0x020f, B:83:0x0218, B:85:0x022b, B:87:0x023a, B:88:0x0248, B:91:0x0254, B:94:0x0283, B:96:0x0289, B:98:0x028f, B:99:0x02ad, B:100:0x02b8, B:102:0x02c2, B:104:0x02c8, B:107:0x02fb, B:109:0x0303, B:111:0x0309, B:112:0x0327, B:113:0x0332, B:115:0x033a, B:117:0x0340, B:118:0x035e, B:119:0x0369, B:121:0x0371, B:123:0x0377, B:124:0x0395, B:125:0x03a0, B:128:0x03b5, B:130:0x03bf, B:131:0x03c5, B:132:0x03ca, B:134:0x03d0, B:136:0x03de, B:139:0x03ef, B:141:0x03f5, B:148:0x043d, B:150:0x0447, B:153:0x0453, B:155:0x0459, B:156:0x0472, B:157:0x0476, B:159:0x047c, B:160:0x0495, B:161:0x0498, B:163:0x04a2, B:165:0x04b0, B:166:0x04d0, B:167:0x04d9, B:170:0x04e3, B:172:0x04e9, B:178:0x0528, B:182:0x0534, B:184:0x054a, B:186:0x056f, B:188:0x0575, B:190:0x059a, B:192:0x059e, B:194:0x05ae, B:195:0x05b4, B:197:0x05be, B:198:0x05c8, B:200:0x05ce, B:201:0x05db, B:203:0x05f9, B:205:0x0600, B:206:0x060e, B:208:0x0618, B:209:0x0621, B:211:0x0629, B:213:0x0630, B:214:0x063e, B:216:0x0648, B:217:0x0651, B:218:0x065e, B:220:0x0666, B:224:0x0675, B:227:0x0684, B:229:0x06ac, B:231:0x06b2, B:233:0x06b7, B:232:0x06b5, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:240:0x06d1, B:239:0x06cf, B:241:0x06d8, B:244:0x06e2, B:246:0x06ea, B:247:0x06f2, B:249:0x06fe, B:251:0x0704, B:253:0x0709, B:255:0x0719, B:257:0x071f, B:259:0x0724, B:263:0x0736, B:267:0x0757, B:269:0x0760, B:270:0x076d, B:266:0x0753, B:258:0x0722, B:252:0x0707, B:271:0x077b, B:273:0x0787, B:279:0x0796, B:281:0x07a2, B:283:0x07ac, B:289:0x07c3, B:291:0x07d6, B:293:0x07dc, B:295:0x07e1, B:294:0x07df, B:290:0x07cd, B:284:0x07b5, B:286:0x07bb, B:305:0x081c, B:296:0x07e9, B:298:0x07f7, B:300:0x080a, B:302:0x0810, B:304:0x0815, B:303:0x0813, B:299:0x0801, B:189:0x0593, B:185:0x0568, B:173:0x0502, B:174:0x0506, B:176:0x050c, B:177:0x0525, B:142:0x0410, B:143:0x0416, B:145:0x041e, B:146:0x0437, B:105:0x02e9, B:92:0x0274, B:84:0x0222, B:77:0x01d3, B:43:0x00b9, B:45:0x00bf, B:48:0x00ca, B:46:0x00c4, B:21:0x0065, B:25:0x0079, B:28:0x0084, B:30:0x008a, B:33:0x0095, B:35:0x009b, B:31:0x008f, B:37:0x00a1, B:20:0x005c, B:60:0x010f, B:62:0x012a, B:13:0x0046, B:15:0x004c), top: B:312:0x001f, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8 A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x001f, B:5:0x002b, B:10:0x0035, B:12:0x0041, B:40:0x00ab, B:42:0x00b1, B:49:0x00cd, B:51:0x00d3, B:53:0x00d8, B:56:0x00fb, B:58:0x0101, B:65:0x0130, B:67:0x0134, B:68:0x0137, B:69:0x013b, B:71:0x0141, B:74:0x014a, B:76:0x0193, B:78:0x01f2, B:80:0x01fc, B:82:0x020f, B:83:0x0218, B:85:0x022b, B:87:0x023a, B:88:0x0248, B:91:0x0254, B:94:0x0283, B:96:0x0289, B:98:0x028f, B:99:0x02ad, B:100:0x02b8, B:102:0x02c2, B:104:0x02c8, B:107:0x02fb, B:109:0x0303, B:111:0x0309, B:112:0x0327, B:113:0x0332, B:115:0x033a, B:117:0x0340, B:118:0x035e, B:119:0x0369, B:121:0x0371, B:123:0x0377, B:124:0x0395, B:125:0x03a0, B:128:0x03b5, B:130:0x03bf, B:131:0x03c5, B:132:0x03ca, B:134:0x03d0, B:136:0x03de, B:139:0x03ef, B:141:0x03f5, B:148:0x043d, B:150:0x0447, B:153:0x0453, B:155:0x0459, B:156:0x0472, B:157:0x0476, B:159:0x047c, B:160:0x0495, B:161:0x0498, B:163:0x04a2, B:165:0x04b0, B:166:0x04d0, B:167:0x04d9, B:170:0x04e3, B:172:0x04e9, B:178:0x0528, B:182:0x0534, B:184:0x054a, B:186:0x056f, B:188:0x0575, B:190:0x059a, B:192:0x059e, B:194:0x05ae, B:195:0x05b4, B:197:0x05be, B:198:0x05c8, B:200:0x05ce, B:201:0x05db, B:203:0x05f9, B:205:0x0600, B:206:0x060e, B:208:0x0618, B:209:0x0621, B:211:0x0629, B:213:0x0630, B:214:0x063e, B:216:0x0648, B:217:0x0651, B:218:0x065e, B:220:0x0666, B:224:0x0675, B:227:0x0684, B:229:0x06ac, B:231:0x06b2, B:233:0x06b7, B:232:0x06b5, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:240:0x06d1, B:239:0x06cf, B:241:0x06d8, B:244:0x06e2, B:246:0x06ea, B:247:0x06f2, B:249:0x06fe, B:251:0x0704, B:253:0x0709, B:255:0x0719, B:257:0x071f, B:259:0x0724, B:263:0x0736, B:267:0x0757, B:269:0x0760, B:270:0x076d, B:266:0x0753, B:258:0x0722, B:252:0x0707, B:271:0x077b, B:273:0x0787, B:279:0x0796, B:281:0x07a2, B:283:0x07ac, B:289:0x07c3, B:291:0x07d6, B:293:0x07dc, B:295:0x07e1, B:294:0x07df, B:290:0x07cd, B:284:0x07b5, B:286:0x07bb, B:305:0x081c, B:296:0x07e9, B:298:0x07f7, B:300:0x080a, B:302:0x0810, B:304:0x0815, B:303:0x0813, B:299:0x0801, B:189:0x0593, B:185:0x0568, B:173:0x0502, B:174:0x0506, B:176:0x050c, B:177:0x0525, B:142:0x0410, B:143:0x0416, B:145:0x041e, B:146:0x0437, B:105:0x02e9, B:92:0x0274, B:84:0x0222, B:77:0x01d3, B:43:0x00b9, B:45:0x00bf, B:48:0x00ca, B:46:0x00c4, B:21:0x0065, B:25:0x0079, B:28:0x0084, B:30:0x008a, B:33:0x0095, B:35:0x009b, B:31:0x008f, B:37:0x00a1, B:20:0x005c, B:60:0x010f, B:62:0x012a, B:13:0x0046, B:15:0x004c), top: B:312:0x001f, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, java.lang.String> c(java.lang.String r23, com.mbridge.msdk.foundation.same.report.metrics.c r24) {
        /*
            Method dump skipped, instruction units count: 2133
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.metrics.f.c(java.lang.String, com.mbridge.msdk.foundation.same.report.metrics.c):java.util.Map");
    }

    private Map<String, String> d(String str, c cVar) {
        return (cVar == null || TextUtils.isEmpty(str)) ? new HashMap() : cVar.c(str);
    }

    private Map<String, String> e(String str, c cVar) {
        e eVar = new e();
        try {
            if (str.equals(com.smartdigimkt.q0.c.d)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.b)));
            } else if (str.equals(com.smartdigimkt.q0.c.e)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.d)));
            } else if (str.equals(com.smartdigimkt.q0.c.f)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.b)));
            } else if (str.equals(com.smartdigimkt.q0.c.I)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.e)));
            } else if (str.equals(com.smartdigimkt.q0.c.D) || str.equals(com.smartdigimkt.q0.c.E)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.b)));
            } else if (str.equals(com.smartdigimkt.q0.c.J)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.I)));
            } else if (str.equals(com.smartdigimkt.q0.c.w)) {
                eVar.a("duration", Long.valueOf(cVar.b(com.smartdigimkt.q0.c.i)));
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    public Map<String, String> b(String str, c cVar) {
        HashMap map = new HashMap();
        if (cVar == null) {
            return map;
        }
        return cVar.a(cVar.o() + str);
    }

    private com.mbridge.msdk.tracker.e a(String str, Map<String, String> map) {
        if (map == null || TextUtils.isEmpty(str)) {
            return null;
        }
        com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e(str);
        try {
            JSONObject jSONObject = new JSONObject(map);
            Boolean boolA = com.mbridge.msdk.foundation.same.b.b().a();
            if (boolA != null) {
                jSONObject.put("r_v_r", boolA.booleanValue() ? 1 : 0);
            }
            eVar.a(jSONObject);
            eVar.b(0);
            eVar.a(0);
            return eVar;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return eVar;
        }
    }

    private Map<String, String> a(String str, String str2, m mVar) {
        e eVar = new e();
        try {
            g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD == null) {
                gVarD = h.b().a();
            }
            if (!TextUtils.isEmpty(gVarD.k0())) {
                eVar.a(com.smartdigimkt.q0.b.B, gVarD.k0());
            }
            String strJ = gVarD.J();
            JSONArray jSONArrayI = gVarD.I();
            if (jSONArrayI != null) {
                int i = 0;
                while (true) {
                    if (i >= jSONArrayI.length()) {
                        break;
                    }
                    if (str.equals(jSONArrayI.getString(i))) {
                        strJ = "1.0";
                        break;
                    }
                    i++;
                }
            }
            if (!TextUtils.isEmpty(strJ)) {
                eVar.a(com.smartdigimkt.q0.b.I, strJ);
            } else {
                eVar.a(com.smartdigimkt.q0.b.I, -1);
            }
            if (!TextUtils.isEmpty(str2)) {
                l lVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), str2);
                if (lVarD != null && !TextUtils.isEmpty(lVarD.I())) {
                    eVar.a(com.smartdigimkt.q0.b.D, lVarD.I());
                }
                if (lVarD != null && !TextUtils.isEmpty(lVarD.a())) {
                    eVar.a("u_stid", lVarD.a());
                }
                e eVarC = d.b().c(str2);
                if (eVarC != null) {
                    if (mVar != null && mVar.c() != null) {
                        try {
                            mVar.c().put("r_stid", eVarC.b("r_stid"));
                            eVarC.c("r_stid");
                        } catch (JSONException unused) {
                        }
                    }
                    eVar.a(eVarC);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
        }
        return eVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0007, B:6:0x0020, B:8:0x0026, B:10:0x0036, B:25:0x0057, B:27:0x005d, B:30:0x0068, B:32:0x006e, B:28:0x0062, B:33:0x0072, B:35:0x0078, B:36:0x0080, B:38:0x0086, B:41:0x0091, B:43:0x0097, B:39:0x008b, B:15:0x0041, B:17:0x0045, B:19:0x004c, B:21:0x0050), top: B:49:0x0007, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0007, B:6:0x0020, B:8:0x0026, B:10:0x0036, B:25:0x0057, B:27:0x005d, B:30:0x0068, B:32:0x006e, B:28:0x0062, B:33:0x0072, B:35:0x0078, B:36:0x0080, B:38:0x0086, B:41:0x0091, B:43:0x0097, B:39:0x008b, B:15:0x0041, B:17:0x0045, B:19:0x004c, B:21:0x0050), top: B:49:0x0007, inners: #1 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004e -> B:22:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0050 -> B:22:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> a(com.mbridge.msdk.foundation.same.report.metrics.c r4, java.lang.String r5) {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto La2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3d
            r1.<init>()     // Catch: java.lang.Exception -> L3d
            java.lang.String r2 = r4.o()     // Catch: java.lang.Exception -> L3d
            r1.append(r2)     // Catch: java.lang.Exception -> L3d
            r1.append(r5)     // Catch: java.lang.Exception -> L3d
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Exception -> L3d
            java.util.Map r1 = r4.r()     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L53
            boolean r2 = r1.containsKey(r5)     // Catch: java.lang.Exception -> L3d
            if (r2 == 0) goto L53
            java.lang.Object r5 = r1.get(r5)     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            java.lang.String r1 = "resource_type"
            java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            boolean r1 = r5 instanceof java.lang.String     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            if (r1 == 0) goto L41
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            goto L54
        L3d:
            r4 = move-exception
            goto L9b
        L3f:
            r5 = move-exception
            goto L4c
        L41:
            boolean r1 = r5 instanceof java.lang.Integer     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            if (r1 == 0) goto L53
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L3d java.lang.NumberFormatException -> L3f
            goto L54
        L4c:
            boolean r1 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch: java.lang.Exception -> L3d
            if (r1 == 0) goto L53
            r5.printStackTrace()     // Catch: java.lang.Exception -> L3d
        L53:
            r5 = -1
        L54:
            r1 = 1
            if (r5 != r1) goto L72
            java.util.List r5 = r4.j()     // Catch: java.lang.Exception -> L3d
            if (r5 == 0) goto L62
            java.util.List r4 = r4.j()     // Catch: java.lang.Exception -> L3d
            goto L66
        L62:
            java.util.List r4 = r4.g()     // Catch: java.lang.Exception -> L3d
        L66:
            if (r4 == 0) goto La2
            int r5 = r4.size()     // Catch: java.lang.Exception -> L3d
            if (r5 <= 0) goto La2
            r0.addAll(r4)     // Catch: java.lang.Exception -> L3d
            goto La2
        L72:
            com.mbridge.msdk.foundation.entity.CampaignEx r5 = r4.i()     // Catch: java.lang.Exception -> L3d
            if (r5 == 0) goto L80
            com.mbridge.msdk.foundation.entity.CampaignEx r4 = r4.i()     // Catch: java.lang.Exception -> L3d
            r0.add(r4)     // Catch: java.lang.Exception -> L3d
            goto La2
        L80:
            java.util.List r5 = r4.j()     // Catch: java.lang.Exception -> L3d
            if (r5 == 0) goto L8b
            java.util.List r4 = r4.j()     // Catch: java.lang.Exception -> L3d
            goto L8f
        L8b:
            java.util.List r4 = r4.g()     // Catch: java.lang.Exception -> L3d
        L8f:
            if (r4 == 0) goto La2
            int r5 = r4.size()     // Catch: java.lang.Exception -> L3d
            if (r5 <= 0) goto La2
            r0.addAll(r4)     // Catch: java.lang.Exception -> L3d
            goto La2
        L9b:
            boolean r5 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r5 == 0) goto La2
            r4.printStackTrace()
        La2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.metrics.f.a(com.mbridge.msdk.foundation.same.report.metrics.c, java.lang.String):java.util.List");
    }

    public Map<String, String> a(String str, c cVar) {
        HashMap map = new HashMap();
        try {
            if (Arrays.asList(b.e).contains(str)) {
                String strC = "";
                if (cVar != null) {
                    strC = cVar.c();
                }
                map.put(com.smartdigimkt.q0.b.j, strC);
            }
            if (cVar != null) {
                Map<String, Map<String, String>> mapR = cVar.r();
                String str2 = cVar.o() + str;
                if (mapR.containsKey(str2) && mapR.get(str2) != null) {
                    map.putAll(mapR.get(str2));
                }
                try {
                    Map<String, Map<String, String>> mapQ = cVar.q();
                    String str3 = cVar.o() + "_" + cVar.l() + "_" + str;
                    if (mapQ.containsKey(str3) && mapQ.get(str3) != null) {
                        map.putAll(mapQ.get(str3));
                        return map;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return map;
    }
}
