package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C1750LLlI1;
import p014ILl.I1I;
import p075L11I.lL;
import p152lIiI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ShapeTrimPath implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iILLL1 f24636I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f24637IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Type f24638ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final iILLL1 f24639Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iILLL1 f3654IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean f3655lLi1LL;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public String I1I() {
        return this.f24637IL1Iii;
    }

    @Override // p014ILl.I1I
    public p075L11I.I1I IL1Iii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii) {
        return new lL(iL1Iii, this);
    }

    public iILLL1 ILil() {
        return this.f3654IL;
    }

    public iILLL1 Ilil() {
        return this.f24636I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iILLL1 m3704IL() {
        return this.f24639Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m3705iILLL1() {
        return this.f3655lLi1LL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Type m3706lLi1LL() {
        return this.f24638ILil;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f24636I1I + ", end: " + this.f3654IL + ", offset: " + this.f24639Ilil + "}";
    }

    public ShapeTrimPath(String str, Type type, iILLL1 iilll1, iILLL1 iilll12, iILLL1 iilll13, boolean z) {
        this.f24637IL1Iii = str;
        this.f24638ILil = type;
        this.f24636I1I = iilll1;
        this.f3654IL = iilll12;
        this.f24639Ilil = iilll13;
        this.f3655lLi1LL = z;
    }
}
