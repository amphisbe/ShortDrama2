package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.io.File;
import java.io.IOException;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL {
    public static char[] IL1Iii(String str) {
        String value;
        Throwable th = null;
        try {
            JarFile jarFile = new JarFile(str);
            try {
                Manifest manifest = jarFile.getManifest();
                if (manifest == null || (value = manifest.getMainAttributes().getValue("Automatic-Module-Name")) == null) {
                    jarFile.close();
                    return ILil(str, true, true);
                }
                char[] charArray = value.toCharArray();
                jarFile.close();
                return charArray;
            } catch (Throwable th2) {
                jarFile.close();
                throw th2;
            }
        } catch (Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (IOException unused) {
            }
        }
    }

    public static char[] I1I(Manifest manifest) {
        String value;
        if (manifest == null || (value = manifest.getMainAttributes().getValue("Automatic-Module-Name")) == null) {
            return null;
        }
        return value.toCharArray();
    }

    public static char[] ILil(String str, boolean z, boolean z2) {
        int iLastIndexOf;
        int i;
        int length = str.length();
        if (z) {
            iLastIndexOf = str.lastIndexOf(File.separatorChar) + 1;
        } else {
            iLastIndexOf = 0;
        }
        if (z2 && (str.endsWith(".jar") || str.endsWith(".JAR"))) {
            length -= 4;
        }
        loop0: for (int i2 = iLastIndexOf; i2 < length - 1; i2++) {
            if (str.charAt(i2) == '-') {
                int i3 = i2 + 1;
                if (str.charAt(i3) >= '0' && str.charAt(i3) <= '9') {
                    for (int i4 = i2 + 2; i4 < length; i4++) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt == '.') {
                            break loop0;
                        }
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                    }
                    i = i2;
                    break loop0;
                }
            }
        }
        i = length;
        StringBuilder sb = new StringBuilder(i - iLastIndexOf);
        boolean z3 = false;
        while (iLastIndexOf < i) {
            char cCharAt2 = str.charAt(iLastIndexOf);
            if ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || (cCharAt2 >= '0' && cCharAt2 <= '9'))) {
                if (z3) {
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                    z3 = false;
                }
                sb.append(cCharAt2);
            } else if (sb.length() > 0) {
                z3 = true;
            }
            iLastIndexOf++;
        }
        return sb.toString().toCharArray();
    }
}
