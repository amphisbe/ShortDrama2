package freemarker.core;

import freemarker.template.L111;
import freemarker.template.LlLLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class NonExtendedHashException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {LlLLL.class};

    public NonExtendedHashException(Environment environment) {
        super(environment, "Expecting extended hash value here");
    }

    public NonExtendedHashException(String str, Environment environment) {
        super(environment, str);
    }

    public NonExtendedHashException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonExtendedHashException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended hash", EXPECTED_TYPES, environment);
    }

    public NonExtendedHashException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended hash", EXPECTED_TYPES, str, environment);
    }

    public NonExtendedHashException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended hash", EXPECTED_TYPES, strArr, environment);
    }
}
