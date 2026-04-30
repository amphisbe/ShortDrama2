package L1IIlli;

import p259llii.AbstractC3814LLlI1;
import p259llii.iILLL1;

/* JADX INFO: renamed from: L1IIlli.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class llL1ii extends p259llii.I1I {

    /* JADX INFO: renamed from: LIlIlIL, reason: collision with root package name */
    public char[][] f22154LIlIlIL;

    /* JADX INFO: renamed from: l1L, reason: collision with root package name */
    public int f22155l1L;

    @Override // p259llii.I1I
    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean mo1633LlIl(int i) {
        this.f22155l1L = -1;
        boolean zMo1633LlIl = super.mo1633LlIl(i);
        int i2 = this.f22155l1L;
        if (i2 <= -1) {
            this.f22154LIlIlIL = p046LIIi.ILil.f22452ILil;
            return zMo1633LlIl;
        }
        char[][] cArr = this.f22154LIlIlIL;
        char[][] cArr2 = new char[i2 + 1][];
        this.f22154LIlIlIL = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, i2 + 1);
        return zMo1633LlIl;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    @Override // p259llii.I1I
    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1632ILLIi() {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: L1IIlli.llL1ii.mo1632ILLIi():void");
    }

    @Override // p259llii.IL1Iii
    public boolean Lil(boolean z) {
        char c;
        int i = this.f19973Li1IL1 + 1;
        if (!super.Lil(z) || this.f19995ili > i) {
            return false;
        }
        if (this.f19983iLI == 11) {
            char[][] cArr = this.f22154LIlIlIL;
            int length = cArr.length;
            int i2 = this.f22155l1L + 1;
            this.f22155l1L = i2;
            if (i2 >= length) {
                int i3 = length + 5;
                char[][] cArr2 = new char[i3][];
                this.f22154LIlIlIL = cArr2;
                System.arraycopy(cArr, 0, cArr2, 0, length);
                length = i3;
            }
            char[][] cArr3 = this.f22154LIlIlIL;
            int i4 = this.f22155l1L;
            char[][] cArr4 = this.f33752lIlIl;
            int i5 = this.f33743LIiiILi;
            this.f33743LIiiILi = i5 - 1;
            cArr3[i4] = cArr4[i5];
            ILil();
            while (this.f19995ili < i && m16537() == 22 && (((c = this.f19980i1I1I1l.f20077IiL) == ' ' || AbstractC3814LLlI1.m169431(c)) && this.f19995ili <= this.f19973Li1IL1 + 1)) {
                int i6 = this.f22155l1L + 1;
                this.f22155l1L = i6;
                if (i6 >= length) {
                    char[][] cArr5 = this.f22154LIlIlIL;
                    int i7 = length + 5;
                    char[][] cArr6 = new char[i7][];
                    this.f22154LIlIlIL = cArr6;
                    System.arraycopy(cArr5, 0, cArr6, 0, length);
                    length = i7;
                }
                this.f22154LIlIlIL[this.f22155l1L] = this.f19980i1I1I1l.mo16584lIiI();
                ILil();
            }
            this.f19995ili = i;
            this.f19980i1I1I1l.f20104il = i;
            ILil();
        }
        return true;
    }

    public llL1ii(iILLL1 iilll1) {
        super(iilll1);
        this.f22155l1L = -1;
        this.f22154LIlIlIL = p046LIIi.ILil.f22452ILil;
        this.f33750lI11lLL = 528;
    }
}
