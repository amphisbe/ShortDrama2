package com.smartdigimkt.d4;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.smartdigimkt.p4.f0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class d {
    private static final String a = "MediaCodecUtil";
    private static final String c = "OMX.MTK.AUDIO.DECODER.RAW";
    private static final SparseIntArray g;
    private static final SparseIntArray h;
    private static final String i = "avc1";
    private static final String j = "avc2";
    private static final Map<String, Integer> k;
    private static final String l = "hev1";
    private static final String m = "hvc1";
    private static final String b = "OMX.google.raw.decoder";
    private static final com.smartdigimkt.d4.a d = com.smartdigimkt.d4.a.d(b);
    private static final Pattern e = Pattern.compile("^\\D?(\\d+)$");
    private static final HashMap<b, List<com.smartdigimkt.d4.a>> f = new HashMap<>();
    private static int n = -1;

    public static final class b {
        public final String a;
        public final boolean b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.a, bVar.a) && this.b == bVar.b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            String str = this.a;
            return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.b ? 1231 : 1237);
        }

        public b(String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.d4.d$d, reason: collision with other inner class name */
    public interface InterfaceC0725d {
        int a();

        MediaCodecInfo a(int i);

        boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean b();
    }

    public static final class e implements InterfaceC0725d {
        private e() {
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public int a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public boolean b() {
            return false;
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public MediaCodecInfo a(int i) {
            return MediaCodecList.getCodecInfoAt(i);
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "video/avc".equals(str);
        }
    }

    public static final class f implements InterfaceC0725d {
        private final int a;
        private MediaCodecInfo[] b;

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public int a() {
            c();
            return this.b.length;
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public boolean b() {
            return true;
        }

        private void c() {
            if (this.b == null) {
                this.b = new MediaCodecList(this.a).getCodecInfos();
            }
        }

        public f(boolean z) {
            this.a = z ? 1 : 0;
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public MediaCodecInfo a(int i) {
            c();
            return this.b[i];
        }

        @Override // com.smartdigimkt.d4.d.InterfaceC0725d
        public boolean a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported("secure-playback");
        }
    }

    private static int a(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 25344;
        }
        switch (i2) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            default:
                return -1;
        }
    }

    public static synchronized List<com.smartdigimkt.d4.a> b(String str, boolean z) throws c {
        try {
            b bVar = new b(str, z);
            HashMap<b, List<com.smartdigimkt.d4.a>> map = f;
            List<com.smartdigimkt.d4.a> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            int i2 = f0.a;
            InterfaceC0725d fVar = i2 >= 21 ? new f(z) : new e();
            ArrayList<com.smartdigimkt.d4.a> arrayListA = a(bVar, fVar, str);
            if (z && arrayListA.isEmpty() && 21 <= i2 && i2 <= 23) {
                fVar = new e();
                arrayListA = a(bVar, fVar, str);
                if (!arrayListA.isEmpty()) {
                    String str2 = arrayListA.get(0).a;
                }
            }
            if ("audio/eac3-joc".equals(str)) {
                arrayListA.addAll(a(new b("audio/eac3", bVar.b), fVar, str));
            }
            a(arrayListA);
            List<com.smartdigimkt.d4.a> listUnmodifiableList = Collections.unmodifiableList(arrayListA);
            map.put(bVar, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        g = sparseIntArray;
        sparseIntArray.put(66, 1);
        sparseIntArray.put(77, 2);
        sparseIntArray.put(88, 4);
        sparseIntArray.put(100, 8);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        h = sparseIntArray2;
        sparseIntArray2.put(10, 1);
        sparseIntArray2.put(11, 4);
        sparseIntArray2.put(12, 8);
        sparseIntArray2.put(13, 16);
        sparseIntArray2.put(20, 32);
        sparseIntArray2.put(21, 64);
        sparseIntArray2.put(22, 128);
        sparseIntArray2.put(30, 256);
        sparseIntArray2.put(31, 512);
        sparseIntArray2.put(32, 1024);
        sparseIntArray2.put(40, 2048);
        sparseIntArray2.put(41, 4096);
        sparseIntArray2.put(42, 8192);
        sparseIntArray2.put(50, 16384);
        sparseIntArray2.put(51, 32768);
        sparseIntArray2.put(52, 65536);
        HashMap map = new HashMap();
        k = map;
        map.put("L30", 1);
        map.put("L60", 4);
        map.put("L63", 16);
        map.put("L90", 64);
        map.put("L93", 256);
        map.put("L120", 1024);
        map.put("L123", 4096);
        map.put("L150", 16384);
        map.put("L153", 65536);
        map.put("L156", 262144);
        map.put("L180", 1048576);
        map.put("L183", 4194304);
        map.put("L186", 16777216);
        map.put("H30", 2);
        map.put("H60", 8);
        map.put("H63", 32);
        map.put("H90", 128);
        map.put("H93", 512);
        map.put("H120", 2048);
        map.put("H123", 8192);
        map.put("H150", 32768);
        map.put("H153", 131072);
        map.put("H156", 524288);
        map.put("H180", 2097152);
        map.put("H183", 8388608);
        map.put("H186", 33554432);
    }

    public static com.smartdigimkt.d4.a a() {
        return d;
    }

    private d() {
    }

    @Nullable
    public static com.smartdigimkt.d4.a a(String str, boolean z) throws c {
        List<com.smartdigimkt.d4.a> listB = b(str, z);
        if (listB.isEmpty()) {
            return null;
        }
        return listB.get(0);
    }

    public static void c(String str, boolean z) {
        try {
            b(str, z);
        } catch (c unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<com.smartdigimkt.d4.a> a(com.smartdigimkt.d4.d.b r16, com.smartdigimkt.d4.d.InterfaceC0725d r17, java.lang.String r18) throws com.smartdigimkt.d4.d.c {
        /*
            r1 = r16
            r2 = r17
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L99
            r3.<init>()     // Catch: java.lang.Exception -> L99
            java.lang.String r4 = r1.a     // Catch: java.lang.Exception -> L99
            int r5 = r2.a()     // Catch: java.lang.Exception -> L99
            boolean r6 = r2.b()     // Catch: java.lang.Exception -> L99
            r8 = 0
        L14:
            if (r8 >= r5) goto L98
            android.media.MediaCodecInfo r9 = r2.a(r8)     // Catch: java.lang.Exception -> L99
            java.lang.String r10 = r9.getName()     // Catch: java.lang.Exception -> L99
            r11 = r18
            boolean r0 = a(r9, r10, r6, r11)     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto L92
            java.lang.String[] r12 = r9.getSupportedTypes()     // Catch: java.lang.Exception -> L99
            int r13 = r12.length     // Catch: java.lang.Exception -> L99
            r14 = 0
        L2c:
            if (r14 >= r13) goto L92
            r0 = r12[r14]     // Catch: java.lang.Exception -> L99
            boolean r15 = r0.equalsIgnoreCase(r4)     // Catch: java.lang.Exception -> L99
            if (r15 == 0) goto L8d
            android.media.MediaCodecInfo$CodecCapabilities r0 = r9.getCapabilitiesForType(r0)     // Catch: java.lang.Exception -> L4b
            boolean r15 = r2.a(r4, r0)     // Catch: java.lang.Exception -> L4b
            boolean r7 = a(r10)     // Catch: java.lang.Exception -> L4b
            if (r6 == 0) goto L4d
            boolean r2 = r1.b     // Catch: java.lang.Exception -> L4b
            if (r2 == r15) goto L49
            goto L4d
        L49:
            r2 = 0
            goto L54
        L4b:
            r0 = move-exception
            goto L7f
        L4d:
            if (r6 != 0) goto L5c
            boolean r2 = r1.b     // Catch: java.lang.Exception -> L5e
            if (r2 != 0) goto L5c
            goto L49
        L54:
            com.smartdigimkt.d4.a r0 = com.smartdigimkt.d4.a.a(r10, r4, r0, r7, r2)     // Catch: java.lang.Exception -> L4b
            r3.add(r0)     // Catch: java.lang.Exception -> L4b
            goto L8d
        L5c:
            r2 = 0
            goto L61
        L5e:
            r0 = move-exception
            r2 = 0
            goto L7f
        L61:
            if (r6 != 0) goto L8d
            if (r15 == 0) goto L8d
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4b
            r15.<init>()     // Catch: java.lang.Exception -> L4b
            r15.append(r10)     // Catch: java.lang.Exception -> L4b
            java.lang.String r2 = ".secure"
            r15.append(r2)     // Catch: java.lang.Exception -> L4b
            java.lang.String r2 = r15.toString()     // Catch: java.lang.Exception -> L4b
            r15 = 1
            com.smartdigimkt.d4.a r0 = com.smartdigimkt.d4.a.a(r2, r4, r0, r7, r15)     // Catch: java.lang.Exception -> L4b
            r3.add(r0)     // Catch: java.lang.Exception -> L4b
            goto L98
        L7f:
            int r2 = com.smartdigimkt.p4.f0.a     // Catch: java.lang.Exception -> L99
            r7 = 23
            if (r2 > r7) goto L8c
            boolean r2 = r3.isEmpty()     // Catch: java.lang.Exception -> L99
            if (r2 != 0) goto L8c
            goto L8d
        L8c:
            throw r0     // Catch: java.lang.Exception -> L99
        L8d:
            int r14 = r14 + 1
            r2 = r17
            goto L2c
        L92:
            int r8 = r8 + 1
            r2 = r17
            goto L14
        L98:
            return r3
        L99:
            r0 = move-exception
            com.smartdigimkt.d4.d$c r1 = new com.smartdigimkt.d4.d$c
            r2 = 0
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.d4.d.a(com.smartdigimkt.d4.d$b, com.smartdigimkt.d4.d$d, java.lang.String):java.util.ArrayList");
    }

    public static int b() throws c {
        if (n == -1) {
            int iMax = 0;
            com.smartdigimkt.d4.a aVarA = a("video/avc", false);
            if (aVarA != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrB = aVarA.b();
                int length = codecProfileLevelArrB.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(a(codecProfileLevelArrB[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, f0.a >= 21 ? 345600 : AdConfig.DEFAULT_PING_V2_EXPIRY_HIGH);
            }
            n = iMax;
        }
        return n;
    }

    private static boolean a(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i2 = f0.a;
        if (i2 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i2 < 18 && "OMX.SEC.MP3.Decoder".equals(str)) {
            return false;
        }
        if (i2 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = f0.b;
            if ("a70".equals(str3) || ("Xiaomi".equals(f0.c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = f0.b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i2 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = f0.b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i2 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(f0.c))) {
            String str6 = f0.b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i2 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(f0.c)) {
            String str7 = f0.b;
            if (str7.startsWith(com.smartdigimkt.b0.a.S) || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i2 <= 19 && f0.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return ("audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static Pair<Integer, Integer> b(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2) {
        }
        return null;
    }

    private static Pair<Integer, Integer> b(String str, String[] strArr) {
        int i2;
        if (strArr.length < 4) {
            return null;
        }
        Matcher matcher = e.matcher(strArr[1]);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i2 = 1;
        } else {
            if (!"2".equals(strGroup)) {
                return null;
            }
            i2 = 2;
        }
        Integer num = k.get(strArr[3]);
        if (num == null) {
            matcher.group(1);
            return null;
        }
        return new Pair<>(Integer.valueOf(i2), num);
    }

    private static void a(List<com.smartdigimkt.d4.a> list) {
        if (f0.a < 26) {
            if (list.size() <= 1 || !c.equals(list.get(0).a)) {
                return;
            }
            for (int i2 = 1; i2 < list.size(); i2++) {
                com.smartdigimkt.d4.a aVar = list.get(i2);
                if (b.equals(aVar.a)) {
                    list.remove(i2);
                    list.add(0, aVar);
                    return;
                }
            }
        }
    }

    private static boolean a(String str) {
        if (f0.a > 22) {
            return false;
        }
        String str2 = f0.d;
        if ("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) {
            return "OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str);
        }
        return false;
    }

    private static Pair<Integer, Integer> a(String str, String[] strArr) {
        Integer numValueOf;
        Integer numValueOf2;
        int i2;
        if (strArr.length < 2) {
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1].substring(0, 2), 16));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[1].substring(4), 16));
            } else {
                if (strArr.length < 3) {
                    return null;
                }
                numValueOf = Integer.valueOf(Integer.parseInt(strArr[1]));
                numValueOf2 = Integer.valueOf(Integer.parseInt(strArr[2]));
            }
            int i3 = g.get(numValueOf.intValue(), -1);
            if (i3 == -1 || (i2 = h.get(numValueOf2.intValue(), -1)) == -1) {
                return null;
            }
            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i2));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
