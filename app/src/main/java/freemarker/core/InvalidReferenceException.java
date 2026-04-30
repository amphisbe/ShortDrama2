package freemarker.core;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class InvalidReferenceException extends TemplateException {
    static final InvalidReferenceException FAST_INSTANCE;
    private static final Object[] TIP;
    private static final String TIP_JSP_TAGLIBS = "The \"JspTaglibs\" variable isn't a core FreeMarker feature; it's only available when templates are invoked through freemarker.ext.servlet.FreemarkerServlet (or other custom FreeMarker-JSP integration solution).";
    private static final String TIP_LAST_STEP_DOT = "It's the step after the last dot that caused this error, not those before it.";
    private static final String TIP_LAST_STEP_SQUARE_BRACKET = "It's the final [] step that caused this error, not those before it.";
    private static final Object[] TIP_MISSING_ASSIGNMENT_TARGET;
    private static final String TIP_NO_DOLLAR = "Variable references must not start with \"$\", unless the \"$\" is really part of the variable name.";

    static {
        Environment environmentLLii1I = Environment.LLii1I();
        try {
            Environment.ILIIiI(null);
            FAST_INSTANCE = new InvalidReferenceException("Invalid reference. Details are unavilable, as this should have been handled by an FTL construct. If it wasn't, that's problably a bug in FreeMarker.", null);
            Environment.ILIIiI(environmentLLii1I);
            TIP = new Object[]{"If the failing expression is known to legally refer to something that's sometimes null or missing, either specify a default value like myOptionalVar!myDefault, or use ", "<#if myOptionalVar??>", "when-present", "<#else>", "when-missing", "</#if>", ". (These only cover the last step of the expression; to cover the whole expression, use parenthesis: (myOptionalVar.foo)!myDefault, (myOptionalVar.foo)??"};
            TIP_MISSING_ASSIGNMENT_TARGET = new Object[]{"If the target variable is known to be legally null or missing sometimes, instead of something like ", "<#assign x += 1>", ", you could write ", "<#if x??>", "<#assign x += 1>", "</#if>", " or ", "<#assign x = (x!0) + 1>"};
        } catch (Throwable th) {
            Environment.ILIIiI(environmentLLii1I);
            throw th;
        }
    }

    public InvalidReferenceException(Environment environment) {
        super("Invalid reference: The expression has evaluated to null or refers to something that doesn't exist.", environment);
    }

    public static InvalidReferenceException getInstance(ii111i ii111iVar, Environment environment) {
        if (environment != null && environment.LLIIllII()) {
            return FAST_INSTANCE;
        }
        if (ii111iVar == null) {
            return new InvalidReferenceException(environment);
        }
        C3305ll c3305llILil = new C3305ll("The following has evaluated to null or missing:").ILil(ii111iVar);
        if (endsWithDollarVariable(ii111iVar)) {
            c3305llILil.m9801il(TIP_NO_DOLLAR, TIP);
        } else if (ii111iVar instanceof II1LL) {
            String strLIlLi = ((II1LL) ii111iVar).LIlLi();
            String str = "size".equals(strLIlLi) ? "To query the size of a collection or map use ?size, like myList?size" : SessionDescription.ATTR_LENGTH.equals(strLIlLi) ? "To query the length of a string use ?length, like myString?size" : null;
            c3305llILil.m9801il(str == null ? new Object[]{TIP_LAST_STEP_DOT, TIP} : new Object[]{TIP_LAST_STEP_DOT, str, TIP});
        } else if (ii111iVar instanceof C3262iIi) {
            c3305llILil.m9801il(TIP_LAST_STEP_SQUARE_BRACKET, TIP);
        } else if ((ii111iVar instanceof Ii1I1LlI) && ((Ii1I1LlI) ii111iVar).LIlLi().equals("JspTaglibs")) {
            c3305llILil.m9801il(TIP_JSP_TAGLIBS, TIP);
        } else {
            c3305llILil.m9798L11I(TIP);
        }
        return new InvalidReferenceException(c3305llILil, environment, ii111iVar);
    }

    public InvalidReferenceException(String str, Environment environment) {
        super(str, environment);
    }

    private static boolean endsWithDollarVariable(ii111i ii111iVar) {
        if ((ii111iVar instanceof Ii1I1LlI) && ((Ii1I1LlI) ii111iVar).LIlLi().startsWith("$")) {
            return true;
        }
        return (ii111iVar instanceof II1LL) && ((II1LL) ii111iVar).LIlLi().startsWith("$");
    }

    public InvalidReferenceException(C3305ll c3305ll, Environment environment, ii111i ii111iVar) {
        super(null, environment, ii111iVar, c3305ll);
    }

    public static InvalidReferenceException getInstance(int i, String str, String str2, Environment environment) {
        if (environment != null && environment.LLIIllII()) {
            return FAST_INSTANCE;
        }
        C3305ll c3305ll = new C3305ll("The target variable of the assignment, ", new IllIli1(str), ", was null or missing in the " + iILLL1.m9567i(i) + ", and the \"", str2, "\" operator must get its value from there before assigning to it.");
        if (str.startsWith("$")) {
            c3305ll.m9801il(TIP_NO_DOLLAR, TIP_MISSING_ASSIGNMENT_TARGET);
        } else {
            c3305ll.m9798L11I(TIP_MISSING_ASSIGNMENT_TARGET);
        }
        return new InvalidReferenceException(c3305ll, environment, null);
    }
}
