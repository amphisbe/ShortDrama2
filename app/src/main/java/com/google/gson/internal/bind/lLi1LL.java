package com.google.gson.internal.bind;

import com.google.gson.Lil;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: renamed from: com.google.gson.internal.bind.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class lLi1LL extends Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Type f27439I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final com.google.gson.I1I f27440IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil f27441ILil;

    public static Type Ilil(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m6967lLi1LL(Lil lil) {
        Lil lilIlil;
        while ((lil instanceof IL) && (lilIlil = ((IL) lil).Ilil()) != lil) {
            lil = lilIlil;
        }
        return lil instanceof ReflectiveTypeAdapterFactory.ILil;
    }

    @Override // com.google.gson.Lil
    public Object ILil(p028IILLI.IL1Iii iL1Iii) {
        return this.f27441ILil.ILil(iL1Iii);
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨L */
    public void mo4432IL(p028IILLI.ILil iLil, Object obj) {
        Lil lilM6851ILl = this.f27441ILil;
        Type typeIlil = Ilil(this.f27439I1I, obj);
        if (typeIlil != this.f27439I1I) {
            lilM6851ILl = this.f27440IL1Iii.m6851ILl(iiLIL.IL1Iii.get(typeIlil));
            if ((lilM6851ILl instanceof ReflectiveTypeAdapterFactory.ILil) && !m6967lLi1LL(this.f27441ILil)) {
                lilM6851ILl = this.f27441ILil;
            }
        }
        lilM6851ILl.mo4432IL(iLil, obj);
    }

    public lLi1LL(com.google.gson.I1I i1i, Lil lil, Type type) {
        this.f27440IL1Iii = i1i;
        this.f27441ILil = lil;
        this.f27439I1I = type;
    }
}
