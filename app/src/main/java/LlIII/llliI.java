package LlIII;

import java.util.Iterator;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llliI implements Iterable {

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public static int f2058LlIl = 10;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Object[] f2059L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public int f2060ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f2061;

    public class IL1Iii implements Iterator {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f2062ill = 0;

        public IL1Iii() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2062ill < llliI.this.f2060ill;
        }

        @Override // java.util.Iterator
        public Object next() {
            llliI lllii = llliI.this;
            int i = this.f2062ill;
            this.f2062ill = i + 1;
            return lllii.Ilil(i);
        }
    }

    public llliI() {
        this(f2058LlIl);
    }

    public void I1I(Object[] objArr) {
        m2526IL(objArr, 0);
    }

    public llliI(int i) {
        i = i <= 0 ? f2058LlIl : i;
        this.f2061 = i;
        this.f2060ill = 0;
        this.f2059L11 = new Object[i];
    }

    public void IL1Iii(Object obj) {
        int i = this.f2060ill;
        int i2 = this.f2061;
        if (i == i2) {
            Object[] objArr = this.f2059L11;
            int i3 = i2 * 2;
            this.f2061 = i3;
            Object[] objArr2 = new Object[i3];
            this.f2059L11 = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, i);
        }
        Object[] objArr3 = this.f2059L11;
        int i4 = this.f2060ill;
        this.f2060ill = i4 + 1;
        objArr3[i4] = obj;
    }

    public void ILil(Object[] objArr) {
        int i = this.f2060ill;
        if (objArr.length + i >= this.f2061) {
            int length = objArr.length + i;
            this.f2061 = length;
            Object[] objArr2 = this.f2059L11;
            Object[] objArr3 = new Object[length];
            this.f2059L11 = objArr3;
            System.arraycopy(objArr2, 0, objArr3, 0, i);
        }
        System.arraycopy(objArr, 0, this.f2059L11, this.f2060ill, objArr.length);
        this.f2060ill += objArr.length;
    }

    public Object Ilil(int i) {
        return this.f2059L11[i];
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2526IL(Object[] objArr, int i) {
        System.arraycopy(this.f2059L11, 0, objArr, i, this.f2060ill);
    }

    public boolean contains(Object obj) {
        int i = this.f2060ill;
        do {
            i--;
            if (i < 0) {
                return false;
            }
        } while (!obj.equals(this.f2059L11[i]));
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new IL1Iii();
    }

    public int size() {
        return this.f2060ill;
    }

    public String toString() {
        String str = "";
        for (int i = 0; i < this.f2060ill; i++) {
            str = String.valueOf(str) + this.f2059L11[i].toString() + IOUtils.LINE_SEPARATOR_UNIX;
        }
        return str;
    }
}
