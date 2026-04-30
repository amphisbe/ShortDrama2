package freemarker.core;

import com.tapjoy.TJAdUnitConstants;
import freemarker.template.IIi;
import freemarker.template.IIiI;
import freemarker.template.L111;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import freemarker.template.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class L1iI1 extends iILilI implements InterfaceC3273iiLl {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public final IL1Iii f29536iIilII1 = new IL1Iii();

    public static class IL1Iii extends iILilI {
        @Override // freemarker.core.iILilI
        /* JADX INFO: renamed from: il丨iiL丨 */
        public L111 mo9511iliiL(Environment environment, L111 l111) throws TemplateModelException {
            Number numberLlLI1 = ililL1L1.LlLI1((IIi) l111, this.f29568LLL);
            return ((numberLlLI1 instanceof Integer) || (numberLlLI1 instanceof Long)) ? new SimpleScalar(numberLlLI1.toString()) : new SimpleScalar(environment.m9366IiILI().format(numberLlLI1));
        }
    }

    @Override // freemarker.core.iILilI, freemarker.core.ii111i
    public L111 I1(Environment environment) throws UnexpectedTypeException {
        L111 l111M9833i11LL = this.f29568LLL.m9833i11LL(environment);
        if (l111M9833i11LL instanceof IIi) {
            return mo9511iliiL(environment, l111M9833i11LL);
        }
        if (l111M9833i11LL instanceof lIlii) {
            return new SimpleScalar(((lIlii) l111M9833i11LL).getAsBoolean() ? "true" : TJAdUnitConstants.String.FALSE);
        }
        throw new UnexpectedTypeException(this.f29568LLL, l111M9833i11LL, "number or boolean", new Class[]{IIi.class, lIlii.class}, environment);
    }

    @Override // freemarker.core.InterfaceC3273iiLl
    public int I1I() {
        return IIiI.f15064IL;
    }

    @Override // freemarker.core.iILilI
    /* JADX INFO: renamed from: il丨iiL丨, reason: contains not printable characters */
    public L111 mo9511iliiL(Environment environment, L111 l111) throws TemplateModelException {
        Number numberLlLI1 = ililL1L1.LlLI1((IIi) l111, this.f29568LLL);
        if ((numberLlLI1 instanceof Integer) || (numberLlLI1 instanceof Long)) {
            return new SimpleScalar(numberLlLI1.toString());
        }
        if (numberLlLI1 instanceof Double) {
            double dDoubleValue = numberLlLI1.doubleValue();
            if (dDoubleValue == Double.POSITIVE_INFINITY) {
                return new SimpleScalar("INF");
            }
            if (dDoubleValue == Double.NEGATIVE_INFINITY) {
                return new SimpleScalar("-INF");
            }
            if (Double.isNaN(dDoubleValue)) {
                return new SimpleScalar("NaN");
            }
        } else if (numberLlLI1 instanceof Float) {
            float fFloatValue = numberLlLI1.floatValue();
            if (fFloatValue == Float.POSITIVE_INFINITY) {
                return new SimpleScalar("INF");
            }
            if (fFloatValue == Float.NEGATIVE_INFINITY) {
                return new SimpleScalar("-INF");
            }
            if (Float.isNaN(fFloatValue)) {
                return new SimpleScalar("NaN");
            }
        }
        return new SimpleScalar(environment.m9366IiILI().format(numberLlLI1));
    }

    @Override // freemarker.core.InterfaceC3273iiLl
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object mo9512lLi1LL() {
        return this.f29536iIilII1;
    }
}
