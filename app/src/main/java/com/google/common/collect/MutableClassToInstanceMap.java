package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class MutableClassToInstanceMap<B> extends AbstractC2032L implements Map, Serializable {
    private final Map<Class<? extends B>, B> delegate;

    public static final class I1I implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map f6867ill;

        public Object readResolve() {
            return MutableClassToInstanceMap.create(this.f6867ill);
        }

        public I1I(Map map) {
            this.f6867ill = map;
        }
    }

    public class IL1Iii extends i1lL1l {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Map.Entry f6868ill;

        public IL1Iii(Map.Entry entry) {
            this.f6868ill = entry;
        }

        @Override // com.google.common.collect.AbstractC2015iLl
        /* JADX INFO: renamed from: IL1Iii */
        public Map.Entry delegate() {
            return this.f6868ill;
        }

        @Override // com.google.common.collect.i1lL1l, java.util.Map.Entry
        public Object setValue(Object obj) {
            MutableClassToInstanceMap.cast((Class) getKey(), obj);
            return super.setValue(obj);
        }
    }

    public class ILil extends AbstractC2010iiLL {

        public class IL1Iii extends LLi {
            public IL1Iii(Iterator it) {
                super(it);
            }

            @Override // com.google.common.collect.LLi
            /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
            public Map.Entry IL1Iii(Map.Entry entry) {
                return MutableClassToInstanceMap.checkedEntry(entry);
            }
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection
        public Object[] toArray() {
            return standardToArray();
        }

        public ILil() {
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new IL1Iii(delegate().iterator());
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        @Override // com.google.common.collect.AbstractC2031IiIi, com.google.common.collect.AbstractC2015iLl
        public Set delegate() {
            return MutableClassToInstanceMap.this.delegate().entrySet();
        }
    }

    public static <B> MutableClassToInstanceMap<B> create() {
        return new MutableClassToInstanceMap<>(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <B> Map.Entry<Class<? extends B>, B> checkedEntry(Map.Entry<Class<? extends B>, B> entry) {
        return new IL1Iii(entry);
    }

    public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> map) {
        return new MutableClassToInstanceMap<>(map);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new I1I(delegate());
    }

    @Override // com.google.common.collect.AbstractC2015iLl
    public Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new ILil();
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public B put(Class<? extends B> cls, B b) {
        cast(cls, b);
        return (B) super.put((Object) cls, (Object) b);
    }

    @Override // com.google.common.collect.AbstractC2032L, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry<Object, Object> entry : linkedHashMap.entrySet()) {
            cast((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }

    private MutableClassToInstanceMap(Map<Class<? extends B>, B> map) {
        this.delegate = (Map) p016IiL.LlLI1.m416llL1ii(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T cast(Class<T> cls, Object obj) {
        return (T) p280LllL.Ll1.m17182IL(cls).cast(obj);
    }

    public <T extends B> T getInstance(Class<T> cls) {
        return (T) cast(cls, get(cls));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends B> T putInstance(Class<T> cls, T t) {
        return (T) cast(cls, put((Class<? extends T>) cls, t));
    }
}
