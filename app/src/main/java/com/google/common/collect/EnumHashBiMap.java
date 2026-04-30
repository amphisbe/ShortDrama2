package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class EnumHashBiMap<K extends Enum<K>, V> extends IL1Iii {
    private static final long serialVersionUID = 0;
    transient Class<K> keyTypeOrObjectUnderJ2cl;

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Class<K> cls) {
        return new EnumHashBiMap<>(cls);
    }

    private EnumHashBiMap(Class<K> cls) {
        super(new EnumMap(cls), new HashMap());
        this.keyTypeOrObjectUnderJ2cl = cls;
    }

    public static <K extends Enum<K>, V> EnumHashBiMap<K, V> create(Map<K, ? extends V> map) {
        EnumHashBiMap<K, V> enumHashBiMapCreate = create(EnumBiMap.inferKeyTypeOrObjectUnderJ2cl(map));
        enumHashBiMapCreate.putAll(map);
        return enumHashBiMapCreate;
    }

    @Override // com.google.common.collect.IL1Iii
    public K checkKey(K k) {
        return (K) p016IiL.LlLI1.m416llL1ii(k);
    }

    @Override // com.google.common.collect.IL1Iii
    public V forcePut(K k, V v) {
        return (V) super.forcePut((Object) k, (Object) v);
    }

    public Class<K> keyType() {
        return this.keyTypeOrObjectUnderJ2cl;
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public V put(K k, V v) {
        return (V) super.put((Object) k, (Object) v);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.keyTypeOrObjectUnderJ2cl = (Class) object;
        setDelegates(new EnumMap(this.keyTypeOrObjectUnderJ2cl), new HashMap());
        ll1l.ILil(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.keyTypeOrObjectUnderJ2cl);
        ll1l.m6245L11I(this, objectOutputStream);
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.I11li1
    public /* bridge */ /* synthetic */ I11li1 inverse() {
        return super.inverse();
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ void putAll(Map map) {
        super.putAll(map);
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.common.collect.IL1Iii, com.google.common.collect.AbstractC2032L, java.util.Map
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }
}
