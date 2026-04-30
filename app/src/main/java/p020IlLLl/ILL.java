package p020IlLLl;

import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILL extends CacheSpan {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final Pattern f607ill = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final Pattern f608 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final Pattern f606L11 = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static ILL ILil(File file, long j, long j2, iILLL1 iilll1) {
        String strM1027Ll1;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = m1013iILLL1(file, iilll1);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f606L11.matcher(name);
        if (!matcher.matches() || (strM1027Ll1 = iilll1.m1027Ll1(Integer.parseInt((String) Assertions.checkNotNull(matcher.group(1))))) == null) {
            return null;
        }
        if (j == -1) {
            j = file2.length();
        }
        long j3 = j;
        if (j3 == 0) {
            return null;
        }
        return new ILL(strM1027Ll1, Long.parseLong((String) Assertions.checkNotNull(matcher.group(2))), j3, j2 == -9223372036854775807L ? Long.parseLong((String) Assertions.checkNotNull(matcher.group(3))) : j2, file2);
    }

    public static ILL Ilil(String str, long j) {
        return new ILL(str, j, -1L, -9223372036854775807L, null);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILL m1012IL(String str, long j, long j2) {
        return new ILL(str, j, j2, -9223372036854775807L, null);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static File m1014lLi1LL(File file, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(60);
        sb.append(i);
        sb.append(mo.ono);
        sb.append(j);
        sb.append(mo.ono);
        sb.append(j2);
        sb.append(".v3.exo");
        return new File(file, sb.toString());
    }

    public ILL IL1Iii(File file, long j) {
        Assertions.checkState(this.isCached);
        return new ILL(this.key, this.position, this.length, j, file);
    }

    public ILL(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static File m1013iILLL1(File file, iILLL1 iilll1) {
        String strUnescapeFileName;
        String name = file.getName();
        Matcher matcher = f608.matcher(name);
        if (matcher.matches()) {
            strUnescapeFileName = Util.unescapeFileName((String) Assertions.checkNotNull(matcher.group(1)));
        } else {
            matcher = f607ill.matcher(name);
            if (matcher.matches()) {
                strUnescapeFileName = (String) Assertions.checkNotNull(matcher.group(1));
            } else {
                strUnescapeFileName = null;
            }
        }
        if (strUnescapeFileName == null) {
            return null;
        }
        File fileM1014lLi1LL = m1014lLi1LL((File) Assertions.checkStateNotNull(file.getParentFile()), iilll1.m1031lLi1LL(strUnescapeFileName), Long.parseLong((String) Assertions.checkNotNull(matcher.group(2))), Long.parseLong((String) Assertions.checkNotNull(matcher.group(3))));
        if (!file.renameTo(fileM1014lLi1LL)) {
            return null;
        }
        return fileM1014lLi1LL;
    }

    public static ILL I1I(File file, long j, iILLL1 iilll1) {
        return ILil(file, j, -9223372036854775807L, iilll1);
    }
}
