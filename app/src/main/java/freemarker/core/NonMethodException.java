package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.InterfaceC3346lIII;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class NonMethodException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {InterfaceC3346lIII.class};
    private static final Class[] EXPECTED_TYPES_WITH_FUNCTION = {InterfaceC3346lIII.class, LLIl11l.class};

    public NonMethodException(Environment environment) {
        super(environment, "Expecting method value here");
    }

    public NonMethodException(String str, Environment environment) {
        super(environment, str);
    }

    public NonMethodException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonMethodException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, TJAdUnitConstants.String.METHOD, EXPECTED_TYPES, environment);
    }

    public NonMethodException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, TJAdUnitConstants.String.METHOD, EXPECTED_TYPES, str, environment);
    }

    public NonMethodException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        this(ii111iVar, l111, false, false, strArr, environment);
    }

    public NonMethodException(ii111i ii111iVar, L111 l111, boolean z, boolean z2, String[] strArr, Environment environment) throws InvalidReferenceException {
        StringBuilder sb = new StringBuilder();
        sb.append(TJAdUnitConstants.String.METHOD);
        sb.append(z ? " or function" : "");
        sb.append(z2 ? " or lambda expression" : "");
        super(ii111iVar, l111, sb.toString(), z ? EXPECTED_TYPES_WITH_FUNCTION : EXPECTED_TYPES, strArr, environment);
    }
}
