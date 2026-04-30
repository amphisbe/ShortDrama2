package freemarker.template;

import freemarker.template.C1;
import java.io.Serializable;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.apache.commons.io.IOUtils;
import p042L1ll.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class SimpleHash extends LlIl implements C1, Serializable {
    private final Map map;
    private boolean putFailed;
    private Map unwrappedMap;

    public class ILil extends SimpleHash {
        public ILil() {
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.l
        public L111 get(String str) {
            L111 l111;
            synchronized (SimpleHash.this) {
                l111 = SimpleHash.this.get(str);
            }
            return l111;
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.l
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (SimpleHash.this) {
                zIsEmpty = SimpleHash.this.isEmpty();
            }
            return zIsEmpty;
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.C1
        public C1.ILil keyValuePairIterator() {
            C1.ILil iLilKeyValuePairIterator;
            synchronized (SimpleHash.this) {
                iLilKeyValuePairIterator = SimpleHash.this.keyValuePairIterator();
            }
            return iLilKeyValuePairIterator;
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL
        public iIi1 keys() {
            iIi1 iii1Keys;
            synchronized (SimpleHash.this) {
                iii1Keys = SimpleHash.this.keys();
            }
            return iii1Keys;
        }

        @Override // freemarker.template.SimpleHash
        public void put(String str, Object obj) {
            synchronized (SimpleHash.this) {
                SimpleHash.this.put(str, obj);
            }
        }

        @Override // freemarker.template.SimpleHash
        public void remove(String str) {
            synchronized (SimpleHash.this) {
                SimpleHash.this.remove(str);
            }
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL, freemarker.template.InterfaceC3345ill
        public int size() {
            int size;
            synchronized (SimpleHash.this) {
                size = SimpleHash.this.size();
            }
            return size;
        }

        @Override // freemarker.template.SimpleHash
        public Map toMap() {
            Map map;
            synchronized (SimpleHash.this) {
                map = SimpleHash.this.toMap();
            }
            return map;
        }

        @Override // freemarker.template.SimpleHash, freemarker.template.LlLLL
        public iIi1 values() {
            iIi1 iii1Values;
            synchronized (SimpleHash.this) {
                iii1Values = SimpleHash.this.values();
            }
            return iii1Values;
        }
    }

    @Deprecated
    public SimpleHash() {
        this((InterfaceC3344ILl) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public freemarker.template.L111 get(java.lang.String r8) throws freemarker.template.TemplateModelException {
        /*
            r7 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            java.util.Map r3 = r7.map     // Catch: java.lang.NullPointerException -> L84 java.lang.ClassCastException -> L86
            java.lang.Object r3 = r3.get(r8)     // Catch: java.lang.NullPointerException -> L84 java.lang.ClassCastException -> L86
            if (r3 != 0) goto L6c
            int r4 = r8.length()
            r5 = 0
            if (r4 != r2) goto L5b
            java.util.Map r4 = r7.map
            boolean r4 = r4 instanceof java.util.SortedMap
            if (r4 != 0) goto L5b
            char r3 = r8.charAt(r1)
            java.lang.Character r3 = java.lang.Character.valueOf(r3)
            java.util.Map r4 = r7.map     // Catch: java.lang.NullPointerException -> L31 java.lang.ClassCastException -> L33
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.NullPointerException -> L31 java.lang.ClassCastException -> L33
            if (r4 != 0) goto L5d
            java.util.Map r6 = r7.map     // Catch: java.lang.NullPointerException -> L31 java.lang.ClassCastException -> L33
            boolean r0 = r6.containsKey(r3)     // Catch: java.lang.NullPointerException -> L31 java.lang.ClassCastException -> L33
            if (r0 == 0) goto L5c
            goto L5d
        L31:
            r3 = move-exception
            goto L35
        L33:
            r3 = move-exception
            goto L48
        L35:
            freemarker.core._TemplateModelException r4 = new freemarker.core._TemplateModelException
            freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
            r5.<init>(r8)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "NullPointerException while getting Map entry with Character key "
            r8[r1] = r0
            r8[r2] = r5
            r4.<init>(r3, r8)
            throw r4
        L48:
            freemarker.core._TemplateModelException r4 = new freemarker.core._TemplateModelException
            freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
            r5.<init>(r8)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "ClassCastException while getting Map entry with Character key "
            r8[r1] = r0
            r8[r2] = r5
            r4.<init>(r3, r8)
            throw r4
        L5b:
            r4 = r3
        L5c:
            r3 = r5
        L5d:
            if (r3 != 0) goto L6a
            java.util.Map r0 = r7.map
            boolean r0 = r0.containsKey(r8)
            if (r0 != 0) goto L68
            return r5
        L68:
            r3 = r4
            goto L6c
        L6a:
            r8 = r3
            goto L68
        L6c:
            boolean r0 = r3 instanceof freemarker.template.L111
            if (r0 == 0) goto L73
            freemarker.template.L11丨丨丨1 r3 = (freemarker.template.L111) r3
            return r3
        L73:
            freemarker.template.L11丨丨丨1 r0 = r7.wrap(r3)
            boolean r1 = r7.putFailed
            if (r1 != 0) goto L83
            java.util.Map r1 = r7.map     // Catch: java.lang.Exception -> L81
            r1.put(r8, r0)     // Catch: java.lang.Exception -> L81
            return r0
        L81:
            r7.putFailed = r2
        L83:
            return r0
        L84:
            r3 = move-exception
            goto L88
        L86:
            r3 = move-exception
            goto L9b
        L88:
            freemarker.core._TemplateModelException r4 = new freemarker.core._TemplateModelException
            freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
            r5.<init>(r8)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "NullPointerException while getting Map entry with String key "
            r8[r1] = r0
            r8[r2] = r5
            r4.<init>(r3, r8)
            throw r4
        L9b:
            freemarker.core._TemplateModelException r4 = new freemarker.core._TemplateModelException
            freemarker.core.IllIli1 r5 = new freemarker.core.IllIli1
            r5.<init>(r8)
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "ClassCastException while getting Map entry with String key "
            r8[r1] = r0
            r8[r2] = r5
            r4.<init>(r3, r8)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.template.SimpleHash.get(java.lang.String):freemarker.template.L11丨丨丨1");
    }

    public void put(String str, Object obj) {
        this.map.put(str, obj);
        this.unwrappedMap = null;
    }

    @Deprecated
    public SimpleHash(Map map) {
        this(map, null);
    }

    public boolean containsKey(String str) {
        return this.map.containsKey(str);
    }

    public Map copyMap(Map map) {
        return map instanceof HashMap ? (Map) ((HashMap) map).clone() : map instanceof SortedMap ? map instanceof TreeMap ? (Map) ((TreeMap) map).clone() : new TreeMap((SortedMap) map) : new HashMap(map);
    }

    public boolean isEmpty() {
        Map map = this.map;
        return map == null || map.isEmpty();
    }

    public C1.ILil keyValuePairIterator() {
        return new lIiI(this.map, getObjectWrapper());
    }

    public iIi1 keys() {
        return new SimpleCollection((Collection) this.map.keySet(), getObjectWrapper());
    }

    public void remove(String str) {
        this.map.remove(str);
    }

    public int size() {
        return this.map.size();
    }

    public SimpleHash synchronizedWrapper() {
        return new ILil();
    }

    public Map toMap() throws TemplateModelException {
        if (this.unwrappedMap == null) {
            Class<?> cls = this.map.getClass();
            try {
                Map map = (Map) cls.newInstance();
                iILLL1 iilll1LlLI1 = iILLL1.LlLI1();
                for (Map.Entry entry : this.map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof L111) {
                        value = iilll1LlLI1.I1I((L111) value);
                    }
                    map.put(key, value);
                }
                this.unwrappedMap = map;
            } catch (Exception e) {
                throw new TemplateModelException("Error instantiating map of type " + cls.getName() + IOUtils.LINE_SEPARATOR_UNIX + e.getMessage());
            }
        }
        return this.unwrappedMap;
    }

    public String toString() {
        return this.map.toString();
    }

    public iIi1 values() {
        return new SimpleCollection(this.map.values(), getObjectWrapper());
    }

    public SimpleHash(InterfaceC3344ILl interfaceC3344ILl) {
        super(interfaceC3344ILl);
        this.map = new HashMap();
    }

    public void put(String str, boolean z) {
        put(str, z ? lIlii.f15111iILLL1 : lIlii.f15112lLi1LL);
    }

    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), entry.getValue());
        }
    }

    public SimpleHash(Map map, InterfaceC3344ILl interfaceC3344ILl) {
        Map mapCopyMap;
        super(interfaceC3344ILl);
        try {
            mapCopyMap = copyMap(map);
        } catch (ConcurrentModificationException unused) {
            try {
                Thread.sleep(5L);
            } catch (InterruptedException unused2) {
            }
            synchronized (map) {
                mapCopyMap = copyMap(map);
            }
        }
        this.map = mapCopyMap;
    }
}
