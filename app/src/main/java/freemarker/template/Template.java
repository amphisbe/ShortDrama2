package freemarker.template;

import com.thinkup.core.common.n.mo;
import freemarker.core.AbstractC3304lIliI;
import freemarker.core.BugException;
import freemarker.core.C3244I1L;
import freemarker.core.C3285iLiiI;
import freemarker.core.C3324il1;
import freemarker.core.Configurable;
import freemarker.core.Environment;
import freemarker.core.LLIl11l;
import freemarker.core.LLil1iI;
import freemarker.core.ParseException;
import freemarker.core.TokenMgrError;
import freemarker.core.i1iIiI;
import freemarker.core.iLLlI;
import java.io.BufferedReader;
import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Template extends Configurable {

    /* JADX INFO: renamed from: IIi1II, reason: collision with root package name */
    public Map f29798IIi1II;

    /* JADX INFO: renamed from: LII, reason: collision with root package name */
    public LLil1iI f29799LII;

    /* JADX INFO: renamed from: LIlLi, reason: collision with root package name */
    public String f29800LIlLi;

    /* JADX INFO: renamed from: Li1丨IL1, reason: contains not printable characters */
    public final i1iIiI f15091Li1IL1;

    /* JADX INFO: renamed from: iI1L1丨Ll, reason: contains not printable characters */
    public final String f15092iI1L1Ll;

    /* JADX INFO: renamed from: iIlL1, reason: collision with root package name */
    public int f29801iIlL1;

    /* JADX INFO: renamed from: iLiLI丨, reason: contains not printable characters */
    public final String f15093iLiLI;

    /* JADX INFO: renamed from: iil1丨, reason: contains not printable characters */
    public int f15094iil1;

    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public Map f15095iliiL;

    /* JADX INFO: renamed from: lI1I1, reason: collision with root package name */
    public String f29802lI1I1;

    /* JADX INFO: renamed from: lLIL1, reason: collision with root package name */
    public AbstractC3304lIliI f29803lLIL1;

    /* JADX INFO: renamed from: li, reason: collision with root package name */
    public Object f29804li;

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public Map f15096l;

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public List f150971iIl;

    /* JADX INFO: renamed from: 丨ILI, reason: contains not printable characters */
    public boolean f15098ILI;

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public int f15099IillIi;

    /* JADX INFO: renamed from: 丨i, reason: contains not printable characters */
    public Version f15100i;

    /* JADX INFO: renamed from: 丨ili丨, reason: contains not printable characters */
    public final ArrayList f15101ili;

    public class IL1Iii extends FilterReader implements AutoCloseable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Exception f15102IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public int f15103L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public boolean f15104LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f15105ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final StringBuilder f15107;

        public final void ILil(int i) {
            int i2;
            if (i == 10 || i == 13) {
                if (this.f15103L11 == 13 && i == 10) {
                    int size = Template.this.f15101ili.size() - 1;
                    String str = (String) Template.this.f15101ili.get(size);
                    Template.this.f15101ili.set(size, str + '\n');
                } else {
                    this.f15107.append((char) i);
                    Template.this.f15101ili.add(this.f15107.toString());
                    this.f15107.setLength(0);
                }
            } else if (i != 9 || (i2 = this.f15105ill) == 1) {
                this.f15107.append((char) i);
            } else {
                int length = i2 - (this.f15107.length() % this.f15105ill);
                for (int i3 = 0; i3 < length; i3++) {
                    this.f15107.append(' ');
                }
            }
            this.f15103L11 = i;
        }

        @Override // java.io.FilterReader, java.io.Reader
        public int read() throws IOException {
            try {
                int i = ((FilterReader) this).in.read();
                ILil(i);
                return i;
            } catch (Exception e) {
                throw m9956IL(e);
            }
        }

        public IL1Iii(Reader reader, i1iIiI i1iiii) {
            super(reader);
            this.f15107 = new StringBuilder();
            this.f15105ill = i1iiii.I1I();
        }

        public boolean I1I() {
            return this.f15102IIiI != null;
        }

        public void Ilil() throws IOException {
            Exception exc = this.f15102IIiI;
            if (exc != null) {
                if (exc instanceof IOException) {
                    throw ((IOException) exc);
                }
                if (!(exc instanceof RuntimeException)) {
                    throw new UndeclaredThrowableException(this.f15102IIiI);
                }
                throw ((RuntimeException) exc);
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final IOException m9956IL(Exception exc) {
            if (!this.f15104LlIl) {
                this.f15102IIiI = exc;
            }
            if (exc instanceof IOException) {
                return (IOException) exc;
            }
            if (exc instanceof RuntimeException) {
                throw ((RuntimeException) exc);
            }
            throw new UndeclaredThrowableException(exc);
        }

        @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f15107.length() > 0) {
                Template.this.f15101ili.add(this.f15107.toString());
                this.f15107.setLength(0);
            }
            super.close();
            this.f15104LlIl = true;
        }

        @Override // java.io.FilterReader, java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            try {
                int i3 = ((FilterReader) this).in.read(cArr, i, i2);
                for (int i4 = i; i4 < i + i3; i4++) {
                    ILil(cArr[i4]);
                }
                return i3;
            } catch (Exception e) {
                throw m9956IL(e);
            }
        }
    }

    public static class WrongEncodingException extends ParseException {
        private static final long serialVersionUID = 1;
        private final String constructorSpecifiedEncoding;

        @Deprecated
        public String specifiedEncoding;

        @Deprecated
        public WrongEncodingException(String str) {
            this(str, null);
        }

        public WrongEncodingException(String str, String str2) {
            this.specifiedEncoding = str;
            this.constructorSpecifiedEncoding = str2;
        }

        public String getConstructorSpecifiedEncoding() {
            return this.constructorSpecifiedEncoding;
        }

        @Override // freemarker.core.ParseException, java.lang.Throwable
        public String getMessage() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Encoding specified inside the template (");
            sb.append(this.specifiedEncoding);
            sb.append(") doesn't match the encoding specified for the Template constructor");
            if (this.constructorSpecifiedEncoding != null) {
                str = " (" + this.constructorSpecifiedEncoding + ").";
            } else {
                str = mo.ono;
            }
            sb.append(str);
            return sb.toString();
        }

        public String getTemplateSpecifiedEncoding() {
            return this.specifiedEncoding;
        }
    }

    public Template(String str, String str2, I1I i1i, i1iIiI i1iiii) {
        super(lILIlI(i1i));
        this.f15096l = new HashMap();
        this.f150971iIl = new Vector();
        this.f15101ili = new ArrayList();
        this.f15095iliiL = new HashMap();
        this.f29798IIi1II = new HashMap();
        this.f15092iI1L1Ll = str;
        this.f15093iLiLI = str2;
        this.f15100i = LLii1I(lILIlI(i1i).mo9490IL());
        this.f15091Li1IL1 = i1iiii == null ? IliI() : i1iiii;
    }

    public void Ili(Object obj, Writer writer) {
        m9948iL11ll(obj, writer, null).m9403ll();
    }

    /* JADX INFO: renamed from: I丨丨iILI, reason: contains not printable characters */
    public String m9945IiILI(int i, int i2, int i3, int i4) {
        if (i2 < 1 || i4 < 1) {
            return null;
        }
        int i5 = i - 1;
        int i6 = i3 - 1;
        int i7 = i4 - 1;
        StringBuilder sb = new StringBuilder();
        for (int i8 = i2 - 1; i8 <= i7; i8++) {
            if (i8 < this.f15101ili.size()) {
                sb.append(this.f15101ili.get(i8));
            }
        }
        int length = (this.f15101ili.get(i7).toString().length() - i6) - 1;
        sb.delete(0, i5);
        sb.delete(sb.length() - length, sb.length());
        return sb.toString();
    }

    public static Template I1i1LL1(String str, String str2, String str3, I1I i1i) {
        try {
            Template template = new Template(str, str2, new StringReader("X"), i1i);
            iLLlI.m9570L11I((C3324il1) template.f29799LII, str3);
            iI1ILI.ILil.ILil(template);
            return template;
        } catch (IOException e) {
            throw new BugException("Plain text template creation failed", e);
        }
    }

    public static I1I lILIlI(I1I i1i) {
        return i1i != null ? i1i : I1I.m9899IlLLl();
    }

    /* JADX INFO: renamed from: IiL丨丨, reason: contains not printable characters */
    public void m9942IiL(boolean z) {
        this.f15098ILI = z;
    }

    public String IlILI() {
        return this.f29802lI1I1;
    }

    /* JADX INFO: renamed from: IlIL丨il, reason: contains not printable characters */
    public Version m9943IlILil() {
        return this.f15100i;
    }

    /* JADX INFO: renamed from: IlL丨Ll, reason: contains not printable characters */
    public Map m9944IlLLl() {
        return this.f15096l;
    }

    public LLil1iI LI1() {
        return this.f29799LII;
    }

    public void LIIIiI(Object obj) {
        this.f29804li = obj;
    }

    public String LIlIlIL(String str) {
        if (!str.equals("")) {
            return (String) this.f15095iliiL.get(str);
        }
        String str2 = this.f29802lI1I1;
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: renamed from: Lil丨I丨, reason: contains not printable characters */
    public void m9946LilI(Writer writer) throws IOException {
        writer.write(this.f29799LII.mo9438L111());
    }

    public String i1iL1() {
        return this.f29800LIlLi;
    }

    /* JADX INFO: renamed from: iIL丨, reason: contains not printable characters */
    public String m9947iIL(String str) {
        if (str == null) {
            return null;
        }
        return str.length() == 0 ? this.f29802lI1I1 == null ? "" : "N" : str.equals(this.f29802lI1I1) ? "" : (String) this.f29798IIi1II.get(str);
    }

    /* JADX INFO: renamed from: iL1丨1ll, reason: contains not printable characters */
    public Environment m9948iL11ll(Object obj, Writer writer, InterfaceC3344ILl interfaceC3344ILl) throws TemplateModelException {
        l simpleHash;
        if (obj instanceof l) {
            simpleHash = (l) obj;
        } else {
            if (interfaceC3344ILl == null) {
                interfaceC3344ILl = lL();
            }
            if (obj == null) {
                simpleHash = new SimpleHash(interfaceC3344ILl);
            } else {
                L111 l111ILil = interfaceC3344ILl.ILil(obj);
                if (!(l111ILil instanceof l)) {
                    if (l111ILil == null) {
                        throw new IllegalArgumentException(interfaceC3344ILl.getClass().getName() + " converted " + obj.getClass().getName() + " to null.");
                    }
                    throw new IllegalArgumentException(interfaceC3344ILl.getClass().getName() + " didn't convert " + obj.getClass().getName() + " to a TemplateHashModel. Generally, you want to use a Map<String, Object> or a JavaBean as the root-map (aka. data-model) parameter. The Map key-s or JavaBean property names will be the variable names in the template.");
                }
                simpleHash = (l) l111ILil;
            }
        }
        return new Environment(this, simpleHash, writer);
    }

    /* JADX INFO: renamed from: ii丨1, reason: contains not printable characters */
    public void m9949ii1(LLIl11l lLIl11l) {
        this.f15096l.put(lLIl11l.L1ii1(), lLIl11l);
    }

    public i1iIiI illl() {
        return this.f15091Li1IL1;
    }

    /* JADX INFO: renamed from: i丨丨Ll, reason: contains not printable characters */
    public void m9951iLl(C3244I1L c3244i1l) {
        this.f150971iIl.add(c3244i1l);
    }

    public Object l11() {
        return this.f29804li;
    }

    public void l1ILIl(String str) {
        this.f29800LIlLi = str;
    }

    public String l1L() {
        return this.f15092iI1L1Ll;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m9952lIiI() {
        return this.f15099IillIi;
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        try {
            m9946LilI(stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public int m9953iIli1() {
        return this.f15094iil1;
    }

    /* JADX INFO: renamed from: 丨丨Ii丨L, reason: contains not printable characters */
    public String m9954IiL() {
        String str = this.f15093iLiLI;
        return str != null ? str : l1L();
    }

    /* JADX INFO: renamed from: 丨丨LllL, reason: contains not printable characters */
    public void m9955LllL(AbstractC3304lIliI abstractC3304lIliI) {
        this.f29803lLIL1 = abstractC3304lIliI;
    }

    public static Version LLii1I(Version version) {
        IIiI.IL1Iii(version);
        int iIntValue = version.intValue();
        if (iIntValue < IIiI.f29787ILil) {
            return I1I.f29770Ll1;
        }
        if (iIntValue > IIiI.f15064IL) {
            return I1I.f15044iIIi1;
        }
        return version;
    }

    public I1I IliI() {
        return (I1I) ill1LI1l();
    }

    /* JADX INFO: renamed from: ii丨丨LL, reason: contains not printable characters */
    public void m9950iiLL(String str, String str2) {
        if (str2.length() != 0) {
            if (str.length() != 0) {
                if (!str.equals("N")) {
                    if (!this.f15095iliiL.containsKey(str)) {
                        if (!this.f29798IIi1II.containsKey(str2)) {
                            if (str.equals("D")) {
                                this.f29802lI1I1 = str2;
                                return;
                            } else {
                                this.f15095iliiL.put(str, str2);
                                this.f29798IIi1II.put(str2, str);
                                return;
                            }
                        }
                        throw new IllegalArgumentException("The namespace URI: " + str2 + " cannot be mapped to 2 different prefixes.");
                    }
                    throw new IllegalArgumentException("The prefix: '" + str + "' was repeated. This is illegal.");
                }
                throw new IllegalArgumentException("The prefix: " + str + " cannot be registered, it's reserved for special internal use.");
            }
            throw new IllegalArgumentException("Cannot map empty string prefix");
        }
        throw new IllegalArgumentException("Cannot map empty string URI");
    }

    public Template(String str, String str2, Reader reader, I1I i1i) {
        this(str, str2, reader, i1i, null);
    }

    public Template(String str, String str2, Reader reader, I1I i1i, String str3) {
        this(str, str2, reader, i1i, null, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [freemarker.template.Template$IL1Iii, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Reader] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public Template(String str, String str2, Reader reader, I1I i1i, i1iIiI i1iiii, String str3) throws Throwable {
        ?? r3;
        this(str, str2, i1i, i1iiii);
        l1ILIl(str3);
        try {
            try {
                i1iIiI i1iiiiIlll = illl();
                boolean z = reader instanceof BufferedReader;
                ?? iL1Iii = z;
                reader = reader;
                if (!z) {
                    boolean z2 = reader instanceof StringReader;
                    iL1Iii = z2;
                    reader = reader;
                    if (!z2) {
                        BufferedReader bufferedReader = new BufferedReader(reader, 4096);
                        reader = bufferedReader;
                        iL1Iii = bufferedReader;
                    }
                }
                try {
                    iL1Iii = new IL1Iii(reader, i1iiiiIlll);
                    try {
                        C3285iLiiI c3285iLiiI = new C3285iLiiI(this, iL1Iii, i1iiiiIlll);
                        if (i1i != null) {
                            iLLlI.m9573il(c3285iLiiI, i1i.m9912Lii1ii());
                        }
                        try {
                            this.f29799LII = c3285iLiiI.ill1LI1l();
                        } catch (IndexOutOfBoundsException e) {
                            if (iL1Iii.I1I()) {
                                this.f29799LII = null;
                            } else {
                                throw e;
                            }
                        }
                        this.f15094iil1 = c3285iLiiI.li();
                        this.f15099IillIi = i1iiiiIlll.mo9492lIiI();
                        this.f29801iIlL1 = c3285iLiiI.lI1I1();
                        iL1Iii.close();
                        iL1Iii.Ilil();
                        iI1ILI.ILil.ILil(this);
                        this.f29798IIi1II = Collections.unmodifiableMap(this.f29798IIi1II);
                        this.f15095iliiL = Collections.unmodifiableMap(this.f15095iliiL);
                    } catch (TokenMgrError e2) {
                        throw e2.toParseException(this);
                    }
                } catch (ParseException e3) {
                    e = e3;
                    reader = iL1Iii;
                    e.setTemplateName(m9954IiL());
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    r3 = iL1Iii;
                    r3.close();
                    throw th;
                }
            } catch (ParseException e4) {
                e = e4;
                reader = reader;
            }
        } catch (Throwable th2) {
            th = th2;
            r3 = reader;
        }
    }
}
