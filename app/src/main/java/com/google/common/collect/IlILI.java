package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class IlILI extends ImmutableList {

    public static class IL1Iii implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final ImmutableCollection f6636ill;

        public Object readResolve() {
            return this.f6636ill.asList();
        }

        public IL1Iii(ImmutableCollection immutableCollection) {
            this.f6636ill = immutableCollection;
        }
    }

    public abstract ImmutableCollection IL1Iii();

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new IL1Iii(IL1Iii());
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return IL1Iii().contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return IL1Iii().isEmpty();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return IL1Iii().isPartialView();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return IL1Iii().size();
    }
}
