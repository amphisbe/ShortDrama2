package freemarker.core;

import li1.IIi;

/* JADX INFO: renamed from: freemarker.core.l丨Il丨iI, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3304lIliI {
    public abstract boolean I1I();

    public abstract String IL1Iii();

    public abstract String ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m9792IL() {
        return "";
    }

    public final String toString() {
        String str;
        String strM9792IL = m9792IL();
        StringBuilder sb = new StringBuilder();
        sb.append(ILil());
        sb.append("(mimeType=");
        sb.append(IIi.llI(IL1Iii()));
        sb.append(", class=");
        sb.append(li1.lL.m13077il(this, true));
        if (strM9792IL.length() != 0) {
            str = ", ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(strM9792IL);
        sb.append(")");
        return sb.toString();
    }
}
