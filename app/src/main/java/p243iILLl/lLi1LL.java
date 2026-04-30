package p243iILLl;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import p040L111.ILil;
import p243iILLl.IL1Iii;

/* JADX INFO: renamed from: 丨iI丨丨LLl.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL implements IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f33567I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final File f33569ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public ILil f33570Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final I1I f19802IL = new I1I();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILL f33568IL1Iii = new ILL();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final synchronized ILil m16372IL() {
        try {
            if (this.f33570Ilil == null) {
                this.f33570Ilil = ILil.m1322LlLLL(this.f33569ILil, 1, 1, this.f33567I1I);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f33570Ilil;
    }

    public static IL1Iii I1I(File file, long j) {
        return new lLi1LL(file, j);
    }

    @Override // p243iILLl.IL1Iii
    public File IL1Iii(p266.ILil iLil) {
        String strILil = this.f33568IL1Iii.ILil(iLil);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(iLil);
        }
        try {
            ILil.lLi1LL lli1llM1330l = m16372IL().m1330l(strILil);
            if (lli1llM1330l != null) {
                return lli1llM1330l.IL1Iii(0);
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // p243iILLl.IL1Iii
    public void ILil(p266.ILil iLil, IL1Iii.ILil iLil2) {
        ILil iLilM16372IL;
        String strILil = this.f33568IL1Iii.ILil(iLil);
        this.f19802IL.IL1Iii(strILil);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(iLil);
            }
            try {
                iLilM16372IL = m16372IL();
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
            if (iLilM16372IL.m1330l(strILil) != null) {
                return;
            }
            ILil.I1I i1iIIi1 = iLilM16372IL.iIi1(strILil);
            if (i1iIIi1 == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strILil);
            }
            try {
                if (iLil2.IL1Iii(i1iIIi1.m1335lLi1LL(0))) {
                    i1iIIi1.Ilil();
                }
                i1iIIi1.ILil();
            } catch (Throwable th) {
                i1iIIi1.ILil();
                throw th;
            }
        } finally {
            this.f19802IL.ILil(strILil);
        }
    }

    public lLi1LL(File file, long j) {
        this.f33569ILil = file;
        this.f33567I1I = j;
    }
}
