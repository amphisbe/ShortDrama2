package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class HashMultimap<K, V> extends IliI {
    private static final int DEFAULT_VALUES_PER_KEY = 2;
    private static final long serialVersionUID = 0;
    transient int expectedValuesPerKey;

    private HashMultimap() {
        this(12, 2);
    }

    public static <K, V> HashMultimap<K, V> create() {
        return new HashMultimap<>();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean putAll(Li1iLi li1iLi) {
        return super.putAll(li1iLi);
    }

    private HashMultimap(int i, int i2) {
        super(lilI1.m6238IL(i));
        this.expectedValuesPerKey = 2;
        p016IiL.LlLI1.m409IL(i2 >= 0);
        this.expectedValuesPerKey = i2;
    }

    public static <K, V> HashMultimap<K, V> create(int i, int i2) {
        return new HashMultimap<>(i, i2);
    }

    @Override // com.google.common.collect.lLi1LL
    public Set<V> createCollection() {
        return lilI1.Ilil(this.expectedValuesPerKey);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    public static <K, V> HashMultimap<K, V> create(Li1iLi li1iLi) {
        return new HashMultimap<>(li1iLi);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.expectedValuesPerKey = 2;
        int iM6244IiL = ll1l.m6244IiL(objectInputStream);
        setMap(lilI1.m6238IL(12));
        ll1l.Ilil(this, objectInputStream, iM6244IiL);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        ll1l.m6248il(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ il1L keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Set removeAll(Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public /* bridge */ /* synthetic */ Set replaceValues(Object obj, Iterable iterable) {
        return super.replaceValues(obj, iterable);
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    private HashMultimap(Li1iLi li1iLi) {
        super(lilI1.m6238IL(li1iLi.keySet().size()));
        this.expectedValuesPerKey = 2;
        putAll(li1iLi);
    }
}
