package freemarker.template;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class SimpleCollection extends LlIl implements iIi1, Serializable {
    private final Iterable iterable;
    private final Iterator iterator;
    private boolean iteratorOwned;

    public class IL1Iii implements InterfaceC1030 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterator f15087ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f15088;

        public IL1Iii(Iterator it, boolean z) {
            this.f15087ill = it;
            this.f15088 = z;
        }

        public final void IL1Iii() throws TemplateModelException {
            if (SimpleCollection.this.iteratorOwned) {
                throw new TemplateModelException("This collection value wraps a java.util.Iterator, thus it can be listed only once.");
            }
        }

        @Override // freemarker.template.InterfaceC1030
        public boolean hasNext() {
            if (!this.f15088) {
                synchronized (SimpleCollection.this) {
                    IL1Iii();
                }
            }
            return this.f15087ill.hasNext();
        }

        @Override // freemarker.template.InterfaceC1030
        public L111 next() throws TemplateModelException {
            if (!this.f15088) {
                synchronized (SimpleCollection.this) {
                    IL1Iii();
                    SimpleCollection.this.iteratorOwned = true;
                    this.f15088 = true;
                }
            }
            if (!this.f15087ill.hasNext()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object next = this.f15087ill.next();
            return next instanceof L111 ? (L111) next : SimpleCollection.this.wrap(next);
        }
    }

    @Deprecated
    public SimpleCollection(Iterator it) {
        this.iterator = it;
        this.iterable = null;
    }

    @Override // freemarker.template.iIi1
    public InterfaceC1030 iterator() {
        Iterator it = this.iterator;
        return it != null ? new IL1Iii(it, false) : new IL1Iii(this.iterable.iterator(), true);
    }

    @Deprecated
    public SimpleCollection(Iterable iterable) {
        this.iterable = iterable;
        this.iterator = null;
    }

    @Deprecated
    public SimpleCollection(Collection collection) {
        this((Iterable) collection);
    }

    public SimpleCollection(Collection collection, InterfaceC3344ILl interfaceC3344ILl) {
        this((Iterable) collection, interfaceC3344ILl);
    }

    public SimpleCollection(Iterator it, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.iterator = it;
        this.iterable = null;
    }

    public SimpleCollection(Iterable iterable, InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.iterable = iterable;
        this.iterator = null;
    }
}
