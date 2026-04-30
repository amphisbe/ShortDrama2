package p016IiL;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class ILil implements Iterator {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL1Iii f298ill = IL1Iii.NOT_READY;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public Object f299;

    public enum IL1Iii {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract Object IL1Iii();

    public final boolean I1I() {
        this.f298ill = IL1Iii.FAILED;
        this.f299 = IL1Iii();
        if (this.f298ill == IL1Iii.DONE) {
            return false;
        }
        this.f298ill = IL1Iii.READY;
        return true;
    }

    public final Object ILil() {
        this.f298ill = IL1Iii.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        LlLI1.m419lL(this.f298ill != IL1Iii.FAILED);
        int iOrdinal = this.f298ill.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return I1I();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f298ill = IL1Iii.NOT_READY;
            Object objIL1Iii = Ll1.IL1Iii(this.f299);
            this.f299 = null;
            return objIL1Iii;
        }
        throw new NoSuchElementException();
    }
}
