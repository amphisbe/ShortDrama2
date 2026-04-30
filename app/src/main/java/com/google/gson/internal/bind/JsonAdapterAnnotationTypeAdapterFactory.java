package com.google.gson.internal.bind;

import com.google.gson.Lil;
import com.google.gson.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements LlLI1 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.gson.internal.I1I f7677ill;

    public JsonAdapterAnnotationTypeAdapterFactory(com.google.gson.internal.I1I i1i) {
        this.f7677ill = i1i;
    }

    @Override // com.google.gson.LlLI1
    public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
        Ii11i.ILil iLil = (Ii11i.ILil) iL1Iii.getRawType().getAnnotation(Ii11i.ILil.class);
        if (iLil == null) {
            return null;
        }
        return ILil(this.f7677ill, i1i, iL1Iii, iLil);
    }

    public Lil ILil(com.google.gson.internal.I1I i1i, com.google.gson.I1I i1i2, iiLIL.IL1Iii iL1Iii, Ii11i.ILil iLil) {
        Lil lilIL1Iii;
        Object objConstruct = i1i.ILil(iiLIL.IL1Iii.get(iLil.value())).construct();
        boolean zNullSafe = iLil.nullSafe();
        if (objConstruct instanceof Lil) {
            lilIL1Iii = (Lil) objConstruct;
        } else if (objConstruct instanceof LlLI1) {
            lilIL1Iii = ((LlLI1) objConstruct).IL1Iii(i1i2, iL1Iii);
        } else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objConstruct.getClass().getName() + " as a @JsonAdapter for " + iL1Iii.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (lilIL1Iii != null && zNullSafe) {
            return lilIL1Iii.IL1Iii();
        }
        return lilIL1Iii;
    }
}
