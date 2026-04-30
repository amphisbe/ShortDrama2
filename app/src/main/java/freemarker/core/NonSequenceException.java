package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class NonSequenceException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {InterfaceC3345ill.class};

    public NonSequenceException(Environment environment) {
        super(environment, "Expecting sequence value here");
    }

    public NonSequenceException(String str, Environment environment) {
        super(environment, str);
    }

    public NonSequenceException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonSequenceException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        this(ii111iVar, l111, li1.I11L.f31174IL1Iii, environment);
    }

    public NonSequenceException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        this(ii111iVar, l111, new Object[]{str}, environment);
    }

    public NonSequenceException(ii111i ii111iVar, L111 l111, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "sequence", EXPECTED_TYPES, objArr, environment);
    }
}
