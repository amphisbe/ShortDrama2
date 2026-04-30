package p243iILLl;

import p143l1IIi1.lL;
import p243iILLl.L11I;
import p266.ILil;

/* JADX INFO: renamed from: 丨iI丨丨LLl.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IiL extends p048LIl.IiL implements L11I {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public L11I.IL1Iii f33564Ilil;

    @Override // p243iILLl.L11I
    public void IL1Iii(int i) {
        if (i >= 40) {
            ILil();
        } else if (i >= 20 || i == 15) {
            m2059lIiI(m2055IiL() / 2);
        }
    }

    @Override // p048LIl.IiL
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int mo2057L11I(lL lLVar) {
        return lLVar == null ? super.mo2057L11I(null) : lLVar.getSize();
    }

    @Override // p243iILLl.L11I
    public void Ilil(L11I.IL1Iii iL1Iii) {
        this.f33564Ilil = iL1Iii;
    }

    @Override // p048LIl.IiL
    /* JADX INFO: renamed from: Lil, reason: merged with bridge method [inline-methods] */
    public void mo2061il(ILil iLil, lL lLVar) {
        L11I.IL1Iii iL1Iii = this.f33564Ilil;
        if (iL1Iii == null || lLVar == null) {
            return;
        }
        iL1Iii.ILil(lLVar);
    }

    public IiL(long j) {
        super(j);
    }

    @Override // p243iILLl.L11I
    public /* bridge */ /* synthetic */ lL I1I(ILil iLil, lL lLVar) {
        return (lL) super.ILL(iLil, lLVar);
    }

    @Override // p243iILLl.L11I
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ lL mo16371IL(ILil iLil) {
        return (lL) super.m2056Ll1(iLil);
    }
}
