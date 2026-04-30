package org.greenrobot.eclipse.jdt.internal.core;

import iiiL.IiL;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.internal.compiler.env.l;
import org.greenrobot.eclipse.jdt.internal.compiler.env.lIiI;

/* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.core.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class lLi1LL extends IiL implements ILil {

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public lIiI f18797ili11;

    @Override // iiiL.IiL, iiiL.AbstractC3379li11, org.greenrobot.eclipse.jdt.core.LL1IL
    public boolean LiL1() {
        return true;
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

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1, org.greenrobot.eclipse.jdt.core.InterfaceC3729ill
    public org.greenrobot.eclipse.jdt.core.I11L[] getChildren() {
        return LlLI1.f18735iI1iI;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.ILil
    /* JADX INFO: renamed from: ll丨L1ii */
    public l mo10329llL1ii() {
        if (this.f18797ili11 == null) {
            this.f18797ili11 = ((lL) this.f18739ill).i1iL1();
        }
        return this.f18797ili11;
    }

    public lLi1LL(LlLI1 llLI1, lIiI liii) {
        super(llLI1, String.valueOf(liii.name()));
        this.f18797ili11 = liii;
    }

    @Override // iiiL.AbstractC3380i, org.greenrobot.eclipse.jdt.core.lLi1LL
    public iILLL1[] getAnnotations() {
        lIiI liii = (lIiI) mo10329llL1ii();
        return m10360L(liii.getAnnotations(), liii.ILil() & (-70368744177665L));
    }
}
