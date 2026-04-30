package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class Lil {

    public class IL1Iii extends Lil {
        public IL1Iii() {
        }

        @Override // com.google.gson.Lil
        /* JADX INFO: renamed from: I丨L */
        public void mo4432IL(p028IILLI.ILil iLil, Object obj) throws IOException {
            if (obj == null) {
                iLil.iIi1();
            } else {
                Lil.this.mo4432IL(iLil, obj);
            }
        }

        @Override // com.google.gson.Lil
        public Object ILil(p028IILLI.IL1Iii iL1Iii) {
            if (iL1Iii.llI() == JsonToken.NULL) {
                iL1Iii.LL1IL();
                return null;
            }
            return Lil.this.ILil(iL1Iii);
        }
    }

    public abstract Object ILil(p028IILLI.IL1Iii iL1Iii);

    /* JADX INFO: renamed from: I丨L */
    public abstract void mo4432IL(p028IILLI.ILil iLil, Object obj);

    public final IiL I1I(Object obj) {
        try {
            com.google.gson.internal.bind.I1I i1i = new com.google.gson.internal.bind.I1I();
            mo4432IL(i1i, obj);
            return i1i.m6908L11();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final Lil IL1Iii() {
        return new IL1Iii();
    }
}
