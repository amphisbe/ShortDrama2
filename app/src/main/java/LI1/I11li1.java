package li1;

import com.google.android.gms.common.internal.ImagesContract;
import freemarker.core.Environment;
import freemarker.template.InterfaceC1031;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I11li1 implements InterfaceC1031 {

    public class IL1Iii extends Writer implements AutoCloseable {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final /* synthetic */ String f16997IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final /* synthetic */ boolean f16998L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ L111 f31176LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final /* synthetic */ Environment f16999LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ StringBuilder f17001ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ boolean f17002lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final /* synthetic */ Writer f17003;

        public IL1Iii(StringBuilder sb, Writer writer, boolean z, Environment environment, String str, boolean z2, L111 l111) {
            this.f17001ill = sb;
            this.f17003 = writer;
            this.f16998L11 = z;
            this.f16999LlIl = environment;
            this.f16997IIiI = str;
            this.f17002lliiI1 = z2;
            this.f31176LLL = l111;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            SimpleScalar simpleScalar = new SimpleScalar(this.f17001ill.toString());
            try {
                if (this.f16998L11) {
                    this.f16999LlIl.m9387li1(this.f16997IIiI, simpleScalar);
                    return;
                }
                if (this.f17002lliiI1) {
                    this.f16999LlIl.i11LI(this.f16997IIiI, simpleScalar);
                    return;
                }
                L111 l111 = this.f31176LLL;
                if (l111 == null) {
                    this.f16999LlIl.III(this.f16997IIiI, simpleScalar);
                } else {
                    ((Environment.Namespace) l111).put(this.f16997IIiI, simpleScalar);
                }
            } catch (IllegalStateException e) {
                throw new IOException("Could not set variable " + this.f16997IIiI + ": " + e.getMessage());
            }
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f17003.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            this.f17001ill.append(cArr, i, i2);
        }
    }

    @Override // freemarker.template.InterfaceC1031
    public Writer Lil(Writer writer, Map map) throws TemplateModelException {
        boolean z;
        boolean z2;
        boolean z3;
        if (map == null) {
            throw new TemplateModelException("Must specify the name of the variable in which to capture the output with the 'var' or 'local' or 'global' parameter.");
        }
        L111 l111 = (L111) map.get("namespace");
        Object obj = map.get("var");
        boolean z4 = false;
        if (obj == null) {
            obj = map.get(ImagesContract.LOCAL);
            if (obj == null) {
                obj = map.get("global");
                z3 = true;
            } else {
                z3 = false;
                z4 = true;
            }
            if (obj == null) {
                throw new TemplateModelException("Must specify the name of the variable in which to capture the output with the 'var' or 'local' or 'global' parameter.");
            }
            z = z4;
            z2 = z3;
        } else {
            z = false;
            z2 = false;
        }
        if (map.size() == 2) {
            if (l111 == null) {
                throw new TemplateModelException("Second parameter can only be namespace");
            }
            if (z) {
                throw new TemplateModelException("Cannot specify namespace for a local assignment");
            }
            if (z2) {
                throw new TemplateModelException("Cannot specify namespace for a global assignment");
            }
            if (!(l111 instanceof Environment.Namespace)) {
                throw new TemplateModelException("namespace parameter does not specify a namespace. It is a " + l111.getClass().getName());
            }
        } else if (map.size() != 1) {
            throw new TemplateModelException("Bad parameters. Use only one of 'var' or 'local' or 'global' parameters.");
        }
        if (!(obj instanceof LIll)) {
            throw new TemplateModelException("'var' or 'local' or 'global' parameter doesn't evaluate to a string");
        }
        String asString = ((LIll) obj).getAsString();
        if (asString != null) {
            return new IL1Iii(new StringBuilder(), writer, z, Environment.LLii1I(), asString, z2, l111);
        }
        throw new TemplateModelException("'var' or 'local' or 'global' parameter evaluates to null string");
    }
}
