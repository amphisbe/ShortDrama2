package freemarker.template;

import freemarker.core.C3305ll;
import freemarker.core.Environment;
import freemarker.core.LLil1iI;
import freemarker.core.iLLlI;
import freemarker.core.ii111i;
import freemarker.core.ilI1ILI;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TemplateException extends Exception {
    private static final String FTL_INSTRUCTION_STACK_TRACE_TITLE = "FTL stack trace (\"~\" means nesting-related):";
    private final transient ii111i blamedExpression;
    private String blamedExpressionString;
    private boolean blamedExpressionStringCalculated;
    private Integer columnNumber;
    private String description;
    private transient C3305ll descriptionBuilder;
    private Integer endColumnNumber;
    private Integer endLineNumber;
    private final transient Environment env;
    private transient LLil1iI[] ftlInstructionStackSnapshot;
    private Integer lineNumber;
    private transient Object lock;
    private transient String message;
    private transient ThreadLocal messageWasAlreadyPrintedForThisTrace;
    private transient String messageWithoutStackTop;
    private boolean positionsCalculated;
    private String renderedFtlInstructionStackSnapshot;
    private String renderedFtlInstructionStackSnapshotTop;
    private String templateName;
    private String templateSourceName;

    public interface I1I {
        void I1I(Object obj);

        void IL1Iii(Throwable th);

        void ILil(Object obj);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        void mo9957IL();
    }

    public static class IL1Iii implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final PrintStream f29805IL1Iii;

        @Override // freemarker.template.TemplateException.I1I
        public void I1I(Object obj) {
            this.f29805IL1Iii.println(obj);
        }

        @Override // freemarker.template.TemplateException.I1I
        public void IL1Iii(Throwable th) {
            if (th instanceof TemplateException) {
                ((TemplateException) th).printStandardStackTrace(this.f29805IL1Iii);
            } else {
                th.printStackTrace(this.f29805IL1Iii);
            }
        }

        @Override // freemarker.template.TemplateException.I1I
        public void ILil(Object obj) {
            this.f29805IL1Iii.print(obj);
        }

        @Override // freemarker.template.TemplateException.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo9957IL() {
            this.f29805IL1Iii.println();
        }

        public IL1Iii(PrintStream printStream) {
            this.f29805IL1Iii = printStream;
        }
    }

    public static class ILil implements I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final PrintWriter f29806IL1Iii;

        @Override // freemarker.template.TemplateException.I1I
        public void I1I(Object obj) {
            this.f29806IL1Iii.println(obj);
        }

        @Override // freemarker.template.TemplateException.I1I
        public void IL1Iii(Throwable th) {
            if (th instanceof TemplateException) {
                ((TemplateException) th).printStandardStackTrace(this.f29806IL1Iii);
            } else {
                th.printStackTrace(this.f29806IL1Iii);
            }
        }

        @Override // freemarker.template.TemplateException.I1I
        public void ILil(Object obj) {
            this.f29806IL1Iii.print(obj);
        }

        @Override // freemarker.template.TemplateException.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo9957IL() {
            this.f29806IL1Iii.println();
        }

        public ILil(PrintWriter printWriter) {
            this.f29806IL1Iii = printWriter;
        }
    }

    public TemplateException(Environment environment) {
        this((String) null, (Exception) null, environment);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        printStackTrace(printStream, true, true, true);
    }

    public void printStandardStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
    }

    public TemplateException(String str, Environment environment) {
        this(str, (Exception) null, environment);
    }

    private void calculatePosition() {
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    ilI1ILI ili1ili = this.blamedExpression;
                    if (ili1ili == null) {
                        ilI1ILI[] ili1iliArr = this.ftlInstructionStackSnapshot;
                        ili1ili = (ili1iliArr == null || ili1iliArr.length == 0) ? null : ili1iliArr[0];
                    }
                    if (ili1ili != null && ili1ili.m9609LlLLL() > 0) {
                        Template templateM9610iI1iI = ili1ili.m9610iI1iI();
                        this.templateName = templateM9610iI1iI != null ? templateM9610iI1iI.l1L() : null;
                        this.templateSourceName = templateM9610iI1iI != null ? templateM9610iI1iI.m9954IiL() : null;
                        this.lineNumber = Integer.valueOf(ili1ili.m9609LlLLL());
                        this.columnNumber = Integer.valueOf(ili1ili.m9615l());
                        this.endLineNumber = Integer.valueOf(ili1ili.m9613l1IIi1());
                        this.endColumnNumber = Integer.valueOf(ili1ili.m9616());
                    }
                    this.positionsCalculated = true;
                    deleteFTLInstructionStackSnapshotIfNotNeeded();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void deleteFTLInstructionStackSnapshotIfNotNeeded() {
        if (this.renderedFtlInstructionStackSnapshot == null || this.renderedFtlInstructionStackSnapshotTop == null) {
            return;
        }
        if (this.positionsCalculated || this.blamedExpression != null) {
            this.ftlInstructionStackSnapshot = null;
        }
    }

    private String getDescription() {
        String str;
        C3305ll c3305ll;
        synchronized (this.lock) {
            try {
                if (this.description == null && (c3305ll = this.descriptionBuilder) != null) {
                    LLil1iI failingInstruction = getFailingInstruction();
                    Environment environment = this.env;
                    this.description = c3305ll.ILL(failingInstruction, environment != null ? environment.LI11() : true);
                    this.descriptionBuilder = null;
                }
                str = this.description;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    private String getFTLInstructionStackTopFew() {
        String string;
        synchronized (this.lock) {
            try {
                LLil1iI[] lLil1iIArr = this.ftlInstructionStackSnapshot;
                if (lLil1iIArr == null && this.renderedFtlInstructionStackSnapshotTop == null) {
                    return null;
                }
                if (this.renderedFtlInstructionStackSnapshotTop == null) {
                    if (lLil1iIArr.length == 0) {
                        string = "";
                    } else {
                        StringWriter stringWriter = new StringWriter();
                        iLLlI.m9569IiL(this.ftlInstructionStackSnapshot, true, stringWriter);
                        string = stringWriter.toString();
                    }
                    if (this.renderedFtlInstructionStackSnapshotTop == null) {
                        this.renderedFtlInstructionStackSnapshotTop = string;
                        deleteFTLInstructionStackSnapshotIfNotNeeded();
                    }
                }
                return this.renderedFtlInstructionStackSnapshotTop.length() != 0 ? this.renderedFtlInstructionStackSnapshotTop : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private LLil1iI getFailingInstruction() {
        LLil1iI[] lLil1iIArr = this.ftlInstructionStackSnapshot;
        if (lLil1iIArr == null || lLil1iIArr.length <= 0) {
            return null;
        }
        return lLil1iIArr[0];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.lock = new Object();
        objectInputStream.defaultReadObject();
    }

    public ii111i getBlamedExpression() {
        return this.blamedExpression;
    }

    public String getBlamedExpressionString() {
        String str;
        synchronized (this.lock) {
            try {
                if (!this.blamedExpressionStringCalculated) {
                    ii111i ii111iVar = this.blamedExpression;
                    if (ii111iVar != null) {
                        this.blamedExpressionString = ii111iVar.mo9438L111();
                    }
                    this.blamedExpressionStringCalculated = true;
                }
                str = this.blamedExpressionString;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public Integer getColumnNumber() {
        Integer num;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                num = this.columnNumber;
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }

    public Integer getEndColumnNumber() {
        Integer num;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                num = this.endColumnNumber;
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }

    public Integer getEndLineNumber() {
        Integer num;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                num = this.endLineNumber;
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }

    public Environment getEnvironment() {
        return this.env;
    }

    public String getFTLInstructionStack() {
        synchronized (this.lock) {
            try {
                if (this.ftlInstructionStackSnapshot == null && this.renderedFtlInstructionStackSnapshot == null) {
                    return null;
                }
                if (this.renderedFtlInstructionStackSnapshot == null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    iLLlI.m9569IiL(this.ftlInstructionStackSnapshot, false, printWriter);
                    printWriter.close();
                    if (this.renderedFtlInstructionStackSnapshot == null) {
                        this.renderedFtlInstructionStackSnapshot = stringWriter.toString();
                        deleteFTLInstructionStackSnapshotIfNotNeeded();
                    }
                }
                return this.renderedFtlInstructionStackSnapshot;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Integer getLineNumber() {
        Integer num;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                num = this.lineNumber;
            } catch (Throwable th) {
                throw th;
            }
        }
        return num;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        ThreadLocal threadLocal = this.messageWasAlreadyPrintedForThisTrace;
        if (threadLocal != null && threadLocal.get() == Boolean.TRUE) {
            return "[... Exception message was already printed; see it above ...]";
        }
        synchronized (this.lock) {
            try {
                if (this.message == null) {
                    renderMessages();
                }
                str = this.message;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public String getMessageWithoutStackTop() {
        String str;
        synchronized (this.lock) {
            try {
                if (this.messageWithoutStackTop == null) {
                    renderMessages();
                }
                str = this.messageWithoutStackTop;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Deprecated
    public String getTemplateName() {
        String str;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                str = this.templateName;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public String getTemplateSourceName() {
        String str;
        synchronized (this.lock) {
            try {
                if (!this.positionsCalculated) {
                    calculatePosition();
                }
                str = this.templateSourceName;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        printStackTrace(printWriter, true, true, true);
    }

    public void printStandardStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
    }

    public TemplateException(Exception exc, Environment environment) {
        this((String) null, exc, environment);
    }

    private void renderMessages() {
        String description = getDescription();
        if (description != null && description.length() != 0) {
            this.messageWithoutStackTop = description;
        } else if (getCause() != null) {
            this.messageWithoutStackTop = "No error description was specified for this error; low-level message: " + getCause().getClass().getName() + ": " + getCause().getMessage();
        } else {
            this.messageWithoutStackTop = "[No error description was available.]";
        }
        String fTLInstructionStackTopFew = getFTLInstructionStackTopFew();
        if (fTLInstructionStackTopFew != null) {
            String str = this.messageWithoutStackTop + "\n\n----" + IOUtils.LINE_SEPARATOR_UNIX + FTL_INSTRUCTION_STACK_TRACE_TITLE + IOUtils.LINE_SEPARATOR_UNIX + fTLInstructionStackTopFew + "----";
            this.message = str;
            this.messageWithoutStackTop = str.substring(0, this.messageWithoutStackTop.length());
            return;
        }
        this.message = this.messageWithoutStackTop;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException, ClassNotFoundException {
        getFTLInstructionStack();
        getFTLInstructionStackTopFew();
        getDescription();
        calculatePosition();
        getBlamedExpressionString();
        objectOutputStream.defaultWriteObject();
    }

    @Deprecated
    public Exception getCauseException() {
        if (getCause() instanceof Exception) {
            return (Exception) getCause();
        }
        return new Exception("Wrapped to Exception: " + getCause(), getCause());
    }

    public void printStackTrace(PrintWriter printWriter, boolean z, boolean z2, boolean z3) {
        synchronized (printWriter) {
            printStackTrace(new ILil(printWriter), z, z2, z3);
        }
    }

    public TemplateException(Throwable th, Environment environment) {
        this((String) null, th, environment);
    }

    public TemplateException(String str, Exception exc, Environment environment) {
        this(str, exc, environment, null, null);
    }

    public TemplateException(String str, Throwable th, Environment environment) {
        this(str, th, environment, null, null);
    }

    public void printStackTrace(PrintStream printStream, boolean z, boolean z2, boolean z3) {
        synchronized (printStream) {
            printStackTrace(new IL1Iii(printStream), z, z2, z3);
        }
    }

    public TemplateException(Throwable th, Environment environment, ii111i ii111iVar, C3305ll c3305ll) {
        this(null, th, environment, ii111iVar, c3305ll);
    }

    private TemplateException(String str, Throwable th, Environment environment, ii111i ii111iVar, C3305ll c3305ll) {
        super(th);
        this.lock = new Object();
        environment = environment == null ? Environment.LLii1I() : environment;
        this.env = environment;
        this.blamedExpression = ii111iVar;
        this.descriptionBuilder = c3305ll;
        this.description = str;
        if (environment != null) {
            this.ftlInstructionStackSnapshot = iLLlI.Ilil(environment);
        }
    }

    private void printStackTrace(I1I i1i, boolean z, boolean z2, boolean z3) {
        synchronized (i1i) {
            if (z) {
                try {
                    i1i.I1I("FreeMarker template error:");
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                String fTLInstructionStack = getFTLInstructionStack();
                if (fTLInstructionStack != null) {
                    i1i.I1I(getMessageWithoutStackTop());
                    i1i.mo9957IL();
                    i1i.I1I("----");
                    i1i.I1I(FTL_INSTRUCTION_STACK_TRACE_TITLE);
                    i1i.ILil(fTLInstructionStack);
                    i1i.I1I("----");
                } else {
                    z2 = false;
                    z3 = true;
                }
            }
            if (z3) {
                if (z2) {
                    i1i.mo9957IL();
                    i1i.I1I("Java stack trace (for programmers):");
                    i1i.I1I("----");
                    synchronized (this.lock) {
                        try {
                            if (this.messageWasAlreadyPrintedForThisTrace == null) {
                                this.messageWasAlreadyPrintedForThisTrace = new ThreadLocal();
                            }
                            this.messageWasAlreadyPrintedForThisTrace.set(Boolean.TRUE);
                        } finally {
                        }
                    }
                    try {
                        i1i.IL1Iii(this);
                        this.messageWasAlreadyPrintedForThisTrace.set(Boolean.FALSE);
                    } catch (Throwable th2) {
                        this.messageWasAlreadyPrintedForThisTrace.set(Boolean.FALSE);
                        throw th2;
                    }
                } else {
                    i1i.IL1Iii(this);
                }
                if (getCause() != null && getCause().getCause() == null) {
                    try {
                        Throwable th3 = (Throwable) getCause().getClass().getMethod("getRootCause", li1.I11L.f31175ILil).invoke(getCause(), li1.I11L.f31174IL1Iii);
                        if (th3 != null) {
                            i1i.I1I("ServletException root cause: ");
                            i1i.IL1Iii(th3);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
