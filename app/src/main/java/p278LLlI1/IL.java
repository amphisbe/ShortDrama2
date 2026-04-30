package p278LLlI1;

import android.util.Log;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: 丨丨LLlI1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public I1I f34073I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ByteBuffer f34075ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f34074IL1Iii = new byte[256];

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f20420IL = 0;

    public void IL1Iii() {
        this.f34075ILil = null;
        this.f34073I1I = null;
    }

    public final void Lil() {
        this.f34075ILil = null;
        Arrays.fill(this.f34074IL1Iii, (byte) 0);
        this.f34073I1I = new I1I();
        this.f20420IL = 0;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m17155L11I(int i) {
        boolean z = false;
        while (!z && !ILil() && this.f34073I1I.f34063I1I <= i) {
            int iM17152IL = m17152IL();
            if (iM17152IL == 33) {
                int iM17152IL2 = m17152IL();
                if (iM17152IL2 == 1) {
                    m17159llL1ii();
                } else if (iM17152IL2 == 249) {
                    this.f34073I1I.f20406IL = new ILil();
                    m17161il();
                } else if (iM17152IL2 == 254) {
                    m17159llL1ii();
                } else if (iM17152IL2 != 255) {
                    m17159llL1ii();
                } else {
                    m17160lLi1LL();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f34074IL1Iii[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m17157lIiI();
                    } else {
                        m17159llL1ii();
                    }
                }
            } else if (iM17152IL == 44) {
                I1I i1i = this.f34073I1I;
                if (i1i.f20406IL == null) {
                    i1i.f20406IL = new ILil();
                }
                Ilil();
            } else if (iM17152IL != 59) {
                this.f34073I1I.f34066ILil = 1;
            } else {
                z = true;
            }
        }
    }

    public I1I I1I() {
        if (this.f34075ILil == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (ILil()) {
            return this.f34073I1I;
        }
        ILL();
        if (!ILil()) {
            m17153IiL();
            I1I i1i = this.f34073I1I;
            if (i1i.f34063I1I < 0) {
                i1i.f34066ILil = 1;
            }
        }
        return this.f34073I1I;
    }

    public final void ILL() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) m17152IL());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f34073I1I.f34066ILil = 1;
            return;
        }
        m17154Ll1();
        if (!this.f34073I1I.f20407IiL || ILil()) {
            return;
        }
        I1I i1i = this.f34073I1I;
        i1i.f34064IL1Iii = m17156iILLL1(i1i.f20409L11I);
        I1I i1i2 = this.f34073I1I;
        i1i2.f20408Ll1 = i1i2.f34064IL1Iii[i1i2.f20413il];
    }

    public final boolean ILil() {
        return this.f34073I1I.f34066ILil != 0;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final int m17151ILl() {
        return this.f34075ILil.getShort();
    }

    public final void Ilil() {
        this.f34073I1I.f20406IL.f34069IL1Iii = m17151ILl();
        this.f34073I1I.f20406IL.f34071ILil = m17151ILl();
        this.f34073I1I.f20406IL.f34068I1I = m17151ILl();
        this.f34073I1I.f20406IL.f20414IL = m17151ILl();
        int iM17152IL = m17152IL();
        boolean z = (iM17152IL & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM17152IL & 7) + 1);
        ILil iLil = this.f34073I1I.f20406IL;
        iLil.f34072Ilil = (iM17152IL & 64) != 0;
        if (z) {
            iLil.f34070ILL = m17156iILLL1(iPow);
        } else {
            iLil.f34070ILL = null;
        }
        this.f34073I1I.f20406IL.f20419il = this.f34075ILil.position();
        m17158lIlii();
        if (ILil()) {
            return;
        }
        I1I i1i = this.f34073I1I;
        i1i.f34063I1I++;
        i1i.f34067Ilil.add(i1i.f20406IL);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int m17152IL() {
        try {
            return this.f34075ILil.get() & 255;
        } catch (Exception unused) {
            this.f34073I1I.f34066ILil = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m17154Ll1() {
        this.f34073I1I.f20412lLi1LL = m17151ILl();
        this.f34073I1I.f20410iILLL1 = m17151ILl();
        int iM17152IL = m17152IL();
        I1I i1i = this.f34073I1I;
        i1i.f20407IiL = (iM17152IL & 128) != 0;
        i1i.f20409L11I = (int) Math.pow(2.0d, (iM17152IL & 7) + 1);
        this.f34073I1I.f20413il = m17152IL();
        this.f34073I1I.f34065ILL = m17152IL();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int[] m17156iILLL1(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f34075ILil.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i5] & 255);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f34073I1I.f34066ILil = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m17153IiL() {
        m17155L11I(Integer.MAX_VALUE);
    }

    public IL LlLI1(ByteBuffer byteBuffer) {
        Lil();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f34075ILil = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f34075ILil.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final void m17157lIiI() {
        do {
            m17160lLi1LL();
            byte[] bArr = this.f34074IL1Iii;
            if (bArr[0] == 1) {
                this.f34073I1I.f20411lIiI = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f20420IL <= 0) {
                return;
            }
        } while (!ILil());
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m17158lIlii() {
        m17152IL();
        m17159llL1ii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m17159llL1ii() {
        int iM17152IL;
        do {
            iM17152IL = m17152IL();
            this.f34075ILil.position(Math.min(this.f34075ILil.position() + iM17152IL, this.f34075ILil.limit()));
        } while (iM17152IL > 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m17160lLi1LL() {
        int iM17152IL = m17152IL();
        this.f20420IL = iM17152IL;
        if (iM17152IL > 0) {
            int i = 0;
            while (true) {
                try {
                    int i2 = this.f20420IL;
                    if (i < i2) {
                        int i3 = i2 - i;
                        this.f34075ILil.get(this.f34074IL1Iii, i, i3);
                        i += i3;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    Log.isLoggable("GifHeaderParser", 3);
                    this.f34073I1I.f34066ILil = 1;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m17161il() {
        m17152IL();
        int iM17152IL = m17152IL();
        ILil iLil = this.f34073I1I.f20406IL;
        int i = (iM17152IL & 28) >> 2;
        iLil.f20417iILLL1 = i;
        boolean z = true;
        if (i == 0) {
            iLil.f20417iILLL1 = 1;
        }
        if ((iM17152IL & 1) == 0) {
            z = false;
        }
        iLil.f20418lLi1LL = z;
        int iM17151ILl = m17151ILl();
        if (iM17151ILl < 2) {
            iM17151ILl = 10;
        }
        ILil iLil2 = this.f34073I1I.f20406IL;
        iLil2.f20416L11I = iM17151ILl * 10;
        iLil2.f20415IiL = m17152IL();
        m17152IL();
    }
}
