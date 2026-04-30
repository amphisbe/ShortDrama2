package freemarker.core;

import freemarker.template.IIi;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class NonNumericalException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {IIi.class};

    public NonNumericalException(Environment environment) {
        super(environment, "Expecting numerical value here");
    }

    public NonNumericalException(String str, Environment environment) {
        super(environment, str);
    }

    public static NonNumericalException newMalformedNumberException(ii111i ii111iVar, String str, Environment environment) {
        return new NonNumericalException(new C3305ll("Can't convert this string to number: ", new IllIli1(str)).ILil(ii111iVar), environment);
    }

    public NonNumericalException(C3305ll c3305ll, Environment environment) {
        super(environment, c3305ll);
    }

    public NonNumericalException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "number", EXPECTED_TYPES, environment);
    }

    public NonNumericalException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "number", EXPECTED_TYPES, str, environment);
    }

    public NonNumericalException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "number", EXPECTED_TYPES, strArr, environment);
    }

    public NonNumericalException(String str, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(str, l111, "number", EXPECTED_TYPES, strArr, environment);
    }
}
