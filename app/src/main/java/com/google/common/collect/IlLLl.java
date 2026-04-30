package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.IlL丨Ll, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class IlLLl extends ImmutableSet {

    /* JADX INFO: renamed from: com.google.common.collect.IlL丨Ll$IL1Iii */
    public static class IL1Iii implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableMap f6638ill;

        public Object readResolve() {
            return this.f6638ill.entrySet();
        }

        public IL1Iii(ImmutableMap immutableMap) {
            this.f6638ill = immutableMap;
        }
    }

    public abstract ImmutableMap IL1Iii();

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = IL1Iii().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new IL1Iii(IL1Iii());
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return IL1Iii().hashCode();
    }

    @Override // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return IL1Iii().isHashCodeFast();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return IL1Iii().isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return IL1Iii().size();
    }
}
