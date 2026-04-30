package p019IlILil;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: IlIL丨il.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIiI extends llL1ii {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int f604ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f605;

    public abstract Object IL1Iii(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f605 < this.f604ill;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f605 > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f605;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f605 - 1;
    }

    public lIiI(int i, int i2) {
        ILL.ILil(i2, i, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        this.f604ill = i;
        this.f605 = i2;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i = this.f605;
            this.f605 = i + 1;
            return IL1Iii(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i = this.f605 - 1;
            this.f605 = i;
            return IL1Iii(i);
        }
        throw new NoSuchElementException();
    }
}
