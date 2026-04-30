package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class NonDateException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {freemarker.template.I11li1.class};

    public NonDateException(Environment environment) {
        super(environment, "Expecting date/time value here");
    }

    public NonDateException(String str, Environment environment) {
        super(environment, str);
    }

    public NonDateException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "date/time", EXPECTED_TYPES, environment);
    }

    public NonDateException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "date/time", EXPECTED_TYPES, str, environment);
    }

    public NonDateException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "date/time", EXPECTED_TYPES, strArr, environment);
    }
}
