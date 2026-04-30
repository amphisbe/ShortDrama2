package org.greenrobot.eclipse.jdt.internal.compiler.env;

import org.greenrobot.eclipse.jdt.internal.compiler.env.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract /* synthetic */ class I11L {

    public final class IL1Iii implements l {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f18326ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public boolean f18327;

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        /* JADX INFO: renamed from: 丨丨丨丨 */
        public boolean mo2635() {
            return true;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        public l.I1I[] I11L() {
            return l.f18337L1l;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        public l.ILil[] IL1Iii() {
            return l.f18336IIi;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public l.ILil[] mo2631L11I() {
            return l.f32392llI;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        /* JADX INFO: renamed from: iI1i丨I */
        public char[][] mo2632iI1iI() {
            return l.f18338l1IIi1;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        /* JADX INFO: renamed from: iiIIi丨11 */
        public boolean mo2633iiIIi11() {
            return this.f18327;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        public l.IL1Iii[] llliI() {
            return l.f18340;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.l
        public char[] name() {
            return this.f18326ill;
        }

        public IL1Iii(char[] cArr, boolean z) {
            this.f18326ill = cArr;
            this.f18327 = z;
        }
    }

    static {
        l.IL1Iii[] iL1IiiArr = l.f18340;
    }

    public static boolean IL1Iii(l lVar) {
        return false;
    }

    public static boolean ILil(l lVar) {
        return false;
    }

    public static l I1I(char[] cArr, boolean z) {
        return new IL1Iii(cArr, z);
    }
}
