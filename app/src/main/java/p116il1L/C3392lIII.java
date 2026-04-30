package p116il1L;

import java.io.File;
import java.io.IOException;
import lILi1lLl.iILLL1;
import p270I11.IiL;

/* JADX INFO: renamed from: il1L丨.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class C3392lIII {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30373IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f30374ILil;

    public final File ILil() {
        return this.f30374ILil.m17030iILLL1(this.f30373IL1Iii);
    }

    public C3392lIII(String str, IiL iiL) {
        this.f30373IL1Iii = str;
        this.f30374ILil = iiL;
    }

    public boolean I1I() {
        return ILil().exists();
    }

    public boolean IL1Iii() {
        try {
            return ILil().createNewFile();
        } catch (IOException e) {
            iILLL1.m12885lLi1LL().Ilil("Error creating marker: " + this.f30373IL1Iii, e);
            return false;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m10603IL() {
        return ILil().delete();
    }
}
