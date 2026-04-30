package IllIli1;

import androidx.webkit.ProxyConfig;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import freemarker.template.IIiI;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import freemarker.template.utility.NullArgumentException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import li1.IIi;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: IllIli1.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lIlii {

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final iL.I1I f631L11I = iL.I1I.m10239il("freemarker.cache");

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static final Method f632il = m1066L11I();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final llliI f21829I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iIlLiL f21830IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IllIli1.ILil f21831ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f21832Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final l f633IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public freemarker.template.I1I f634IiL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f636lLi1LL = 5000;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f635iILLL1 = true;

    /* JADX INFO: renamed from: IllIli1.lI丨lii$I1I */
    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f21833I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Template f21834IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f21835ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final MalformedTemplateNameException f637IL;

        public Template I1I() {
            return this.f21834IL1Iii;
        }

        public String IL1Iii() {
            return this.f21835ILil;
        }

        public String ILil() {
            String str = this.f21833I1I;
            if (str != null) {
                return str;
            }
            MalformedTemplateNameException malformedTemplateNameException = this.f637IL;
            if (malformedTemplateNameException != null) {
                return malformedTemplateNameException.getMalformednessDescription();
            }
            return null;
        }

        public I1I(Template template) {
            this.f21834IL1Iii = template;
            this.f21835ILil = null;
            this.f21833I1I = null;
            this.f637IL = null;
        }

        public I1I(String str, MalformedTemplateNameException malformedTemplateNameException) {
            this.f21834IL1Iii = null;
            this.f21835ILil = str;
            this.f21833I1I = null;
            this.f637IL = malformedTemplateNameException;
        }

        public I1I(String str, String str2) {
            this.f21834IL1Iii = null;
            this.f21835ILil = str;
            this.f21833I1I = str2;
            this.f637IL = null;
        }
    }

    /* JADX INFO: renamed from: IllIli1.lI丨lii$I丨L, reason: invalid class name */
    public class IL extends lL {
        public IL(String str, Locale locale, Object obj) {
            super(str, lIlii.this.f635iILLL1 ? locale : null, obj);
        }

        public I11L Ilil(String str) {
            if (!str.startsWith("/")) {
                return lIlii.this.m1073lIlii(str);
            }
            throw new IllegalArgumentException("Non-normalized name, starts with \"/\": " + str);
        }

        @Override // IllIli1.lL
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public I11L mo1079IL(String str, Locale locale) {
            if (locale == null) {
                return Ilil(str);
            }
            int iLastIndexOf = str.lastIndexOf(46);
            String strSubstring = iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
            String strSubstring2 = iLastIndexOf == -1 ? "" : str.substring(iLastIndexOf);
            String strSubstring3 = "_" + locale.toString();
            StringBuilder sb = new StringBuilder(str.length() + strSubstring3.length());
            sb.append(strSubstring);
            while (true) {
                sb.setLength(strSubstring.length());
                sb.append(strSubstring3);
                sb.append(strSubstring2);
                I11L i11lIlil = Ilil(sb.toString());
                if (i11lIlil.Ilil()) {
                    return i11lIlil;
                }
                int iLastIndexOf2 = strSubstring3.lastIndexOf(95);
                if (iLastIndexOf2 == -1) {
                    return IL1Iii();
                }
                strSubstring3 = strSubstring3.substring(0, iLastIndexOf2);
            }
        }
    }

    /* JADX INFO: renamed from: IllIli1.lI丨lii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Object f21836I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f21837IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Locale f21838ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final boolean f21839Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String f643IL;

        public final boolean IL1Iii(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            if (obj2 != null) {
                return obj.equals(obj2);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (obj instanceof lLi1LL) {
                lLi1LL lli1ll = (lLi1LL) obj;
                if (this.f21839Ilil == lli1ll.f21839Ilil && this.f21837IL1Iii.equals(lli1ll.f21837IL1Iii) && this.f21838ILil.equals(lli1ll.f21838ILil) && IL1Iii(this.f21836I1I, lli1ll.f21836I1I) && this.f643IL.equals(lli1ll.f643IL)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = (this.f21837IL1Iii.hashCode() ^ this.f21838ILil.hashCode()) ^ this.f643IL.hashCode();
            Object obj = this.f21836I1I;
            return (iHashCode ^ (obj != null ? obj.hashCode() : 0)) ^ Boolean.valueOf(!this.f21839Ilil).hashCode();
        }

        public lLi1LL(String str, Locale locale, Object obj, String str2, boolean z) {
            this.f21837IL1Iii = str;
            this.f21838ILil = locale;
            this.f21836I1I = obj;
            this.f643IL = str2;
            this.f21839Ilil = z;
        }
    }

    public void I11li1(long j) {
        synchronized (this) {
            this.f636lLi1LL = j;
        }
    }

    public iIi1 ILL() {
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public long m1069IiL() {
        long j;
        synchronized (this) {
            j = this.f636lLi1LL;
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0205 A[Catch: all -> 0x0226, IOException -> 0x0229, RuntimeException -> 0x022e, TryCatch #14 {IOException -> 0x0229, RuntimeException -> 0x022e, all -> 0x0226, blocks: (B:105:0x01fd, B:107:0x0205, B:116:0x0236, B:117:0x023c), top: B:148:0x01fd }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0236 A[Catch: all -> 0x0226, IOException -> 0x0229, RuntimeException -> 0x022e, TryCatch #14 {IOException -> 0x0229, RuntimeException -> 0x022e, all -> 0x0226, blocks: (B:105:0x01fd, B:107:0x0205, B:116:0x0236, B:117:0x023c), top: B:148:0x01fd }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0265 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026c A[Catch: all -> 0x0065, TRY_ENTER, TryCatch #0 {all -> 0x0065, blocks: (B:16:0x0043, B:19:0x0050, B:26:0x006f, B:30:0x0078, B:32:0x007c, B:34:0x0080, B:40:0x0093, B:41:0x00b1, B:127:0x026c, B:128:0x026f, B:38:0x008c, B:44:0x00b5, B:46:0x00b8, B:130:0x0272, B:131:0x0275, B:85:0x01ae, B:86:0x01c7, B:87:0x01cc), top: B:140:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0272 A[Catch: all -> 0x0065, TryCatch #0 {all -> 0x0065, blocks: (B:16:0x0043, B:19:0x0050, B:26:0x006f, B:30:0x0078, B:32:0x007c, B:34:0x0080, B:40:0x0093, B:41:0x00b1, B:127:0x026c, B:128:0x026f, B:38:0x008c, B:44:0x00b5, B:46:0x00b8, B:130:0x0272, B:131:0x0275, B:85:0x01ae, B:86:0x01c7, B:87:0x01cc), top: B:140:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0278  */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.template.Template m1070Ll1(java.lang.String r17, java.util.Locale r18, java.lang.Object r19, java.lang.String r20, boolean r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: IllIli1.lIlii.m1070Ll1(java.lang.String, java.util.Locale, java.lang.Object, java.lang.String, boolean):freemarker.template.Template");
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m1077lL(boolean z) {
        synchronized (this) {
            try {
                if (this.f635iILLL1 != z) {
                    this.f635iILLL1 = z;
                    m1068IL();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: IllIli1.lI丨lii$ILil */
    public static final class ILil implements Cloneable, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public long f638L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public long f639LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Object f640ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Object f641;

        public ILil() {
        }

        public ILil IL1Iii() {
            try {
                return (ILil) super.clone();
            } catch (CloneNotSupportedException e) {
                throw new UndeclaredThrowableException(e);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static final Method m1066L11I() {
        try {
            return Throwable.class.getMethod("initCause", Throwable.class);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final void I11L(lLi1LL lli1ll, ILil iLil) {
        if (this.f21832Ilil) {
            this.f21831ILil.put(lli1ll, iLil);
            return;
        }
        synchronized (this.f21831ILil) {
            this.f21831ILil.put(lli1ll, iLil);
        }
    }

    public final String I1I(String str, Locale locale, Object obj, String str2, boolean z) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(IIi.m13037L1l(str));
        sb.append("(");
        sb.append(IIi.m13046l1IIi1(locale));
        if (obj != null) {
            str3 = ", cond=" + IIi.m13046l1IIi1(obj);
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", ");
        sb.append(str2);
        sb.append(z ? ", parsed)" : ", unparsed]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public llliI m1067ILl() {
        return this.f21829I1I;
    }

    public final String Ilil(List list, int i, int i2) {
        StringBuilder sb = new StringBuilder((i2 - i) * 16);
        while (i < i2) {
            sb.append(list.get(i));
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            i++;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1068IL() {
        synchronized (this.f21831ILil) {
            this.f21831ILil.clear();
        }
    }

    public l Lil() {
        return this.f633IL;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final freemarker.template.Template LlLI1(IllIli1.iIlLiL r8, java.lang.Object r9, java.lang.String r10, java.lang.String r11, java.util.Locale r12, java.lang.Object r13, java.lang.String r14, boolean r15) throws java.lang.Throwable {
        /*
            r7 = this;
            if (r15 == 0) goto L70
            r5 = 0
            java.io.Reader r3 = r8.ILil(r9, r14)     // Catch: freemarker.template.Template.WrongEncodingException -> L25
            freemarker.template.Template r0 = new freemarker.template.Template     // Catch: java.lang.Throwable -> L1c
            freemarker.template.I1I r4 = r7.f634IiL     // Catch: java.lang.Throwable -> L1c
            r1 = r10
            r2 = r11
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L19
            r3.close()     // Catch: freemarker.template.Template.WrongEncodingException -> L16
            goto La0
        L16:
            r0 = move-exception
        L17:
            r10 = r0
            goto L2a
        L19:
            r0 = move-exception
        L1a:
            r10 = r0
            goto L21
        L1c:
            r0 = move-exception
            r1 = r10
            r2 = r11
            r6 = r14
            goto L1a
        L21:
            r3.close()     // Catch: freemarker.template.Template.WrongEncodingException -> L16
            throw r10     // Catch: freemarker.template.Template.WrongEncodingException -> L16
        L25:
            r0 = move-exception
            r1 = r10
            r2 = r11
            r6 = r14
            goto L17
        L2a:
            java.lang.String r10 = r10.getTemplateSpecifiedEncoding()
            iL.I1I r11 = IllIli1.lIlii.f631L11I
            boolean r14 = r11.LlLI1()
            if (r14 == 0) goto L5a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "Initial encoding \""
            r14.append(r15)
            r14.append(r6)
            java.lang.String r15 = "\" was incorrect, re-reading with \""
            r14.append(r15)
            r14.append(r10)
            java.lang.String r15 = "\". Template: "
            r14.append(r15)
            r14.append(r2)
            java.lang.String r14 = r14.toString()
            r11.I1I(r14)
        L5a:
            java.io.Reader r3 = r8.ILil(r9, r10)
            freemarker.template.Template r0 = new freemarker.template.Template     // Catch: java.lang.Throwable -> L6a
            freemarker.template.I1I r4 = r7.f634IiL     // Catch: java.lang.Throwable -> L6a
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L6a
            r3.close()
            goto La0
        L6a:
            r0 = move-exception
            r8 = r0
            r3.close()
            throw r8
        L70:
            r1 = r10
            r2 = r11
            r6 = r14
            java.io.StringWriter r10 = new java.io.StringWriter
            r10.<init>()
            r11 = 4096(0x1000, float:5.74E-42)
            char[] r11 = new char[r11]
            java.io.Reader r8 = r8.ILil(r9, r6)
        L80:
            int r9 = r8.read(r11)     // Catch: java.lang.Throwable -> L8b
            if (r9 <= 0) goto L8e
            r14 = 0
            r10.write(r11, r14, r9)     // Catch: java.lang.Throwable -> L8b
            goto L80
        L8b:
            r0 = move-exception
            r9 = r0
            goto La7
        L8e:
            if (r9 >= 0) goto L80
            r8.close()
            java.lang.String r8 = r10.toString()
            freemarker.template.I1I r9 = r7.f634IiL
            freemarker.template.Template r0 = freemarker.template.Template.I1i1LL1(r1, r2, r8, r9)
            r0.l1ILIl(r6)
        La0:
            r0.mo9327IL1iLI(r12)
            r0.LIIIiI(r13)
            return r0
        La7:
            r8.close()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: IllIli1.lIlii.LlLI1(IllIli1.iIlLiL, java.lang.Object, java.lang.String, java.lang.String, java.util.Locale, java.lang.Object, java.lang.String, boolean):freemarker.template.Template");
    }

    public final Object iIi1(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f634IiL.mo9490IL().intValue() >= IIiI.f15064IL && (obj instanceof C1203lIII)) {
            C1203lIII c1203lIII = (C1203lIII) obj;
            if (c1203lIII.I1I() == null) {
                c1203lIII.Ilil(false);
            }
        }
        return obj;
    }

    public final IOException iIlLiL(String str, Throwable th) {
        if (th == null) {
            return new IOException(str);
        }
        Method method = f632il;
        if (method != null) {
            IOException iOException = new IOException(str);
            try {
                method.invoke(iOException, th);
                return iOException;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new UndeclaredThrowableException(e2);
            }
        }
        return new IOException(str + "\nCaused by: " + th.getClass().getName() + ": " + th.getMessage());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IllIli1.ILil m1071iILLL1() {
        return this.f21831ILil;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public iIlLiL m1072lIiI() {
        return this.f21830IL1Iii;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final I11L m1073lIlii(String str) throws IOException {
        if (str.indexOf(42) == -1) {
            return I11L.ILil(str, m1075lLi1LL(str));
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, "/");
        ArrayList arrayList = new ArrayList();
        int size = -1;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
                if (size != -1) {
                    arrayList.remove(size);
                }
                size = arrayList.size();
            }
            arrayList.add(strNextToken);
        }
        if (size == -1) {
            return I11L.ILil(str, m1075lLi1LL(str));
        }
        String strIlil = Ilil(arrayList, 0, size);
        String strIlil2 = Ilil(arrayList, size + 1, arrayList.size());
        if (strIlil2.endsWith("/")) {
            strIlil2 = strIlil2.substring(0, strIlil2.length() - 1);
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(strIlil);
        int length = strIlil.length();
        while (true) {
            sb.append(strIlil2);
            String string = sb.toString();
            Object objM1075lLi1LL = m1075lLi1LL(string);
            if (objM1075lLi1LL != null) {
                return I11L.ILil(string, objM1075lLi1LL);
            }
            if (length == 0) {
                return I11L.IL1Iii();
            }
            length = strIlil.lastIndexOf(47, length - 2) + 1;
            sb.setLength(length);
        }
    }

    public final void llliI(lLi1LL lli1ll, ILil iLil, Exception exc) {
        iLil.f640ill = exc;
        iLil.f641 = null;
        iLil.f639LlIl = 0L;
        I11L(lli1ll, iLil);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final I11L m1074llL1ii(String str, Locale locale, Object obj) {
        I11L i11lIL1Iii = this.f21829I1I.IL1Iii(new IL(str, locale, obj));
        if (i11lIL1Iii != null) {
            return i11lIL1Iii;
        }
        throw new NullPointerException("Lookup result shouldn't be null");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Object m1075lLi1LL(String str) throws IOException {
        Object objIL1Iii = this.f21830IL1Iii.IL1Iii(str);
        iL.I1I i1i = f631L11I;
        if (i1i.LlLI1()) {
            StringBuilder sb = new StringBuilder();
            sb.append("TemplateLoader.findTemplateSource(");
            sb.append(IIi.llI(str));
            sb.append("): ");
            sb.append(objIL1Iii == null ? "Not found" : "Found");
            i1i.I1I(sb.toString());
        }
        return iIi1(objIL1Iii);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public I1I m1076il(String str, Locale locale, Object obj, String str2, boolean z) {
        NullArgumentException.check("name", str);
        NullArgumentException.check("locale", locale);
        NullArgumentException.check(CreativeInfoManager.b, str2);
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        try {
            String strIlil = this.f633IL.Ilil(str);
            if (this.f21830IL1Iii == null) {
                return new I1I(strIlil, "The TemplateLoader was null.");
            }
            Template templateM1070Ll1 = m1070Ll1(strIlil, locale, obj, str2, z);
            return templateM1070Ll1 != null ? new I1I(templateM1070Ll1) : new I1I(strIlil, (String) (b4 == true ? 1 : 0));
        } catch (MalformedTemplateNameException e) {
            if (this.f633IL != l.f21848IL1Iii || this.f634IiL.mo9490IL().intValue() >= IIiI.f15069lIiI) {
                throw e;
            }
            return new I1I((String) (b2 == true ? 1 : 0), e);
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m1078l(Throwable th) throws IOException {
        throw iIlLiL("There was an error loading the template on an earlier attempt; see cause exception.", th);
    }

    public lIlii(iIlLiL iillil, IllIli1.ILil iLil, llliI lllii, l lVar, iIi1 iii1, freemarker.template.I1I i1i) {
        this.f21830IL1Iii = iillil;
        NullArgumentException.check("cacheStorage", iLil);
        this.f21831ILil = iLil;
        this.f21832Ilil = (iLil instanceof IllIli1.IL) && ((IllIli1.IL) iLil).IL1Iii();
        NullArgumentException.check("templateLookupStrategy", lllii);
        this.f21829I1I = lllii;
        NullArgumentException.check("templateNameFormat", lVar);
        this.f633IL = lVar;
        this.f634IiL = i1i;
    }
}
