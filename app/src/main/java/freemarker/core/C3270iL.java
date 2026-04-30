package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.iL丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class C3270iL extends lL1lLI {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final C3270iL f29585ILil = new C3270iL();

    @Override // freemarker.core.lL1lLI, freemarker.core.AbstractC3304lIliI
    public String IL1Iii() {
        return "application/xhtml+xml";
    }

    @Override // freemarker.core.lL1lLI, freemarker.core.AbstractC3304lIliI
    public String ILil() {
        return "XHTML";
    }

    @Override // freemarker.core.lL1lLI, freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo9508lIiI(String str) {
        return str.equals("html") || str.equals("xml") || str.equals("xhtml");
    }

    @Override // freemarker.core.lL1lLI, freemarker.core.lIiILl1
    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C3308II mo9510lL(String str, String str2) {
        return new C3308II(str, str2);
    }

    @Override // freemarker.core.lL1lLI, freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public void Lil(String str, Writer writer) throws IOException {
        IIi.ILL(str, writer);
    }

    @Override // freemarker.core.lL1lLI, freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo9509lLi1LL(String str) {
        return IIi.m13055il(str);
    }
}
