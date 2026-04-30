package freemarker.core;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: freemarker.core.lL1i丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class lL1i implements Enumeration {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f29656I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object[] f29657IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f29658ILil;

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f29656I1I < this.f29658ILil;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        int i = this.f29656I1I;
        if (i >= this.f29658ILil) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f29657IL1Iii;
        this.f29656I1I = i + 1;
        return objArr[i];
    }

    public lL1i(Object[] objArr, int i) {
        this.f29657IL1Iii = objArr;
        this.f29658ILil = i;
    }
}
