package IL1lIiiI;

import IL1lIiiI.lL;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import org.greenrobot.eclipse.core.runtime.OperationCanceledException;
import org.greenrobot.eclipse.jdt.internal.core.nd.db.IndexException;
import p156lL1Ll.iILLL1;

/* JADX INFO: renamed from: IL1lIiiI.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class C1163ILl {

    /* JADX INFO: renamed from: LL1IL, reason: collision with root package name */
    public static boolean f21289LL1IL;

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static final long f208LlLLL;

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public static final int f209lIII;

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static final int f210l;

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static final int f2111;

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public long f21291I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public RandomAccessFile f21292I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f21293IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public IL f21294ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f21295ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public long f212ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f21296Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f213IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final ILil f214IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public long f21297Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public I11li1 f21298LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long f215Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public ILil[] f216L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public long f21299iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public long f21300iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f217iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public long f218lIiI;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public ILil f220llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f221lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int f222il;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public HashSet f219lIlii = new HashSet();

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final lL f223lL = new lL(0);

    /* JADX INFO: renamed from: I11L, reason: collision with root package name */
    public final lL.I1I f21290I11L = lL.m319IL("Calling Database.malloc");

    /* JADX INFO: renamed from: llliI, reason: collision with root package name */
    public final lL.I1I f21301llliI = lL.m319IL("Calling Database.free");

    /* JADX INFO: renamed from: IL1lIiiI.IL丨丨l$IL1Iii */
    public interface IL1Iii {
        void run() throws IOException;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m295L111() {
        this.f213IL = true;
        this.f21296Ilil = true;
    }

    public final void LL1IL() {
        int i = 1;
        while (i < this.f222il) {
            synchronized (this.f21294ILL) {
                try {
                    int iMin = Math.min(256, this.f222il - i);
                    int i2 = 0;
                    while (i2 < iMin) {
                        int i3 = i + 1;
                        ILil iLil = this.f216L11I[i];
                        if (iLil != null) {
                            this.f21294ILL.m314iILLL1(iLil);
                            if (f21289LL1IL) {
                                System.out.println("CHUNK " + iLil.f21285I1I + ": removing from vector in removeChunksFromCache - instance " + System.identityHashCode(iLil));
                            }
                            this.f216L11I[iLil.f21285I1I] = null;
                        }
                        i2++;
                        i = i3;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final boolean m298LlLLL(IL1Iii iL1Iii) throws IOException {
        boolean z = false;
        int i = 0;
        while (true) {
            try {
                iL1Iii.run();
                return z;
            } catch (ClosedChannelException e) {
                m3101();
                if (e instanceof ClosedByInterruptException) {
                    z = true;
                } else {
                    i++;
                    if (i > 20) {
                        throw e;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public void m301lIII(ByteBuffer byteBuffer, long j) throws IOException {
        int i = 0;
        do {
            try {
                this.f21292I1I.getChannel().read(byteBuffer, j);
                return;
            } catch (ClosedChannelException e) {
                m3101();
                if (e instanceof ClosedByInterruptException) {
                    throw new OperationCanceledException();
                }
                i++;
            }
        } while (i < 20);
        throw e;
    }

    public void llliI() {
        this.f213IL = false;
    }

    static {
        int i = iIi1.f21311IL1Iii;
        int i2 = iIi1.f226iILLL1;
        f210l = ((4096 - i) - i2) / 8;
        f2111 = (r1 * 8) - 2;
        f208LlLLL = ((34359738368L - ((long) i)) - ((long) i2)) - 4098;
        f209lIII = I11li1.f195IL + 2060;
    }

    public static /* synthetic */ int ILil(ILil iLil, ILil iLil2) {
        return iLil.f21285I1I - iLil2.f21285I1I;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static long m292ILl(int i) {
        return (((((long) i) * 4096) - ((long) iIi1.f21311IL1Iii)) - ((long) iIi1.f226iILLL1)) - 2;
    }

    public int I11L() {
        return this.f217iILLL1;
    }

    public boolean ILL() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f21294ILL) {
            arrayList.addAll(this.f219lIlii);
        }
        m308(arrayList);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM296Ll1 = m296Ll1(arrayList, true);
        this.f21299iIi1 += System.currentTimeMillis() - jCurrentTimeMillis;
        return zM296Ll1;
    }

    public void Ilil(ILil iLil) {
        if (iLil.f206IL || iLil.f207lLi1LL >= 0) {
            return;
        }
        if (f21289LL1IL) {
            System.out.println("CHUNK " + iLil.f21285I1I + ": removing from vector in releaseChunk - instance " + System.identityHashCode(iLil));
        }
        this.f216L11I[iLil.f21285I1I] = null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m293IL() {
        if (!this.f21296Ilil) {
            throw new IllegalStateException("Database not locked!");
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m297L11I() {
        throw new IndexException(new IiL("Corrupted database: " + this.f21293IL1Iii.getName()));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m299iILLL1(ILil iLil) {
        if (iLil.f21285I1I < 1) {
            return;
        }
        this.f219lIlii.add(iLil);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public double m300lIiI() {
        long j = this.f218lIiI;
        long j2 = this.f21297Lil;
        if (j2 == 0) {
            return 0.0d;
        }
        return (j * 4096) / j2;
    }

    public boolean llI(final ByteBuffer byteBuffer, final long j) {
        this.f212ILl += (long) byteBuffer.limit();
        return m298LlLLL(new IL1Iii() { // from class: IL1lIiiI.Ll丨1
            @Override // IL1lIiiI.C1163ILl.IL1Iii
            public final void run() throws IOException {
                this.f21308IL1Iii.f21292I1I.getChannel().write(byteBuffer, j);
            }
        });
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public lL m303llL1ii() {
        return this.f223lL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m304lLi1LL(ILil iLil) {
        if (iLil.f21285I1I < 1) {
            return;
        }
        this.f219lIlii.remove(iLil);
        Ilil(iLil);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iILLL1 m305il() {
        return new iILLL1(this);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final boolean m307l() {
        if (this.f221lLi1LL) {
            return false;
        }
        this.f221lLi1LL = true;
        try {
            final ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[4]);
            boolean zM298LlLLL = m298LlLLL(new IL1Iii() { // from class: IL1lIiiI.lIi丨I
                @Override // IL1lIiiI.C1163ILl.IL1Iii
                public final void run() throws IOException {
                    this.f21322IL1Iii.f21292I1I.getChannel().write(byteBufferWrap, 0L);
                }
            });
            this.f212ILl += 4;
            return zM298LlLLL;
        } catch (IOException e) {
            throw new IndexException(new IiL(e));
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m308(ArrayList arrayList) {
        arrayList.sort(new Comparator() { // from class: IL1lIiiI.丨il
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1163ILl.ILil((ILil) obj, (ILil) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public void m309LLlI1(boolean z) {
        this.f21296Ilil = z;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m3101() {
        this.f21292I1I = new RandomAccessFile(this.f21293IL1Iii, this.f21295ILil ? "r" : "rw");
    }

    public C1163ILl(File file, IL il2, int i, boolean z) {
        try {
            this.f21293IL1Iii = file;
            this.f21295ILil = z;
            this.f21294ILL = il2;
            m3101();
            int length = (int) (this.f21292I1I.length() / 4096);
            ILil iLil = new ILil(this, 0);
            this.f214IiL = iLil;
            if (length <= 0) {
                this.f217iILLL1 = i;
                ILil[] iLilArr = new ILil[1];
                this.f216L11I = iLilArr;
                this.f222il = iLilArr.length;
            } else {
                iLil.Lil();
                this.f217iILLL1 = iLil.m288iILLL1(0L);
                this.f216L11I = new ILil[length];
                this.f222il = length;
            }
            this.f21298LlLI1 = new I11li1(iLil, 2060L);
        } catch (IOException e) {
            throw new IndexException(new IiL(e));
        }
    }

    public static long iIlLiL(byte[] bArr, int i) {
        long jILil = ILil.ILil(ILil.m282IiL(bArr, i));
        if (jILil != 0) {
            return jILil + 2;
        }
        return jILil;
    }

    public short I11li1(long j) {
        return Lil(j).ILL(j);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m294IiL() {
        ILL();
        LL1IL();
        this.f223lL.I1I();
        this.f214IiL.IL1Iii(0L, 4096);
        this.f21298LlLI1.I1I();
        this.f214IiL.f206IL = false;
        this.f219lIlii.clear();
        ILil[] iLilArr = new ILil[1];
        this.f216L11I = iLilArr;
        this.f222il = iLilArr.length;
        try {
            this.f21292I1I.close();
        } catch (IOException e) {
            throw new IndexException(new IiL(e));
        }
    }

    public ILil Lil(long j) {
        ILil iLil;
        boolean z;
        long jCurrentTimeMillis;
        ILil iLil2;
        long jCurrentTimeMillis2;
        m293IL();
        if (j < 4096) {
            ILil iLil3 = this.f214IiL;
            this.f220llL1ii = iLil3;
            return iLil3;
        }
        int i = (int) (j / 4096);
        synchronized (this.f21294ILL) {
            if (i >= 0) {
                try {
                    if (i >= this.f216L11I.length) {
                        m297L11I();
                    }
                } finally {
                }
            } else {
                m297L11I();
            }
            iLil = this.f216L11I[i];
        }
        if (iLil == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            iLil2 = new ILil(this, i);
            iLil2.Lil();
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
            iLil2 = iLil;
            jCurrentTimeMillis2 = 0;
        }
        synchronized (this.f21294ILL) {
            try {
                if (z) {
                    this.f218lIiI++;
                    this.f21297Lil += jCurrentTimeMillis - jCurrentTimeMillis2;
                } else {
                    this.f215Ll1++;
                }
                ILil iLil4 = this.f216L11I[i];
                if (iLil4 != iLil2 && iLil4 != null) {
                    if (f21289LL1IL) {
                        System.out.println("CHUNK " + iLil2.f21285I1I + ": already fetched by another thread - instance " + System.identityHashCode(iLil2));
                    }
                    iLil2 = iLil4;
                } else if (z) {
                    if (f21289LL1IL) {
                        System.out.println("CHUNK " + iLil2.f21285I1I + ": inserted into vector - instance " + System.identityHashCode(iLil2));
                    }
                    this.f216L11I[i] = iLil2;
                }
                this.f21294ILL.ILil(iLil2);
                this.f220llL1ii = iLil2;
            } finally {
            }
        }
        return iLil2;
    }

    public int LlLI1(long j) {
        return Lil(j).m288iILLL1(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m296Ll1(java.util.ArrayList r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: IL1lIiiI.C1163ILl.m296Ll1(java.util.ArrayList, boolean):boolean");
    }

    public long iIi1(long j) {
        return Lil(j).m291il(j);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public long m302lIlii(long j) {
        return Lil(j).m287L11I(j);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public lIlii m306lL(long j) {
        int i;
        int iLlLI1 = LlLI1(j);
        if (iLlLI1 < 0) {
            i = -iLlLI1;
        } else {
            i = iLlLI1 * 2;
        }
        if (i > l.f240IL) {
            return new iIlLiL(this, j);
        }
        return new l(this, j);
    }
}
