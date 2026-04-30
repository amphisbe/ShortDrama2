package iI11;

import iI11.ILil;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: iI11.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL extends ILil {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String[] f29891Ilil = {"\r", IOUtils.LINE_SEPARATOR_UNIX, IOUtils.LINE_SEPARATOR_WINDOWS};

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ILil.I1I f15167IL = new ILil.I1I();

    @Override // iI11.InterfaceC3353ILl
    /* JADX INFO: renamed from: l丨Li1LL */
    public String[] mo10051lLi1LL() {
        return lL.IL1Iii(f29891Ilil);
    }

    @Override // iI11.ILil
    /* JADX INFO: renamed from: lIi丨I */
    public ILil.I1I mo10048lIiI(String str, int i) {
        int length = str.length();
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\r') {
                int i2 = i + 1;
                if (i2 < length && str.charAt(i2) == '\n') {
                    ILil.I1I i1i = this.f15167IL;
                    i1i.f29883I1I = f29891Ilil[2];
                    i1i.f29884IL1Iii = i;
                    i1i.f29885ILil = 2;
                    return i1i;
                }
                ILil.I1I i1i2 = this.f15167IL;
                i1i2.f29883I1I = f29891Ilil[0];
                i1i2.f29884IL1Iii = i;
                i1i2.f29885ILil = 1;
                return i1i2;
            }
            if (cCharAt == '\n') {
                ILil.I1I i1i3 = this.f15167IL;
                i1i3.f29883I1I = f29891Ilil[1];
                i1i3.f29884IL1Iii = i;
                i1i3.f29885ILil = 1;
                return i1i3;
            }
            i++;
        }
        return null;
    }
}
