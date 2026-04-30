package p092iIL;

import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I1I extends lL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f29951IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f29952ILil;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lL) {
            lL lLVar = (lL) obj;
            if (this.f29951IL1Iii.equals(lLVar.IL1Iii()) && this.f29952ILil.equals(lLVar.ILil())) {
                return true;
            }
        }
        return false;
    }

    @Override // p092iIL.lL
    public final File IL1Iii() {
        return this.f29951IL1Iii;
    }

    @Override // p092iIL.lL
    public final String ILil() {
        return this.f29952ILil;
    }

    public final int hashCode() {
        return ((this.f29951IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f29952ILil.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.f29951IL1Iii.toString() + ", splitId=" + this.f29952ILil + "}";
    }

    public I1I(File file, String str) {
        if (file != null) {
            this.f29951IL1Iii = file;
            if (str != null) {
                this.f29952ILil = str;
                return;
            }
            throw new NullPointerException("Null splitId");
        }
        throw new NullPointerException("Null splitFile");
    }
}
