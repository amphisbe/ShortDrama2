package com.smartdigimkt.p4;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class o {
    public static final String A = "audio/eac3";
    public static final String B = "audio/eac3-joc";
    public static final String C = "audio/true-hd";
    public static final String D = "audio/vnd.dts";
    public static final String E = "audio/vnd.dts.hd";
    public static final String F = "audio/vnd.dts.hd;profile=lbr";
    public static final String G = "audio/vorbis";
    public static final String H = "audio/opus";
    public static final String I = "audio/3gpp";
    public static final String J = "audio/amr-wb";
    public static final String K = "audio/flac";
    public static final String L = "audio/alac";
    public static final String M = "audio/gsm";
    public static final String N = "audio/x-unknown";
    public static final String O = "text/vtt";
    public static final String P = "text/x-ssa";
    public static final String Q = "application/mp4";
    public static final String R = "application/webm";
    public static final String S = "application/dash+xml";
    public static final String T = "application/x-mpegURL";
    public static final String U = "application/vnd.ms-sstr+xml";
    public static final String V = "application/id3";
    public static final String W = "application/cea-608";
    public static final String X = "application/cea-708";
    public static final String Y = "application/x-subrip";
    public static final String Z = "application/ttml+xml";
    public static final String a = "video";
    public static final String a0 = "application/x-quicktime-tx3g";
    public static final String b = "audio";
    public static final String b0 = "application/x-mp4-vtt";
    public static final String c = "text";
    public static final String c0 = "application/x-mp4-cea-608";
    public static final String d = "application";
    public static final String d0 = "application/x-rawcc";
    public static final String e = "video/mp4";
    public static final String e0 = "application/vobsub";
    public static final String f = "video/webm";
    public static final String f0 = "application/pgs";
    public static final String g = "video/3gpp";
    public static final String g0 = "application/x-scte35";
    public static final String h = "video/avc";
    public static final String h0 = "application/x-camera-motion";
    public static final String i = "video/hevc";
    public static final String i0 = "application/x-emsg";
    public static final String j = "video/x-vnd.on2.vp8";
    public static final String j0 = "application/dvbsubs";
    public static final String k = "video/x-vnd.on2.vp9";
    public static final String k0 = "application/x-exif";
    public static final String l = "video/mp4v-es";
    private static final ArrayList<a> l0 = new ArrayList<>();
    public static final String m = "video/mpeg";
    public static final String n = "video/mpeg2";
    public static final String o = "video/wvc1";
    public static final String p = "video/x-unknown";
    public static final String q = "audio/mp4";
    public static final String r = "audio/mp4a-latm";
    public static final String s = "audio/webm";
    public static final String t = "audio/mpeg";
    public static final String u = "audio/mpeg-L1";
    public static final String v = "audio/mpeg-L2";
    public static final String w = "audio/raw";
    public static final String x = "audio/g711-alaw";
    public static final String y = "audio/g711-mlaw";
    public static final String z = "audio/ac3";

    public static void a(String str, String str2, int i2) {
        a aVar = new a(str, str2, i2);
        int size = l0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            ArrayList<a> arrayList = l0;
            if (str.equals(arrayList.get(i3).a)) {
                arrayList.remove(i3);
                break;
            }
            i3++;
        }
        l0.add(aVar);
    }

    public static int c(String str) {
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/eac3":
                return 6;
            case "audio/vnd.dts":
                return 7;
            case "audio/ac3":
                return 5;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    @Nullable
    public static String d(@Nullable String str) {
        String strA = null;
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("avc1") || strTrim.startsWith("avc3")) {
            return "video/avc";
        }
        if (strTrim.startsWith("hev1") || strTrim.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strTrim.startsWith("vp9") || strTrim.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strTrim.startsWith("vp8") || strTrim.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (!strTrim.startsWith("mp4a")) {
            return (strTrim.startsWith("ac-3") || strTrim.startsWith("dac3")) ? "audio/ac3" : (strTrim.startsWith("ec-3") || strTrim.startsWith("dec3")) ? "audio/eac3" : strTrim.startsWith("ec+3") ? "audio/eac3-joc" : (strTrim.startsWith("dtsc") || strTrim.startsWith("dtse")) ? "audio/vnd.dts" : (strTrim.startsWith("dtsh") || strTrim.startsWith("dtsl")) ? "audio/vnd.dts.hd" : strTrim.startsWith("opus") ? "audio/opus" : strTrim.startsWith("vorbis") ? "audio/vorbis" : b(strTrim);
        }
        if (strTrim.startsWith("mp4a.")) {
            String strSubstring = strTrim.substring(5);
            if (strSubstring.length() >= 2) {
                try {
                    strA = a(Integer.parseInt(f0.l(strSubstring.substring(0, 2)), 16));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return strA == null ? "audio/mp4a-latm" : strA;
    }

    @Nullable
    public static String i(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : f0.a(str, ",")) {
            String strD = d(str2);
            if (strD != null && m(strD)) {
                return strD;
            }
        }
        return null;
    }

    public static final class a {
        public final String a;
        public final String b;
        public final int c;

        public a(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = i;
        }
    }

    @Nullable
    private static String b(String str) {
        int size = l0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = l0.get(i2);
            if (str.startsWith(aVar.b)) {
                return aVar.a;
            }
        }
        return null;
    }

    @Nullable
    private static String e(@Nullable String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            return str.substring(0, iIndexOf);
        }
        throw new IllegalArgumentException("Invalid mime type: " + str);
    }

    private static int g(String str) {
        int size = l0.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = l0.get(i2);
            if (str.equals(aVar.a)) {
                return aVar.c;
            }
        }
        return -1;
    }

    private o() {
    }

    public static int f(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (k(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (!l(str) && !"application/cea-608".equals(str) && !"application/cea-708".equals(str) && !"application/x-mp4-cea-608".equals(str) && !"application/x-subrip".equals(str) && !"application/ttml+xml".equals(str) && !"application/x-quicktime-tx3g".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/x-rawcc".equals(str) && !"application/vobsub".equals(str) && !"application/pgs".equals(str) && !"application/dvbsubs".equals(str)) {
            if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-camera-motion".equals(str)) {
                return g(str);
            }
            return 4;
        }
        return 3;
    }

    public static int h(String str) {
        return f(d(str));
    }

    public static boolean j(String str) {
        return "application".equals(e(str));
    }

    public static boolean k(String str) {
        return "audio".equals(e(str));
    }

    public static boolean l(String str) {
        return "text".equals(e(str));
    }

    public static boolean m(String str) {
        return "video".equals(e(str));
    }

    @Nullable
    public static String a(@Nullable String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : f0.a(str, ",")) {
            String strD = d(str2);
            if (strD != null && k(strD)) {
                return strD;
            }
        }
        return null;
    }

    @Nullable
    public static String a(int i2) {
        if (i2 == 32) {
            return "video/mp4v-es";
        }
        if (i2 == 33) {
            return "video/avc";
        }
        if (i2 == 35) {
            return "video/hevc";
        }
        if (i2 == 64) {
            return "audio/mp4a-latm";
        }
        if (i2 == 163) {
            return "video/wvc1";
        }
        if (i2 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i2 == 165) {
            return "audio/ac3";
        }
        if (i2 != 166) {
            switch (i2) {
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                    return "video/mpeg2";
                case 102:
                case 103:
                case 104:
                    return "audio/mp4a-latm";
                case 105:
                case 107:
                    return "audio/mpeg";
                case 106:
                    return "video/mpeg";
                default:
                    switch (i2) {
                        case 169:
                        case 172:
                            return "audio/vnd.dts";
                        case 170:
                        case 171:
                            return "audio/vnd.dts.hd";
                        case 173:
                            return "audio/opus";
                        default:
                            return null;
                    }
            }
        }
        return "audio/eac3";
    }
}
