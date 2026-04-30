package p209IlL1ll1;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: renamed from: 丨IlL1ll1.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class C3766il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f33157I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public IL1Iii f33158IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public long f33160ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public TrackEncryptionBox f19284ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f33161Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long f19285IL;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f33163LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean f19287Ll1;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean f19291lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public long f19292llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f19293lLi1LL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public long[] f19289iILLL1 = new long[0];

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int[] f19286IiL = new int[0];

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int[] f19288L11I = new int[0];

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long[] f19294il = new long[0];

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public boolean[] f33159ILL = new boolean[0];

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean[] f19290lIiI = new boolean[0];

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final ParsableByteArray f33162Lil = new ParsableByteArray();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15664lLi1LL() {
        this.f33161Ilil = 0;
        this.f19292llL1ii = 0L;
        this.f19291lIlii = false;
        this.f19287Ll1 = false;
        this.f33163LlLI1 = false;
        this.f19284ILl = null;
    }

    public long I1I(int i) {
        return this.f19294il[i];
    }

    public void IL1Iii(ExtractorInput extractorInput) throws IOException {
        extractorInput.readFully(this.f33162Lil.getData(), 0, this.f33162Lil.limit());
        this.f33162Lil.setPosition(0);
        this.f33163LlLI1 = false;
    }

    public void ILil(ParsableByteArray parsableByteArray) {
        parsableByteArray.readBytes(this.f33162Lil.getData(), 0, this.f33162Lil.limit());
        this.f33162Lil.setPosition(0);
        this.f33163LlLI1 = false;
    }

    public void Ilil(int i, int i2) {
        this.f33161Ilil = i;
        this.f19293lLi1LL = i2;
        if (this.f19286IiL.length < i) {
            this.f19289iILLL1 = new long[i];
            this.f19286IiL = new int[i];
        }
        if (this.f19288L11I.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f19288L11I = new int[i3];
            this.f19294il = new long[i3];
            this.f33159ILL = new boolean[i3];
            this.f19290lIiI = new boolean[i3];
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15662IL(int i) {
        this.f33162Lil.reset(i);
        this.f19287Ll1 = true;
        this.f33163LlLI1 = true;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m15663iILLL1(int i) {
        return this.f19287Ll1 && this.f19290lIiI[i];
    }
}
