package freemarker.core;

import freemarker.template.IIiI;
import freemarker.template.IL;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.L111;
import freemarker.template.SimpleHash;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii extends TemplateException {
    public IL1Iii(Environment environment, ii111i ii111iVar, L111 l111) {
        super(null, environment, ii111iVar, IL1Iii(environment, ii111iVar, l111));
    }

    public static C3305ll IL1Iii(Environment environment, ii111i ii111iVar, L111 l111) {
        C3305ll c3305llILil = new C3305ll("The value doesn't support ?api. See requirements in the FreeMarker Manual. (FTL type: ", new C3275iilIl(l111), ", TemplateModel class: ", new iI1ILI(l111.getClass()), ", ObjectWapper: ", new L1ll(environment.lL()), ")").ILil(ii111iVar);
        if (ii111iVar.ILI1Ll()) {
            c3305llILil.m9797IiL("Only adapted Java objects can possibly have API, not values created inside templates.");
            return c3305llILil;
        }
        InterfaceC3344ILl interfaceC3344ILlLL = environment.lL();
        if ((interfaceC3344ILlLL instanceof IL) && ((l111 instanceof SimpleHash) || (l111 instanceof SimpleSequence))) {
            IL il2 = (IL) interfaceC3344ILlLL;
            if (!il2.LLL()) {
                c3305llILil.m9798L11I("In the FreeMarker configuration, \"", "object_wrapper", "\" is a DefaultObjectWrapper with its \"useAdaptersForContainers\" property set to false. Setting it to true might solves this problem.");
                if (il2.m1779lIlii().intValue() < IIiI.f29788Ilil) {
                    c3305llILil.m9797IiL("Setting DefaultObjectWrapper's \"incompatibleImprovements\" to 2.3.22 or higher will change the default value of \"useAdaptersForContainers\" to true.");
                    return c3305llILil;
                }
            } else if ((l111 instanceof SimpleSequence) && il2.m9937lliiI1()) {
                c3305llILil.m9798L11I("In the FreeMarker configuration, \"", "object_wrapper", "\" is a DefaultObjectWrapper with its \"forceLegacyNonListCollections\" property set to true. If you are trying to access the API of a non-List Collection, setting the \"forceLegacyNonListCollections\" property to false might solves this problem.");
            }
        }
        return c3305llILil;
    }
}
