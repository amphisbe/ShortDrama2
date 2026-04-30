package p075L11I;

import android.graphics.PointF;
import com.airbnb.lottie.C1750LLlI1;
import java.util.ArrayList;
import java.util.List;
import p014ILl.C1166il;
import p014ILl.L11I;
import p247il.IL1Iii;

/* JADX INFO: renamed from: L丨1丨1丨I.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lIlii implements iIlLiL, IL1Iii.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f23421I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1750LLlI1 f23422IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f23423ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public C1166il f2343IL;

    @Override // p075L11I.I1I
    public void Ilil(List list, List list2) {
    }

    public static int ILil(int i, int i2) {
        int i3 = i / i2;
        return ((i ^ i2) >= 0 || i2 * i3 == i) ? i3 : i3 - 1;
    }

    @Override // 丨il.IL1Iii.ILil
    /* JADX INFO: renamed from: I丨L */
    public void mo2393IL() {
        this.f23422IL1Iii.invalidateSelf();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public IL1Iii m2769iILLL1() {
        return this.f23421I1I;
    }

    public lIlii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii, L11I l11i) {
        this.f23422IL1Iii = c1750LLlI1;
        this.f23423ILil = l11i.I1I();
        IL1Iii IL1Iii2 = l11i.ILil().IL1Iii();
        this.f23421I1I = IL1Iii2;
        iL1Iii.m3713L11I(IL1Iii2);
        IL1Iii2.IL1Iii(this);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m2767lLi1LL(int i, int i2) {
        return i - (ILil(i, i2) * i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // p075L11I.iIlLiL
    /* JADX INFO: renamed from: I丨iL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p014ILl.C1166il mo2764IiL(p014ILl.C1166il r19) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p075L11I.lIlii.mo2764IiL(IL丨丨l.丨il):IL丨丨l.丨il");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final C1166il m2768L11I(C1166il c1166il) {
        PointF pointFI1I;
        PointF pointFILil;
        boolean z;
        List listIL1Iii = c1166il.IL1Iii();
        boolean zM357IL = c1166il.m357IL();
        int i = 0;
        for (int size = listIL1Iii.size() - 1; size >= 0; size--) {
            p070Ll1.IL1Iii iL1Iii = (p070Ll1.IL1Iii) listIL1Iii.get(size);
            p070Ll1.IL1Iii iL1Iii2 = (p070Ll1.IL1Iii) listIL1Iii.get(m2767lLi1LL(size - 1, listIL1Iii.size()));
            if (size == 0 && !zM357IL) {
                pointFI1I = c1166il.ILil();
            } else {
                pointFI1I = iL1Iii2.I1I();
            }
            if (size == 0 && !zM357IL) {
                pointFILil = pointFI1I;
            } else {
                pointFILil = iL1Iii2.ILil();
            }
            PointF pointFIL1Iii = iL1Iii.IL1Iii();
            if (!c1166il.m357IL() && size == 0 && size == listIL1Iii.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            if (pointFILil.equals(pointFI1I) && pointFIL1Iii.equals(pointFI1I) && !z) {
                i += 2;
            } else {
                i++;
            }
        }
        C1166il c1166il2 = this.f2343IL;
        if (c1166il2 == null || c1166il2.IL1Iii().size() != i) {
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(new p070Ll1.IL1Iii());
            }
            this.f2343IL = new C1166il(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f2343IL.Ilil(zM357IL);
        return this.f2343IL;
    }
}
