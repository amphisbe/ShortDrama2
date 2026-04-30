package p116il1L;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import lILi1lLl.iILLL1;
import p270I11.IiL;

/* JADX INFO: renamed from: il1L丨.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f30371IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final FilenameFilter f15733IL = new FilenameFilter() { // from class: il1L丨.ILL
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final Comparator f30369Ilil = new Comparator() { // from class: il1L丨.Ll丨1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30372ILil = null;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f30370I1I = null;

    public synchronized String I1I(String str) {
        if (Objects.equals(this.f30372ILil, str)) {
            return this.f30370I1I;
        }
        return Ilil(this.f30371IL1Iii, str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m10601iILLL1(String str) {
        if (!Objects.equals(this.f30372ILil, str)) {
            m10600IL(this.f30371IL1Iii, str, this.f30370I1I);
            this.f30372ILil = str;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized void m10602lLi1LL(String str) {
        if (!Objects.equals(this.f30370I1I, str)) {
            m10600IL(this.f30371IL1Iii, this.f30372ILil, str);
            this.f30370I1I = str;
        }
    }

    public static String Ilil(IiL iiL, String str) {
        List listM17032lIlii = iiL.m17032lIlii(str, f15733IL);
        if (!listM17032lIlii.isEmpty()) {
            return ((File) Collections.min(listM17032lIlii, f30369Ilil)).getName().substring(4);
        }
        iILLL1.m12885lLi1LL().ILL("Unable to read App Quality Sessions session id.");
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m10600IL(IiL iiL, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            iiL.m17033llL1ii(str, "aqs." + str2).createNewFile();
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().m12888Ll1("Failed to persist App Quality Sessions session id.", e);
        }
    }

    public lIiI(IiL iiL) {
        this.f30371IL1Iii = iiL;
    }
}
