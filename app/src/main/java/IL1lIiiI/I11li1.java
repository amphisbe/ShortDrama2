package IL1lIiiI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class I11li1 {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final int f195IL = IL1Iii.f196IiL * 64;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public ILil f21270I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f21271IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f21272ILil;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static int f21273Ilil = 0;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static final int f196IiL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static int f197iILLL1 = 0;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int f198lLi1LL = 2;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public long f21274I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public short f21275IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f21276ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long f199IL;

        static {
            int i = 2 + 8;
            f197iILLL1 = i;
            f196IiL = i + 8;
        }

        public IL1Iii(ILil iLil, long j) {
            this.f199IL = j;
            this.f21275IL1Iii = iLil.ILL(((long) f21273Ilil) + j);
            this.f21276ILil = iLil.m287L11I(((long) f198lLi1LL) + j);
            this.f21274I1I = iLil.m287L11I(((long) f197iILLL1) + j);
        }
    }

    public void I1I() {
        this.f21271IL1Iii.clear();
        for (IL1Iii iL1Iii : IL1Iii()) {
            this.f21271IL1Iii.put(Integer.valueOf(iL1Iii.f21275IL1Iii), iL1Iii);
        }
    }

    public final List IL1Iii() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 64; i++) {
            IL1Iii iL1IiiILil = ILil(i);
            if (i > 0 && iL1IiiILil.f21275IL1Iii == 0) {
                break;
            }
            arrayList.add(iL1IiiILil);
        }
        return arrayList;
    }

    public IL1Iii ILil(int i) {
        return new IL1Iii(this.f21270I1I, this.f21272ILil + ((long) (i * IL1Iii.f196IiL)));
    }

    public I11li1(ILil iLil, long j) {
        this.f21270I1I = iLil;
        this.f21272ILil = j;
    }
}
