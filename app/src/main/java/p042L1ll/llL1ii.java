package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3348LLlI1;
import freemarker.template.L111;
import freemarker.template.TemplateModelException;
import freemarker.template.iIi1;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: renamed from: L1丨ll.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llL1ii extends AbstractCollection implements InterfaceC3348LLlI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iILLL1 f1226ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final iIi1 f1227;

    /* JADX INFO: renamed from: L1丨ll.ll丨L1ii$IL1Iii */
    public class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final InterfaceC1030 f1228ill;

        public IL1Iii() {
            this.f1228ill = llL1ii.this.f1227.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            try {
                return this.f1228ill.hasNext();
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.Iterator
        public Object next() {
            try {
                return llL1ii.this.f1226ill.I1I(this.f1228ill.next());
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // freemarker.template.InterfaceC3348LLlI1
    public L111 IL1Iii() {
        return this.f1227;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        try {
            return new IL1Iii();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        throw new UnsupportedOperationException();
    }

    public llL1ii(iIi1 iii1, iILLL1 iilll1) {
        this.f1227 = iii1;
        this.f1226ill = iilll1;
    }
}
