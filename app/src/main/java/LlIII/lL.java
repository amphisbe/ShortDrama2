package LlIII;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: LlIII.丨lL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class lL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f23170I1I = "Class-Path:".toCharArray();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f23171IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ArrayList f23172ILil;

    public final boolean IL1Iii(StringBuffer stringBuffer) {
        if (stringBuffer == null || stringBuffer.length() <= 0) {
            return false;
        }
        if (this.f23172ILil == null) {
            this.f23172ILil = new ArrayList();
        }
        this.f23172ILil.add(stringBuffer.toString());
        stringBuffer.setLength(0);
        return true;
    }

    public List I1I() {
        return this.f23172ILil;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ILil(char[] r18) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: LlIII.lL.ILil(char[]):boolean");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int m2528IL() {
        return this.f23171IL1Iii;
    }
}
