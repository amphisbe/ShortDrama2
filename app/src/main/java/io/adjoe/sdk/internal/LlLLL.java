package io.adjoe.sdk.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import io.adjoe.core.net.k0;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.DeviceStatusService;
import io.adjoe.sdk.internal.b1;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p034Il.C1iIl;
import p034Il.iIlL1;
import p034Il.iLiLI;
import p034Il.l1IIi1;
import p139il1Li.ILLIi;
import p139il1Li.l;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LlLLL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f30595I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30596IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final llI f30597ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f15922IL;

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.L丨lLLL$IL1Iii */
    public static final class IL1Iii extends Lambda implements Function0 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ String f15923L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ PlaytimeOptions f15925;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL1Iii(PlaytimeOptions playtimeOptions, String str) {
            super(0);
            this.f15925 = playtimeOptions;
            this.f15923L11 = str;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:(4:65|239|66|67)(2:71|(1:73)(2:74|(1:76)(2:77|(1:79)(2:80|(1:82)(2:83|(20:85|(1:87)(1:88)|(1:90)|91|(1:99)|241|100|232|101|102|234|103|(3:105|106|107)(2:111|(1:113)(2:114|(1:116)(2:117|(1:119)(2:120|(1:122)(2:123|(10:125|(1:127)(1:128)|(1:130)|131|135|(6:137|(8:139|235|140|230|(2:142|143)(2:151|(1:153)(2:154|(1:156)(2:157|(1:159)(2:160|(1:162)(2:163|(6:165|(1:167)(1:168)|(1:170)|171|177|(1:179))(2:172|173))))))|144|177|(0))(1:180)|181|(1:183)(1:184)|185|243)(1:186)|187|(1:189)(1:190)|191|244)(2:132|133))))))|108|135|(0)(0)|187|(0)(0)|191|244)(2:92|93))))))|232|101|102|234|103|(0)(0)|108|135|(0)(0)|187|(0)(0)|191|244) */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x02b0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:134:0x034e, code lost:
        
            r0.printStackTrace();
            r3 = r3;
            r15 = r15;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:105:0x02a6  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x02b3 A[Catch: Exception -> 0x002c, 丨ili丨 -> 0x0030, AdjoeProtectionNativeException -> 0x0034, ClassCastException -> 0x02b0, TryCatch #2 {Exception -> 0x002c, blocks: (B:3:0x0018, B:5:0x0027, B:12:0x0038, B:14:0x0045, B:16:0x004b, B:18:0x0067, B:20:0x0075, B:52:0x0131, B:54:0x0137, B:55:0x0142, B:57:0x0151, B:59:0x016c, B:61:0x0172, B:62:0x0177, B:63:0x018a, B:66:0x0199, B:67:0x019d, B:100:0x025d, B:101:0x0266, B:102:0x0281, B:103:0x0298, B:106:0x02a7, B:107:0x02ab, B:135:0x0351, B:137:0x035a, B:139:0x0366, B:140:0x0374, B:111:0x02b3, B:113:0x02bd, B:114:0x02c9, B:116:0x02d3, B:117:0x02dd, B:119:0x02e7, B:120:0x02f4, B:122:0x02fe, B:123:0x030b, B:125:0x0315, B:127:0x0319, B:130:0x0320, B:131:0x0324, B:132:0x0331, B:133:0x034d, B:134:0x034e, B:97:0x0244, B:99:0x024c, B:71:0x01a5, B:73:0x01af, B:74:0x01bb, B:76:0x01c5, B:77:0x01d1, B:79:0x01db, B:80:0x01e8, B:82:0x01f2, B:83:0x01fb, B:85:0x0205, B:87:0x0209, B:90:0x0210, B:91:0x0214, B:92:0x0221, B:93:0x023d, B:94:0x023e, B:24:0x0085, B:26:0x008f, B:27:0x009b, B:29:0x00a5, B:30:0x00b1, B:32:0x00bb, B:33:0x00c8, B:36:0x00d7, B:51:0x012d, B:39:0x00e5, B:41:0x00f2, B:43:0x00f6, B:46:0x00fd, B:47:0x0101, B:49:0x0110, B:50:0x012c), top: B:231:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x035a A[Catch: Exception -> 0x002c, 丨ili丨 -> 0x0030, AdjoeProtectionNativeException -> 0x0034, TryCatch #2 {Exception -> 0x002c, blocks: (B:3:0x0018, B:5:0x0027, B:12:0x0038, B:14:0x0045, B:16:0x004b, B:18:0x0067, B:20:0x0075, B:52:0x0131, B:54:0x0137, B:55:0x0142, B:57:0x0151, B:59:0x016c, B:61:0x0172, B:62:0x0177, B:63:0x018a, B:66:0x0199, B:67:0x019d, B:100:0x025d, B:101:0x0266, B:102:0x0281, B:103:0x0298, B:106:0x02a7, B:107:0x02ab, B:135:0x0351, B:137:0x035a, B:139:0x0366, B:140:0x0374, B:111:0x02b3, B:113:0x02bd, B:114:0x02c9, B:116:0x02d3, B:117:0x02dd, B:119:0x02e7, B:120:0x02f4, B:122:0x02fe, B:123:0x030b, B:125:0x0315, B:127:0x0319, B:130:0x0320, B:131:0x0324, B:132:0x0331, B:133:0x034d, B:134:0x034e, B:97:0x0244, B:99:0x024c, B:71:0x01a5, B:73:0x01af, B:74:0x01bb, B:76:0x01c5, B:77:0x01d1, B:79:0x01db, B:80:0x01e8, B:82:0x01f2, B:83:0x01fb, B:85:0x0205, B:87:0x0209, B:90:0x0210, B:91:0x0214, B:92:0x0221, B:93:0x023d, B:94:0x023e, B:24:0x0085, B:26:0x008f, B:27:0x009b, B:29:0x00a5, B:30:0x00b1, B:32:0x00bb, B:33:0x00c8, B:36:0x00d7, B:51:0x012d, B:39:0x00e5, B:41:0x00f2, B:43:0x00f6, B:46:0x00fd, B:47:0x0101, B:49:0x0110, B:50:0x012c), top: B:231:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:179:0x043f  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0467  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0472 A[Catch: Exception -> 0x038c, 丨ili丨 -> 0x038f, AdjoeProtectionNativeException -> 0x0513, TryCatch #10 {AdjoeProtectionNativeException -> 0x0513, blocks: (B:66:0x0199, B:106:0x02a7, B:143:0x0383, B:177:0x0436, B:187:0x0468, B:189:0x0472, B:191:0x0478, B:181:0x0441, B:183:0x045d, B:185:0x0463, B:176:0x0433, B:151:0x0395, B:153:0x03a0, B:154:0x03ac, B:156:0x03b6, B:157:0x03c0, B:159:0x03ca, B:160:0x03d7, B:162:0x03e1, B:163:0x03ee, B:165:0x03f8, B:167:0x03fc, B:170:0x0403, B:171:0x0407, B:172:0x0414, B:173:0x0430, B:193:0x047d, B:195:0x0486, B:197:0x0490, B:199:0x0496, B:201:0x049a), top: B:239:0x0199 }] */
        /* JADX WARN: Removed duplicated region for block: B:190:0x0477  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0137 A[Catch: Exception -> 0x002c, 丨ili丨 -> 0x0030, AdjoeProtectionNativeException -> 0x0034, TryCatch #2 {Exception -> 0x002c, blocks: (B:3:0x0018, B:5:0x0027, B:12:0x0038, B:14:0x0045, B:16:0x004b, B:18:0x0067, B:20:0x0075, B:52:0x0131, B:54:0x0137, B:55:0x0142, B:57:0x0151, B:59:0x016c, B:61:0x0172, B:62:0x0177, B:63:0x018a, B:66:0x0199, B:67:0x019d, B:100:0x025d, B:101:0x0266, B:102:0x0281, B:103:0x0298, B:106:0x02a7, B:107:0x02ab, B:135:0x0351, B:137:0x035a, B:139:0x0366, B:140:0x0374, B:111:0x02b3, B:113:0x02bd, B:114:0x02c9, B:116:0x02d3, B:117:0x02dd, B:119:0x02e7, B:120:0x02f4, B:122:0x02fe, B:123:0x030b, B:125:0x0315, B:127:0x0319, B:130:0x0320, B:131:0x0324, B:132:0x0331, B:133:0x034d, B:134:0x034e, B:97:0x0244, B:99:0x024c, B:71:0x01a5, B:73:0x01af, B:74:0x01bb, B:76:0x01c5, B:77:0x01d1, B:79:0x01db, B:80:0x01e8, B:82:0x01f2, B:83:0x01fb, B:85:0x0205, B:87:0x0209, B:90:0x0210, B:91:0x0214, B:92:0x0221, B:93:0x023d, B:94:0x023e, B:24:0x0085, B:26:0x008f, B:27:0x009b, B:29:0x00a5, B:30:0x00b1, B:32:0x00bb, B:33:0x00c8, B:36:0x00d7, B:51:0x012d, B:39:0x00e5, B:41:0x00f2, B:43:0x00f6, B:46:0x00fd, B:47:0x0101, B:49:0x0110, B:50:0x012c), top: B:231:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0151 A[Catch: Exception -> 0x002c, 丨ili丨 -> 0x0030, AdjoeProtectionNativeException -> 0x0034, TryCatch #2 {Exception -> 0x002c, blocks: (B:3:0x0018, B:5:0x0027, B:12:0x0038, B:14:0x0045, B:16:0x004b, B:18:0x0067, B:20:0x0075, B:52:0x0131, B:54:0x0137, B:55:0x0142, B:57:0x0151, B:59:0x016c, B:61:0x0172, B:62:0x0177, B:63:0x018a, B:66:0x0199, B:67:0x019d, B:100:0x025d, B:101:0x0266, B:102:0x0281, B:103:0x0298, B:106:0x02a7, B:107:0x02ab, B:135:0x0351, B:137:0x035a, B:139:0x0366, B:140:0x0374, B:111:0x02b3, B:113:0x02bd, B:114:0x02c9, B:116:0x02d3, B:117:0x02dd, B:119:0x02e7, B:120:0x02f4, B:122:0x02fe, B:123:0x030b, B:125:0x0315, B:127:0x0319, B:130:0x0320, B:131:0x0324, B:132:0x0331, B:133:0x034d, B:134:0x034e, B:97:0x0244, B:99:0x024c, B:71:0x01a5, B:73:0x01af, B:74:0x01bb, B:76:0x01c5, B:77:0x01d1, B:79:0x01db, B:80:0x01e8, B:82:0x01f2, B:83:0x01fb, B:85:0x0205, B:87:0x0209, B:90:0x0210, B:91:0x0214, B:92:0x0221, B:93:0x023d, B:94:0x023e, B:24:0x0085, B:26:0x008f, B:27:0x009b, B:29:0x00a5, B:30:0x00b1, B:32:0x00bb, B:33:0x00c8, B:36:0x00d7, B:51:0x012d, B:39:0x00e5, B:41:0x00f2, B:43:0x00f6, B:46:0x00fd, B:47:0x0101, B:49:0x0110, B:50:0x012c), top: B:231:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0177 A[Catch: Exception -> 0x002c, 丨ili丨 -> 0x0030, AdjoeProtectionNativeException -> 0x0034, TRY_LEAVE, TryCatch #2 {Exception -> 0x002c, blocks: (B:3:0x0018, B:5:0x0027, B:12:0x0038, B:14:0x0045, B:16:0x004b, B:18:0x0067, B:20:0x0075, B:52:0x0131, B:54:0x0137, B:55:0x0142, B:57:0x0151, B:59:0x016c, B:61:0x0172, B:62:0x0177, B:63:0x018a, B:66:0x0199, B:67:0x019d, B:100:0x025d, B:101:0x0266, B:102:0x0281, B:103:0x0298, B:106:0x02a7, B:107:0x02ab, B:135:0x0351, B:137:0x035a, B:139:0x0366, B:140:0x0374, B:111:0x02b3, B:113:0x02bd, B:114:0x02c9, B:116:0x02d3, B:117:0x02dd, B:119:0x02e7, B:120:0x02f4, B:122:0x02fe, B:123:0x030b, B:125:0x0315, B:127:0x0319, B:130:0x0320, B:131:0x0324, B:132:0x0331, B:133:0x034d, B:134:0x034e, B:97:0x0244, B:99:0x024c, B:71:0x01a5, B:73:0x01af, B:74:0x01bb, B:76:0x01c5, B:77:0x01d1, B:79:0x01db, B:80:0x01e8, B:82:0x01f2, B:83:0x01fb, B:85:0x0205, B:87:0x0209, B:90:0x0210, B:91:0x0214, B:92:0x0221, B:93:0x023d, B:94:0x023e, B:24:0x0085, B:26:0x008f, B:27:0x009b, B:29:0x00a5, B:30:0x00b1, B:32:0x00bb, B:33:0x00c8, B:36:0x00d7, B:51:0x012d, B:39:0x00e5, B:41:0x00f2, B:43:0x00f6, B:46:0x00fd, B:47:0x0101, B:49:0x0110, B:50:0x012c), top: B:231:0x0018 }] */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Class] */
        /* JADX WARN: Type inference failed for: r14v23 */
        /* JADX WARN: Type inference failed for: r14v27 */
        /* JADX WARN: Type inference failed for: r14v28 */
        /* JADX WARN: Type inference failed for: r14v29 */
        /* JADX WARN: Type inference failed for: r14v3 */
        /* JADX WARN: Type inference failed for: r14v30 */
        /* JADX WARN: Type inference failed for: r14v31 */
        /* JADX WARN: Type inference failed for: r14v32 */
        /* JADX WARN: Type inference failed for: r14v4, types: [io.adjoe.sdk.PlaytimeParams] */
        /* JADX WARN: Type inference failed for: r14v6 */
        /* JADX WARN: Type inference failed for: r14v7, types: [io.adjoe.sdk.PlaytimeParams] */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v15 */
        /* JADX WARN: Type inference failed for: r15v17 */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v19 */
        /* JADX WARN: Type inference failed for: r15v2 */
        /* JADX WARN: Type inference failed for: r15v20 */
        /* JADX WARN: Type inference failed for: r15v21 */
        /* JADX WARN: Type inference failed for: r15v22 */
        /* JADX WARN: Type inference failed for: r15v23 */
        /* JADX WARN: Type inference failed for: r15v24 */
        /* JADX WARN: Type inference failed for: r15v25 */
        /* JADX WARN: Type inference failed for: r15v34 */
        /* JADX WARN: Type inference failed for: r15v35 */
        /* JADX WARN: Type inference failed for: r15v36 */
        /* JADX WARN: Type inference failed for: r15v37 */
        /* JADX WARN: Type inference failed for: r15v38 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v5 */
        /* JADX WARN: Type inference failed for: r15v50 */
        /* JADX WARN: Type inference failed for: r15v51 */
        /* JADX WARN: Type inference failed for: r15v52 */
        /* JADX WARN: Type inference failed for: r15v53 */
        /* JADX WARN: Type inference failed for: r15v62 */
        /* JADX WARN: Type inference failed for: r15v67 */
        /* JADX WARN: Type inference failed for: r15v68 */
        /* JADX WARN: Type inference failed for: r15v69 */
        /* JADX WARN: Type inference failed for: r15v70 */
        /* JADX WARN: Type inference failed for: r15v71 */
        /* JADX WARN: Type inference failed for: r15v72 */
        /* JADX WARN: Type inference failed for: r15v73 */
        /* JADX WARN: Type inference failed for: r15v74 */
        /* JADX WARN: Type inference failed for: r15v75 */
        /* JADX WARN: Type inference failed for: r15v76 */
        /* JADX WARN: Type inference failed for: r15v77 */
        /* JADX WARN: Type inference failed for: r15v78 */
        /* JADX WARN: Type inference failed for: r15v79 */
        /* JADX WARN: Type inference failed for: r15v81 */
        /* JADX WARN: Type inference failed for: r15v82 */
        /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21, types: [io.adjoe.sdk.PlaytimeParams] */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v25, types: [io.adjoe.sdk.PlaytimeParams] */
        /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v30 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v37 */
        /* JADX WARN: Type inference failed for: r3v38 */
        /* JADX WARN: Type inference failed for: r3v39 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Long] */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29 */
        /* JADX WARN: Type inference failed for: r4v30 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() {
            /*
                Method dump skipped, instruction units count: 1331
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.LlLLL.IL1Iii.a():void");
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public LlLLL(Context context, llI sharedPref, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPref, "sharedPref");
        this.f30596IL1Iii = context;
        this.f30597ILil = sharedPref;
        this.f30595I1I = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Ilil(io.adjoe.sdk.internal.LlLLL r21, io.adjoe.sdk.PlaytimeOptions r22) {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.LlLLL.Ilil(io.adjoe.sdk.internal.L丨lLLL, io.adjoe.sdk.PlaytimeOptions):void");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final void m10873L11I(LlLLL llLLL, Context context) {
        llLLL.getClass();
        lLi1LL.f30650IL1Iii.IL1Iii(context);
        try {
            Intent intent = new Intent(context, (Class<?>) DeviceStatusService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                context.getApplicationContext().bindService(intent, new DeviceStatusService.ILil(), 1);
            }
            context.startService(intent);
            iIlL1.m1228L11I("Initializer", "Started DeviceStatusService");
        } catch (Exception e) {
            iIlL1.m1231il("Initializer", "Could not start DeviceStatusService", e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final void m10874lLi1LL(LlLLL llLLL, String str) {
        if (str == null) {
            str = "Java";
        }
        iLiLI.ILil(llLLL.f30596IL1Iii, str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10876iILLL1(String sdkHash, PlaytimeOptions playtimeOptions) {
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        this.f15922IL = System.currentTimeMillis();
        if (!p139il1Li.IL1Iii.f30775IL1Iii.m11079IL()) {
            this.f30597ILil.m10916lLi1LL("aj", UUID.randomUUID().toString());
        }
        try {
            l1IIi1.IL1Iii();
        } catch (Exception e) {
            iIlL1.m1230lLi1LL("Pokemon", e);
        }
        l.I1I(new C1iIl(this));
        l.I1I(new IL1Iii(playtimeOptions, sdkHash));
    }

    public static final void I1I(LlLLL llLLL, Context context, PlaytimeException playtimeException, PlaytimeParams playtimeParams) {
        llLLL.getClass();
        b1.b bVar = b1.b.a;
        iILLL1.IL1Iii();
        p139il1Li.IL1Iii.f30775IL1Iii.I1I(playtimeException);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String message = playtimeException.getMessage();
        if (message != null) {
            linkedHashMap.put("ErrorMessage", message);
        }
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        linkedHashMap2.put("duration", Long.valueOf(System.currentTimeMillis() - llLLL.f15922IL));
        try {
            C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("init_finished_error", k0.c, linkedHashMap2, linkedHashMap, playtimeParams));
        } catch (Exception e) {
            iIlL1.m1231il("Initializer", "Exception while sending user event", e);
        }
        if (!Intrinsics.areEqual(playtimeException.getMessage(), "not available for this user") && !ILLIi.IL1Iii(playtimeException, GooglePlayServicesNotAvailableException.class) && !ILLIi.IL1Iii(playtimeException, GooglePlayServicesRepairableException.class) && !ILLIi.IL1Iii(playtimeException, TimeoutException.class) && !ILLIi.IL1Iii(playtimeException, SocketTimeoutException.class) && !ILLIi.IL1Iii(playtimeException, SSLHandshakeException.class) && !ILLIi.IL1Iii(playtimeException, ConnectException.class)) {
            Intrinsics.checkNotNullParameter("init", "category");
            new iIi1("init", null).ILil("Error while initializing the SDK").m10884iILLL1(playtimeException).m10883IiL();
        }
    }

    public static final void ILil(LlLLL llLLL, Context context) {
        llLLL.getClass();
        I11L.m10824lIlii(context);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final void m10871IL(LlLLL llLLL, Context context, PlaytimeParams playtimeParams) {
        llLLL.getClass();
        iIlL1.ILil("Initialized successfully.");
        b1.b bVar = b1.b.a;
        iILLL1.ILil();
        p139il1Li.IL1Iii.f30775IL1Iii.m11080IiL();
        HashMap map = new HashMap();
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        map.put("duration", Long.valueOf(System.currentTimeMillis() - llLLL.f15922IL));
        try {
            C3402ILl.Ilil().ILil(context, new p139il1Li.LL1IL("init_finished", k0.c, map, new HashMap(), playtimeParams));
        } catch (Exception e) {
            iIlL1.m1231il("Initializer", "Exception while sending user event", e);
        }
    }
}
