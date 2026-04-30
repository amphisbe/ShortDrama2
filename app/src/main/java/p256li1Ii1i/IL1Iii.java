package p256li1Ii1i;

import p256li1Ii1i.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii extends lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f33674I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f33675ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f33676Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f19930IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final int f19931lLi1LL;

    public static final class ILil extends lLi1LL.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Integer f33677I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Long f33678IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Integer f33679ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public Integer f33680Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public Long f19932IL;

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        public lLi1LL IL1Iii() {
            String str = "";
            if (this.f33678IL1Iii == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f33679ILil == null) {
                str = str + " loadBatchSize";
            }
            if (this.f33677I1I == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f19932IL == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f33680Ilil == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new IL1Iii(this.f33678IL1Iii.longValue(), this.f33679ILil.intValue(), this.f33677I1I.intValue(), this.f19932IL.longValue(), this.f33680Ilil.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        public lLi1LL.IL1Iii I1I(long j) {
            this.f19932IL = Long.valueOf(j);
            return this;
        }

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        public lLi1LL.IL1Iii ILil(int i) {
            this.f33677I1I = Integer.valueOf(i);
            return this;
        }

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        public lLi1LL.IL1Iii Ilil(int i) {
            this.f33680Ilil = Integer.valueOf(i);
            return this;
        }

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public lLi1LL.IL1Iii mo16449IL(int i) {
            this.f33679ILil = Integer.valueOf(i);
            return this;
        }

        @Override // p256li1Ii1i.lLi1LL.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public lLi1LL.IL1Iii mo16450lLi1LL(long j) {
            this.f33678IL1Iii = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL) {
            lLi1LL lli1ll = (lLi1LL) obj;
            if (this.f33675ILil == lli1ll.mo16448lLi1LL() && this.f33674I1I == lli1ll.mo16447IL() && this.f19930IL == lli1ll.ILil() && this.f33676Ilil == lli1ll.I1I() && this.f19931lLi1LL == lli1ll.Ilil()) {
                return true;
            }
        }
        return false;
    }

    public IL1Iii(long j, int i, int i2, long j2, int i3) {
        this.f33675ILil = j;
        this.f33674I1I = i;
        this.f19930IL = i2;
        this.f33676Ilil = j2;
        this.f19931lLi1LL = i3;
    }

    @Override // p256li1Ii1i.lLi1LL
    public long I1I() {
        return this.f33676Ilil;
    }

    @Override // p256li1Ii1i.lLi1LL
    public int ILil() {
        return this.f19930IL;
    }

    @Override // p256li1Ii1i.lLi1LL
    public int Ilil() {
        return this.f19931lLi1LL;
    }

    @Override // p256li1Ii1i.lLi1LL
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int mo16447IL() {
        return this.f33674I1I;
    }

    public int hashCode() {
        long j = this.f33675ILil;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f33674I1I) * 1000003) ^ this.f19930IL) * 1000003;
        long j2 = this.f33676Ilil;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f19931lLi1LL;
    }

    @Override // p256li1Ii1i.lLi1LL
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long mo16448lLi1LL() {
        return this.f33675ILil;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f33675ILil + ", loadBatchSize=" + this.f33674I1I + ", criticalSectionEnterTimeoutMs=" + this.f19930IL + ", eventCleanUpAge=" + this.f33676Ilil + ", maxBlobByteSizePerRow=" + this.f19931lLi1LL + "}";
    }
}
