package freemarker.core;

import java.io.IOException;
import java.io.Writer;
import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.丨Lill丨IL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class LillIL extends lIiILl1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final LillIL f29722IL1Iii = new LillIL();

    @Override // freemarker.core.AbstractC3304lIliI
    public String IL1Iii() {
        return "text/html";
    }

    @Override // freemarker.core.AbstractC3304lIliI
    public String ILil() {
        return "HTML";
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: lIi丨I */
    public boolean mo9508lIiI(String str) {
        return str.equals("html") || str.equals("xml") || str.equals("xhtml");
    }

    @Override // freemarker.core.lIiILl1
    /* JADX INFO: renamed from: llliI, reason: merged with bridge method [inline-methods] */
    public IilL mo9510lL(String str, String str2) {
        return new IilL(str, str2);
    }

    @Override // freemarker.core.lIiILl1, freemarker.core.i1IlIiLI
    public void Lil(String str, Writer writer) throws IOException {
        IIi.ILL(str, writer);
    }

    @Override // freemarker.core.i1IlIiLI
    /* JADX INFO: renamed from: l丨Li1LL */
    public String mo9509lLi1LL(String str) {
        return IIi.m13055il(str);
    }
}
