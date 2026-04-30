package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.liIlil;
import com.lzx.starrysky.manager.PlaybackStage;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016IiL.C1168il;
import p016IiL.I11li1;
import p142iLl.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class RtspMessageUtil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Pattern f26072IL1Iii = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Pattern f26073ILil = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Pattern f26071I1I = Pattern.compile("Content-Length:\\s?(\\d+)", 2);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f5813IL = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Pattern f26074Ilil = Pattern.compile("Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Pattern f5816lLi1LL = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final String f5815iILLL1 = new String(new byte[]{10});

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final String f5814IiL = new String(new byte[]{13, 10});

    public static ImmutableList LlLI1(RtspRequest rtspRequest) {
        Assertions.checkArgument(rtspRequest.f26075I1I.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ) != null);
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        iL1Iii.IL1Iii(Util.formatInvariant("%s %s %s", iIi1(rtspRequest.f26077ILil), rtspRequest.f26076IL1Iii, "RTSP/1.0"));
        ImmutableListMultimap immutableListMultimapILil = rtspRequest.f26075I1I.ILil();
        liIlil it = immutableListMultimapILil.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ImmutableList immutableList = immutableListMultimapILil.get(str);
            for (int i = 0; i < immutableList.size(); i++) {
                iL1Iii.IL1Iii(Util.formatInvariant("%s: %s", str, immutableList.get(i)));
            }
        }
        iL1Iii.IL1Iii("");
        iL1Iii.IL1Iii(rtspRequest.f5817IL);
        return iL1Iii.Ilil();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static ImmutableList m5259llL1ii(llL1ii lll1ii) {
        Assertions.checkArgument(lll1ii.f30894ILil.m5246IL(androidx.media3.exoplayer.rtsp.RtspHeaders.CSEQ) != null);
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        iL1Iii.IL1Iii(Util.formatInvariant("%s %s %s", "RTSP/1.0", Integer.valueOf(lll1ii.f30893IL1Iii), ILil(lll1ii.f30893IL1Iii)));
        ImmutableListMultimap immutableListMultimapILil = lll1ii.f30894ILil.ILil();
        liIlil it = immutableListMultimapILil.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ImmutableList immutableList = immutableListMultimapILil.get(str);
            for (int i = 0; i < immutableList.size(); i++) {
                iL1Iii.IL1Iii(Util.formatInvariant("%s: %s", str, immutableList.get(i)));
            }
        }
        iL1Iii.IL1Iii("");
        iL1Iii.IL1Iii(lll1ii.f30892I1I);
        return iL1Iii.Ilil();
    }

    public static final class RtspAuthUserInfo {
        public final String password;
        public final String username;

        public RtspAuthUserInfo(String str, String str2) {
            this.username = str;
            this.password = str2;
        }
    }

    public static final class RtspSessionHeader {
        public final String sessionId;
        public final long timeoutMs;

        public RtspSessionHeader(String str, long j) {
            this.sessionId = str;
            this.timeoutMs = j;
        }
    }

    public static byte[] I1I(String str) {
        return str.getBytes(RtspMessageChannel.f26064LLL);
    }

    public static byte[] IL1Iii(List list) {
        return C1168il.m433IiL(f5814IiL).m435IL(list).getBytes(RtspMessageChannel.f26064LLL);
    }

    public static llL1ii ILL(List list) {
        Matcher matcher = f26073ILil.matcher((CharSequence) list.get(0));
        Assertions.checkArgument(matcher.matches());
        int i = Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1)));
        int iIndexOf = list.indexOf("");
        Assertions.checkArgument(iIndexOf > 0);
        return new llL1ii(i, new RtspHeaders.Builder().addAll(list.subList(1, iIndexOf)).build(), C1168il.m433IiL(f5814IiL).m435IL(list.subList(iIndexOf + 1, list.size())));
    }

    public static String ILil(int i) {
        if (i == 200) {
            return "OK";
        }
        if (i == 461) {
            return "Unsupported Transport";
        }
        if (i == 500) {
            return "Internal Server Error";
        }
        if (i == 505) {
            return "RTSP Version Not Supported";
        }
        if (i == 301) {
            return "Move Permanently";
        }
        if (i == 302) {
            return "Move Temporarily";
        }
        if (i == 400) {
            return "Bad Request";
        }
        if (i == 401) {
            return "Unauthorized";
        }
        if (i == 404) {
            return "Not Found";
        }
        if (i == 405) {
            return "Method Not Allowed";
        }
        switch (i) {
            case 454:
                return "Session Not Found";
            case 455:
                return "Method Not Valid In This State";
            case 456:
                return "Header Field Not Valid";
            case 457:
                return "Invalid Range";
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static IL1Iii m5251ILl(String str) throws ParserException {
        Matcher matcher = f26074Ilil.matcher(str);
        if (matcher.find()) {
            return new IL1Iii(2, (String) Assertions.checkNotNull(matcher.group(1)), (String) Assertions.checkNotNull(matcher.group(3)), I11li1.Ilil(matcher.group(4)));
        }
        Matcher matcher2 = f5816lLi1LL.matcher(str);
        if (matcher2.matches()) {
            return new IL1Iii(1, (String) Assertions.checkNotNull(matcher2.group(1)), "", "");
        }
        String strValueOf = String.valueOf(str);
        throw ParserException.createForMalformedManifest(strValueOf.length() != 0 ? "Invalid WWW-Authenticate header ".concat(strValueOf) : new String("Invalid WWW-Authenticate header "), null);
    }

    public static boolean Ilil(String str) {
        return f26072IL1Iii.matcher(str).matches() || f26073ILil.matcher(str).matches();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m5252IL(List list) {
        return f26073ILil.matcher((CharSequence) list.get(0)).matches();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m5253IiL(String str) {
        str.getClass();
        switch (str) {
            case "RECORD":
                return 8;
            case "TEARDOWN":
                return 12;
            case "GET_PARAMETER":
                return 3;
            case "OPTIONS":
                return 4;
            case "PLAY_NOTIFY":
                return 7;
            case "PLAY":
                return 6;
            case "REDIRECT":
                return 9;
            case "SET_PARAMETER":
                return 11;
            case "PAUSE":
                return 5;
            case "SETUP":
                return 10;
            case "ANNOUNCE":
                return 1;
            case "DESCRIBE":
                return 2;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static RtspSessionHeader m5254Ll1(String str) throws ParserException {
        long j;
        Matcher matcher = f5813IL.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.createForMalformedManifest(str, null);
        }
        String str2 = (String) Assertions.checkNotNull(matcher.group(1));
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = ((long) Integer.parseInt(strGroup)) * 1000;
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(str, e);
            }
        } else {
            j = 60000;
        }
        return new RtspSessionHeader(str2, j);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static ImmutableList m5255L11I(String str) {
        if (str == null) {
            return ImmutableList.of();
        }
        ImmutableList.IL1Iii iL1Iii = new ImmutableList.IL1Iii();
        for (String str2 : Util.split(str, ",\\s?")) {
            iL1Iii.IL1Iii(Integer.valueOf(m5253IiL(str2)));
        }
        return iL1Iii.Ilil();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String[] m5258lIlii(String str) {
        String str2 = f5814IiL;
        if (!str.contains(str2)) {
            str2 = f5815iILLL1;
        }
        return Util.split(str, str2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static long m5260lLi1LL(String str) {
        try {
            Matcher matcher = f26071I1I.matcher(str);
            if (matcher.find()) {
                return Long.parseLong((String) Assertions.checkNotNull(matcher.group(1)));
            }
            return -1L;
        } catch (NumberFormatException e) {
            throw ParserException.createForMalformedManifest(str, e);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static RtspRequest m5261il(List list) {
        Matcher matcher = f26072IL1Iii.matcher((CharSequence) list.get(0));
        Assertions.checkArgument(matcher.matches());
        int iM5253IiL = m5253IiL((String) Assertions.checkNotNull(matcher.group(1)));
        Uri uri = Uri.parse((String) Assertions.checkNotNull(matcher.group(2)));
        int iIndexOf = list.indexOf("");
        Assertions.checkArgument(iIndexOf > 0);
        return new RtspRequest(uri, iM5253IiL, new RtspHeaders.Builder().addAll(list.subList(1, iIndexOf)).build(), C1168il.m433IiL(f5814IiL).m435IL(list.subList(iIndexOf + 1, list.size())));
    }

    public static Uri Lil(Uri uri) {
        if (uri.getUserInfo() == null) {
            return uri;
        }
        String str = (String) Assertions.checkNotNull(uri.getAuthority());
        Assertions.checkArgument(str.contains("@"));
        return uri.buildUpon().encodedAuthority(Util.split(str, "@")[1]).build();
    }

    public static String iIi1(int i) {
        switch (i) {
            case 1:
                return "ANNOUNCE";
            case 2:
                return "DESCRIBE";
            case 3:
                return "GET_PARAMETER";
            case 4:
                return "OPTIONS";
            case 5:
                return PlaybackStage.PAUSE;
            case 6:
                return "PLAY";
            case 7:
                return "PLAY_NOTIFY";
            case 8:
                return "RECORD";
            case 9:
                return "REDIRECT";
            case 10:
                return "SETUP";
            case 11:
                return "SET_PARAMETER";
            case 12:
                return "TEARDOWN";
            default:
                throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m5256iILLL1(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw ParserException.createForMalformedManifest(str, e);
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static RtspAuthUserInfo m5257lIiI(Uri uri) {
        String userInfo = uri.getUserInfo();
        if (userInfo == null || !userInfo.contains(":")) {
            return null;
        }
        String[] strArrSplitAtFirst = Util.splitAtFirst(userInfo, ":");
        return new RtspAuthUserInfo(strArrSplitAtFirst[0], strArrSplitAtFirst[1]);
    }
}
