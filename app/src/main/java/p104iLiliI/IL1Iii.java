package p104iLiliI;

import p104iLiliI.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IL1Iii extends Ll1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f30134I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30135IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f30136ILil;

    public static final class ILil extends Ll1.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Long f30137I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f30138IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Long f30139ILil;

        @Override // p104iLiliI.Ll1.IL1Iii
        public Ll1 IL1Iii() {
            String str = "";
            if (this.f30138IL1Iii == null) {
                str = " token";
            }
            if (this.f30139ILil == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f30137I1I == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new IL1Iii(this.f30138IL1Iii, this.f30139ILil.longValue(), this.f30137I1I.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p104iLiliI.Ll1.IL1Iii
        public Ll1.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f30138IL1Iii = str;
            return this;
        }

        @Override // p104iLiliI.Ll1.IL1Iii
        public Ll1.IL1Iii I1I(long j) {
            this.f30137I1I = Long.valueOf(j);
            return this;
        }

        @Override // p104iLiliI.Ll1.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Ll1.IL1Iii mo10286IL(long j) {
            this.f30139ILil = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Ll1) {
            Ll1 ll1 = (Ll1) obj;
            if (this.f30135IL1Iii.equals(ll1.ILil()) && this.f30136ILil == ll1.mo10285IL() && this.f30134I1I == ll1.I1I()) {
                return true;
            }
        }
        return false;
    }

    public IL1Iii(String str, long j, long j2) {
        this.f30135IL1Iii = str;
        this.f30136ILil = j;
        this.f30134I1I = j2;
    }

    @Override // p104iLiliI.Ll1
    public long I1I() {
        return this.f30134I1I;
    }

    @Override // p104iLiliI.Ll1
    public String ILil() {
        return this.f30135IL1Iii;
    }

    @Override // p104iLiliI.Ll1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long mo10285IL() {
        return this.f30136ILil;
    }

    public int hashCode() {
        int iHashCode = (this.f30135IL1Iii.hashCode() ^ 1000003) * 1000003;
        long j = this.f30136ILil;
        long j2 = this.f30134I1I;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f30135IL1Iii + ", tokenExpirationTimestamp=" + this.f30136ILil + ", tokenCreationTimestamp=" + this.f30134I1I + "}";
    }
}
