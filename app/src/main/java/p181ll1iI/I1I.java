package p181ll1iI;

import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31921I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii[] f31922IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f31923ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17755IL;

    public I1I() {
        this(16);
    }

    public void IL1Iii() {
        this.f17755IL = 0;
        Arrays.fill(this.f31922IL1Iii, (Object) null);
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public IL1Iii f31924I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f31925IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Object f31926ILil;

        public IL1Iii(long j, Object obj, IL1Iii iL1Iii) {
            this.f31925IL1Iii = j;
            this.f31926ILil = obj;
            this.f31924I1I = iL1Iii;
        }
    }

    public I1I(int i) {
        this.f31923ILil = i;
        this.f31921I1I = (i * 4) / 3;
        this.f31922IL1Iii = new IL1Iii[i];
    }

    public Object I1I(long j, Object obj) {
        int i = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.f31923ILil;
        IL1Iii iL1Iii = this.f31922IL1Iii[i];
        for (IL1Iii iL1Iii2 = iL1Iii; iL1Iii2 != null; iL1Iii2 = iL1Iii2.f31924I1I) {
            if (iL1Iii2.f31925IL1Iii == j) {
                Object obj2 = iL1Iii2.f31926ILil;
                iL1Iii2.f31926ILil = obj;
                return obj2;
            }
        }
        this.f31922IL1Iii[i] = new IL1Iii(j, obj, iL1Iii);
        int i2 = this.f17755IL + 1;
        this.f17755IL = i2;
        if (i2 <= this.f31921I1I) {
            return null;
        }
        m13952lLi1LL(this.f31923ILil * 2);
        return null;
    }

    public Object ILil(long j) {
        for (IL1Iii iL1Iii = this.f31922IL1Iii[((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.f31923ILil]; iL1Iii != null; iL1Iii = iL1Iii.f31924I1I) {
            if (iL1Iii.f31925IL1Iii == j) {
                return iL1Iii.f31926ILil;
            }
        }
        return null;
    }

    public void Ilil(int i) {
        m13952lLi1LL((i * 5) / 3);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Object m13951IL(long j) {
        int i = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % this.f31923ILil;
        IL1Iii iL1Iii = this.f31922IL1Iii[i];
        IL1Iii iL1Iii2 = null;
        while (iL1Iii != null) {
            IL1Iii iL1Iii3 = iL1Iii.f31924I1I;
            if (iL1Iii.f31925IL1Iii == j) {
                if (iL1Iii2 == null) {
                    this.f31922IL1Iii[i] = iL1Iii3;
                } else {
                    iL1Iii2.f31924I1I = iL1Iii3;
                }
                this.f17755IL--;
                return iL1Iii.f31926ILil;
            }
            iL1Iii2 = iL1Iii;
            iL1Iii = iL1Iii3;
        }
        return null;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m13952lLi1LL(int i) {
        IL1Iii[] iL1IiiArr = new IL1Iii[i];
        int length = this.f31922IL1Iii.length;
        for (int i2 = 0; i2 < length; i2++) {
            IL1Iii iL1Iii = this.f31922IL1Iii[i2];
            while (iL1Iii != null) {
                long j = iL1Iii.f31925IL1Iii;
                int i3 = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % i;
                IL1Iii iL1Iii2 = iL1Iii.f31924I1I;
                iL1Iii.f31924I1I = iL1IiiArr[i3];
                iL1IiiArr[i3] = iL1Iii;
                iL1Iii = iL1Iii2;
            }
        }
        this.f31922IL1Iii = iL1IiiArr;
        this.f31923ILil = i;
        this.f31921I1I = (i * 4) / 3;
    }
}
