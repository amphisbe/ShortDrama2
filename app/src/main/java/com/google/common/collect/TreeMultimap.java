package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class TreeMultimap<K, V> extends AbstractC2000Lil {
    private static final long serialVersionUID = 0;
    private transient Comparator<? super K> keyComparator;
    private transient Comparator<? super V> valueComparator;

    public TreeMultimap(Comparator<? super K> comparator, Comparator<? super V> comparator2) {
        super(new TreeMap(comparator));
        this.keyComparator = comparator;
        this.valueComparator = comparator2;
    }

    public static <K extends Comparable, V extends Comparable> TreeMultimap<K, V> create() {
        return new TreeMultimap<>(AbstractC2026llL1.m6249lLi1LL(), AbstractC2026llL1.m6249lLi1LL());
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean putAll(Li1iLi li1iLi) {
        return super.putAll(li1iLi);
    }

    public static <K, V> TreeMultimap<K, V> create(Comparator<? super K> comparator, Comparator<? super V> comparator2) {
        return new TreeMultimap<>((Comparator) p016IiL.LlLI1.m416llL1ii(comparator), (Comparator) p016IiL.LlLI1.m416llL1ii(comparator2));
    }

    @Deprecated
    public Comparator<? super K> keyComparator() {
        return this.keyComparator;
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    public Comparator<? super V> valueComparator() {
        return this.valueComparator;
    }

    public static <K extends Comparable, V extends Comparable> TreeMultimap<K, V> create(Li1iLi li1iLi) {
        return new TreeMultimap<>(AbstractC2026llL1.m6249lLi1LL(), AbstractC2026llL1.m6249lLi1LL(), li1iLi);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator<? super K> comparator = (Comparator) objectInputStream.readObject();
        Objects.requireNonNull(comparator);
        this.keyComparator = comparator;
        Comparator<? super V> comparator2 = (Comparator) objectInputStream.readObject();
        Objects.requireNonNull(comparator2);
        this.valueComparator = comparator2;
        setMap(new TreeMap(this.keyComparator));
        ll1l.m6243IL(this, objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(keyComparator());
        objectOutputStream.writeObject(valueComparator());
        ll1l.m6248il(this, objectOutputStream);
    }

    @Override // com.google.common.collect.AbstractC2000Lil, com.google.common.collect.llL1ii, com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public NavigableMap<K, Collection<V>> asMap() {
        return (NavigableMap) super.asMap();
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

    @Override // com.google.common.collect.lLi1LL, com.google.common.collect.L11I
    public Map<K, Collection<V>> createAsMap() {
        return (Map<K, Collection<V>>) createMaybeNavigableAsMap();
    }

    @Override // com.google.common.collect.lLi1LL
    public SortedSet<V> createCollection() {
        return new TreeSet(this.valueComparator);
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractC1993ILl, com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.L11I
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC2000Lil, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public NavigableSet<K> keySet() {
        return (NavigableSet) super.keySet();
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

    @Override // com.google.common.collect.llL1ii, com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ SortedSet removeAll(Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.llL1ii, com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL
    public /* bridge */ /* synthetic */ SortedSet replaceValues(Object obj, Iterable iterable) {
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

    @Override // com.google.common.collect.llL1ii, com.google.common.collect.lLi1LL, com.google.common.collect.L11I, com.google.common.collect.Li1iLi
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    private TreeMultimap(Comparator<? super K> comparator, Comparator<? super V> comparator2, Li1iLi li1iLi) {
        this(comparator, comparator2);
        putAll(li1iLi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.lLi1LL
    public Collection<V> createCollection(K k) {
        if (k == 0) {
            keyComparator().compare(k, k);
        }
        return (Collection<V>) super.createCollection(k);
    }

    @Override // com.google.common.collect.llL1ii, com.google.common.collect.AbstractC1993ILl, com.google.common.collect.lLi1LL, com.google.common.collect.Li1iLi, com.google.common.collect.Lii1ii
    public NavigableSet<V> get(K k) {
        return (NavigableSet) super.get((Object) k);
    }
}
