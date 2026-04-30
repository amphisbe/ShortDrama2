package p143l1IIi1;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.File;
import java.util.List;
import p049LIll.Lil;
import p143l1IIi1.iILLL1;
import p266.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1I implements iILLL1, IL.IL1Iii {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public File f16756I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public ILil f16757IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final iILLL1.IL1Iii f16758L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f30910LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f16759LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public volatile Lil.IL1Iii f16760iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final List f16761ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public List f16762lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final IiL f16763;

    public I1I(IiL iiL, iILLL1.IL1Iii iL1Iii) {
        this(iiL.I1I(), iiL, iL1Iii);
    }

    public I1I(List list, IiL iiL, iILLL1.IL1Iii iL1Iii) {
        this.f16759LlIl = -1;
        this.f16761ill = list;
        this.f16763 = iiL;
        this.f16758L11 = iL1Iii;
    }

    private boolean ILil() {
        return this.f30910LLL < this.f16762lliiI1.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (ILil() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f16762lliiI1;
        r3 = r7.f30910LLL;
        r7.f30910LLL = r3 + 1;
        r7.f16760iI1iI = ((p049LIll.Lil) r0.get(r3)).IL1Iii(r7.f16756I1L11L, r7.f16763.iIlLiL(), r7.f16763.m12795lLi1LL(), r7.f16763.ILL());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.f16760iI1iI == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f16763.I11li1(r7.f16760iI1iI.f22593I1I.IL1Iii()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.f16760iI1iI.f22593I1I.mo2083IL(r7.f16763.m12789Ll1(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.f16760iI1iI = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // p143l1IIi1.iILLL1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean IL1Iii() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            iI.ILL.IL1Iii(r0)
        L5:
            java.util.List r0 = r7.f16762lliiI1     // Catch: java.lang.Throwable -> L68
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r7.ILil()     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L12
            goto L6e
        L12:
            r0 = 0
            r7.f16760iI1iI = r0     // Catch: java.lang.Throwable -> L68
        L15:
            if (r2 != 0) goto L6a
            boolean r0 = r7.ILil()     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L6a
            java.util.List r0 = r7.f16762lliiI1     // Catch: java.lang.Throwable -> L68
            int r3 = r7.f30910LLL     // Catch: java.lang.Throwable -> L68
            int r4 = r3 + 1
            r7.f30910LLL = r4     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L68
            LI丨丨l丨l.Lil r0 = (p049LIll.Lil) r0     // Catch: java.lang.Throwable -> L68
            java.io.File r3 = r7.f16756I1L11L     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r4 = r7.f16763     // Catch: java.lang.Throwable -> L68
            int r4 = r4.iIlLiL()     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r5 = r7.f16763     // Catch: java.lang.Throwable -> L68
            int r5 = r5.m12795lLi1LL()     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r6 = r7.f16763     // Catch: java.lang.Throwable -> L68
            丨丨.l丨Li1LL r6 = r6.ILL()     // Catch: java.lang.Throwable -> L68
            LI丨丨l丨l.Lil$IL1Iii r0 = r0.IL1Iii(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L68
            r7.f16760iI1iI = r0     // Catch: java.lang.Throwable -> L68
            LI丨丨l丨l.Lil$IL1Iii r0 = r7.f16760iI1iI     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            l1IIi1丨.I丨iL r0 = r7.f16763     // Catch: java.lang.Throwable -> L68
            LI丨丨l丨l.Lil$IL1Iii r3 = r7.f16760iI1iI     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.I丨L r3 = r3.f22593I1I     // Catch: java.lang.Throwable -> L68
            java.lang.Class r3 = r3.IL1Iii()     // Catch: java.lang.Throwable -> L68
            boolean r0 = r0.I11li1(r3)     // Catch: java.lang.Throwable -> L68
            if (r0 == 0) goto L15
            LI丨丨l丨l.Lil$IL1Iii r0 = r7.f16760iI1iI     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.load.data.I丨L r0 = r0.f22593I1I     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r2 = r7.f16763     // Catch: java.lang.Throwable -> L68
            com.bumptech.glide.Priority r2 = r2.m12789Ll1()     // Catch: java.lang.Throwable -> L68
            r0.mo2083IL(r2, r7)     // Catch: java.lang.Throwable -> L68
            r2 = r1
            goto L15
        L68:
            r0 = move-exception
            goto Lb0
        L6a:
            iI.ILL.Ilil()
            return r2
        L6e:
            int r0 = r7.f16759LlIl     // Catch: java.lang.Throwable -> L68
            int r0 = r0 + r1
            r7.f16759LlIl = r0     // Catch: java.lang.Throwable -> L68
            java.util.List r1 = r7.f16761ill     // Catch: java.lang.Throwable -> L68
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L68
            if (r0 < r1) goto L7f
            iI.ILL.Ilil()
            return r2
        L7f:
            java.util.List r0 = r7.f16761ill     // Catch: java.lang.Throwable -> L68
            int r1 = r7.f16759LlIl     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L68
            丨丨.ILil r0 = (p266.ILil) r0     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨L r1 = new l1IIi1丨.I丨L     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r3 = r7.f16763     // Catch: java.lang.Throwable -> L68
            丨丨.ILil r3 = r3.LlLI1()     // Catch: java.lang.Throwable -> L68
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r3 = r7.f16763     // Catch: java.lang.Throwable -> L68
            丨iI丨丨LLl.IL1Iii r3 = r3.m12787IL()     // Catch: java.lang.Throwable -> L68
            java.io.File r1 = r3.IL1Iii(r1)     // Catch: java.lang.Throwable -> L68
            r7.f16756I1L11L = r1     // Catch: java.lang.Throwable -> L68
            if (r1 == 0) goto L5
            r7.f16757IIiI = r0     // Catch: java.lang.Throwable -> L68
            l1IIi1丨.I丨iL r0 = r7.f16763     // Catch: java.lang.Throwable -> L68
            java.util.List r0 = r0.m12796il(r1)     // Catch: java.lang.Throwable -> L68
            r7.f16762lliiI1 = r0     // Catch: java.lang.Throwable -> L68
            r7.f30910LLL = r2     // Catch: java.lang.Throwable -> L68
            goto L5
        Lb0:
            iI.ILL.Ilil()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p143l1IIi1.I1I.IL1Iii():boolean");
    }

    @Override // com.bumptech.glide.load.data.IL.IL1Iii
    public void Ilil(Object obj) {
        this.f16758L11.I1I(this.f16757IIiI, obj, this.f16760iI1iI.f22593I1I, DataSource.DATA_DISK_CACHE, this.f16757IIiI);
    }

    @Override // p143l1IIi1.iILLL1
    public void cancel() {
        Lil.IL1Iii iL1Iii = this.f16760iI1iI;
        if (iL1Iii != null) {
            iL1Iii.f22593I1I.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.IL.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo2105lLi1LL(Exception exc) {
        this.f16758L11.ILil(this.f16757IIiI, exc, this.f16760iI1iI.f22593I1I, DataSource.DATA_DISK_CACHE);
    }
}
