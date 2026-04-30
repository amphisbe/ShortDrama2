package p178lLIL;

/* JADX INFO: renamed from: l丨LIL.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lIiI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f31897I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int[] f31898IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int[] f31899ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17727IL;

    public void IL1Iii() {
        int length = this.f31898IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31897I1I = 0;
                return;
            } else {
                this.f31898IL1Iii[length] = 0;
                this.f31899ILil[length] = 0;
            }
        }
    }

    public final void Ilil() {
        lIiI liii = new lIiI(this.f31898IL1Iii.length * 2);
        int length = this.f31898IL1Iii.length;
        while (true) {
            length--;
            if (length < 0) {
                this.f31898IL1Iii = liii.f31898IL1Iii;
                this.f31899ILil = liii.f31899ILil;
                this.f17727IL = liii.f17727IL;
                return;
            } else {
                int i = this.f31898IL1Iii[length];
                int i2 = this.f31899ILil[length];
                if (i != 0 || (i == 0 && i2 != 0)) {
                    liii.I1I(i, i2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m13922lLi1LL() {
        return this.f31897I1I;
    }

    public lIiI(int i) {
        this.f17727IL = (int) (((double) i) * 0.66d);
        this.f31898IL1Iii = new int[i];
        this.f31899ILil = new int[i];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        Ilil();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r2[r0] = r6;
        r5.f31899ILil[r0] = r7;
        r6 = r5.f31897I1I + 1;
        r5.f31897I1I = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 <= r5.f17727IL) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int I1I(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.ILil(r6)
            int[] r1 = r5.f31898IL1Iii
            int r1 = r1.length
        L7:
            int[] r2 = r5.f31898IL1Iii
            r3 = r2[r0]
            if (r3 != 0) goto L29
            if (r3 != 0) goto L15
            int[] r4 = r5.f31899ILil
            r4 = r4[r0]
            if (r4 != 0) goto L29
        L15:
            r2[r0] = r6
            int[] r6 = r5.f31899ILil
            r6[r0] = r7
            int r6 = r5.f31897I1I
            int r6 = r6 + 1
            r5.f31897I1I = r6
            int r0 = r5.f17727IL
            if (r6 <= r0) goto L28
            r5.Ilil()
        L28:
            return r7
        L29:
            if (r3 != r6) goto L30
            int[] r6 = r5.f31899ILil
            r6[r0] = r7
            return r7
        L30:
            int r0 = r0 + 1
            if (r0 != r1) goto L7
            r0 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.lIiI.I1I(int, int):int");
    }

    public int ILil(int i) {
        return (i & Integer.MAX_VALUE) % this.f31898IL1Iii.length;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        Ilil();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return -r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r2[r0] = r6;
        r5.f31899ILil[r0] = r7;
        r6 = r5.f31897I1I + 1;
        r5.f31897I1I = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r6 <= r5.f17727IL) goto L11;
     */
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m13921IL(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.ILil(r6)
            int[] r1 = r5.f31898IL1Iii
            int r1 = r1.length
        L7:
            int[] r2 = r5.f31898IL1Iii
            r3 = r2[r0]
            if (r3 != 0) goto L2a
            if (r3 != 0) goto L15
            int[] r4 = r5.f31899ILil
            r4 = r4[r0]
            if (r4 != 0) goto L2a
        L15:
            r2[r0] = r6
            int[] r6 = r5.f31899ILil
            r6[r0] = r7
            int r6 = r5.f31897I1I
            int r6 = r6 + 1
            r5.f31897I1I = r6
            int r0 = r5.f17727IL
            if (r6 <= r0) goto L28
            r5.Ilil()
        L28:
            int r6 = -r7
            return r6
        L2a:
            if (r3 != r6) goto L31
            int[] r6 = r5.f31899ILil
            r6 = r6[r0]
            return r6
        L31:
            int r0 = r0 + 1
            if (r0 != r1) goto L7
            r0 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: p178lLIL.lIiI.m13921IL(int, int):int");
    }

    public String toString() {
        int iM13922lLi1LL = m13922lLi1LL();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        for (int i = 0; i < iM13922lLi1LL; i++) {
            int i2 = this.f31898IL1Iii[i];
            if (i2 != 0 || (i2 == 0 && this.f31899ILil[i] != 0)) {
                stringBuffer.append(i2);
                stringBuffer.append("->");
                stringBuffer.append(this.f31899ILil[i]);
            }
            if (i < iM13922lLi1LL) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }
}
