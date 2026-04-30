package com.smartdigimkt.c6;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.c6.c;
import com.smartdigimkt.c6.f;
import com.smartdigimkt.n8.h;
import com.smartdigimkt.w6.m;
import java.util.Arrays;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d {
    private static final String l = "d";
    private Context a;
    private com.smartdigimkt.w6.d b;
    private com.smartdigimkt.v6.a c;
    private e e;
    com.smartdigimkt.c6.c f;
    private long g;
    private boolean i = true;
    String j = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head><body>%s</body></html>";
    String k = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head>%s</html>";
    private e d = new a();
    private int h = -1;

    public class a implements e {
        @Override // com.smartdigimkt.c6.d.e
        public void a(com.smartdigimkt.w6.d dVar) {
            boolean z;
            String strB;
            String string = "";
            if (d.this.b.v0() || d.this.b.c((m) d.this.c.t, d.this.c.w) != null) {
                z = true;
                strB = "";
            } else {
                z = false;
                strB = d.this.b.B();
            }
            String unused = d.l;
            System.currentTimeMillis();
            long unused2 = d.this.g;
            if (d.this.i) {
                if (z) {
                    com.smartdigimkt.v6.a aVar = d.this.c;
                    String str = d.this.c.e;
                    String strI0 = d.this.b.I0();
                    String strL = d.this.b.L();
                    long jCurrentTimeMillis = System.currentTimeMillis() - d.this.g;
                    String str2 = "" + d.this.h;
                    String strK0 = d.this.b.k0();
                    String strK = d.this.b.k();
                    String string2 = d.this.b.R0().p() != null ? Arrays.toString(d.this.b.R0().p()) : "";
                    com.smartdigimkt.c6.c cVar = d.this.f;
                    if (cVar != null && cVar.b().size() > 0) {
                        string = d.this.f.b().toString();
                    }
                    com.smartdigimkt.i7.d.a(aVar, str, strI0, strL, "1", jCurrentTimeMillis, "", str2, strK0, strK, string2, string);
                } else {
                    com.smartdigimkt.v6.a aVar2 = d.this.c;
                    String str3 = d.this.c.e;
                    String strI02 = d.this.b.I0();
                    String strL2 = d.this.b.L();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - d.this.g;
                    String str4 = "" + d.this.h;
                    String strK02 = d.this.b.k0();
                    String strK2 = d.this.b.k();
                    String string3 = d.this.b.R0().p() != null ? Arrays.toString(d.this.b.R0().p()) : "";
                    com.smartdigimkt.c6.c cVar2 = d.this.f;
                    if (cVar2 != null && cVar2.b().size() > 0) {
                        string = d.this.f.b().toString();
                    }
                    com.smartdigimkt.i7.d.a(aVar2, str3, strI02, strL2, "-4", jCurrentTimeMillis2, strB, str4, strK02, strK2, string3, string);
                }
            }
            if (d.this.e != null) {
                d.this.e.a(dVar);
            }
        }

        public a() {
        }

        @Override // com.smartdigimkt.c6.d.e
        public void a(String str, String str2) {
            if (d.this.i) {
                com.smartdigimkt.v6.a aVar = d.this.c;
                String str3 = d.this.c.e;
                String strI0 = d.this.b.I0();
                String strL = d.this.b.L();
                long jCurrentTimeMillis = System.currentTimeMillis() - d.this.g;
                StringBuilder sb = new StringBuilder();
                String string = "";
                sb.append("");
                sb.append(d.this.h);
                String string2 = sb.toString();
                String strK0 = d.this.b.k0();
                String strK = d.this.b.k();
                String string3 = d.this.b.R0().p() != null ? Arrays.toString(d.this.b.R0().p()) : "";
                com.smartdigimkt.c6.c cVar = d.this.f;
                if (cVar != null && cVar.b().size() > 0) {
                    string = d.this.f.b().toString();
                }
                com.smartdigimkt.i7.d.a(aVar, str3, strI0, strL, str, jCurrentTimeMillis, str2, string2, strK0, strK, string3, string);
            }
            if (d.this.e != null) {
                d.this.e.a(str, str2);
            }
        }
    }

    public class b implements c.b {
        @Override // com.smartdigimkt.c6.c.b
        public void a(int i, String str) {
            String unused = d.l;
            if (d.this.d != null) {
                d.this.d.a("" + i, str);
            }
        }

        public b() {
        }

        @Override // com.smartdigimkt.c6.c.b
        public void a(com.smartdigimkt.e6.a[] aVarArr, JSONArray jSONArray) {
            d.this.a(aVarArr, jSONArray);
        }
    }

    public class c implements c.b {
        @Override // com.smartdigimkt.c6.c.b
        public void a(int i, String str) {
            String unused = d.l;
            if (d.this.d != null) {
                d.this.d.a("" + i, str);
            }
        }

        public c() {
        }

        @Override // com.smartdigimkt.c6.c.b
        public void a(com.smartdigimkt.e6.a[] aVarArr, JSONArray jSONArray) {
            d.this.a(aVarArr, jSONArray);
        }
    }

    public interface e {
        void a(com.smartdigimkt.w6.d dVar);

        void a(String str, String str2);
    }

    /* JADX INFO: renamed from: com.smartdigimkt.c6.d$d, reason: collision with other inner class name */
    public static /* synthetic */ class C0722d {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.a.values().length];
            a = iArr;
            try {
                iArr[f.a.AD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.a.AD_FIRSTQUARTILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.a.AD_MIDPOINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.a.AD_THIRDQUARTILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.a.AD_COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[f.a.AD_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[f.a.AD_RESUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[f.a.AD_UNMUTE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[f.a.AD_MUTE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[f.a.AD_REWIND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[f.a.AD_FULLSCREEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[f.a.AD_CLOSE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public d(Context context, com.smartdigimkt.w6.d dVar, com.smartdigimkt.v6.a aVar) {
        this.a = context;
        this.b = dVar;
        this.c = aVar;
    }

    public void a(e eVar) {
        String strF = this.b.f();
        this.e = eVar;
        this.g = System.currentTimeMillis();
        this.i = true;
        com.smartdigimkt.c6.c cVar = new com.smartdigimkt.c6.c(this.c, new b());
        this.f = cVar;
        cVar.a(strF);
    }

    public void a(e eVar, String str) {
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            eVar.a("-3", "Local vast parse result is empty.");
            return;
        }
        try {
            jSONArray = new JSONArray(str);
        } catch (Throwable unused) {
            eVar.a("-3", "Local vast parse result fail.");
            jSONArray = null;
        }
        if (jSONArray == null) {
            return;
        }
        this.e = eVar;
        this.i = false;
        com.smartdigimkt.c6.c cVar = new com.smartdigimkt.c6.c(this.c, true, new c());
        this.f = cVar;
        cVar.a(jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.e6.a[] aVarArr, JSONArray jSONArray) {
        com.smartdigimkt.e6.b bVar;
        if (aVarArr == null) {
            e eVar = this.d;
            if (eVar != null) {
                eVar.a("-3", "Parsers results are null.");
                return;
            }
            return;
        }
        if (aVarArr.length != 2) {
            e eVar2 = this.d;
            if (eVar2 != null) {
                eVar2.a("-3", "2 VAST result parsers are required.");
                return;
            }
            return;
        }
        com.smartdigimkt.e6.b bVar2 = (com.smartdigimkt.e6.b) aVarArr[0];
        if (bVar2 != null && (bVar = (com.smartdigimkt.e6.b) aVarArr[1]) != null) {
            boolean zA = a(bVar2, bVar);
            jSONArray.length();
            e eVar3 = this.d;
            if (eVar3 != null) {
                if (zA) {
                    if (this.i) {
                        com.smartdigimkt.p6.b.b().a(this.a, this.c.i, jSONArray.toString());
                    }
                    this.d.a(this.b);
                    return;
                }
                eVar3.a("-3", "Do fillAdxOfferFormVast is fail.");
                return;
            }
            return;
        }
        e eVar4 = this.d;
        if (eVar4 != null) {
            eVar4.a("-3", "One of parsers is null.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0201 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020c A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0256 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029b A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b2 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bf A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cd A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d8 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e8 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:17:0x006f, B:36:0x00a5, B:38:0x00af, B:39:0x00b8, B:40:0x00c1, B:21:0x007d, B:24:0x0087, B:27:0x0091, B:45:0x00d4, B:48:0x00ed, B:51:0x0105, B:53:0x010b, B:66:0x014c, B:68:0x0152, B:69:0x0159, B:71:0x015f, B:72:0x016a, B:74:0x0174, B:76:0x017e, B:84:0x01aa, B:86:0x01bf, B:88:0x01c6, B:90:0x01cd, B:91:0x01d2, B:93:0x01d8, B:94:0x01e2, B:96:0x01e8, B:98:0x01ef, B:100:0x01f6, B:101:0x01fb, B:103:0x0201, B:104:0x0206, B:106:0x020c, B:107:0x0219, B:109:0x021f, B:111:0x022f, B:112:0x0237, B:115:0x023e, B:117:0x0250, B:119:0x0256, B:120:0x0263, B:122:0x0269, B:124:0x0279, B:125:0x0281, B:128:0x0288, B:129:0x0295, B:131:0x029b, B:132:0x02aa, B:134:0x02b2, B:136:0x02ba, B:138:0x02c0, B:139:0x02c8, B:141:0x02cd, B:144:0x02d4, B:145:0x02e3, B:148:0x02ea, B:149:0x02f9, B:152:0x0300, B:153:0x030f, B:156:0x0316, B:157:0x0324, B:160:0x032b, B:161:0x0339, B:164:0x0340, B:165:0x034e, B:168:0x0355, B:169:0x0363, B:172:0x036a, B:173:0x0378, B:176:0x037f, B:177:0x038c, B:178:0x0390, B:60:0x0121, B:62:0x0126, B:63:0x0137, B:65:0x0148), top: B:182:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(com.smartdigimkt.e6.b r22, com.smartdigimkt.e6.b r23) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.c6.d.a(com.smartdigimkt.e6.b, com.smartdigimkt.e6.b):boolean");
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strReplaceAll = h.b(str).replaceAll("<!DOCTYPE html>", "");
            return strReplaceAll.contains("<html") ? strReplaceAll : strReplaceAll.startsWith("<body") ? String.format(this.k, strReplaceAll) : String.format(this.j, strReplaceAll);
        } catch (Throwable unused) {
            return str;
        }
    }

    private String[] a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }
}
