package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.protobuf.I11II丨i, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class I11IIi {
    private static final I11IIi INSTANCE = new I11IIi();
    private final ConcurrentMap<Class<?>, LllI11> schemaCache = new ConcurrentHashMap();
    private final IL1 schemaFactory = new l();

    public <T> void mergeFrom(T t, lI11lLL li11lll) throws IOException {
        mergeFrom(t, li11lll, I1L11L.getEmptyRegistry());
    }

    public <T> LllI11 schemaFor(Class<T> cls) {
        LllI11 lllI11RegisterSchema;
        l1Lll.checkNotNull(cls, "messageType");
        LllI11 lllI11CreateSchema = this.schemaCache.get(cls);
        return (lllI11CreateSchema != null || (lllI11RegisterSchema = registerSchema(cls, (lllI11CreateSchema = this.schemaFactory.createSchema(cls)))) == null) ? lllI11CreateSchema : lllI11RegisterSchema;
    }

    public static I11IIi getInstance() {
        return INSTANCE;
    }

    public int getTotalSchemaSize() {
        int schemaSize = 0;
        for (LllI11 lllI11 : this.schemaCache.values()) {
            if (lllI11 instanceof lLIL1) {
                schemaSize += ((lLIL1) lllI11).getSchemaSize();
            }
        }
        return schemaSize;
    }

    public <T> void mergeFrom(T t, lI11lLL li11lll, I1L11L i1l11l) throws IOException {
        schemaFor(t).mergeFrom(t, li11lll, i1l11l);
    }

    public LllI11 registerSchema(Class<?> cls, LllI11 lllI11) {
        l1Lll.checkNotNull(cls, "messageType");
        l1Lll.checkNotNull(lllI11, "schema");
        return this.schemaCache.putIfAbsent(cls, lllI11);
    }

    public LllI11 registerSchemaOverride(Class<?> cls, LllI11 lllI11) {
        l1Lll.checkNotNull(cls, "messageType");
        l1Lll.checkNotNull(lllI11, "schema");
        return this.schemaCache.put(cls, lllI11);
    }

    private I11IIi() {
    }

    public <T> boolean isInitialized(T t) {
        return schemaFor(t).isInitialized(t);
    }

    public <T> void makeImmutable(T t) {
        schemaFor(t).makeImmutable(t);
    }

    public <T> void writeTo(T t, Writer writer) throws IOException {
        schemaFor(t).writeTo(t, writer);
    }

    public <T> LllI11 schemaFor(T t) {
        return schemaFor((Class) t.getClass());
    }
}
