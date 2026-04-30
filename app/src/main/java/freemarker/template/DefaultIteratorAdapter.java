package freemarker.template;

import java.io.Serializable;
import java.util.Iterator;
import li1.InterfaceC1093;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class DefaultIteratorAdapter extends LlIl implements iIi1, freemarker.template.IL1Iii, p082LlllL.I1I, l1IIi1, Serializable {
    private final Iterator iterator;
    private boolean iteratorOwnedBySomeone;

    public class ILil implements InterfaceC1030 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public boolean f15028ill;

        public ILil() {
        }

        private void IL1Iii() throws TemplateModelException {
            if (DefaultIteratorAdapter.this.iteratorOwnedBySomeone) {
                throw new TemplateModelException("This collection value wraps a java.util.Iterator, thus it can be listed only once.");
            }
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() throws TemplateModelException {
            if (!this.f15028ill) {
                IL1Iii();
            }
            return DefaultIteratorAdapter.this.iterator.hasNext();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws TemplateModelException {
            if (!this.f15028ill) {
                IL1Iii();
                DefaultIteratorAdapter.this.iteratorOwnedBySomeone = true;
                this.f15028ill = true;
            }
            if (!DefaultIteratorAdapter.this.iterator.hasNext()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object next = DefaultIteratorAdapter.this.iterator.next();
            return next instanceof L111 ? (L111) next : DefaultIteratorAdapter.this.wrap(next);
        }
    }

    public static DefaultIteratorAdapter adapt(Iterator it, InterfaceC3344ILl interfaceC3344ILl) {
        return new DefaultIteratorAdapter(it, interfaceC3344ILl);
    }

    @Override // p082LlllL.I1I
    public Object getWrappedObject() {
        return this.iterator;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() throws TemplateModelException {
        return new ILil();
    }

    private DefaultIteratorAdapter(Iterator it, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.iterator = it;
    }

    @Override // freemarker.template.l1IIi1
    public L111 getAPI() throws TemplateModelException {
        return ((InterfaceC1093) getObjectWrapper()).IL1Iii(this.iterator);
    }

    @Override // freemarker.template.IL1Iii
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }
}
