package freemarker.core;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1iIi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f29497I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29498IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public Reader f29499ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29500ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int f14587ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int[] f29501Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f14588IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f14589IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f29502Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f29503LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public char[] f14590Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean f14591L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f14592iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int f14593lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int[] f14594lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean f14595il;

    public I1iIi(Reader reader, int i, int i2, int i3) {
        this.f14588IL = -1;
        this.f14591L11I = false;
        this.f14595il = false;
        this.f14593lIiI = 0;
        this.f14587ILl = 0;
        this.f29502Lil = 1;
        this.f29503LlLI1 = true;
        this.f29499ILL = reader;
        this.f14589IiL = i;
        this.f14592iILLL1 = i2 - 1;
        this.f29498IL1Iii = i3;
        this.f29500ILil = i3;
        this.f14590Ll1 = new char[i3];
        this.f29501Ilil = new int[i3];
        this.f14594lLi1LL = new int[i3];
    }

    public char IL1Iii() throws IOException {
        this.f29497I1I = -1;
        char cM9461Ll1 = m9461Ll1();
        this.f29497I1I = this.f14588IL;
        return cM9461Ll1;
    }

    public void I1I() throws IOException {
        int i = this.f14593lIiI;
        int i2 = this.f29500ILil;
        if (i == i2) {
            int i3 = this.f29498IL1Iii;
            if (i2 == i3) {
                int i4 = this.f29497I1I;
                if (i4 > 2048) {
                    this.f14593lIiI = 0;
                    this.f14588IL = 0;
                    this.f29500ILil = i4;
                } else if (i4 < 0) {
                    this.f14593lIiI = 0;
                    this.f14588IL = 0;
                } else {
                    ILil(false);
                }
            } else {
                int i5 = this.f29497I1I;
                if (i2 > i5) {
                    this.f29500ILil = i3;
                } else if (i5 - i2 < 2048) {
                    ILil(true);
                } else {
                    this.f29500ILil = i5;
                }
            }
        }
        try {
            Reader reader = this.f29499ILL;
            char[] cArr = this.f14590Ll1;
            int i6 = this.f14593lIiI;
            int i7 = reader.read(cArr, i6, this.f29500ILil - i6);
            if (i7 != -1) {
                this.f14593lIiI += i7;
            } else {
                this.f29499ILL.close();
                throw new IOException();
            }
        } catch (IOException e) {
            this.f14588IL--;
            m9463iILLL1(0);
            if (this.f29497I1I == -1) {
                this.f29497I1I = this.f14588IL;
            }
            throw e;
        }
    }

    public int ILL() {
        return this.f29501Ilil[this.f14588IL];
    }

    public void ILil(boolean z) {
        int i = this.f29498IL1Iii;
        char[] cArr = new char[i + 2048];
        int[] iArr = new int[i + 2048];
        int[] iArr2 = new int[i + 2048];
        try {
            if (z) {
                char[] cArr2 = this.f14590Ll1;
                int i2 = this.f29497I1I;
                System.arraycopy(cArr2, i2, cArr, 0, i - i2);
                System.arraycopy(this.f14590Ll1, 0, cArr, this.f29498IL1Iii - this.f29497I1I, this.f14588IL);
                this.f14590Ll1 = cArr;
                int[] iArr3 = this.f29501Ilil;
                int i3 = this.f29497I1I;
                System.arraycopy(iArr3, i3, iArr, 0, this.f29498IL1Iii - i3);
                System.arraycopy(this.f29501Ilil, 0, iArr, this.f29498IL1Iii - this.f29497I1I, this.f14588IL);
                this.f29501Ilil = iArr;
                int[] iArr4 = this.f14594lLi1LL;
                int i4 = this.f29497I1I;
                System.arraycopy(iArr4, i4, iArr2, 0, this.f29498IL1Iii - i4);
                System.arraycopy(this.f14594lLi1LL, 0, iArr2, this.f29498IL1Iii - this.f29497I1I, this.f14588IL);
                this.f14594lLi1LL = iArr2;
                int i5 = this.f14588IL + (this.f29498IL1Iii - this.f29497I1I);
                this.f14588IL = i5;
                this.f14593lIiI = i5;
            } else {
                char[] cArr3 = this.f14590Ll1;
                int i6 = this.f29497I1I;
                System.arraycopy(cArr3, i6, cArr, 0, i - i6);
                this.f14590Ll1 = cArr;
                int[] iArr5 = this.f29501Ilil;
                int i7 = this.f29497I1I;
                System.arraycopy(iArr5, i7, iArr, 0, this.f29498IL1Iii - i7);
                this.f29501Ilil = iArr;
                int[] iArr6 = this.f14594lLi1LL;
                int i8 = this.f29497I1I;
                System.arraycopy(iArr6, i8, iArr2, 0, this.f29498IL1Iii - i8);
                this.f14594lLi1LL = iArr2;
                int i9 = this.f14588IL - this.f29497I1I;
                this.f14588IL = i9;
                this.f14593lIiI = i9;
            }
            int i10 = this.f29498IL1Iii + 2048;
            this.f29498IL1Iii = i10;
            this.f29500ILil = i10;
            this.f29497I1I = 0;
        } catch (Throwable th) {
            throw new Error(th.getMessage());
        }
    }

    public char[] Ilil(int i) {
        char[] cArr = new char[i];
        int i2 = this.f14588IL;
        if (i2 + 1 >= i) {
            System.arraycopy(this.f14590Ll1, (i2 - i) + 1, cArr, 0, i);
            return cArr;
        }
        System.arraycopy(this.f14590Ll1, this.f29498IL1Iii - ((i - i2) - 1), cArr, 0, (i - i2) - 1);
        System.arraycopy(this.f14590Ll1, 0, cArr, (i - r2) - 1, this.f14588IL + 1);
        return cArr;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m9459IL() {
        int i = this.f14588IL;
        int i2 = this.f29497I1I;
        if (i >= i2) {
            return new String(this.f14590Ll1, i2, (i - i2) + 1);
        }
        StringBuilder sb = new StringBuilder();
        char[] cArr = this.f14590Ll1;
        int i3 = this.f29497I1I;
        sb.append(new String(cArr, i3, this.f29498IL1Iii - i3));
        sb.append(new String(this.f14590Ll1, 0, this.f14588IL + 1));
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m9460IiL() {
        return this.f14594lLi1LL[this.f29497I1I];
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public char m9461Ll1() throws IOException {
        int i = this.f14587ILl;
        if (i > 0) {
            this.f14587ILl = i - 1;
            int i2 = this.f14588IL + 1;
            this.f14588IL = i2;
            if (i2 == this.f29498IL1Iii) {
                this.f14588IL = 0;
            }
            return this.f14590Ll1[this.f14588IL];
        }
        int i3 = this.f14588IL + 1;
        this.f14588IL = i3;
        if (i3 >= this.f14593lIiI) {
            I1I();
        }
        char c = this.f14590Ll1[this.f14588IL];
        m9465lLi1LL(c);
        return c;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m9462L11I() {
        return this.f29501Ilil[this.f29497I1I];
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m9463iILLL1(int i) {
        this.f14587ILl += i;
        int i2 = this.f14588IL - i;
        this.f14588IL = i2;
        if (i2 < 0) {
            this.f14588IL = i2 + this.f29498IL1Iii;
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m9464lIiI(int i) {
        this.f29502Lil = i;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m9465lLi1LL(char c) {
        this.f14592iILLL1++;
        if (this.f14595il) {
            this.f14595il = false;
            int i = this.f14589IiL;
            this.f14592iILLL1 = 1;
            this.f14589IiL = i + 1;
        } else if (this.f14591L11I) {
            this.f14591L11I = false;
            if (c == '\n') {
                this.f14595il = true;
            } else {
                int i2 = this.f14589IiL;
                this.f14592iILLL1 = 1;
                this.f14589IiL = i2 + 1;
            }
        }
        if (c == '\t') {
            int i3 = this.f14592iILLL1 - 1;
            this.f14592iILLL1 = i3;
            int i4 = this.f29502Lil;
            this.f14592iILLL1 = i3 + (i4 - (i3 % i4));
        } else if (c == '\n') {
            this.f14595il = true;
        } else if (c == '\r') {
            this.f14591L11I = true;
        }
        int[] iArr = this.f29501Ilil;
        int i5 = this.f14588IL;
        iArr[i5] = this.f14589IiL;
        this.f14594lLi1LL[i5] = this.f14592iILLL1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m9466il() {
        return this.f14594lLi1LL[this.f14588IL];
    }

    public I1iIi(Reader reader, int i, int i2) {
        this(reader, i, i2, 4096);
    }
}
