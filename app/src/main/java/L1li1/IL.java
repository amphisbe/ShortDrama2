package L1li1;

import L1li1.llL1ii;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: renamed from: L1li1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IL extends llL1ii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Priority f22207I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f22208IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f22209ILil;

    /* JADX INFO: renamed from: L1li1.I丨L$ILil */
    public static final class ILil extends llL1ii.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public Priority f22210I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f22211IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public byte[] f22212ILil;

        @Override // L1li1.llL1ii.IL1Iii
        public llL1ii.IL1Iii I1I(byte[] bArr) {
            this.f22212ILil = bArr;
            return this;
        }

        @Override // L1li1.llL1ii.IL1Iii
        public llL1ii IL1Iii() {
            String str = "";
            if (this.f22211IL1Iii == null) {
                str = " backendName";
            }
            if (this.f22210I1I == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new IL(this.f22211IL1Iii, this.f22212ILil, this.f22210I1I);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // L1li1.llL1ii.IL1Iii
        public llL1ii.IL1Iii ILil(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f22211IL1Iii = str;
            return this;
        }

        @Override // L1li1.llL1ii.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public llL1ii.IL1Iii mo1667IL(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f22210I1I = priority;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof llL1ii) {
            llL1ii lll1ii = (llL1ii) obj;
            if (this.f22208IL1Iii.equals(lll1ii.ILil())) {
                if (Arrays.equals(this.f22209ILil, lll1ii instanceof IL ? ((IL) lll1ii).f22209ILil : lll1ii.I1I()) && this.f22207I1I.equals(lll1ii.mo1666IL())) {
                    return true;
                }
            }
        }
        return false;
    }

    public IL(String str, byte[] bArr, Priority priority) {
        this.f22208IL1Iii = str;
        this.f22209ILil = bArr;
        this.f22207I1I = priority;
    }

    @Override // L1li1.llL1ii
    public byte[] I1I() {
        return this.f22209ILil;
    }

    @Override // L1li1.llL1ii
    public String ILil() {
        return this.f22208IL1Iii;
    }

    @Override // L1li1.llL1ii
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Priority mo1666IL() {
        return this.f22207I1I;
    }

    public int hashCode() {
        return ((((this.f22208IL1Iii.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22209ILil)) * 1000003) ^ this.f22207I1I.hashCode();
    }
}
