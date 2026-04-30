package freemarker.template;

import java.io.Serializable;
import java.util.Enumeration;
import li1.InterfaceC1093;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class DefaultEnumerationAdapter extends LlIl implements iIi1, freemarker.template.IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    private final Enumeration<?> enumeration;
    private boolean enumerationOwnedBySomeone;

    public class ILil implements InterfaceC1030 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f15026ill;

        public ILil() {
        }

        public final void IL1Iii() throws TemplateModelException {
            if (DefaultEnumerationAdapter.this.enumerationOwnedBySomeone) {
                throw new TemplateModelException("This collection value wraps a java.util.Enumeration, thus it can be listed only once.");
            }
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() throws TemplateModelException {
            if (!this.f15026ill) {
                IL1Iii();
            }
            return DefaultEnumerationAdapter.this.enumeration.hasMoreElements();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws TemplateModelException {
            if (!this.f15026ill) {
                IL1Iii();
                DefaultEnumerationAdapter.this.enumerationOwnedBySomeone = true;
                this.f15026ill = true;
            }
            if (!DefaultEnumerationAdapter.this.enumeration.hasMoreElements()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object objNextElement = DefaultEnumerationAdapter.this.enumeration.nextElement();
            return objNextElement instanceof L111 ? (L111) objNextElement : DefaultEnumerationAdapter.this.wrap(objNextElement);
        }
    }

    public static DefaultEnumerationAdapter adapt(Enumeration<?> enumeration, InterfaceC3344ILl interfaceC3344ILl) {
        return new DefaultEnumerationAdapter(enumeration, interfaceC3344ILl);
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.enumeration;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() throws TemplateModelException {
        return new ILil();
    }

    private DefaultEnumerationAdapter(Enumeration<?> enumeration, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.enumeration = enumeration;
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.enumeration);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class<?> cls) {
        return getWrappedObject();
    }
}
