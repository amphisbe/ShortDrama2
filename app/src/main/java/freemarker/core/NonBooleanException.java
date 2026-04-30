package freemarker.core;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import freemarker.template.L111;
import freemarker.template.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class NonBooleanException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {lIlii.class};

    public NonBooleanException(Environment environment) {
        super(environment, "Expecting boolean value here");
    }

    public NonBooleanException(String str, Environment environment) {
        super(environment, str);
    }

    public NonBooleanException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    public NonBooleanException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, TypedValues.Custom.S_BOOLEAN, EXPECTED_TYPES, environment);
    }

    public NonBooleanException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, TypedValues.Custom.S_BOOLEAN, EXPECTED_TYPES, str, environment);
    }

    public NonBooleanException(ii111i ii111iVar, L111 l111, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, TypedValues.Custom.S_BOOLEAN, EXPECTED_TYPES, strArr, environment);
    }
}
