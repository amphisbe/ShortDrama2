package p143l1IIi1;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import iI.ILL;
import java.io.File;
import java.util.List;
import p049LIll.Lil;
import p143l1IIi1.iILLL1;
import p266.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I11L implements iILLL1, IL.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public File f16742I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f16743IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public llliI f16744ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f16745L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f30909LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f16746LlIl = -1;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public volatile Lil.IL1Iii f16747iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final iILLL1.IL1Iii f16748ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f16749lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final IiL f16750;

    private boolean ILil() {
        return this.f30909LLL < this.f16749lliiI1.size();
    }

    @Override // p143l1IIi1.iILLL1
    public boolean IL1Iii() {
        ILL.IL1Iii("ResourceCacheGenerator.startNext");
        try {
            List listI1I = this.f16750.I1I();
            boolean z = false;
            if (listI1I.isEmpty()) {
                ILL.Ilil();
                return false;
            }
            List listM12792lIiI = this.f16750.m12792lIiI();
            if (listM12792lIiI.isEmpty()) {
                if (File.class.equals(this.f16750.m12793lIlii())) {
                    ILL.Ilil();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f16750.m12790L11I() + " to " + this.f16750.m12793lIlii());
            }
            while (true) {
                if (this.f16749lliiI1 != null && ILil()) {
                    this.f16747iI1iI = null;
                    while (!z && ILil()) {
                        List list = this.f16749lliiI1;
                        int i = this.f30909LLL;
                        this.f30909LLL = i + 1;
                        this.f16747iI1iI = ((Lil) list.get(i)).IL1Iii(this.f16742I1L11L, this.f16750.iIlLiL(), this.f16750.m12795lLi1LL(), this.f16750.ILL());
                        if (this.f16747iI1iI != null && this.f16750.I11li1(this.f16747iI1iI.f22593I1I.IL1Iii())) {
                            this.f16747iI1iI.f22593I1I.mo2083IL(this.f16750.m12789Ll1(), this);
                            z = true;
                        }
                    }
                    ILL.Ilil();
                    return z;
                }
                int i2 = this.f16746LlIl + 1;
                this.f16746LlIl = i2;
                if (i2 >= listM12792lIiI.size()) {
                    int i3 = this.f16745L11 + 1;
                    this.f16745L11 = i3;
                    if (i3 >= listI1I.size()) {
                        ILL.Ilil();
                        return false;
                    }
                    this.f16746LlIl = 0;
                }
                ILil iLil = (ILil) listI1I.get(this.f16745L11);
                Class cls = (Class) listM12792lIiI.get(this.f16746LlIl);
                this.f16744ILLIi = new llliI(this.f16750.ILil(), iLil, this.f16750.LlLI1(), this.f16750.iIlLiL(), this.f16750.m12795lLi1LL(), this.f16750.iIi1(cls), cls, this.f16750.ILL());
                File fileIL1Iii = this.f16750.m12787IL().IL1Iii(this.f16744ILLIi);
                this.f16742I1L11L = fileIL1Iii;
                if (fileIL1Iii != null) {
                    this.f16743IIiI = iLil;
                    this.f16749lliiI1 = this.f16750.m12796il(fileIL1Iii);
                    this.f30909LLL = 0;
                }
            }
        } catch (Throwable th) {
            ILL.Ilil();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.IL.IL1Iii
    public void Ilil(Object obj) {
        this.f16748ill.I1I(this.f16743IIiI, obj, this.f16747iI1iI.f22593I1I, DataSource.RESOURCE_DISK_CACHE, this.f16744ILLIi);
    }

    @Override // p143l1IIi1.iILLL1
    public void cancel() {
        Lil.IL1Iii iL1Iii = this.f16747iI1iI;
        if (iL1Iii != null) {
            iL1Iii.f22593I1I.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.IL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2105lLi1LL(Exception exc) {
        this.f16748ill.ILil(this.f16744ILLIi, exc, this.f16747iI1iI.f22593I1I, DataSource.RESOURCE_DISK_CACHE);
    }

    public I11L(IiL iiL, iILLL1.IL1Iii iL1Iii) {
        this.f16750 = iiL;
        this.f16748ill = iL1Iii;
    }
}
