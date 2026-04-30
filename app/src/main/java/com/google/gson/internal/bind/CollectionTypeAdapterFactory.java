package com.google.gson.internal.bind;

import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.internal.iILLL1;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class CollectionTypeAdapterFactory implements LlLI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.gson.internal.I1I f7669ill;

    public static final class IL1Iii extends Lil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Lil f27377IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final iILLL1 f27378ILil;

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo4432IL(p028IILLI.ILil iLil, Collection collection) throws IOException {
            if (collection == null) {
                iLil.iIi1();
                return;
            }
            iLil.mo1135IL();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                this.f27377IL1Iii.mo4432IL(iLil, it.next());
            }
            iLil.mo1142iILLL1();
        }

        public IL1Iii(com.google.gson.I1I i1i, Type type, Lil lil, iILLL1 iilll1) {
            this.f27377IL1Iii = new lLi1LL(i1i, lil, type);
            this.f27378ILil = iilll1;
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Collection ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            Collection collection = (Collection) this.f27378ILil.construct();
            iL1Iii.ILil();
            while (iL1Iii.Lil()) {
                collection.add(this.f27377IL1Iii.ILil(iL1Iii));
            }
            iL1Iii.mo1122iILLL1();
            return collection;
        }
    }

    public CollectionTypeAdapterFactory(com.google.gson.internal.I1I i1i) {
        this.f7669ill = i1i;
    }

    @Override // com.google.gson.LlLI1
    public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
        Type type = iL1Iii.getType();
        Class rawType = iL1Iii.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeM6893IiL = com.google.gson.internal.ILil.m6893IiL(type, rawType);
        return new IL1Iii(i1i, typeM6893IiL, i1i.m6851ILl(iiLIL.IL1Iii.get(typeM6893IiL)), this.f7669ill.ILil(iL1Iii));
    }
}
