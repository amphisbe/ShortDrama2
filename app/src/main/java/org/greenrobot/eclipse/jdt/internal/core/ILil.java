package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.lIIiIlL;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface ILil extends org.greenrobot.eclipse.jdt.core.llI {

    public static class IL1Iii extends lIIiIlL implements ILil {

        /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
        public boolean f18657ili11;

        @Override // org.greenrobot.eclipse.jdt.internal.core.ILil
        /* JADX INFO: renamed from: ll丨L1ii */
        public /* synthetic */ l mo10329llL1ii() {
            return iiiL.IL1Iii.ILil(this);
        }

        @Override // org.greenrobot.eclipse.jdt.core.I11L
        /* JADX INFO: renamed from: 丨1丨iIl */
        public /* synthetic */ int mo103301iIl() {
            return iiiL.IL1Iii.IL1Iii(this);
        }

        @Override // iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.internal.core.LlLI1
        /* JADX INFO: renamed from: 丨i */
        public char mo10331i() {
            return '`';
        }

        /* JADX INFO: renamed from: Il丨iLL1i, reason: contains not printable characters */
        public boolean m14995IliLL1i() {
            return this.f18657ili11;
        }

        @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.InterfaceC3729ill
        public org.greenrobot.eclipse.jdt.core.I11L[] getChildren() {
            return LlLI1.f18735iI1iI;
        }

        public IL1Iii(LlLI1 llLI1, String str, boolean z) {
            super(llLI1, str);
            this.f18657ili11 = z;
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    Object m14994IIiI() throws JavaModelException;

    /* JADX INFO: renamed from: ll丨L1ii */
    l mo10329llL1ii() throws JavaModelException;
}
