package p167liiLIL;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class I1I extends lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public File f31355I1I;

    public I1I(File file) {
        super(file);
        this.f31355I1I = file;
    }

    @Override // p167liiLIL.lLi1LL
    public boolean I1I() {
        File parentFile = this.f31355I1I.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        return this.f31355I1I.createNewFile();
    }

    @Override // p167liiLIL.lLi1LL
    public boolean Ilil() {
        return this.f31355I1I.exists();
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo13258IL() {
        return this.f31355I1I.delete();
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public File mo13259IiL() {
        return this.f31355I1I;
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long mo13260Ll1() {
        return this.f31355I1I.length();
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public InputStream mo13261L11I() {
        return new FileInputStream(this.f31355I1I);
    }

    public boolean equals(Object obj) {
        if (obj instanceof I1I) {
            return this.f31355I1I.equals(((I1I) obj).f31355I1I);
        }
        return false;
    }

    @Override // p167liiLIL.lLi1LL
    public int hashCode() {
        return this.f31355I1I.hashCode();
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String mo13262iILLL1() {
        try {
            return this.f31355I1I.getCanonicalPath();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p167liiLIL.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public String mo13263lLi1LL() {
        return this.f31355I1I.getName();
    }

    public I1I(URL url, File file) {
        super(url);
        this.f31355I1I = file;
    }

    public I1I(File file, boolean z) {
        this(file);
        this.f31382ILil = true;
    }
}
