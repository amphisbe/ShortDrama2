package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C1750LLlI1;
import p014ILl.I1I;
import p075L11I.Lil;
import p152lIiI.iILLL1;
import p152lIiI.lIlii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class PolystarShape implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iILLL1 f24625I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f24626IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final boolean f24627ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Type f24628ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final iILLL1 f24629Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lIlii f3642IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final iILLL1 f3643IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final iILLL1 f3644L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final iILLL1 f3645iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLL1 f3646lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f3647il;

    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i) {
            this.value = i;
        }

        public static Type forValue(int i) {
            for (Type type : values()) {
                if (type.value == i) {
                    return type;
                }
            }
            return null;
        }
    }

    public iILLL1 I1I() {
        return this.f3643IiL;
    }

    @Override // p014ILl.I1I
    public p075L11I.I1I IL1Iii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii) {
        return new Lil(c1750LLlI1, iL1Iii, this);
    }

    public boolean ILL() {
        return this.f3647il;
    }

    public iILLL1 ILil() {
        return this.f3646lLi1LL;
    }

    public iILLL1 Ilil() {
        return this.f3645iILLL1;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m3691IL() {
        return this.f24626IL1Iii;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lIlii m3692IiL() {
        return this.f3642IL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m3693Ll1() {
        return this.f24627ILL;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public iILLL1 m3694L11I() {
        return this.f24629Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public iILLL1 m3695iILLL1() {
        return this.f24625I1I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public iILLL1 m3696lLi1LL() {
        return this.f3644L11I;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Type m3697il() {
        return this.f24628ILil;
    }

    public PolystarShape(String str, Type type, iILLL1 iilll1, lIlii lilii, iILLL1 iilll12, iILLL1 iilll13, iILLL1 iilll14, iILLL1 iilll15, iILLL1 iilll16, boolean z, boolean z2) {
        this.f24626IL1Iii = str;
        this.f24628ILil = type;
        this.f24625I1I = iilll1;
        this.f3642IL = lilii;
        this.f24629Ilil = iilll12;
        this.f3646lLi1LL = iilll13;
        this.f3645iILLL1 = iilll14;
        this.f3643IiL = iilll15;
        this.f3644L11I = iilll16;
        this.f3647il = z;
        this.f24627ILL = z2;
    }
}
