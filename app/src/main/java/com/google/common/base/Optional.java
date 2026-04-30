package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import p016IiL.ILil;
import p016IiL.L11I;
import p016IiL.LlLI1;
import p016IiL.iIi1;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public class IL1Iii implements Iterable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Iterable f6451ill;

        /* JADX INFO: renamed from: com.google.common.base.Optional$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0398IL1Iii extends ILil {

            /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
            public final Iterator f6452L11;

            public C0398IL1Iii() {
                this.f6452L11 = (Iterator) LlLI1.m416llL1ii(IL1Iii.this.f6451ill.iterator());
            }

            @Override // p016IiL.ILil
            public Object IL1Iii() {
                while (this.f6452L11.hasNext()) {
                    Optional optional = (Optional) this.f6452L11.next();
                    if (optional.isPresent()) {
                        return optional.get();
                    }
                }
                return ILil();
            }
        }

        public IL1Iii(Iterable iterable) {
            this.f6451ill = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new C0398IL1Iii();
        }
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(lL lLVar);

    public abstract T or(T t);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(L11I l11i);

    public static <T> Optional<T> fromNullable(T t) {
        return t == null ? absent() : new iIi1(t);
    }

    public static <T> Optional<T> of(T t) {
        return new iIi1(LlLI1.m416llL1ii(t));
    }

    public static <T> Optional<T> absent() {
        return p016IiL.IL1Iii.IL1Iii();
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        LlLI1.m416llL1ii(iterable);
        return new IL1Iii(iterable);
    }
}
