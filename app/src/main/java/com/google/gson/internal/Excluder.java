package com.google.gson.internal;

import Ii11i.IL;
import Ii11i.lLi1LL;
import com.google.gson.Lil;
import com.google.gson.LlLI1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class Excluder implements LlLI1, Cloneable {

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public static final Excluder f27344LLL = new Excluder();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public List f7635IIiI;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f7637LlIl;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f7639lliiI1;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public double f7638ill = -1.0d;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f7640 = 136;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f7636L11 = true;

    public class IL1Iii extends Lil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f27345I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Lil f27346IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ boolean f27347ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final /* synthetic */ iiLIL.IL1Iii f27348Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ com.google.gson.I1I f7641IL;

        public IL1Iii(boolean z, boolean z2, com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
            this.f27347ILil = z;
            this.f27345I1I = z2;
            this.f7641IL = i1i;
            this.f27348Ilil = iL1Iii;
        }

        @Override // com.google.gson.Lil
        public Object ILil(p028IILLI.IL1Iii iL1Iii) throws IOException {
            if (!this.f27347ILil) {
                return Ilil().ILil(iL1Iii);
            }
            iL1Iii.LLL();
            return null;
        }

        public final Lil Ilil() {
            Lil lil = this.f27346IL1Iii;
            if (lil != null) {
                return lil;
            }
            Lil lilLlLI1 = this.f7641IL.LlLI1(Excluder.this, this.f27348Ilil);
            this.f27346IL1Iii = lilLlLI1;
            return lilLlLI1;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: I丨L */
        public void mo4432IL(p028IILLI.ILil iLil, Object obj) throws IOException {
            if (this.f27345I1I) {
                iLil.iIi1();
            } else {
                Ilil().mo4432IL(iLil, obj);
            }
        }
    }

    public final boolean Lil(IL il2) {
        if (il2 != null) {
            return this.f7638ill >= il2.value();
        }
        return true;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m6886llL1ii(lLi1LL lli1ll) {
        if (lli1ll != null) {
            return this.f7638ill < lli1ll.value();
        }
        return true;
    }

    public final boolean Ilil(Class cls, boolean z) {
        Iterator it = (z ? this.f7635IIiI : this.f7639lliiI1).iterator();
        if (!it.hasNext()) {
            return false;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m6883IL(Class cls) {
        if (this.f7638ill != -1.0d && !iIi1((IL) cls.getAnnotation(IL.class), (lLi1LL) cls.getAnnotation(lLi1LL.class))) {
            return true;
        }
        if (this.f7636L11 || !m6888il(cls)) {
            return m6884L11I(cls);
        }
        return true;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final boolean m6884L11I(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || m6885lIiI(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m6887lLi1LL(Field field, boolean z) {
        Ii11i.IL1Iii iL1Iii;
        if ((this.f7640 & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f7638ill != -1.0d && !iIi1((IL) field.getAnnotation(IL.class), (lLi1LL) field.getAnnotation(lLi1LL.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f7637LlIl && ((iL1Iii = (Ii11i.IL1Iii) field.getAnnotation(Ii11i.IL1Iii.class)) == null || (!z ? iL1Iii.deserialize() : iL1Iii.serialize()))) {
            return true;
        }
        if ((!this.f7636L11 && m6888il(field.getType())) || m6884L11I(field.getType())) {
            return true;
        }
        List list = z ? this.f7635IIiI : this.f7639lliiI1;
        if (list.isEmpty()) {
            return false;
        }
        new com.google.gson.IL1Iii(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
        throw null;
    }

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.f7635IIiI = list;
        this.f7639lliiI1 = list;
    }

    public boolean I1I(Class cls, boolean z) {
        if (!m6883IL(cls) && !Ilil(cls, z)) {
            return false;
        }
        return true;
    }

    @Override // com.google.gson.LlLI1
    public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
        boolean z;
        boolean z2;
        Class rawType = iL1Iii.getRawType();
        boolean zM6883IL = m6883IL(rawType);
        if (!zM6883IL && !Ilil(rawType, true)) {
            z = false;
        } else {
            z = true;
        }
        if (!zM6883IL && !Ilil(rawType, false)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return null;
        }
        return new IL1Iii(z2, z, i1i, iL1Iii);
    }

    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean iIi1(IL il2, lLi1LL lli1ll) {
        if (Lil(il2) && m6886llL1ii(lli1ll)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m6885lIiI(Class cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean m6888il(Class cls) {
        if (cls.isMemberClass() && !m6885lIiI(cls)) {
            return true;
        }
        return false;
    }
}
