package freemarker.core;

import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class NonSequenceOrCollectionException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {InterfaceC3345ill.class, freemarker.template.iIi1.class};
    private static final String ITERABLE_SUPPORT_HINT = "The problematic value is a java.lang.Iterable. Using DefaultObjectWrapper(..., iterableSupport=true) as the object_wrapper setting of the FreeMarker configuration should solve this.";

    public NonSequenceOrCollectionException(Environment environment) {
        super(environment, "Expecting sequence or collection value here");
    }

    public NonSequenceOrCollectionException(String str, Environment environment) {
        super(environment, str);
    }

    public static boolean isWrappedIterable(L111 l111) {
        return (l111 instanceof p082LlllL.I1I) && (((p082LlllL.I1I) l111).getWrappedObject() instanceof Iterable);
    }

    public NonSequenceOrCollectionException(Environment environment, C3305ll c3305ll) {
        super(environment, c3305ll);
    }

    private static Object[] extendTipsIfIterable(L111 l111, Object[] objArr) {
        int length;
        if (isWrappedIterable(l111)) {
            if (objArr != null) {
                length = objArr.length;
            } else {
                length = 0;
            }
            Object[] objArr2 = new Object[length + 1];
            for (int i = 0; i < length; i++) {
                objArr2[i] = objArr[i];
            }
            objArr2[length] = ITERABLE_SUPPORT_HINT;
            return objArr2;
        }
        return objArr;
    }

    public NonSequenceOrCollectionException(ii111i ii111iVar, L111 l111, Environment environment) throws InvalidReferenceException {
        this(ii111iVar, l111, li1.I11L.f31174IL1Iii, environment);
    }

    public NonSequenceOrCollectionException(ii111i ii111iVar, L111 l111, String str, Environment environment) throws InvalidReferenceException {
        this(ii111iVar, l111, new Object[]{str}, environment);
    }

    public NonSequenceOrCollectionException(ii111i ii111iVar, L111 l111, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(ii111iVar, l111, "sequence or collection", EXPECTED_TYPES, extendTipsIfIterable(l111, objArr), environment);
    }
}
