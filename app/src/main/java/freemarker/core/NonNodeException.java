package freemarker.core;

import freemarker.template.L111;
import freemarker.template.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class NonNodeException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {L1l.class};

    public NonNodeException(Environment environment) {
        super(environment, "Expecting node value here");
    }

    public NonNodeException(String str, Environment environment) {
        super(environment, str);
    }

    public NonNodeException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonNodeException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "node", EXPECTED_TYPES, environment);
    }

    public NonNodeException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "node", EXPECTED_TYPES, str, environment);
    }

    public NonNodeException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "node", EXPECTED_TYPES, strArr, environment);
    }
}
