package com.google.android.play.integrity.internal;

import java.util.Set;
import p019IlILil.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class aq extends am implements Set {
    private transient ap a;

    @Override // com.google.android.play.integrity.internal.am, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: d */
    public abstract LlLI1 iterator();

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aq) {
            ((aq) obj).i();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public ap g() {
        throw null;
    }

    public boolean i() {
        throw null;
    }

    public static aq h() {
        return ILil.f6443LlIl;
    }

    public final ap f() {
        ap apVar = this.a;
        if (apVar != null) {
            return apVar;
        }
        ap apVarG = g();
        this.a = apVarG;
        return apVarG;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int iHashCode;
        int i = 0;
        for (Object obj : this) {
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            i += iHashCode;
        }
        return i;
    }
}
