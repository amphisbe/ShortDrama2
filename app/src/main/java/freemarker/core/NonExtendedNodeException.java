package freemarker.core;

import freemarker.template.L111;
import freemarker.template.iILLl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class NonExtendedNodeException extends UnexpectedTypeException {
    private static final Class<?>[] EXPECTED_TYPES = {iILLl.class};

    public NonExtendedNodeException(Environment environment) {
        super(environment, "Expecting extended node value here");
    }

    public NonExtendedNodeException(String str, Environment environment) {
        super(environment, str);
    }

    public NonExtendedNodeException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonExtendedNodeException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended node", EXPECTED_TYPES, environment);
    }

    public NonExtendedNodeException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended node", EXPECTED_TYPES, str, environment);
    }

    public NonExtendedNodeException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "extended node", EXPECTED_TYPES, strArr, environment);
    }
}
