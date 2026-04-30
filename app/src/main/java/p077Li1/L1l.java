package p077Li1;

import LlIII.InterfaceC0066;
import LlIII.llI;
import java.io.File;
import java.io.FilenameFilter;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.StringTokenizer;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import p046LIIi.IL;
import p077Li1.l1IIi1;

/* JADX INFO: renamed from: L丨i1.L丨1l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class L1l implements InterfaceC0066 {

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public ArrayList f23449I1;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String[] f2374I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Locale f2375IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public boolean f2376ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f2377I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public List f2378L11;

    /* JADX INFO: renamed from: L1iI1, reason: collision with root package name */
    public int f23450L1iI1;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public PrintWriter f2379LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public boolean f23451LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public Set f2380LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f2381LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map f23452i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public boolean f23453iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f2382iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ILil f23454iIilII1;

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public boolean f2383iILilI;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public boolean f2384iiIIi11;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public char[][] f2385ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ResourceBundle f2386ill;

    /* JADX INFO: renamed from: l1Lll, reason: collision with root package name */
    public PrintWriter f23455l1Lll;

    /* JADX INFO: renamed from: lL, reason: collision with root package name */
    public boolean f23456lL;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f2387lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public boolean f2388li11;

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public boolean f2389i11i;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public List f2390;

    /* JADX INFO: renamed from: L丨i1.L丨1l$I1I */
    public static class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static HashMap f23457IL1Iii = new HashMap();

        public static synchronized ResourceBundle IL1Iii(Locale locale) {
            ResourceBundle bundle;
            bundle = (ResourceBundle) f23457IL1Iii.get(locale);
            if (bundle == null) {
                bundle = ResourceBundle.getBundle("org.greenrobot.eclipse.jdt.internal.compiler.batch.messages", locale);
                f23457IL1Iii.put(locale, bundle);
            }
            return bundle;
        }
    }

    /* JADX INFO: renamed from: L丨i1.L丨1l$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final LlIII.I1I f23458Ilil = new LlIII.I1I();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public PrintWriter f23459I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public PrintWriter f23460IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public L1l f23461ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public HashMap f2391IL = new HashMap();

        static {
            try {
                for (Field field : IL.class.getFields()) {
                    if (field.getType().equals(Integer.TYPE)) {
                        int iIntValue = ((Integer) field.get(null)).intValue() & 2097151;
                        if (iIntValue == 0) {
                            iIntValue = Integer.MAX_VALUE;
                        }
                        f23458Ilil.ILil(iIntValue, field.getName());
                    }
                }
            } catch (IllegalAccessException | IllegalArgumentException | SecurityException e) {
                e.printStackTrace();
            }
        }

        public ILil(L1l l1l, PrintWriter printWriter, PrintWriter printWriter2) {
            this.f23459I1I = printWriter;
            this.f23460IL1Iii = printWriter2;
            this.f23461ILil = l1l;
        }
    }

    /* JADX INFO: renamed from: L丨i1.L丨1l$IL1Iii */
    public class IL1Iii implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (llI.ILil(str) > -1) {
                return true;
            }
            return false;
        }
    }

    public static File[][] Ilil(File[] fileArr) {
        IL1Iii iL1Iii = new IL1Iii();
        int length = fileArr.length;
        File[][] fileArr2 = new File[length][];
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            if (file.exists() && file.isDirectory()) {
                fileArr2[i] = file.listFiles(iL1Iii);
            }
        }
        return fileArr2;
    }

    public void ILil(String str) {
        if (this.f23449I1 == null) {
            this.f23449I1 = new ArrayList();
        }
        this.f23449I1.add(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m2798IL(String str, String[] strArr) {
        if (str == null) {
            return "No message available";
        }
        try {
            return MessageFormat.format(this.f2386ill.getString(str), strArr);
        } catch (MissingResourceException unused) {
            return "Missing message: " + str + " in: org.greenrobot.eclipse.jdt.internal.compiler.batch.messages";
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m2800L11I(Locale locale) {
        this.f2375IIiI = locale;
        try {
            this.f2386ill = I1I.IL1Iii(locale);
        } catch (MissingResourceException e) {
            System.out.println("Missing resource : " + "org.greenrobot.eclipse.jdt.internal.compiler.batch.messages".replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + ".properties for locale " + locale);
            throw e;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m2801iILLL1(int i, ArrayList arrayList, String str, String str2, boolean z, boolean z2) {
        char c;
        String strTrim;
        char c2;
        char c3;
        L1l l1l = this;
        ArrayList arrayList2 = new ArrayList(i);
        StringTokenizer stringTokenizer = new StringTokenizer(str, String.valueOf(File.pathSeparator) + "[]", true);
        ArrayList arrayList3 = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList3.add(stringTokenizer.nextToken());
            l1l = this;
        }
        int size = arrayList3.size();
        int i2 = 0;
        String str3 = null;
        int i3 = -1;
        char c4 = 0;
        String str4 = null;
        while (i2 < size && c4 != 'c') {
            int i4 = i2 + 1;
            String str5 = (String) arrayList3.get(i2);
            if (str5.equals(File.pathSeparator)) {
                if (c4 != 0) {
                    if (c4 == 1 || c4 == 2) {
                        String str6 = str4;
                        l1l.IL1Iii(arrayList, str6, arrayList2, str2, str3, z, z2);
                        str4 = str6;
                        arrayList2.clear();
                        i2 = i4;
                        c4 = 3;
                        c3 = 11;
                        c = 5;
                    } else if (c4 != 3) {
                        if (c4 == 6) {
                            i2 = i4;
                            c4 = 4;
                            c3 = 11;
                            c = 5;
                        } else {
                            if (c4 == 7) {
                                throw new IllegalArgumentException(l1l.I1I("configure.incorrectDestinationPathEntry", str));
                            }
                            if (c4 != '\b') {
                                if (c4 != '\n') {
                                    c2 = 11;
                                    if (c4 == 11) {
                                        i2 = i3 + 1;
                                        c4 = 5;
                                        c3 = 11;
                                        c = 5;
                                    }
                                    c3 = c2;
                                    i2 = i4;
                                    c4 = 'c';
                                    c = 5;
                                }
                            }
                            String str62 = str4;
                            l1l.IL1Iii(arrayList, str62, arrayList2, str2, str3, z, z2);
                            str4 = str62;
                            arrayList2.clear();
                            i2 = i4;
                            c4 = 3;
                            c3 = 11;
                            c = 5;
                        }
                    }
                }
                c = 5;
                i2 = i4;
                c3 = 11;
            } else if (str5.equals("[")) {
                if (c4 == 0) {
                    str4 = "";
                } else if (c4 != 1) {
                    if (c4 == 2) {
                        c4 = '\t';
                        i2 = i4;
                        c3 = 11;
                        c = 5;
                    } else if (c4 != '\b') {
                        c2 = 11;
                        if (c4 == 11) {
                            i2 = i3;
                        }
                        c3 = c2;
                        i2 = i4;
                        c4 = 'c';
                        c = 5;
                    } else {
                        i2 = i4;
                        c4 = 5;
                        c3 = 11;
                        c = 5;
                    }
                }
                i3 = i2;
                i2 = i4;
                c4 = '\n';
                c3 = 11;
                c = 5;
            } else if (!str5.equals("]")) {
                if (c4 == 0 || c4 == 3) {
                    c = 5;
                    c4 = 1;
                    str4 = str5;
                } else {
                    if (c4 != 4) {
                        c = 5;
                        if (c4 != 5) {
                            switch (c4) {
                                case '\t':
                                    if (str5.startsWith("-d ")) {
                                        strTrim = str5.substring(3).trim();
                                    }
                                    i2 = i4;
                                    c4 = 'c';
                                    break;
                                case '\n':
                                    break;
                                case 11:
                                    for (int i5 = i3; i5 < i4; i5++) {
                                        str4 = String.valueOf(str4) + ((String) arrayList3.get(i5));
                                    }
                                    c4 = 1;
                                    break;
                                default:
                                    i2 = i4;
                                    c4 = 'c';
                                    break;
                            }
                            c3 = 11;
                        } else if (str5.startsWith("-d ")) {
                            if (str3 != null) {
                                throw new IllegalArgumentException(l1l.I1I("configure.duplicateDestinationPathEntry", str));
                            }
                            strTrim = str5.substring(3).trim();
                        }
                        str3 = strTrim;
                        c4 = 7;
                    } else {
                        c = 5;
                    }
                    if (str3 != null) {
                        throw new IllegalArgumentException(l1l.I1I("configure.accessRuleAfterDestinationPath", str));
                    }
                    arrayList2.add(str5);
                    c4 = 6;
                }
                i2 = i4;
                c3 = 11;
            } else if (c4 != 6) {
                if (c4 == 7) {
                    i2 = i4;
                    c4 = '\b';
                } else if (c4 != '\n') {
                    i2 = i4;
                    c4 = 'c';
                } else {
                    i2 = i4;
                    c4 = 11;
                }
                c3 = 11;
                c = 5;
            } else {
                c4 = 2;
                i2 = i4;
                c3 = 11;
                c = 5;
            }
            if (c4 == c3 && i2 == size) {
                i2 = i3 + 1;
                c4 = c;
            }
        }
        if (c4 != 1 && c4 != 2) {
            if (c4 == 3) {
                return;
            }
            if (c4 != '\b') {
                if (str.length() != 0) {
                    l1l.ILil(l1l.I1I("configure.incorrectClasspath", str));
                    return;
                }
                return;
            }
        }
        l1l.IL1Iii(arrayList, str4, arrayList2, str2, str3, z, z2);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m2802lLi1LL(PrintWriter printWriter, PrintWriter printWriter2, boolean z, Map map, p046LIIi.I1I i1i) {
        this.f23454iIilII1 = new ILil(this, printWriter, printWriter2);
        this.f23453iI = true;
        this.f2379LIl = printWriter;
        this.f23455l1Lll = printWriter2;
        this.f2389i11i = z;
        this.f23452i1 = new p18811.IL().I1I();
        this.f2385ili11 = null;
        if (map != null) {
            this.f23451LLL = map.get("org.greenrobot.eclipse.jdt.core.compiler.source") != null;
            this.f2382iI1iI = map.get("org.greenrobot.eclipse.jdt.core.compiler.codegen.targetPlatform") != null;
            for (Map.Entry entry : map.entrySet()) {
                this.f23452i1.put((String) entry.getKey(), (String) entry.getValue());
            }
        } else {
            this.f23451LLL = false;
            this.f2382iI1iI = false;
        }
        this.f2374I1L11L = null;
    }

    public L1l(PrintWriter printWriter, PrintWriter printWriter2, boolean z, Map map, p046LIIi.I1I i1i) {
        List list = Collections.EMPTY_LIST;
        this.f2390 = list;
        this.f2378L11 = list;
        this.f2380LlIl = Collections.EMPTY_SET;
        this.f2376ILLIi = false;
        this.f2388li11 = false;
        this.f23453iI = true;
        this.f2381LlLiLL = false;
        this.f2377I = false;
        this.f2384iiIIi11 = false;
        this.f2383iILilI = false;
        this.f2389i11i = true;
        this.f23450L1iI1 = 0;
        this.f23456lL = false;
        m2802lLi1LL(printWriter, printWriter2, z, map, i1i);
        m2799IiL();
    }

    public String I1I(String str, String str2) {
        return m2798IL(str, new String[]{str2});
    }

    public void IL1Iii(ArrayList arrayList, String str, ArrayList arrayList2, String str2, String str3, boolean z, boolean z2) {
        org.greenrobot.eclipse.jdt.internal.compiler.env.I1I i1i;
        String str4;
        int i;
        if (arrayList2.size() != 0) {
            org.greenrobot.eclipse.jdt.internal.compiler.env.ILil[] iLilArr = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil[arrayList2.size()];
            Iterator it = arrayList2.iterator();
            int i2 = 0;
            boolean z3 = true;
            while (it.hasNext()) {
                String str5 = (String) it.next();
                char cCharAt = str5.charAt(0);
                String strSubstring = str5.substring(1);
                if (strSubstring.length() > 0) {
                    if (cCharAt != '+') {
                        if (cCharAt != '-') {
                            if (cCharAt != '?') {
                                if (cCharAt == '~') {
                                    i = i2 + 1;
                                    iLilArr[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil(strSubstring.toCharArray(), 16777496);
                                }
                            } else {
                                i = i2 + 1;
                                iLilArr[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil(strSubstring.toCharArray(), 16777523, true);
                            }
                        } else {
                            i = i2 + 1;
                            iLilArr[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil(strSubstring.toCharArray(), 16777523);
                        }
                    } else {
                        i = i2 + 1;
                        iLilArr[i2] = new org.greenrobot.eclipse.jdt.internal.compiler.env.ILil(strSubstring.toCharArray(), 0);
                    }
                    i2 = i;
                }
                z3 = false;
            }
            if (z3) {
                i1i = new org.greenrobot.eclipse.jdt.internal.compiler.env.I1I(iLilArr, (byte) 0, str);
            } else {
                if (str.length() != 0) {
                    ILil(I1I("configure.incorrectClasspath", str));
                    return;
                }
                return;
            }
        } else {
            i1i = null;
        }
        org.greenrobot.eclipse.jdt.internal.compiler.env.I1I i1i2 = i1i;
        if ("none".equals(str3)) {
            str4 = "none";
        } else {
            str4 = str3;
        }
        if (z2 && str4 != null && llI.ILil(str) > -1) {
            throw new IllegalArgumentException(I1I("configure.unexpectedDestinationPathEntryFile", str));
        }
        l1IIi1.IL1Iii iL1IiiLlliI = l1IIi1.llliI(str, str2, z, i1i2, str4, this.f23452i1, this.f2387lliiI1);
        if (iL1IiiLlliI != null) {
            arrayList.add(iL1IiiLlliI);
        } else if (str.length() != 0) {
            ILil(I1I("configure.incorrectClasspath", str));
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m2799IiL() {
        m2800L11I(Locale.getDefault());
    }
}
