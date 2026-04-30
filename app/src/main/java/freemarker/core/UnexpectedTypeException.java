package freemarker.core;

import com.thinkup.core.common.n.mo;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.TemplateException;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class UnexpectedTypeException extends TemplateException {
    public UnexpectedTypeException(Environment environment, String str) {
        super(str, environment);
    }

    private static Object[] unexpectedTypeErrorDescription(String str, ii111i ii111iVar, String str2, L111 l111) {
        return new Object[]{"Expected ", new iL1II(str), ", but ", str2 == null ? ii111iVar != null ? "this" : "the expression" : new Object[]{"assignment target variable ", new IllIli1(str2)}, " has evaluated to ", new iL1II(new C3275iilIl(l111)), ii111iVar != null ? ":" : mo.ono};
    }

    public UnexpectedTypeException(Environment environment, C3305ll c3305ll) {
        super(null, environment, null, c3305ll);
    }

    private static C3305ll newDescriptionBuilder(ii111i ii111iVar, String str, L111 l111, String str2, Class[] clsArr, Environment environment) throws InvalidReferenceException {
        Object[] objArrMo1698L11I;
        if (l111 == null) {
            throw InvalidReferenceException.getInstance(ii111iVar, environment);
        }
        C3305ll c3305llIlil = new C3305ll(unexpectedTypeErrorDescription(str2, ii111iVar, str, l111)).ILil(ii111iVar).Ilil(true);
        if ((l111 instanceof C1LiLi) && (objArrMo1698L11I = ((C1LiLi) l111).mo1698L11I(clsArr)) != null) {
            c3305llIlil.m9798L11I(objArrMo1698L11I);
        }
        if ((l111 instanceof freemarker.template.iIi1) && (Arrays.asList(clsArr).contains(InterfaceC3345ill.class) || Arrays.asList(clsArr).contains(freemarker.template.iIlLiL.class))) {
            c3305llIlil.m9797IiL("As the problematic value contains a collection of items, you could convert it to a sequence like someValue?sequence. Be sure though that you won't have a large number of items, as all will be held in memory the same time.");
        }
        return c3305llIlil;
    }

    public UnexpectedTypeException(ii111i ii111iVar, L111 l111, String str, Class[] clsArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, ii111iVar, newDescriptionBuilder(ii111iVar, null, l111, str, clsArr, environment));
    }

    public UnexpectedTypeException(ii111i ii111iVar, L111 l111, String str, Class[] clsArr, String str2, Environment environment) throws InvalidReferenceException {
        super(null, environment, ii111iVar, newDescriptionBuilder(ii111iVar, null, l111, str, clsArr, environment).m9797IiL(str2));
    }

    public UnexpectedTypeException(ii111i ii111iVar, L111 l111, String str, Class[] clsArr, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, ii111iVar, newDescriptionBuilder(ii111iVar, null, l111, str, clsArr, environment).m9801il(objArr));
    }

    public UnexpectedTypeException(String str, L111 l111, String str2, Class[] clsArr, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, null, newDescriptionBuilder(null, str, l111, str2, clsArr, environment).m9801il(objArr));
    }
}
