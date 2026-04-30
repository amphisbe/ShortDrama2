package iIi1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p014ILl.C1166il;
import p070Ll1.IL;
import p075L11I.Ll1;

/* JADX INFO: renamed from: iIi1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class AbstractC3359il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final PointF f29986IL1Iii = new PointF();

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static float m10141L11I(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m10143lLi1LL(float f, float f2) {
        return m10142iILLL1((int) f, (int) f2);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m10144il(int i, int i2, float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF IL1Iii(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int Ilil(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10139IL(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int I1I(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static void ILL(IL il2, int i, List list, IL il3, Ll1 ll1) {
        if (il2.I1I(ll1.getName(), i)) {
            list.add(il3.IL1Iii(ll1.getName()).m2716L11I(ll1));
        }
    }

    public static float ILil(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m10140IiL(C1166il c1166il, Path path) {
        Path path2;
        path.reset();
        PointF pointFILil = c1166il.ILil();
        path.moveTo(pointFILil.x, pointFILil.y);
        f29986IL1Iii.set(pointFILil.x, pointFILil.y);
        int i = 0;
        while (i < c1166il.IL1Iii().size()) {
            p070Ll1.IL1Iii iL1Iii = (p070Ll1.IL1Iii) c1166il.IL1Iii().get(i);
            PointF pointFIL1Iii = iL1Iii.IL1Iii();
            PointF pointFILil2 = iL1Iii.ILil();
            PointF pointFI1I = iL1Iii.I1I();
            PointF pointF = f29986IL1Iii;
            if (pointFIL1Iii.equals(pointF) && pointFILil2.equals(pointFI1I)) {
                path.lineTo(pointFI1I.x, pointFI1I.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFIL1Iii.x, pointFIL1Iii.y, pointFILil2.x, pointFILil2.y, pointFI1I.x, pointFI1I.y);
            }
            pointF.set(pointFI1I.x, pointFI1I.y);
            i++;
            path = path2;
        }
        Path path3 = path;
        if (c1166il.m357IL()) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m10142iILLL1(int i, int i2) {
        return i - (i2 * Ilil(i, i2));
    }
}
