package p042L1ll;

import freemarker.template.InterfaceC1030;
import freemarker.template.InterfaceC3348LLlI1;
import freemarker.template.L111;
import freemarker.template.LlLLL;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class llliI extends AbstractMap implements InterfaceC3348LLlI1 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Set f1218L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iILLL1 f1219ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final l f1220;

    public class IL1Iii extends AbstractSet {

        /* JADX INFO: renamed from: L1丨ll.llliI$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0039IL1Iii implements Iterator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ InterfaceC1030 f1222ill;

            /* JADX INFO: renamed from: L1丨ll.llliI$IL1Iii$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0040IL1Iii implements Map.Entry {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ Object f1224ill;

                public C0040IL1Iii(Object obj) {
                    this.f1224ill = obj;
                }

                @Override // java.util.Map.Entry
                public boolean equals(Object obj) {
                    if (!(obj instanceof Map.Entry)) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = getKey();
                    Object key2 = entry.getKey();
                    if (key == key2 || (key != null && key.equals(key2))) {
                        Object value = getValue();
                        Object value2 = entry.getValue();
                        if (value == value2) {
                            return true;
                        }
                        if (value != null && value.equals(value2)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Map.Entry
                public Object getKey() {
                    return this.f1224ill;
                }

                @Override // java.util.Map.Entry
                public Object getValue() {
                    return llliI.this.get(this.f1224ill);
                }

                @Override // java.util.Map.Entry
                public Object setValue(Object obj) {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Map.Entry
                public int hashCode() {
                    int iHashCode;
                    Object value = getValue();
                    Object obj = this.f1224ill;
                    int iHashCode2 = 0;
                    if (obj == null) {
                        iHashCode = 0;
                    } else {
                        iHashCode = obj.hashCode();
                    }
                    if (value != null) {
                        iHashCode2 = value.hashCode();
                    }
                    return iHashCode ^ iHashCode2;
                }
            }

            public C0039IL1Iii(InterfaceC1030 interfaceC1030) {
                this.f1222ill = interfaceC1030;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                try {
                    return this.f1222ill.hasNext();
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }

            @Override // java.util.Iterator
            public Object next() {
                try {
                    return new C0040IL1Iii(llliI.this.f1219ill.I1I(this.f1222ill.next()));
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public IL1Iii() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            try {
                return new C0039IL1Iii(llliI.this.m1791IL().keys().iterator());
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            try {
                return llliI.this.m1791IL().size();
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }
    }

    @Override // freemarker.template.InterfaceC3348LLlI1
    public L111 IL1Iii() {
        return this.f1220;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final LlLLL m1791IL() {
        l lVar = this.f1220;
        if (lVar instanceof LlLLL) {
            return (LlLLL) lVar;
        }
        throw new UnsupportedOperationException("Operation supported only on TemplateHashModelEx. " + this.f1220.getClass().getName() + " does not implement it though.");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f1218L11;
        if (set != null) {
            return set;
        }
        IL1Iii iL1Iii = new IL1Iii();
        this.f1218L11 = iL1Iii;
        return iL1Iii;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        try {
            return this.f1219ill.I1I(this.f1220.get(String.valueOf(obj)));
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        try {
            return this.f1220.isEmpty();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    public llliI(l lVar, iILLL1 iilll1) {
        this.f1220 = lVar;
        this.f1219ill = iilll1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return super.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        try {
            return m1791IL().size();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }
}
