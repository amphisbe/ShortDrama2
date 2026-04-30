package p229Lilil;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.robinhood.ticker.I1I;
import com.robinhood.ticker.IL1Iii;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public IL1Iii[] f33427I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayList f33428IL1Iii = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final I1I f33429ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Set f19691IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15809IiL(String... strArr) {
        this.f33427I1I = new IL1Iii[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this.f33427I1I[i] = new IL1Iii(strArr[i]);
        }
        this.f19691IL = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            this.f19691IL.addAll(this.f33427I1I[i2].m8925IL());
        }
        Iterator it = this.f33428IL1Iii.iterator();
        while (it.hasNext()) {
            ((com.robinhood.ticker.ILil) it.next()).m8931il(this.f33427I1I);
        }
    }

    public char[] I1I() {
        int size = this.f33428IL1Iii.size();
        char[] cArr = new char[size];
        for (int i = 0; i < size; i++) {
            cArr[i] = ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).m8926IL();
        }
        return cArr;
    }

    public void IL1Iii(Canvas canvas, Paint paint) {
        int size = this.f33428IL1Iii.size();
        for (int i = 0; i < size; i++) {
            com.robinhood.ticker.ILil iLil = (com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i);
            iLil.ILil(canvas, paint);
            canvas.translate(iLil.Ilil(), 0.0f);
        }
    }

    public IL1Iii[] ILil() {
        return this.f33427I1I;
    }

    public float Ilil() {
        int size = this.f33428IL1Iii.size();
        float fM8930lLi1LL = 0.0f;
        for (int i = 0; i < size; i++) {
            fM8930lLi1LL += ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).m8930lLi1LL();
        }
        return fM8930lLi1LL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float m15808IL() {
        int size = this.f33428IL1Iii.size();
        float fIlil = 0.0f;
        for (int i = 0; i < size; i++) {
            fIlil += ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).Ilil();
        }
        return fIlil;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15810L11I(char[] cArr) {
        if (this.f33427I1I == null) {
            throw new IllegalStateException("Need to call #setCharacterLists first.");
        }
        int i = 0;
        while (i < this.f33428IL1Iii.size()) {
            if (((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).Ilil() > 0.0f) {
                i++;
            } else {
                this.f33428IL1Iii.remove(i);
            }
        }
        int[] iArrILil = IL1Iii.ILil(I1I(), cArr, this.f19691IL);
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < iArrILil.length; i4++) {
            int i5 = iArrILil[i4];
            if (i5 == 0) {
                ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i2)).ILL(cArr[i3]);
                i2++;
                i3++;
            } else if (i5 == 1) {
                this.f33428IL1Iii.add(i2, new com.robinhood.ticker.ILil(this.f33427I1I, this.f33429ILil));
                ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i2)).ILL(cArr[i3]);
                i2++;
                i3++;
            } else {
                if (i5 != 2) {
                    throw new IllegalArgumentException("Unknown action: " + iArrILil[i4]);
                }
                ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i2)).ILL((char) 0);
                i2++;
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15811iILLL1(float f) {
        int size = this.f33428IL1Iii.size();
        for (int i = 0; i < size; i++) {
            ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).m8927IiL(f);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15812lLi1LL() {
        int size = this.f33428IL1Iii.size();
        for (int i = 0; i < size; i++) {
            ((com.robinhood.ticker.ILil) this.f33428IL1Iii.get(i)).m8929iILLL1();
        }
    }

    public ILil(I1I i1i) {
        this.f33429ILil = i1i;
    }
}
