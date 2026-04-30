package com.google.gson.internal.bind;

import com.google.gson.Lil;
import com.google.gson.LlLI1;
import com.google.gson.iILLL1;
import com.google.gson.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class TreeTypeAdapter extends IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LlLI1 f27410I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final com.google.gson.I1I f27411IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iiLIL.IL1Iii f27412ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final boolean f27413Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil f7698IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public volatile Lil f7699lLi1LL;

    public final class ILil {
        public ILil() {
        }
    }

    public static final class SingleTypeFactory implements LlLI1 {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Class f7700L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final iiLIL.IL1Iii f7701ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final boolean f7702;

        @Override // com.google.gson.LlLI1
        public Lil IL1Iii(com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii) {
            iiLIL.IL1Iii iL1Iii2 = this.f7701ill;
            if (iL1Iii2 != null ? iL1Iii2.equals(iL1Iii) || (this.f7702 && this.f7701ill.getType() == iL1Iii.getRawType()) : this.f7700L11.isAssignableFrom(iL1Iii.getRawType())) {
                return new TreeTypeAdapter(null, null, i1i, iL1Iii, this);
            }
            return null;
        }
    }

    public TreeTypeAdapter(lIiI liii, iILLL1 iilll1, com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii, LlLI1 llLI1, boolean z) {
        this.f7698IL = new ILil();
        this.f27411IL1Iii = i1i;
        this.f27412ILil = iL1Iii;
        this.f27410I1I = llLI1;
        this.f27413Ilil = z;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    private Lil m6934lLi1LL() {
        Lil lil = this.f7699lLi1LL;
        if (lil != null) {
            return lil;
        }
        Lil lilLlLI1 = this.f27411IL1Iii.LlLI1(this.f27410I1I, this.f27412ILil);
        this.f7699lLi1LL = lilLlLI1;
        return lilLlLI1;
    }

    @Override // com.google.gson.Lil
    public Object ILil(p028IILLI.IL1Iii iL1Iii) {
        return m6934lLi1LL().ILil(iL1Iii);
    }

    @Override // com.google.gson.internal.bind.IL
    public Lil Ilil() {
        return m6934lLi1LL();
    }

    @Override // com.google.gson.Lil
    /* JADX INFO: renamed from: I丨L */
    public void mo4432IL(p028IILLI.ILil iLil, Object obj) {
        m6934lLi1LL().mo4432IL(iLil, obj);
    }

    public TreeTypeAdapter(lIiI liii, iILLL1 iilll1, com.google.gson.I1I i1i, iiLIL.IL1Iii iL1Iii, LlLI1 llLI1) {
        this(liii, iilll1, i1i, iL1Iii, llLI1, true);
    }
}
