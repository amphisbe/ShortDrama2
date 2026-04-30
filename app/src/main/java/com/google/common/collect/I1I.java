package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I1I extends liIlil {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f6505ill = IL1Iii.NOT_READY;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object f6506;

    public enum IL1Iii {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract Object IL1Iii();

    public final boolean I1I() {
        this.f6505ill = IL1Iii.FAILED;
        this.f6506 = IL1Iii();
        if (this.f6505ill == IL1Iii.DONE) {
            return false;
        }
        this.f6505ill = IL1Iii.READY;
        return true;
    }

    public final Object ILil() {
        this.f6505ill = IL1Iii.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        p016IiL.LlLI1.m419lL(this.f6505ill != IL1Iii.FAILED);
        int iOrdinal = this.f6505ill.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return I1I();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f6505ill = IL1Iii.NOT_READY;
            Object objIL1Iii = AbstractC2033L1l.IL1Iii(this.f6506);
            this.f6506 = null;
            return objIL1Iii;
        }
        throw new NoSuchElementException();
    }
}
