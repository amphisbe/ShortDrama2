package Li1l;

import L1li1.AbstractC1232ILl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final IL1Iii f22889Ilil = new C0060IL1Iii().ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ILil f22890I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22891IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final List f22892ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f1741IL;

    /* JADX INFO: renamed from: Li1l.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0060IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public lLi1LL f22894IL1Iii = null;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f22895ILil = new ArrayList();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public ILil f22893I1I = null;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f1742IL = "";

        public C0060IL1Iii I1I(String str) {
            this.f1742IL = str;
            return this;
        }

        public C0060IL1Iii IL1Iii(I1I i1i) {
            this.f22895ILil.add(i1i);
            return this;
        }

        public IL1Iii ILil() {
            return new IL1Iii(this.f22894IL1Iii, Collections.unmodifiableList(this.f22895ILil), this.f22893I1I, this.f1742IL);
        }

        public C0060IL1Iii Ilil(lLi1LL lli1ll) {
            this.f22894IL1Iii = lli1ll;
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C0060IL1Iii m2300IL(ILil iLil) {
            this.f22893I1I = iLil;
            return this;
        }
    }

    public static C0060IL1Iii Ilil() {
        return new C0060IL1Iii();
    }

    public List I1I() {
        return this.f22892ILil;
    }

    public String IL1Iii() {
        return this.f1741IL;
    }

    public ILil ILil() {
        return this.f22890I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL m2298IL() {
        return this.f22891IL1Iii;
    }

    public IL1Iii(lLi1LL lli1ll, List list, ILil iLil, String str) {
        this.f22891IL1Iii = lli1ll;
        this.f22892ILil = list;
        this.f22890I1I = iLil;
        this.f1741IL = str;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public byte[] m2299lLi1LL() {
        return AbstractC1232ILl.IL1Iii(this);
    }
}
