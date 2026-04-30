package L1li1;

import L1li1.LlLI1;
import p123iliiL.IL;
import p123iliiL.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class I1I extends LlLI1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f22169I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llL1ii f22170IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f22171ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final p123iliiL.I1I f22172Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IiL f1082IL;

    public static final class ILil extends LlLI1.IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public IL f22173I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public llL1ii f22174IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f22175ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public p123iliiL.I1I f22176Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IiL f1083IL;

        @Override // L1li1.LlLI1.IL1Iii
        public LlLI1.IL1Iii I1I(IL il2) {
            if (il2 == null) {
                throw new NullPointerException("Null event");
            }
            this.f22173I1I = il2;
            return this;
        }

        @Override // L1li1.LlLI1.IL1Iii
        public LlLI1 IL1Iii() {
            String str = "";
            if (this.f22174IL1Iii == null) {
                str = " transportContext";
            }
            if (this.f22175ILil == null) {
                str = str + " transportName";
            }
            if (this.f22173I1I == null) {
                str = str + " event";
            }
            if (this.f1083IL == null) {
                str = str + " transformer";
            }
            if (this.f22176Ilil == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new I1I(this.f22174IL1Iii, this.f22175ILil, this.f22173I1I, this.f1083IL, this.f22176Ilil);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // L1li1.LlLI1.IL1Iii
        public LlLI1.IL1Iii ILil(p123iliiL.I1I i1i) {
            if (i1i == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f22176Ilil = i1i;
            return this;
        }

        @Override // L1li1.LlLI1.IL1Iii
        public LlLI1.IL1Iii Ilil(llL1ii lll1ii) {
            if (lll1ii == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f22174IL1Iii = lll1ii;
            return this;
        }

        @Override // L1li1.LlLI1.IL1Iii
        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public LlLI1.IL1Iii mo1648IL(IiL iiL) {
            if (iiL == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f1083IL = iiL;
            return this;
        }

        @Override // L1li1.LlLI1.IL1Iii
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public LlLI1.IL1Iii mo1649lLi1LL(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f22175ILil = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LlLI1) {
            LlLI1 llLI1 = (LlLI1) obj;
            if (this.f22170IL1Iii.equals(llLI1.mo1647lLi1LL()) && this.f22171ILil.equals(llLI1.mo1646iILLL1()) && this.f22169I1I.equals(llLI1.I1I()) && this.f1082IL.equals(llLI1.Ilil()) && this.f22172Ilil.equals(llLI1.ILil())) {
                return true;
            }
        }
        return false;
    }

    public I1I(llL1ii lll1ii, String str, IL il2, IiL iiL, p123iliiL.I1I i1i) {
        this.f22170IL1Iii = lll1ii;
        this.f22171ILil = str;
        this.f22169I1I = il2;
        this.f1082IL = iiL;
        this.f22172Ilil = i1i;
    }

    @Override // L1li1.LlLI1
    public IL I1I() {
        return this.f22169I1I;
    }

    @Override // L1li1.LlLI1
    public p123iliiL.I1I ILil() {
        return this.f22172Ilil;
    }

    @Override // L1li1.LlLI1
    public IiL Ilil() {
        return this.f1082IL;
    }

    public int hashCode() {
        return ((((((((this.f22170IL1Iii.hashCode() ^ 1000003) * 1000003) ^ this.f22171ILil.hashCode()) * 1000003) ^ this.f22169I1I.hashCode()) * 1000003) ^ this.f1082IL.hashCode()) * 1000003) ^ this.f22172Ilil.hashCode();
    }

    @Override // L1li1.LlLI1
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String mo1646iILLL1() {
        return this.f22171ILil;
    }

    @Override // L1li1.LlLI1
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public llL1ii mo1647lLi1LL() {
        return this.f22170IL1Iii;
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f22170IL1Iii + ", transportName=" + this.f22171ILil + ", event=" + this.f22169I1I + ", transformer=" + this.f1082IL + ", encoding=" + this.f22172Ilil + "}";
    }
}
