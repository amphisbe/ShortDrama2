package com.bytedance.sdk.component.pFY.gb;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class Db {
    public id ax;
    public gb cHk;
    public String gq;
    public byte[] jK;

    public enum gb {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public Db() {
    }

    public static Db gb(id idVar, String str) {
        return new Db(idVar, str, gb.STRING_TYPE);
    }

    public Db(id idVar, String str, gb gbVar) {
        this.ax = idVar;
        this.gq = str;
        this.cHk = gbVar;
    }

    public static Db gb(id idVar, byte[] bArr) {
        return new Db(idVar, bArr, gb.BYTE_ARRAY_TYPE);
    }

    public Db(id idVar, byte[] bArr, gb gbVar) {
        this.ax = idVar;
        this.jK = bArr;
        this.cHk = gbVar;
    }
}
