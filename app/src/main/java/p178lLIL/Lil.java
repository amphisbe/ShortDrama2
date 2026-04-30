package p178lLIL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31777I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public long[] f31778IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31779ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17576IL;

    public int ILil(long j) {
        return (((int) j) & Integer.MAX_VALUE) % this.f31778IL1Iii.length;
    }

    public void IL1Iii() {
        int length = this.f31778IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31777I1I = 0;
                return;
            } else {
                this.f31778IL1Iii[length] = 0;
                this.f31779ILil[length] = 0;
            }
        }
    }

    public final void Ilil() {
        Lil lil = new Lil(this.f31778IL1Iii.length * 2);
        int length = this.f31778IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31778IL1Iii = lil.f31778IL1Iii;
                this.f31779ILil = lil.f31779ILil;
                this.f17576IL = lil.f17576IL;
                return;
            } else {
                long j = this.f31778IL1Iii[length];
                int i = this.f31779ILil[length];
                if (j != 0 || (j == 0 && i != 0)) {
                    lil.I1I(j, i);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m13890lLi1LL() {
        return this.f31777I1I;
    }

    public Lil(int i) {
        this.f17576IL = (int) (((double) i) * 0.66d);
        this.f31778IL1Iii = new long[i];
        this.f31779ILil = new int[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r9 <= r8.f17576IL) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        Ilil();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2[r0] = r9;
        r8.f31779ILil[r0] = r11;
        r9 = r8.f31777I1I + 1;
        r8.f31777I1I = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int I1I(long r9, int r11) {
        /*
            r8 = this;
            int r0 = r8.ILil(r9)
            long[] r1 = r8.f31778IL1Iii
            int r1 = r1.length
        L7:
            long[] r2 = r8.f31778IL1Iii
            r3 = r2[r0]
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L2f
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L1b
            int[] r5 = r8.f31779ILil
            r5 = r5[r0]
            if (r5 != 0) goto L2f
        L1b:
            r2[r0] = r9
            int[] r9 = r8.f31779ILil
            r9[r0] = r11
            int r9 = r8.f31777I1I
            int r9 = r9 + 1
            r8.f31777I1I = r9
            int r10 = r8.f17576IL
            if (r9 <= r10) goto L2e
            r8.Ilil()
        L2e:
            return r11
        L2f:
            int r2 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r2 != 0) goto L38
            int[] r9 = r8.f31779ILil
            r9[r0] = r11
            return r11
        L38:
            int r0 = r0 + 1
            if (r0 != r1) goto L7
            r0 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.Lil.I1I(long, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r9 <= r8.f17576IL) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        Ilil();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        return -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2[r0] = r9;
        r8.f31779ILil[r0] = r11;
        r9 = r8.f31777I1I + 1;
        r8.f31777I1I = r9;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m13889IL(long r9, int r11) {
        /*
            r8 = this;
            int r0 = r8.ILil(r9)
            long[] r1 = r8.f31778IL1Iii
            int r1 = r1.length
        L7:
            long[] r2 = r8.f31778IL1Iii
            r3 = r2[r0]
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L30
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L1b
            int[] r5 = r8.f31779ILil
            r5 = r5[r0]
            if (r5 != 0) goto L30
        L1b:
            r2[r0] = r9
            int[] r9 = r8.f31779ILil
            r9[r0] = r11
            int r9 = r8.f31777I1I
            int r9 = r9 + 1
            r8.f31777I1I = r9
            int r10 = r8.f17576IL
            if (r9 <= r10) goto L2e
            r8.Ilil()
        L2e:
            int r9 = -r11
            return r9
        L30:
            int r2 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r2 != 0) goto L39
            int[] r9 = r8.f31779ILil
            r9 = r9[r0]
            return r9
        L39:
            int r0 = r0 + 1
            if (r0 != r1) goto L7
            r0 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.Lil.m13889IL(long, int):int");
    }

    public String toString() {
        int iM13890lLi1LL = m13890lLi1LL();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i = 0; i < iM13890lLi1LL; i++) {
            long j = this.f31778IL1Iii[i];
            if (j != 0 || (j == 0 && this.f31779ILil[i] != 0)) {
                stringBuffer.append(j);
                stringBuffer.append("->");
                stringBuffer.append(this.f31779ILil[i]);
            }
            if (i < iM13890lLi1LL) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
