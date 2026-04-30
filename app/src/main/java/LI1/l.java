package li1;

import freemarker.core.Environment;
import freemarker.template.C1;
import freemarker.template.IIi;
import freemarker.template.IL1Iii;
import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3344ILl;
import freemarker.template.InterfaceC3345ill;
import freemarker.template.L111;
import freemarker.template.LIll;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import freemarker.template.lIlii;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p082LlllL.I1I;

/* JADX INFO: renamed from: li1.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class l {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Class f31202IL1Iii = Object.class;

    public static Object IL1Iii(L111 l111) {
        return I1I(l111, false);
    }

    public static Object ILil(L111 l111, L111 l1112, boolean z) throws TemplateModelException {
        if (l111 instanceof IL1Iii) {
            return ((IL1Iii) l111).getAdaptedObject(f31202IL1Iii);
        }
        if (l111 instanceof I1I) {
            return ((I1I) l111).getWrappedObject();
        }
        if (l111 == l1112) {
            return null;
        }
        if (l111 instanceof LIll) {
            return ((LIll) l111).getAsString();
        }
        if (l111 instanceof IIi) {
            return ((IIi) l111).getAsNumber();
        }
        if (l111 instanceof freemarker.template.I11li1) {
            return ((freemarker.template.I11li1) l111).mo1758il();
        }
        if (l111 instanceof lIlii) {
            return Boolean.valueOf(((lIlii) l111).getAsBoolean());
        }
        if (l111 instanceof InterfaceC3345ill) {
            InterfaceC3345ill interfaceC3345ill = (InterfaceC3345ill) l111;
            int size = interfaceC3345ill.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(ILil(interfaceC3345ill.get(i), l1112, z));
            }
            return arrayList;
        }
        if (l111 instanceof iIi1) {
            ArrayList arrayList2 = new ArrayList();
            InterfaceC1030 it = ((iIi1) l111).iterator();
            while (it.hasNext()) {
                arrayList2.add(ILil(it.next(), l1112, z));
            }
            return arrayList2;
        }
        if (!(l111 instanceof LlLLL)) {
            if (z) {
                return l111;
            }
            throw new TemplateModelException("Cannot deep-unwrap model of type " + l111.getClass().getName());
        }
        LlLLL llLLL = (LlLLL) l111;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l111 instanceof C1) {
            C1.ILil iLilKeyValuePairIterator = ((C1) l111).keyValuePairIterator();
            while (iLilKeyValuePairIterator.hasNext()) {
                C1.IL1Iii next = iLilKeyValuePairIterator.next();
                linkedHashMap.put(ILil(next.getKey(), l1112, z), ILil(next.getValue(), l1112, z));
            }
        } else {
            InterfaceC1030 it2 = llLLL.keys().iterator();
            while (it2.hasNext()) {
                String str = (String) ILil(it2.next(), l1112, z);
                linkedHashMap.put(str, ILil(llLLL.get(str), l1112, z));
            }
        }
        return linkedHashMap;
    }

    public static Object I1I(L111 l111, boolean z) throws TemplateModelException {
        InterfaceC3344ILl interfaceC3344ILlLL;
        Environment environmentLLii1I = Environment.LLii1I();
        L111 l111ILil = null;
        if (environmentLLii1I != null && (interfaceC3344ILlLL = environmentLLii1I.lL()) != null) {
            l111ILil = interfaceC3344ILlLL.ILil(null);
        }
        return ILil(l111, l111ILil, z);
    }
}
