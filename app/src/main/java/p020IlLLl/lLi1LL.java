package p020IlLLl;

import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations;
import com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: renamed from: IlL丨Ll.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final TreeSet f21790I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f21791IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21792ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public DefaultContentMetadata f21793Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ArrayList f615IL;

    /* JADX INFO: renamed from: IlL丨Ll.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final long f21794IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f21795ILil;

        public boolean IL1Iii(long j, long j2) {
            long j3 = this.f21795ILil;
            if (j3 == -1) {
                return j >= this.f21794IL1Iii;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.f21794IL1Iii;
            return j4 <= j && j + j2 <= j4 + j3;
        }

        public boolean ILil(long j, long j2) {
            long j3 = this.f21794IL1Iii;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f21795ILil;
            return j4 == -1 || j3 + j4 > j;
        }

        public IL1Iii(long j, long j2) {
            this.f21794IL1Iii = j;
            this.f21795ILil = j2;
        }
    }

    public lLi1LL(int i, String str) {
        this(i, str, DefaultContentMetadata.EMPTY);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m1042IiL(long j, long j2) {
        for (int i = 0; i < this.f615IL.size(); i++) {
            if (((IL1Iii) this.f615IL.get(i)).IL1Iii(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lLi1LL.class == obj.getClass()) {
            lLi1LL lli1ll = (lLi1LL) obj;
            if (this.f21791IL1Iii == lli1ll.f21791IL1Iii && this.f21792ILil.equals(lli1ll.f21792ILil) && this.f21790I1I.equals(lli1ll.f21790I1I) && this.f21793Ilil.equals(lli1ll.f21793Ilil)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m1046lIiI(long j) {
        for (int i = 0; i < this.f615IL.size(); i++) {
            if (((IL1Iii) this.f615IL.get(i)).f21794IL1Iii == j) {
                this.f615IL.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m1048il(long j, long j2) {
        for (int i = 0; i < this.f615IL.size(); i++) {
            if (((IL1Iii) this.f615IL.get(i)).ILil(j, j2)) {
                return false;
            }
        }
        this.f615IL.add(new IL1Iii(j, j2));
        return true;
    }

    public lLi1LL(int i, String str, DefaultContentMetadata defaultContentMetadata) {
        this.f21791IL1Iii = i;
        this.f21792ILil = str;
        this.f21793Ilil = defaultContentMetadata;
        this.f21790I1I = new TreeSet();
        this.f615IL = new ArrayList();
    }

    public long I1I(long j, long j2) {
        Assertions.checkArgument(j >= 0);
        Assertions.checkArgument(j2 >= 0);
        ILL illIlil = Ilil(j, j2);
        if (illIlil.isHoleSpan()) {
            return -Math.min(illIlil.isOpenEnded() ? Long.MAX_VALUE : illIlil.length, j2);
        }
        long j3 = j + j2;
        long j4 = j3 >= 0 ? j3 : Long.MAX_VALUE;
        long jMax = illIlil.position + illIlil.length;
        if (jMax < j4) {
            for (ILL ill : this.f21790I1I.tailSet(illIlil, false)) {
                long j5 = ill.position;
                if (j5 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j5 + ill.length);
                if (jMax >= j4) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public void IL1Iii(ILL ill) {
        this.f21790I1I.add(ill);
    }

    public boolean ILL(CacheSpan cacheSpan) {
        if (!this.f21790I1I.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.file;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public boolean ILil(ContentMetadataMutations contentMetadataMutations) {
        this.f21793Ilil = this.f21793Ilil.copyWithMutationsApplied(contentMetadataMutations);
        return !r2.equals(r0);
    }

    public ILL Ilil(long j, long j2) {
        ILL illIlil = ILL.Ilil(this.f21792ILil, j);
        ILL ill = (ILL) this.f21790I1I.floor(illIlil);
        if (ill != null && ill.position + ill.length > j) {
            return ill;
        }
        ILL ill2 = (ILL) this.f21790I1I.ceiling(illIlil);
        if (ill2 != null) {
            long j3 = ill2.position - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return ILL.m1012IL(this.f21792ILil, j, j2);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public DefaultContentMetadata m1041IL() {
        return this.f21793Ilil;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public ILL m1043Ll1(ILL ill, long j, boolean z) {
        long j2;
        Assertions.checkState(this.f21790I1I.remove(ill));
        File file = (File) Assertions.checkNotNull(ill.file);
        if (z) {
            j2 = j;
            File fileM1014lLi1LL = ILL.m1014lLi1LL((File) Assertions.checkNotNull(file.getParentFile()), this.f21791IL1Iii, ill.position, j2);
            if (file.renameTo(fileM1014lLi1LL)) {
                file = fileM1014lLi1LL;
            } else {
                String strValueOf = String.valueOf(file);
                String strValueOf2 = String.valueOf(fileM1014lLi1LL);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 21 + strValueOf2.length());
                sb.append("Failed to rename ");
                sb.append(strValueOf);
                sb.append(" to ");
                sb.append(strValueOf2);
                Log.w("CachedContent", sb.toString());
            }
        } else {
            j2 = j;
        }
        ILL illIL1Iii = ill.IL1Iii(file, j2);
        this.f21790I1I.add(illIL1Iii);
        return illIL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m1044L11I() {
        return this.f615IL.isEmpty();
    }

    public int hashCode() {
        return (((this.f21791IL1Iii * 31) + this.f21792ILil.hashCode()) * 31) + this.f21793Ilil.hashCode();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m1045iILLL1() {
        return this.f21790I1I.isEmpty();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public TreeSet m1047lLi1LL() {
        return this.f21790I1I;
    }
}
