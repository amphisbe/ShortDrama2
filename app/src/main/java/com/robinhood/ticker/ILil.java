package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.robinhood.ticker.IL1Iii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii[] f29131IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f29132ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f29133ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public float f13882ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public char[] f29134Ilil;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int f13884IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public float f29135Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public float f29136LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public float f13885Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float f13886L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f13887iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public float f13888lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f13889llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f13890lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public float f13891il;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public char f29130I1I = 0;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char f13883IL = 0;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m8928L11I() {
        this.f29134Ilil = null;
        int i = 0;
        while (true) {
            IL1Iii[] iL1IiiArr = this.f29131IL1Iii;
            if (i >= iL1IiiArr.length) {
                break;
            }
            IL1Iii.ILil iLilIL1Iii = iL1IiiArr[i].IL1Iii(this.f29130I1I, this.f13883IL, this.f29133ILil.m8923IL());
            if (iLilIL1Iii != null) {
                this.f29134Ilil = this.f29131IL1Iii[i].ILil();
                this.f13890lLi1LL = iLilIL1Iii.f29128IL1Iii;
                this.f13887iILLL1 = iLilIL1Iii.f29129ILil;
            }
            i++;
        }
        if (this.f29134Ilil == null) {
            char c = this.f29130I1I;
            char c2 = this.f13883IL;
            if (c == c2) {
                this.f29134Ilil = new char[]{c};
                this.f13887iILLL1 = 0;
                this.f13890lLi1LL = 0;
            } else {
                this.f29134Ilil = new char[]{c, c2};
                this.f13890lLi1LL = 0;
                this.f13887iILLL1 = 1;
            }
        }
    }

    public final boolean I1I(Canvas canvas, Paint paint, char[] cArr, int i, float f) {
        if (i < 0 || i >= cArr.length) {
            return false;
        }
        canvas.drawText(cArr, i, 1, 0.0f, f, paint);
        return true;
    }

    public final void IL1Iii() {
        float fI1I = this.f29133ILil.I1I(this.f13883IL);
        float f = this.f13885Ll1;
        float f2 = this.f13888lIiI;
        if (f != f2 || f2 == fI1I) {
            return;
        }
        this.f13888lIiI = fI1I;
        this.f13885Ll1 = fI1I;
        this.f13882ILl = fI1I;
    }

    public void ILL(char c) {
        this.f13883IL = c;
        this.f29132ILL = this.f13885Ll1;
        float fI1I = this.f29133ILil.I1I(c);
        this.f13888lIiI = fI1I;
        this.f13882ILl = Math.max(this.f29132ILL, fI1I);
        m8928L11I();
        this.f13889llL1ii = this.f13887iILLL1 >= this.f13890lLi1LL ? 1 : -1;
        this.f29136LlLI1 = this.f29135Lil;
        this.f29135Lil = 0.0f;
    }

    public void ILil(Canvas canvas, Paint paint) {
        if (I1I(canvas, paint, this.f29134Ilil, this.f13884IiL, this.f13886L11I)) {
            int i = this.f13884IiL;
            if (i >= 0) {
                this.f29130I1I = this.f29134Ilil[i];
            }
            this.f29135Lil = this.f13886L11I;
        }
        I1I(canvas, paint, this.f29134Ilil, this.f13884IiL + 1, this.f13886L11I - this.f13891il);
        I1I(canvas, paint, this.f29134Ilil, this.f13884IiL - 1, this.f13886L11I + this.f13891il);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public char m8926IL() {
        return this.f29130I1I;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8927IiL(float f) {
        if (f == 1.0f) {
            this.f29130I1I = this.f13883IL;
            this.f29135Lil = 0.0f;
            this.f29136LlLI1 = 0.0f;
        }
        float fILil = this.f29133ILil.ILil();
        float fAbs = ((Math.abs(this.f13887iILLL1 - this.f13890lLi1LL) * fILil) * f) / fILil;
        int i = (int) fAbs;
        float f2 = this.f29136LlLI1 * (1.0f - f);
        int i2 = this.f13889llL1ii;
        this.f13886L11I = ((fAbs - i) * fILil * i2) + f2;
        this.f13884IiL = this.f13890lLi1LL + (i * i2);
        this.f13891il = fILil;
        float f3 = this.f29132ILL;
        this.f13885Ll1 = f3 + ((this.f13888lIiI - f3) * f);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m8931il(IL1Iii[] iL1IiiArr) {
        this.f29131IL1Iii = iL1IiiArr;
    }

    public ILil(IL1Iii[] iL1IiiArr, I1I i1i) {
        this.f29131IL1Iii = iL1IiiArr;
        this.f29133ILil = i1i;
    }

    public float Ilil() {
        IL1Iii();
        return this.f13885Ll1;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8929iILLL1() {
        IL1Iii();
        this.f13882ILl = this.f13885Ll1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float m8930lLi1LL() {
        IL1Iii();
        return this.f13882ILl;
    }
}
