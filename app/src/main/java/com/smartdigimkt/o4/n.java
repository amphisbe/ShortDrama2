package com.smartdigimkt.o4;

import androidx.annotation.Nullable;
import com.smartdigimkt.p4.f0;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class n extends e {
    private static final String g = ".v3.exo";
    private static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    private static final Pattern i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    private static final Pattern j = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public static File a(File file, int i2, long j2, long j3) {
        return new File(file, i2 + mo.ono + j2 + mo.ono + j3 + g);
    }

    public static n b(String str, long j2) {
        return new n(str, j2, -1L, -9223372036854775807L, null);
    }

    public static n a(String str, long j2) {
        return new n(str, j2, -1L, -9223372036854775807L, null);
    }

    @Nullable
    private static File b(File file, h hVar) {
        String strGroup;
        String name = file.getName();
        Matcher matcher = i.matcher(name);
        if (matcher.matches()) {
            strGroup = f0.m(matcher.group(1));
            if (strGroup == null) {
                return null;
            }
        } else {
            matcher = h.matcher(name);
            if (!matcher.matches()) {
                return null;
            }
            strGroup = matcher.group(1);
        }
        File fileA = a(file.getParentFile(), hVar.b(strGroup), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3)));
        if (file.renameTo(fileA)) {
            return fileA;
        }
        return null;
    }

    private n(String str, long j2, long j3, long j4, @Nullable File file) {
        super(str, j2, j3, j4, file);
    }

    public static n a(String str, long j2, long j3) {
        return new n(str, j2, j3, -9223372036854775807L, null);
    }

    @Nullable
    public static n a(File file, h hVar) {
        String name = file.getName();
        if (!name.endsWith(g)) {
            file = b(file, hVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = j.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        long length = file2.length();
        String strA = hVar.a(Integer.parseInt(matcher.group(1)));
        if (strA == null) {
            return null;
        }
        return new n(strA, Long.parseLong(matcher.group(2)), length, Long.parseLong(matcher.group(3)), file2);
    }

    public n a(int i2) {
        com.smartdigimkt.p4.a.b(this.d);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return new n(this.a, this.b, this.c, jCurrentTimeMillis, a(this.e.getParentFile(), i2, this.b, jCurrentTimeMillis));
    }
}
