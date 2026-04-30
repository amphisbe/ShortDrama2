package freemarker.core;

import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class NonMarkupOutputException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {LL1L11.class};

    public NonMarkupOutputException(Environment environment) {
        super(environment, "Expecting markup output value here");
    }

    public NonMarkupOutputException(String str, Environment environment) {
        super(environment, str);
    }

    public NonMarkupOutputException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonMarkupOutputException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "markup output", EXPECTED_TYPES, environment);
    }

    public NonMarkupOutputException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "markup output", EXPECTED_TYPES, str, environment);
    }

    public NonMarkupOutputException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "markup output", EXPECTED_TYPES, strArr, environment);
    }
}
