package LlIII;

import LlILli11.IiL;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.channels.ClosedByInterruptException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: renamed from: LlIII.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f23163IL1Iii = "java.base".toCharArray();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final String[] f23165ILil = {"java.base"};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f23162I1I = new String[0];

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String f2048IL = null;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static URI f23166Ilil = URI.create("jrt:/");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int f2052lLi1LL = 1;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int f2051iILLL1 = 2;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int f2049IiL = 4;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int f2050L11I = (1 | 2) | 4;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Map f2053il = null;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final Object f23164ILL = new Object();

    /* JADX INFO: renamed from: LlIII.lIi丨I$ILil */
    public interface ILil {
        FileVisitResult I1I(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) throws IOException;

        FileVisitResult IL1Iii(Object obj, Object obj2, BasicFileAttributes basicFileAttributes) throws IOException;

        FileVisitResult ILil(Object obj, String str) throws IOException;
    }

    public static iIi1 I1I(File file) {
        return m2497IL(file, null);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m2499L11I(File file, ILil iLil, int i) {
        m2497IL(file, null).mo2484lIiI(iLil, i);
    }

    /* JADX INFO: renamed from: LlIII.lIi丨I$IL1Iii */
    public static abstract class IL1Iii implements FileVisitor {
        @Override // java.nio.file.FileVisitor
        public FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.FileVisitor
        public FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
            return FileVisitResult.CONTINUE;
        }

        @Override // java.nio.file.FileVisitor
        public FileVisitResult visitFileFailed(Object obj, IOException iOException) {
            return FileVisitResult.CONTINUE;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static iIi1 m2497IL(File file, String str) {
        iIi1 iii1M2490L11I;
        Map map = f2053il;
        if (map == null) {
            synchronized (f23164ILL) {
                try {
                    map = f2053il;
                    if (map == null) {
                        map = new HashMap();
                        f2053il = map;
                    }
                } finally {
                }
            }
        }
        String string = file.toString();
        if (str != null) {
            string = String.valueOf(string) + "|" + str;
        }
        synchronized (map) {
            iii1M2490L11I = (iIi1) f2053il.get(string);
            if (iii1M2490L11I == null) {
                try {
                    Map map2 = f2053il;
                    iii1M2490L11I = iIi1.m2490L11I(file, str);
                    map2.put(string, iii1M2490L11I);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return iii1M2490L11I;
    }

    public static IiL IL1Iii(File file, String str, String str2, Predicate predicate) {
        return I1I(file).I1I(str, str2, predicate);
    }

    public static byte[] ILil(File file, String str, String str2) {
        return I1I(file).m2495lLi1LL(str, str2);
    }

    public static List Ilil(File file, String str, String str2) {
        return I1I(file).m2492IiL(str, str2);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m2498IiL(Path path) {
        String string = path.getFileName().toString();
        if (string.length() > 1 && string.charAt(string.length() - 1) == '/') {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static byte[] m2500iILLL1(Path path) {
        try {
            return Files.readAllBytes(path);
        } catch (ClosedByInterruptException | NoSuchFileException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m2501lLi1LL(File file, String str, String str2) {
        return I1I(file).m2496il(str, str2);
    }
}
