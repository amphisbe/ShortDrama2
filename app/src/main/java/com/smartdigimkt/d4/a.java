package com.smartdigimkt.d4;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class a {
    public static final String h = "MediaCodecInfo";
    public static final int i = -1;
    public final String a;

    @Nullable
    public final String b;

    @Nullable
    public final MediaCodecInfo.CodecCapabilities c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public static a a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return new a(str, str2, codecCapabilities, false, false, false);
    }

    private void c(String str) {
        int i2 = f0.a;
    }

    public static a d(String str) {
        return new a(str, null, null, true, false, false);
    }

    public MediaCodecInfo.CodecProfileLevel[] b() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.c;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public static a a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        return new a(str, str2, codecCapabilities, false, z, z2);
    }

    private static boolean c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private static boolean d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return f0.a >= 21 && e(codecCapabilities);
    }

    private static boolean e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return f0.a >= 21 && g(codecCapabilities);
    }

    private static boolean g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    public boolean b(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.c;
        if (codecCapabilities == null) {
            c("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            c("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i2)) {
            return true;
        }
        c("sampleRate.support, " + i2);
        return false;
    }

    private a(String str, @Nullable String str2, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        this.a = (String) com.smartdigimkt.p4.a.a(str);
        this.b = str2;
        this.c = codecCapabilities;
        this.g = z;
        boolean z6 = false;
        if (!z2 && codecCapabilities != null && b(codecCapabilities)) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.d = z4;
        if (codecCapabilities != null && f(codecCapabilities)) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.e = z5;
        if (z3 || (codecCapabilities != null && d(codecCapabilities))) {
            z6 = true;
        }
        this.f = z6;
    }

    public int a() {
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        if (f0.a < 23 || (codecCapabilities = this.c) == null) {
            return -1;
        }
        return a(codecCapabilities);
    }

    public boolean a(String str) {
        String strD;
        if (str == null || this.b == null || (strD = o.d(str)) == null) {
            return true;
        }
        if (!this.b.equals(strD)) {
            c("codec.mime " + str + ", " + strD);
            return false;
        }
        Pair<Integer, Integer> pairB = d.b(str);
        if (pairB == null) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : b()) {
            if (codecProfileLevel.profile == ((Integer) pairB.first).intValue() && codecProfileLevel.level >= ((Integer) pairB.second).intValue()) {
                return true;
            }
        }
        c("codec.profileLevel, " + str + ", " + strD);
        return false;
    }

    private void b(String str) {
        int i2 = f0.a;
    }

    private static boolean b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return f0.a >= 19 && c(codecCapabilities);
    }

    public boolean a(int i2, int i3, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.c;
        if (codecCapabilities == null) {
            c("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            c("sizeAndRate.vCaps");
            return false;
        }
        if (a(videoCapabilities, i2, i3, d)) {
            return true;
        }
        if (i2 < i3 && a(videoCapabilities, i3, i2, d)) {
            b("sizeAndRate.rotated, " + i2 + "x" + i3 + "x" + d);
            return true;
        }
        c("sizeAndRate.support, " + i2 + "x" + i3 + "x" + d);
        return false;
    }

    public Point a(int i2, int i3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.c;
        if (codecCapabilities == null) {
            c("align.caps");
            return null;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            c("align.vCaps");
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(f0.a(i2, widthAlignment) * widthAlignment, f0.a(i3, heightAlignment) * heightAlignment);
    }

    public boolean a(int i2) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.c;
        if (codecCapabilities == null) {
            c("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            c("channelCount.aCaps");
            return false;
        }
        if (a(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) >= i2) {
            return true;
        }
        c("channelCount.support, " + i2);
        return false;
    }

    private static int a(String str, String str2, int i2) {
        if (i2 > 1 || ((f0.a >= 26 && i2 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i2;
        }
        if ("audio/ac3".equals(str2)) {
            return 6;
        }
        return "audio/eac3".equals(str2) ? 16 : 30;
    }

    private static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d) {
        if (d != -1.0d && d > 0.0d) {
            return videoCapabilities.areSizeAndRateSupported(i2, i3, d);
        }
        return videoCapabilities.isSizeSupported(i2, i3);
    }

    private static int a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }
}
