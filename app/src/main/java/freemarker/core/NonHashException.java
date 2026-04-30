package freemarker.core;

import freemarker.template.L111;
import freemarker.template.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class NonHashException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {l.class};

    public NonHashException(Environment environment) {
        super(environment, "Expecting hash value here");
    }

    public NonHashException(String str, Environment environment) {
        super(environment, str);
    }

    public NonHashException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonHashException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "hash", EXPECTED_TYPES, environment);
    }

    public NonHashException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "hash", EXPECTED_TYPES, str, environment);
    }

    public NonHashException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "hash", EXPECTED_TYPES, strArr, environment);
    }
}
