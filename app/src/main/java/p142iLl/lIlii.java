package p142iLl;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: i丨丨Ll.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final lIlii f30889I1I = new lIlii(0, -9223372036854775807L);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Pattern f16641IL = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f30890IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f30891ILil;

    public static String ILil(long j) {
        return Util.formatInvariant("npt=%.3f-", Double.valueOf(j / 1000.0d));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static lIlii m11145IL(String str) throws ParserException {
        long j;
        Matcher matcher = f16641IL.matcher(str);
        Assertions.checkArgument(matcher.matches());
        String str2 = (String) Assertions.checkNotNull(matcher.group(1));
        long j2 = str2.equals("now") ? 0L : (long) (Float.parseFloat(str2) * 1000.0f);
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            try {
                j = (long) (Float.parseFloat(strGroup) * 1000.0f);
                Assertions.checkArgument(j > j2);
            } catch (NumberFormatException e) {
                throw ParserException.createForMalformedManifest(strGroup, e);
            }
        } else {
            j = -9223372036854775807L;
        }
        return new lIlii(j2, j);
    }

    public boolean I1I() {
        return this.f30891ILil == -9223372036854775807L;
    }

    public long IL1Iii() {
        return this.f30891ILil - this.f30890IL1Iii;
    }

    public lIlii(long j, long j2) {
        this.f30890IL1Iii = j;
        this.f30891ILil = j2;
    }
}
