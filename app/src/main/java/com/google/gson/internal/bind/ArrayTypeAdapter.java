package com.google.gson.internal.bind;

import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ArrayTypeAdapter extends Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final LlLI1 f27374I1I = new LlLI1() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
            Type type = iL1Iii.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeM6896iILLL1 = com.google.gson.internal.ILil.m6896iILLL1(type);
            return new ArrayTypeAdapter(i1i, i1i.m6851ILl(iiLIL.IL1Iii.get(typeM6896iILLL1)), com.google.gson.internal.ILil.ILL(typeM6896iILLL1));
        }
    };

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Class f27375IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil f27376ILil;

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨L */
    public void mo4432IL(p028IILLI.ILil iLil, Object obj) throws IOException {
        if (obj == null) {
            iLil.iIi1();
            return;
        }
        iLil.mo1135IL();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f27376ILil.mo4432IL(iLil, Array.get(obj, i));
        }
        iLil.mo1142iILLL1();
    }

    public ArrayTypeAdapter(com.google.gson.I1I i1i, Lil lil, Class cls) {
        this.f27376ILil = new lLi1LL(i1i, lil, cls);
        this.f27375IL1Iii = cls;
    }

    @Override // com.google.gson.Lil
    public Object ILil(p028IILLI.IL1Iii iL1Iii) {
        if (iL1Iii.llI() == JsonToken.NULL) {
            iL1Iii.LL1IL();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        iL1Iii.ILil();
        while (iL1Iii.Lil()) {
            arrayList.add(this.f27376ILil.ILil(iL1Iii));
        }
        iL1Iii.mo1122iILLL1();
        int size = arrayList.size();
        if (this.f27375IL1Iii.isPrimitive()) {
            Object objNewInstance = Array.newInstance((Class<?>) this.f27375IL1Iii, size);
            for (int i = 0; i < size; i++) {
                Array.set(objNewInstance, i, arrayList.get(i));
            }
            return objNewInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f27375IL1Iii, size));
    }
}
