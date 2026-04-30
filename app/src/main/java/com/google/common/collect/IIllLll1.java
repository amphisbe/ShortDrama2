package com.google.common.collect;

import com.google.common.collect.AbstractC2021liIi;
import com.google.common.collect.I1LilL;
import com.google.common.collect.InterfaceC2008iiilI;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p016IiL.lIlii;
import p016IiL.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IIllLll1 extends lIlii implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<Object, Map<Object, Object>> backingMap;
    private transient Set<Object> columnKeySet;
    private transient com.google.common.collect.IIllLll1.iI丨LLL1 columnMap;
    final p016IiL.lL factory;
    private transient Map<Object, Map<Object, Object>> rowMap;

    public class I1I extends I1LilL.iIi1 {

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Object f6525LlIl;

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I1I$I1I, reason: collision with other inner class name */
        public class C0399I1I extends I1LilL.C1990ILl {
            public C0399I1I() {
                super(I1I.this);
            }

            @Override // com.google.common.collect.I1LilL.C1990ILl, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                I1I i1i = I1I.this;
                return IIllLll1.this.contains(obj, i1i.f6525LlIl);
            }

            @Override // com.google.common.collect.I1LilL.C1990ILl, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                I1I i1i = I1I.this;
                return IIllLll1.this.remove(obj, i1i.f6525LlIl) != null;
            }

            @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return I1I.this.m5870IL(I1LilL.m5827ILl(lIlii.m429L11I(lIlii.m430iILLL1(collection))));
            }
        }

        public class IL1Iii extends AbstractC2021liIi.lLi1LL {
            public IL1Iii() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                I1I.this.m5870IL(lIlii.ILil());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return IIllLll1.this.IL1Iii(entry.getKey(), I1I.this.f6525LlIl, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                I1I i1i = I1I.this;
                return !IIllLll1.this.containsColumn(i1i.f6525LlIl);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new ILil();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return IIllLll1.this.m5869IL(entry.getKey(), I1I.this.f6525LlIl, entry.getValue());
            }

            @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return I1I.this.m5870IL(lIlii.m429L11I(lIlii.m430iILLL1(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<Object, Object>> it = IIllLll1.this.backingMap.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(I1I.this.f6525LlIl)) {
                        i++;
                    }
                }
                return i;
            }
        }

        public class ILil extends com.google.common.collect.I1I {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f6528L11;

            public class IL1Iii extends AbstractC1998IiL {

                /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
                public final /* synthetic */ Map.Entry f6530ill;

                /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
                public final /* synthetic */ ILil f6531;

                public IL1Iii(ILil iLil, Map.Entry entry) {
                    this.f6530ill = entry;
                    this.f6531 = iLil;
                }

                @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
                public Object getKey() {
                    return this.f6530ill.getKey();
                }

                @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
                public Object getValue() {
                    return ((Map) this.f6530ill.getValue()).get(I1I.this.f6525LlIl);
                }

                @Override // com.google.common.collect.AbstractC1998IiL, java.util.Map.Entry
                public Object setValue(Object obj) {
                    return AbstractC2033L1l.IL1Iii(((Map) this.f6530ill.getValue()).put(I1I.this.f6525LlIl, p016IiL.LlLI1.m416llL1ii(obj)));
                }
            }

            public ILil() {
                this.f6528L11 = IIllLll1.this.backingMap.entrySet().iterator();
            }

            @Override // com.google.common.collect.I1I
            /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii() {
                while (this.f6528L11.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f6528L11.next();
                    if (((Map) entry.getValue()).containsKey(I1I.this.f6525LlIl)) {
                        return new IL1Iii(this, entry);
                    }
                }
                return (Map.Entry) ILil();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I1I$I丨L, reason: invalid class name */
        public class IL extends I1LilL.lIlii {
            public IL() {
                super(I1I.this);
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && I1I.this.m5870IL(I1LilL.llI(lIlii.m431lLi1LL(obj)));
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                return I1I.this.m5870IL(I1LilL.llI(lIlii.m430iILLL1(collection)));
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                return I1I.this.m5870IL(I1LilL.llI(lIlii.m429L11I(lIlii.m430iILLL1(collection))));
            }
        }

        public I1I(Object obj) {
            this.f6525LlIl = p016IiL.LlLI1.m416llL1ii(obj);
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Collection I1I() {
            return new IL();
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Set IL1Iii() {
            return new IL1Iii();
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        /* JADX INFO: renamed from: ILil */
        public Set mo6268iILLL1() {
            return new C0399I1I();
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean m5870IL(llL1ii lll1ii) {
            Iterator<Map.Entry<Object, Map<Object, Object>>> it = IIllLll1.this.backingMap.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<Object, Map<Object, Object>> next = it.next();
                Map<Object, Object> value = next.getValue();
                Object obj = value.get(this.f6525LlIl);
                if (obj != null && lll1ii.apply(I1LilL.m5832L11I(next.getKey(), obj))) {
                    value.remove(this.f6525LlIl);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return IIllLll1.this.contains(obj, this.f6525LlIl);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return IIllLll1.this.get(obj, this.f6525LlIl);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return IIllLll1.this.put(obj, this.f6525LlIl, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return IIllLll1.this.remove(obj, this.f6525LlIl);
        }
    }

    public class ILil implements Iterator {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public Iterator f6533L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Iterator f6535ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Map.Entry f6536;

        public ILil() {
            this.f6535ill = IIllLll1.this.backingMap.entrySet().iterator();
            this.f6533L11 = lILIlI.m6201il();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public InterfaceC2008iiilI.IL1Iii next() {
            if (!this.f6533L11.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f6535ill.next();
                this.f6536 = entry;
                this.f6533L11 = ((Map) entry.getValue()).entrySet().iterator();
            }
            Objects.requireNonNull(this.f6536);
            Map.Entry entry2 = (Map.Entry) this.f6533L11.next();
            return ILIIiI.ILil(this.f6536.getKey(), entry2.getKey(), entry2.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6535ill.hasNext() || this.f6533L11.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f6533L11.remove();
            Map.Entry entry = this.f6536;
            Objects.requireNonNull(entry);
            if (((Map) entry.getValue()).isEmpty()) {
                this.f6535ill.remove();
                this.f6536 = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I丨L, reason: invalid class name */
    public class IL extends com.google.common.collect.I1I {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Iterator f6537IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Map f6538L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Iterator f6539LlIl;

        public IL() {
            this.f6538L11 = (Map) IIllLll1.this.factory.get();
            this.f6539LlIl = IIllLll1.this.backingMap.values().iterator();
            this.f6537IIiI = lILIlI.m6191IiL();
        }

        @Override // com.google.common.collect.I1I
        public Object IL1Iii() {
            while (true) {
                if (this.f6537IIiI.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f6537IIiI.next();
                    if (!this.f6538L11.containsKey(entry.getKey())) {
                        this.f6538L11.put(entry.getKey(), entry.getValue());
                        return entry.getKey();
                    }
                } else {
                    if (!this.f6539LlIl.hasNext()) {
                        return ILil();
                    }
                    this.f6537IIiI = ((Map) this.f6539LlIl.next()).entrySet().iterator();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I丨iL, reason: invalid class name */
    public class IiL extends I1LilL.lIiI {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Object f6542ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public Map f6543;

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I丨iL$IL1Iii */
        public class IL1Iii implements Iterator {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Iterator f6544ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ IiL f6545;

            public IL1Iii(IiL iiL, Iterator it) {
                this.f6544ill = it;
                this.f6545 = iiL;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return this.f6545.Ilil((Map.Entry) this.f6544ill.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f6544ill.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f6544ill.remove();
                this.f6545.I1I();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$I丨iL$ILil */
        public class ILil extends i1lL1l {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ Map.Entry f6546ill;

            /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
            public final /* synthetic */ IiL f6547;

            public ILil(IiL iiL, Map.Entry entry) {
                this.f6546ill = entry;
                this.f6547 = iiL;
            }

            @Override // com.google.common.collect.AbstractC2015iLl
            /* JADX INFO: renamed from: IL1Iii */
            public Map.Entry delegate() {
                return this.f6546ill;
            }

            @Override // com.google.common.collect.i1lL1l, java.util.Map.Entry
            public boolean equals(Object obj) {
                return standardEquals(obj);
            }

            @Override // com.google.common.collect.i1lL1l, java.util.Map.Entry
            public Object setValue(Object obj) {
                return super.setValue(p016IiL.LlLI1.m416llL1ii(obj));
            }
        }

        public IiL(Object obj) {
            this.f6542ill = p016IiL.LlLI1.m416llL1ii(obj);
        }

        public Map ILil() {
            return IIllLll1.this.backingMap.get(this.f6542ill);
        }

        public Map.Entry Ilil(Map.Entry entry) {
            return new ILil(this, entry);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final void m5872IL() {
            Map map = this.f6543;
            if (map == null || (map.isEmpty() && IIllLll1.this.backingMap.containsKey(this.f6542ill))) {
                this.f6543 = ILil();
            }
        }

        public void I1I() {
            m5872IL();
            Map map = this.f6543;
            if (map != null && map.isEmpty()) {
                IIllLll1.this.backingMap.remove(this.f6542ill);
                this.f6543 = null;
            }
        }

        @Override // com.google.common.collect.I1LilL.lIiI
        public Iterator IL1Iii() {
            m5872IL();
            Map map = this.f6543;
            if (map == null) {
                return lILIlI.m6201il();
            }
            return new IL1Iii(this, map.entrySet().iterator());
        }

        @Override // com.google.common.collect.I1LilL.lIiI, java.util.AbstractMap, java.util.Map
        public void clear() {
            m5872IL();
            Map map = this.f6543;
            if (map != null) {
                map.clear();
            }
            I1I();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map map;
            m5872IL();
            if (obj != null && (map = this.f6543) != null && I1LilL.m5841lL(map, obj)) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Map map;
            m5872IL();
            if (obj != null && (map = this.f6543) != null) {
                return I1LilL.I11L(map, obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            p016IiL.LlLI1.m416llL1ii(obj);
            p016IiL.LlLI1.m416llL1ii(obj2);
            Map map = this.f6543;
            if (map != null && !map.isEmpty()) {
                return this.f6543.put(obj, obj2);
            }
            return IIllLll1.this.put(this.f6542ill, obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            m5872IL();
            Map map = this.f6543;
            if (map == null) {
                return null;
            }
            Object objLlliI = I1LilL.llliI(map, obj);
            I1I();
            return objLlliI;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            m5872IL();
            Map map = this.f6543;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends I1LilL.iIi1 {

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$L丨1丨1丨I$IL1Iii */
        public final class IL1Iii extends AbstractC1992il {

            /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$L丨1丨1丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0400IL1Iii implements p016IiL.L11I {
                public C0400IL1Iii() {
                }

                @Override // p016IiL.L11I
                /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public Map apply(Object obj) {
                    return IIllLll1.this.row(obj);
                }
            }

            public IL1Iii() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && L1li1.I1I(IIllLll1.this.backingMap.entrySet(), entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return I1LilL.I1I(IIllLll1.this.backingMap.keySet(), new C0400IL1Iii());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null && (entry.getValue() instanceof Map) && IIllLll1.this.backingMap.entrySet().remove(entry)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return IIllLll1.this.backingMap.size();
            }
        }

        public L11I() {
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Set IL1Iii() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return IIllLll1.this.backingMap.remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!IIllLll1.this.containsRow(obj)) {
                return null;
            }
            IIllLll1 iIllLll1 = IIllLll1.this;
            Objects.requireNonNull(obj);
            return iIllLll1.row(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return IIllLll1.this.containsRow(obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends I1LilL.iIi1 {

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$iI丨LLL1$IL1Iii */
        public final class IL1Iii extends AbstractC1992il {

            /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$iI丨LLL1$IL1Iii$IL1Iii, reason: collision with other inner class name */
            public class C0401IL1Iii implements p016IiL.L11I {
                public C0401IL1Iii() {
                }

                @Override // p016IiL.L11I
                /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
                public Map apply(Object obj) {
                    return IIllLll1.this.column(obj);
                }
            }

            public IL1Iii() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!IIllLll1.this.containsColumn(entry.getKey())) {
                    return false;
                }
                Map map = iILLL1.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return I1LilL.I1I(IIllLll1.this.columnKeySet(), new C0401IL1Iii());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return IIllLll1.this.columnKeySet().size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    IIllLll1.this.I1I(((Map.Entry) obj).getKey());
                    return true;
                }
                return false;
            }

            @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                p016IiL.LlLI1.m416llL1ii(collection);
                return AbstractC2021liIi.ILL(this, collection.iterator());
            }

            @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                p016IiL.LlLI1.m416llL1ii(collection);
                boolean z = false;
                for (Object obj : LLIIllII.m6063il(IIllLll1.this.columnKeySet().iterator())) {
                    if (!collection.contains(I1LilL.m5832L11I(obj, IIllLll1.this.column(obj)))) {
                        IIllLll1.this.I1I(obj);
                        z = true;
                    }
                }
                return z;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$iI丨LLL1$ILil */
        public class ILil extends I1LilL.lIlii {
            public ILil() {
                super(iILLL1.this);
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry entry : iILLL1.this.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        IIllLll1.this.I1I(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection collection) {
                p016IiL.LlLI1.m416llL1ii(collection);
                boolean z = false;
                for (Object obj : LLIIllII.m6063il(IIllLll1.this.columnKeySet().iterator())) {
                    if (collection.contains(IIllLll1.this.column(obj))) {
                        IIllLll1.this.I1I(obj);
                        z = true;
                    }
                }
                return z;
            }

            @Override // com.google.common.collect.I1LilL.lIlii, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection collection) {
                p016IiL.LlLI1.m416llL1ii(collection);
                boolean z = false;
                for (Object obj : LLIIllII.m6063il(IIllLll1.this.columnKeySet().iterator())) {
                    if (!collection.contains(IIllLll1.this.column(obj))) {
                        IIllLll1.this.I1I(obj);
                        z = true;
                    }
                }
                return z;
            }
        }

        public iILLL1() {
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Collection I1I() {
            return new ILil();
        }

        @Override // com.google.common.collect.I1LilL.iIi1
        public Set IL1Iii() {
            return new IL1Iii();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Map remove(Object obj) {
            if (IIllLll1.this.containsColumn(obj)) {
                return IIllLll1.this.I1I(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Map get(Object obj) {
            if (!IIllLll1.this.containsColumn(obj)) {
                return null;
            }
            IIllLll1 iIllLll1 = IIllLll1.this;
            Objects.requireNonNull(obj);
            return iIllLll1.column(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return IIllLll1.this.containsColumn(obj);
        }

        @Override // com.google.common.collect.I1LilL.iIi1, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return IIllLll1.this.columnKeySet();
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AbstractC1992il {
        public lLi1LL() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<Object, Object>> it = IIllLll1.this.backingMap.values().iterator();
            while (it.hasNext()) {
                Map<Object, Object> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return IIllLll1.this.containsColumn(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return IIllLll1.this.createColumnKeyIterator();
        }

        @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            p016IiL.LlLI1.m416llL1ii(collection);
            Iterator<Map<Object, Object>> it = IIllLll1.this.backingMap.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<Object, Object> next = it.next();
                if (lILIlI.I11li1(next.keySet().iterator(), collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // com.google.common.collect.AbstractC2021liIi.lLi1LL, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            p016IiL.LlLI1.m416llL1ii(collection);
            Iterator<Map<Object, Object>> it = IIllLll1.this.backingMap.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<Object, Object> next = it.next();
                if (next.keySet().retainAll(collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return lILIlI.m6203l(iterator());
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.IIllLll1$丨il, reason: invalid class name and case insensitive filesystem */
    public abstract class AbstractC1992il extends AbstractC2021liIi.lLi1LL {
        public AbstractC1992il() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            IIllLll1.this.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return IIllLll1.this.backingMap.isEmpty();
        }
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<Object, Object>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (I1LilL.m5841lL(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    public Object remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) I1LilL.I11L(this.backingMap, obj)) == null) {
            return null;
        }
        Object objRemove = map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return objRemove;
    }

    public final Map I1I(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<Object, Map<Object, Object>>> it = this.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Map<Object, Object>> next = it.next();
            Object objRemove = next.getValue().remove(obj);
            if (objRemove != null) {
                linkedHashMap.put(next.getKey(), objRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    public final boolean IL1Iii(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(get(obj, obj2));
    }

    public final Map ILil(Object obj) {
        Map<Object, Object> map = this.backingMap.get(obj);
        if (map != null) {
            return map;
        }
        Map<Object, Object> map2 = (Map) this.factory.get();
        this.backingMap.put(obj, map2);
        return map2;
    }

    @Override // com.google.common.collect.lIlii
    public Iterator<InterfaceC2008iiilI.IL1Iii> cellIterator() {
        return new ILil();
    }

    @Override // com.google.common.collect.lIlii
    public void clear() {
        this.backingMap.clear();
    }

    public Map column(Object obj) {
        return new I1I(obj);
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Set columnKeySet() {
        Set<Object> set = this.columnKeySet;
        if (set != null) {
            return set;
        }
        lLi1LL lli1ll = new lLi1LL();
        this.columnKeySet = lli1ll;
        return lli1ll;
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Map columnMap() {
        com.google.common.collect.IIllLll1.iI丨LLL1 r0 = this.columnMap;
        if (r0 != null) {
            return r0;
        }
        iILLL1 iilll1 = new iILLL1();
        this.columnMap = iilll1;
        return iilll1;
    }

    @Override // com.google.common.collect.lIlii
    public boolean contains(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.contains(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsRow(Object obj) {
        return obj != null && I1LilL.m5841lL(this.backingMap, obj);
    }

    @Override // com.google.common.collect.lIlii
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    public Iterator<Object> createColumnKeyIterator() {
        return new IL();
    }

    public Map<Object, Map<Object, Object>> createRowMap() {
        return new L11I();
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public Object get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.lIlii
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    public Map row(Object obj) {
        return new IiL(obj);
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Map rowMap() {
        Map<Object, Map<Object, Object>> map = this.rowMap;
        if (map != null) {
            return map;
        }
        Map<Object, Map<Object, Object>> mapCreateRowMap = createRowMap();
        this.rowMap = mapCreateRowMap;
        return mapCreateRowMap;
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public int size() {
        Iterator<Map<Object, Object>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public IIllLll1(Map map, p016IiL.lL lLVar) {
        this.backingMap = map;
        this.factory = lLVar;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m5869IL(Object obj, Object obj2, Object obj3) {
        if (IL1Iii(obj, obj2, obj3)) {
            remove(obj, obj2);
            return true;
        }
        return false;
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public Set cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.lIlii, com.google.common.collect.InterfaceC2008iiilI
    public Object put(Object obj, Object obj2, Object obj3) {
        p016IiL.LlLI1.m416llL1ii(obj);
        p016IiL.LlLI1.m416llL1ii(obj2);
        p016IiL.LlLI1.m416llL1ii(obj3);
        return ILil(obj).put(obj2, obj3);
    }

    @Override // com.google.common.collect.InterfaceC2008iiilI
    public Set rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.lIlii
    public Collection values() {
        return super.values();
    }
}
