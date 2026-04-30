package p075L11I;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C1750LLlI1;
import com.airbnb.lottie.L1l;
import iIi1.AbstractC3359il;
import iIlLiL.I1I;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p014ILl.IiL;
import p070Ll1.IL;
import p247il.IL1Iii;

/* JADX INFO: renamed from: L丨1丨1丨I.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class llL1ii implements lLi1LL, InterfaceC1305ILl, ILL, IL1Iii.ILil, Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final C1750LLlI1 f23424I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Matrix f23425IL1Iii = new Matrix();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Path f23426ILil = new Path();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f23427Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final com.airbnb.lottie.model.layer.IL1Iii f2344IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final IL1Iii f2345IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final p247il.llL1ii f2346L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final IL1Iii f2347iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f2348lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public IL f2349il;

    @Override // p075L11I.lLi1LL
    public void I1I(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = ((Float) this.f2347iILLL1.mo16391IiL()).floatValue();
        float fFloatValue2 = ((Float) this.f2345IiL.mo16391IiL()).floatValue();
        float fFloatValue3 = ((Float) this.f2346L11I.m16414L11I().mo16391IiL()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) this.f2346L11I.Ilil().mo16391IiL()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.f23425IL1Iii.set(matrix);
            float f = i2;
            this.f23425IL1Iii.preConcat(this.f2346L11I.m16415iILLL1(f + fFloatValue2));
            this.f2349il.I1I(canvas, this.f23425IL1Iii, (int) (i * AbstractC3359il.m10141L11I(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // p075L11I.lLi1LL
    public void IL1Iii(RectF rectF, Matrix matrix, boolean z) {
        this.f2349il.IL1Iii(rectF, matrix, z);
    }

    @Override // p075L11I.ILL
    public void ILil(ListIterator listIterator) {
        if (this.f2349il != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((I1I) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f2349il = new IL(this.f23424I1I, this.f2344IL, "Repeater", this.f2348lLi1LL, arrayList, null);
    }

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
        this.f2349il.Ilil(list, list2);
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f23424I1I.invalidateSelf();
    }

    @Override // p075L11I.I1I
    public String getName() {
        return this.f23427Ilil;
    }

    @Override // p075L11I.InterfaceC1305ILl
    public Path getPath() {
        Path path = this.f2349il.getPath();
        this.f23426ILil.reset();
        float fFloatValue = ((Float) this.f2347iILLL1.mo16391IiL()).floatValue();
        float fFloatValue2 = ((Float) this.f2345IiL.mo16391IiL()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.f23425IL1Iii.set(this.f2346L11I.m16415iILLL1(i + fFloatValue2));
            this.f23426ILil.addPath(path, this.f23425IL1Iii);
        }
        return this.f23426ILil;
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2379lLi1LL(Object obj, I1I i1i) {
        if (this.f2346L11I.I1I(obj, i1i)) {
            return;
        }
        if (obj == L1l.f24571I11li1) {
            this.f2347iILLL1.m16389ILl(i1i);
        } else if (obj == L1l.f3606lL) {
            this.f2345IiL.m16389ILl(i1i);
        }
    }

    public llL1ii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, IiL iiL) {
        this.f23424I1I = c1750LLlI1;
        this.f2344IL = iL1Iii;
        this.f23427Ilil = iiL.I1I();
        this.f2348lLi1LL = iiL.m347lLi1LL();
        IL1Iii IL1Iii2 = iiL.ILil().IL1Iii();
        this.f2347iILLL1 = IL1Iii2;
        iL1Iii.m3713L11I(IL1Iii2);
        IL1Iii2.IL1Iii(this);
        IL1Iii IL1Iii3 = iiL.m346IL().IL1Iii();
        this.f2345IiL = IL1Iii3;
        iL1Iii.m3713L11I(IL1Iii3);
        IL1Iii3.IL1Iii(this);
        p247il.llL1ii lll1iiILil = iiL.Ilil().ILil();
        this.f2346L11I = lll1iiILil;
        lll1iiILil.IL1Iii(iL1Iii);
        lll1iiILil.ILil(this);
    }

    @Override // p070Ll1.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public void mo2719iILLL1(IL il2, int i, List list, IL il3) {
        AbstractC3359il.ILL(il2, i, list, il3, this);
    }
}
