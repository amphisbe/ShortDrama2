package com.tramini.plugin.o.m0.o;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class o implements CharSequence {
    CharSequence o;

    @Override // java.lang.CharSequence
    public final int length() {
        return this.o.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new o(this.o.subSequence(i, i2));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.o.toString();
    }

    public o(CharSequence charSequence) {
        this.o = charSequence;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        if (!Thread.currentThread().isInterrupted()) {
            return this.o.charAt(i);
        }
        throw new RuntimeException("Interrupted!");
    }
}
