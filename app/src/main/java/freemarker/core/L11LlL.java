package freemarker.core;

import java.io.Writer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class L11LlL extends lIiILl1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final i1IlIiLI f29533I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f29534IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final i1IlIiLI f29535ILil;

    public L11LlL(i1IlIiLI i1iliili, i1IlIiLI i1iliili2) {
        this(null, i1iliili, i1iliili2);
    }

    public L11LlL(String str, i1IlIiLI i1iliili, i1IlIiLI i1iliili2) {
        String str2;
        if (str != null) {
            str2 = null;
        } else {
            str2 = i1iliili.ILil() + "{" + i1iliili2.ILil() + "}";
        }
        this.f29534IL1Iii = str2;
        this.f29535ILil = i1iliili;
        this.f29533I1I = i1iliili2;
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.AbstractC3304lIliI
    public boolean I1I() {
        return this.f29535ILil.I1I();
    }

    @Override // freemarker.core.AbstractC3304lIliI
    public String IL1Iii() {
        return this.f29535ILil.IL1Iii();
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public boolean ILL() {
        return this.f29535ILil.ILL();
    }

    @Override // freemarker.core.AbstractC3304lIliI
    public String ILil() {
        return this.f29534IL1Iii;
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public void Lil(String str, Writer writer) {
        this.f29535ILil.Lil(this.f29533I1I.mo9509lLi1LL(str), writer);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo9508lIiI(String str) {
        return this.f29535ILil.mo9508lIiI(str);
    }

    @Override // freemarker.core.lIiILl1
    /* JADX INFO: renamed from: llliI, reason: merged with bridge method [inline-methods] */
    public C3320LlI1 mo9510lL(String str, String str2) {
        return new C3320LlI1(str, str2, this);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo9509lLi1LL(String str) {
        return this.f29535ILil.mo9509lLi1LL(this.f29533I1I.mo9509lLi1LL(str));
    }
}
