package iiiL;

import iI1Lll.L11I;
import java.util.HashMap;
import org.greenrobot.eclipse.jdt.core.JavaModelException;
import org.greenrobot.eclipse.jdt.core.L11;
import org.greenrobot.eclipse.jdt.core.LlIl;
import org.greenrobot.eclipse.jdt.core.iILLL1;
import org.greenrobot.eclipse.jdt.core.l1IIi1;
import org.greenrobot.eclipse.jdt.internal.core.JavaModelManager;
import org.greenrobot.eclipse.jdt.internal.core.llL1ii;
import p165lil.InterfaceC1101;

/* JADX INFO: renamed from: iiiL.丨i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3380i extends org.greenrobot.eclipse.jdt.internal.core.LlLI1 implements LlIl {

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public int f30281iIilII1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public org.greenrobot.eclipse.jdt.core.LlLI1 m10495lIiI() {
        return (org.greenrobot.eclipse.jdt.core.LlLI1) llliI(5);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨ILI */
    public Object mo10355ILI() {
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public boolean equals(Object obj) {
        return (obj instanceof AbstractC3380i) && this.f30281iIilII1 == ((AbstractC3380i) obj).f30281iIilII1 && super.equals(obj);
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public L11I lI11lLL() {
        this.f18739ill.lI11lLL();
        return null;
    }

    public AbstractC3380i(org.greenrobot.eclipse.jdt.internal.core.LlLI1 llLI1) {
        super(llLI1);
        this.f30281iIilII1 = 1;
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    public void IIi1II(StringBuffer stringBuffer) {
        super.IIi1II(stringBuffer);
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append('!');
            stringBuffer.append(this.f30281iIilII1);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: IL11L丨, reason: contains not printable characters */
    public l1IIi1 mo10493IL11L() {
        for (org.greenrobot.eclipse.jdt.core.I11L parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof l1IIi1) {
                return (l1IIi1) parent;
            }
        }
        return null;
    }

    @Override // org.greenrobot.eclipse.jdt.core.LlIl
    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public L11 mo10494IIi() {
        return ((L1li1) m15092IIiI()).ill1LI1l();
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public L11I LIlLi() throws JavaModelException {
        if (exists()) {
            getParent().LIlLi();
            return null;
        }
        throw m15100IL1iLI();
    }

    public iILLL1[] getAnnotations() {
        return ((ILil) m15092IIiI()).f15549IIiI;
    }

    @Override // org.greenrobot.eclipse.jdt.core.I11L
    public InterfaceC1101 getPath() {
        return getParent().getPath();
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: iI1L1丨Ll */
    public void mo10454iI1L1Ll(Object obj, HashMap map, p165lil.llI lli2) {
        iIl1il iil1il = (iIl1il) mo10493IL11L();
        if (iil1il != null && ((llL1ii) JavaModelManager.m15021().m15029IIi(iil1il)) == null) {
            iil1il.mo10454iI1L1Ll(iil1il.mo10355ILI(), map, lli2);
        }
    }

    @Override // org.greenrobot.eclipse.jdt.internal.core.LlLI1
    /* JADX INFO: renamed from: 丨丨l丨1L */
    public void mo10473l1L(StringBuffer stringBuffer) {
        super.mo10473l1L(stringBuffer);
        if (this.f30281iIilII1 > 1) {
            stringBuffer.append("#");
            stringBuffer.append(this.f30281iIilII1);
        }
    }
}
