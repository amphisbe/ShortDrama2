package p009IL11L;

import java.util.Arrays;
import p009IL11L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL1Iii extends lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Iterable f21249IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f21250ILil;

    public static final class ILil extends lLi1LL.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Iterable f21251IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public byte[] f21252ILil;

        @Override // p009IL11L.lLi1LL.IL1Iii
        public lLi1LL.IL1Iii I1I(byte[] bArr) {
            this.f21252ILil = bArr;
            return this;
        }

        @Override // p009IL11L.lLi1LL.IL1Iii
        public lLi1LL IL1Iii() {
            String str = "";
            if (this.f21251IL1Iii == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new IL1Iii(this.f21251IL1Iii, this.f21252ILil);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p009IL11L.lLi1LL.IL1Iii
        public lLi1LL.IL1Iii ILil(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f21251IL1Iii = iterable;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lLi1LL) {
            lLi1LL lli1ll = (lLi1LL) obj;
            if (this.f21249IL1Iii.equals(lli1ll.ILil())) {
                if (Arrays.equals(this.f21250ILil, lli1ll instanceof IL1Iii ? ((IL1Iii) lli1ll).f21250ILil : lli1ll.I1I())) {
                    return true;
                }
            }
        }
        return false;
    }

    public IL1Iii(Iterable iterable, byte[] bArr) {
        this.f21249IL1Iii = iterable;
        this.f21250ILil = bArr;
    }

    @Override // p009IL11L.lLi1LL
    public byte[] I1I() {
        return this.f21250ILil;
    }

    @Override // p009IL11L.lLi1LL
    public Iterable ILil() {
        return this.f21249IL1Iii;
    }

    public int hashCode() {
        return ((this.f21249IL1Iii.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21250ILil);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f21249IL1Iii + ", extras=" + Arrays.toString(this.f21250ILil) + "}";
    }
}
