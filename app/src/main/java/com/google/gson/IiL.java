package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.google.gson.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class IiL {
    public boolean Ilil() {
        return this instanceof L11I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m6873IL() {
        return this instanceof lLi1LL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m6874iILLL1() {
        return this instanceof Ll1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m6875lLi1LL() {
        return this instanceof C2080il;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            p028IILLI.ILil iLil = new p028IILLI.ILil(stringWriter);
            iLil.LL1IL(true);
            com.google.gson.internal.ILL.ILil(this, iLil);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public Ll1 I1I() {
        if (m6874iILLL1()) {
            return (Ll1) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public lLi1LL IL1Iii() {
        if (m6873IL()) {
            return (lLi1LL) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public C2080il ILil() {
        if (m6875lLi1LL()) {
            return (C2080il) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }
}
