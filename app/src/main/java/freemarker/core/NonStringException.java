package freemarker.core;

import freemarker.template.IIi;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class NonStringException extends UnexpectedTypeException {
    private static final String DEFAULT_DESCRIPTION = "Expecting string or something automatically convertible to string (number, date or boolean) value here";
    static final Class[] STRING_COERCABLE_TYPES = {LIll.class, IIi.class, freemarker.template.I11li1.class, lIlii.class};
    static final String STRING_COERCABLE_TYPES_DESC = "string or something automatically convertible to string (number, date or boolean)";

    public NonStringException(Environment environment) {
        super(environment, DEFAULT_DESCRIPTION);
    }

    public NonStringException(String str, Environment environment) {
        super(environment, str);
    }

    public NonStringException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonStringException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, STRING_COERCABLE_TYPES_DESC, STRING_COERCABLE_TYPES, environment);
    }

    public NonStringException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, STRING_COERCABLE_TYPES_DESC, STRING_COERCABLE_TYPES, str, environment);
    }

    public NonStringException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, STRING_COERCABLE_TYPES_DESC, STRING_COERCABLE_TYPES, strArr, environment);
    }
}
