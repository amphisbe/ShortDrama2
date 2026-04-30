package freemarker.template;

import freemarker.core.Environment;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface llliI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final llliI f29812IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final llliI f29813ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final llliI f29811I1I = new I1I();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final llliI f15114IL = new IL();

    public static class IL1Iii implements llliI {
        @Override // freemarker.template.llliI
        public void IL1Iii(TemplateException templateException, Environment environment, Writer writer) {
        }
    }

    public static class ILil implements llliI {
        @Override // freemarker.template.llliI
        public void IL1Iii(TemplateException templateException, Environment environment, Writer writer) throws TemplateException {
            throw templateException;
        }
    }

    /* JADX INFO: renamed from: freemarker.template.llliI$I丨L, reason: invalid class name */
    public static class IL implements llliI {
        @Override // freemarker.template.llliI
        public void IL1Iii(TemplateException templateException, Environment environment, Writer writer) throws TemplateException {
            if (environment.m94051l1()) {
                throw templateException;
            }
            boolean z = writer instanceof PrintWriter;
            PrintWriter printWriter = z ? (PrintWriter) writer : new PrintWriter(writer);
            try {
                printWriter.print("<!-- FREEMARKER ERROR MESSAGE STARTS HERE --><!-- ]]> --><script language=javascript>//\"></script><script language=javascript>//'></script><script language=javascript>//\"></script><script language=javascript>//'></script></title></xmp></script></noscript></style></object></head></pre></table></form></table></table></table></a></u></i></b><div align='left' style='background-color:#FFFF7C; display:block; border-top:double; padding:4px; margin:0; font-family:Arial,sans-serif; ");
                printWriter.print("color:#A80000; font-size:12px; font-style:normal; font-variant:normal; font-weight:normal; text-decoration:none; text-transform: none");
                printWriter.print("'><b style='font-size:12px; font-style:normal; font-weight:bold; text-decoration:none; text-transform: none;'>FreeMarker template error  (HTML_DEBUG mode; use RETHROW in production!)</b><pre style='display:block; background: none; border: 0; margin:0; padding: 0;font-family:monospace; ");
                printWriter.print("color:#A80000; font-size:12px; font-style:normal; font-variant:normal; font-weight:normal; text-decoration:none; text-transform: none");
                printWriter.println("; white-space: pre-wrap; white-space: -moz-pre-wrap; white-space: -pre-wrap; white-space: -o-pre-wrap; word-wrap: break-word;'>");
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter2 = new PrintWriter(stringWriter);
                templateException.printStackTrace(printWriter2, false, true, true);
                printWriter2.close();
                printWriter.println();
                printWriter.println(IIi.Lil(stringWriter.toString()));
                printWriter.println("</pre></div></html>");
                printWriter.flush();
                if (!z) {
                    throw templateException;
                }
                throw templateException;
            } finally {
                if (!z) {
                    printWriter.close();
                }
            }
        }
    }

    void IL1Iii(TemplateException templateException, Environment environment, Writer writer) throws TemplateException;

    public static class I1I implements llliI {
        @Override // freemarker.template.llliI
        public void IL1Iii(TemplateException templateException, Environment environment, Writer writer) throws TemplateException {
            PrintWriter printWriter;
            if (!environment.m94051l1()) {
                if (writer instanceof PrintWriter) {
                    printWriter = (PrintWriter) writer;
                } else {
                    printWriter = new PrintWriter(writer);
                }
                printWriter.print("FreeMarker template error (DEBUG mode; use RETHROW in production!):\n");
                templateException.printStackTrace(printWriter, false, true, true);
                printWriter.flush();
                throw templateException;
            }
            throw templateException;
        }
    }
}
