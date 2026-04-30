package com.bytedance.sdk.openadsdk.mediation.Ofk;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.Is.ED;
import com.safedk.android.internal.partials.PangleNetworkBridge;
import com.smartdigimkt.b0.a;
import com.smartdigimkt.n8.g;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class gb implements Ofk {
    public final String gb;
    public final JSONObject pFY;
    private static final SimpleDateFormat gq = new SimpleDateFormat(g.a, Locale.US);
    public static final String ax = UUID.randomUUID().toString();

    /* JADX WARN: Removed duplicated region for block: B:103:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0243 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026e A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0344 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x034e A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035c A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0370 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0389 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03a7 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03b1 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03c6 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03d7 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e2 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03f8 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0200 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0217 A[Catch: all -> 0x01f7, TryCatch #4 {all -> 0x01f7, blocks: (B:64:0x018c, B:66:0x0194, B:68:0x019c, B:70:0x01a4, B:72:0x01ac, B:74:0x01b4, B:76:0x01bc, B:78:0x01c4, B:80:0x01cc, B:82:0x01d4, B:84:0x01dc, B:86:0x01e4, B:108:0x0266, B:110:0x026e, B:112:0x0276, B:114:0x027e, B:116:0x0288, B:118:0x0290, B:120:0x029a, B:122:0x02a4, B:124:0x02ae, B:126:0x02b6, B:128:0x02be, B:130:0x02c6, B:132:0x02ce, B:134:0x02d6, B:136:0x02de, B:138:0x02e8, B:140:0x02f2, B:142:0x02fc, B:144:0x0306, B:146:0x0310, B:148:0x031a, B:150:0x0324, B:155:0x0335, B:157:0x0344, B:158:0x034e, B:159:0x0354, B:161:0x035c, B:163:0x0366, B:165:0x0370, B:167:0x038b, B:166:0x0389, B:168:0x038e, B:170:0x03a7, B:172:0x03be, B:174:0x03c6, B:175:0x03cf, B:177:0x03d7, B:178:0x03de, B:180:0x03e2, B:182:0x03e8, B:183:0x03f2, B:185:0x03f8, B:188:0x040c, B:195:0x0421, B:171:0x03b1, B:94:0x0200, B:97:0x020b, B:99:0x0217, B:104:0x0238, B:106:0x0243, B:107:0x0258), top: B:230:0x018c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject ax(android.content.Context r25, com.bytedance.sdk.openadsdk.mediation.Ofk.ax r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instruction units count: 1245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Ofk.gb.ax(android.content.Context, com.bytedance.sdk.openadsdk.mediation.Ofk.ax, org.json.JSONObject):org.json.JSONObject");
    }

    public static gb gb(Context context, ax axVar, JSONObject jSONObject) {
        return new gb(UUID.randomUUID().toString(), pFY(context, axVar, jSONObject));
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.Ofk
    public long pFY() {
        JSONObject jSONObject = this.pFY;
        if (jSONObject == null) {
            return 0L;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.has("params") ? this.pFY.optJSONObject("params") : this.pFY;
        if (jSONObjectOptJSONObject == null) {
            return 0L;
        }
        String strOptString = jSONObjectOptJSONObject.optString("event_extra");
        if (TextUtils.isEmpty(strOptString)) {
            return 0L;
        }
        try {
            return PangleNetworkBridge.jsonObjectInit(strOptString).optLong("eventIndex");
        } catch (JSONException unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.Ofk
    public JSONObject gb(String str) {
        return this.pFY;
    }

    public String toString() {
        return "AdEvent{localId='" + this.gb + "', event=" + this.pFY + AbstractJsonLexerKt.END_OBJ;
    }

    public gb(String str, JSONObject jSONObject) {
        this.gb = str;
        this.pFY = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.Ofk
    public long gb() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = this.pFY;
        if (jSONObject == null) {
            return 0L;
        }
        if (jSONObject.has("params")) {
            jSONObjectOptJSONObject = this.pFY.optJSONObject("params");
        } else {
            jSONObjectOptJSONObject = this.pFY;
        }
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optLong("timestamp");
        }
        return 0L;
    }

    public static JSONObject pFY(Context context, ax axVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("event", axVar.gb);
            jSONObject2.putOpt("params", jSONObject);
            jSONObject2.putOpt(a.W, Integer.valueOf(gq.gb(context)));
            jSONObject2.putOpt("datetime", gq.format(new Date()));
            return jSONObject2;
        } catch (Exception e) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("event_extra");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObjectJsonObjectInit = PangleNetworkBridge.jsonObjectInit(strOptString);
                        jSONObjectJsonObjectInit.putOpt("v3_err_msg", e.toString());
                        jSONObjectOptJSONObject.putOpt("event_extra", jSONObjectJsonObjectInit.toString());
                    }
                }
                if (axVar != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("v3_eventId", axVar.Wm.get("event_id"));
                    jSONObject3.putOpt("v3_err_msg", e.toString());
                    ED.gb(jSONObject3);
                }
            } catch (Throwable unused) {
            }
            return jSONObject2;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Ofk.Ofk
    public boolean ax() {
        HashSet<String> hashSetCJb;
        if (this.pFY == null) {
            return false;
        }
        if (com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().ax()) {
            hashSetCJb = com.bytedance.sdk.openadsdk.mediation.Rct.jK.jK.gb().gq().Db();
        } else {
            hashSetCJb = com.bytedance.sdk.openadsdk.mediation.gq.gb.ax().CJb();
        }
        if (hashSetCJb == null) {
            return false;
        }
        String strOptString = this.pFY.optString("event");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        return hashSetCJb.contains(strOptString);
    }
}
