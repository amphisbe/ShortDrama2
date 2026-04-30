package freemarker.core;

import freemarker.template.IIiI;
import freemarker.template.InterfaceC1031;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.Template;
import java.io.IOException;
import java.io.StringReader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: renamed from: freemarker.core.iiilI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3274iiilI extends AbstractC3299lilIL {

    /* JADX INFO: renamed from: freemarker.core.iiilI$IL1Iii */
    public class IL1Iii implements InterfaceC1031 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Template f14746ill;

        /* JADX INFO: renamed from: freemarker.core.iiilI$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1024IL1Iii extends Writer implements AutoCloseable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Writer f14748ill;

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1024IL1Iii(Object obj, Writer writer) {
                super(obj);
                this.f14748ill = writer;
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                this.f14748ill.flush();
            }

            @Override // java.io.Writer
            public void write(char[] cArr, int i, int i2) throws IOException {
                this.f14748ill.write(cArr, i, i2);
            }
        }

        @Override // freemarker.template.InterfaceC1031
        public Writer Lil(Writer writer, Map map) throws _TemplateModelException {
            try {
                Environment environmentLLii1I = Environment.LLii1I();
                boolean zM9367L11Li = environmentLLii1I.m9367L11Li(false);
                try {
                    environmentLLii1I.Ii1I1LlI(this.f14746ill);
                    return new C1024IL1Iii(writer, writer);
                } finally {
                    environmentLLii1I.m9367L11Li(zM9367L11Li);
                }
            } catch (Exception e) {
                throw new _TemplateModelException(e, "Template created with \"?", C3274iiilI.this.f14705iI1iI, "\" has stopped with this error:\n\n", "---begin-message---\n", new Li(e), "\n---end-message---");
            }
        }

        public IL1Iii(Template template) {
            this.f14746ill = template;
        }
    }

    @Override // freemarker.core.AbstractC3299lilIL
    public L111 IIi1II(Environment environment) throws _MiscTemplateException, UnexpectedTypeException {
        ii111i ii111iVar;
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        String strMo9769iIl1il = "anonymous_interpreted";
        if (l111M9833i11LL instanceof InterfaceC3345ill) {
            ii111iVar = (ii111i) new C3262iIi(this.f29568LLL, new l11IL(0)).llliI(this.f29568LLL);
            if (((InterfaceC3345ill) l111M9833i11LL).size() > 1) {
                strMo9769iIl1il = ((ii111i) new C3262iIi(this.f29568LLL, new l11IL(1)).llliI(this.f29568LLL)).mo9769iIl1il(environment);
            }
        } else {
            if (!(l111M9833i11LL instanceof LIll)) {
                throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "sequence or string", new Class[]{InterfaceC3345ill.class, LIll.class}, environment);
            }
            ii111iVar = this.f29568LLL;
        }
        String strMo9769iIl1il2 = ii111iVar.mo9769iIl1il(environment);
        Template templateL1ILIl = environment.m9362IlILil().mo9490IL().intValue() >= IIiI.f15067L11I ? environment.l1ILIl() : environment.LiiLI();
        try {
            i1iIiI i1iiiiIlll = templateL1ILIl.illl();
            AbstractC3304lIliI outputFormat = i1iiiiIlll.getOutputFormat();
            AbstractC3304lIliI abstractC3304lIliI = this.f29673iIilII1;
            i1iIiI c3243IlliI = outputFormat != abstractC3304lIliI ? new C3243IlliI(i1iiiiIlll, abstractC3304lIliI, Integer.valueOf(this.f29672i1)) : i1iiiiIlll;
            String str = strMo9769iIl1il;
            StringBuilder sb = new StringBuilder();
            sb.append(templateL1ILIl.l1L() != null ? templateL1ILIl.l1L() : "nameless_template");
            sb.append("->");
            sb.append(str);
            Template template = new Template(sb.toString(), null, new StringReader(strMo9769iIl1il2), templateL1ILIl.IliI(), c3243IlliI, null);
            template.mo9327IL1iLI(environment.iI());
            return new IL1Iii(template);
        } catch (IOException e) {
            throw new _MiscTemplateException(this, e, environment, "Template parsing with \"?", this.f14705iI1iI, "\" has failed with this error:\n\n", "---begin-message---\n", new Li(e), "\n---end-message---", "\n\nThe failed expression:");
        }
    }
}
