package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.I丨lL, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3250IlL extends lIiILl1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3250IlL f29531IL1Iii = new C3250IlL();

    @Override // freemarker.core.AbstractC3304lIliI
    public String IL1Iii() {
        return "application/rtf";
    }

    @Override // freemarker.core.AbstractC3304lIliI
    public String ILil() {
        return "RTF";
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean mo9508lIiI(String str) {
        return str.equals("rtf");
    }

    @Override // freemarker.core.lIiILl1
    /* JADX INFO: renamed from: llliI, reason: merged with bridge method [inline-methods] */
    public LLllil mo9510lL(String str, String str2) {
        return new LLllil(str, str2);
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public void Lil(String str, Writer writer) throws IOException {
        IIi.m13051lLi1LL(str, writer);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo9509lLi1LL(String str) {
        return IIi.Ilil(str);
    }
}
