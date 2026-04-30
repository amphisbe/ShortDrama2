package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.lL1丨lLI, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class lL1lLI extends lIiILl1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lL1lLI f29659IL1Iii = new lL1lLI();

    @Override // freemarker.core.AbstractC3304lIliI
    public String IL1Iii() {
        return "application/xml";
    }

    @Override // freemarker.core.AbstractC3304lIliI
    public String ILil() {
        return "XML";
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo9508lIiI(String str) {
        return str.equals("xml");
    }

    @Override // freemarker.core.lIiILl1
    /* JADX INFO: renamed from: llliI, reason: merged with bridge method [inline-methods] */
    public II1l mo9510lL(String str, String str2) {
        return new II1l(str, str2);
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public void Lil(String str, Writer writer) throws IOException {
        IIi.m13047lIiI(str, writer);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo9509lLi1LL(String str) {
        return IIi.m13036Ll1(str);
    }
}
