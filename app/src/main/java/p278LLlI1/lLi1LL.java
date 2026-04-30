package p278LLlI1;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import p278LLlI1.IL1Iii;

/* JADX INFO: renamed from: 丨丨LLlI1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL implements IL1Iii {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static final String f34076I11li1 = "l丨Li1LL";

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii.InterfaceC1148IL1Iii f34077I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int[] f34078IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public int f34079ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int[] f34080ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f20421ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public byte[] f34081Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ByteBuffer f20422IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public byte[] f20423IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f34082Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public int f34083LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public I1I f20424Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public byte[] f20425L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public Boolean f34084iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public Bitmap.Config f34085iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public byte[] f20426iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Bitmap f20427lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f20428lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f20429llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public short[] f20430lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int[] f20431il;

    public lLi1LL(IL1Iii.InterfaceC1148IL1Iii interfaceC1148IL1Iii, I1I i1i, ByteBuffer byteBuffer, int i) {
        this(interfaceC1148IL1Iii);
        m17167llL1ii(i1i, byteBuffer, i);
    }

    @Override // p278LLlI1.IL1Iii
    public void ILil() {
        this.f34079ILL = -1;
    }

    @Override // p278LLlI1.IL1Iii
    public synchronized Bitmap Ilil() {
        try {
            if (this.f20424Ll1.f34063I1I <= 0 || this.f34079ILL < 0) {
                if (Log.isLoggable(f34076I11li1, 3)) {
                    int i = this.f20424Ll1.f34063I1I;
                }
                this.f34082Lil = 1;
            }
            int i2 = this.f34082Lil;
            if (i2 != 1 && i2 != 2) {
                this.f34082Lil = 0;
                if (this.f34081Ilil == null) {
                    this.f34081Ilil = this.f34077I1I.IL1Iii(255);
                }
                ILil iLil = (ILil) this.f20424Ll1.f34067Ilil.get(this.f34079ILL);
                int i3 = this.f34079ILL - 1;
                ILil iLil2 = i3 >= 0 ? (ILil) this.f20424Ll1.f34067Ilil.get(i3) : null;
                int[] iArr = iLil.f34070ILL;
                if (iArr == null) {
                    iArr = this.f20424Ll1.f34064IL1Iii;
                }
                this.f34078IL1Iii = iArr;
                if (iArr == null) {
                    Log.isLoggable(f34076I11li1, 3);
                    this.f34082Lil = 1;
                    return null;
                }
                if (iLil.f20418lLi1LL) {
                    System.arraycopy(iArr, 0, this.f34080ILil, 0, iArr.length);
                    int[] iArr2 = this.f34080ILil;
                    this.f34078IL1Iii = iArr2;
                    iArr2[iLil.f20415IiL] = 0;
                    if (iLil.f20417iILLL1 == 2 && this.f34079ILL == 0) {
                        this.f34084iIi1 = Boolean.TRUE;
                    }
                }
                return m17166lIlii(iLil, iLil2);
            }
            Log.isLoggable(f34076I11li1, 3);
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int m17164L11I(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f34083LlLI1 + i; i9++) {
            byte[] bArr = this.f20425L11I;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f34078IL1Iii[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f34083LlLI1 + i11; i12++) {
            byte[] bArr2 = this.f20425L11I;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f34078IL1Iii[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    @Override // p278LLlI1.IL1Iii
    public void clear() {
        this.f20424Ll1 = null;
        byte[] bArr = this.f20425L11I;
        if (bArr != null) {
            this.f34077I1I.Ilil(bArr);
        }
        int[] iArr = this.f20431il;
        if (iArr != null) {
            this.f34077I1I.mo2220lLi1LL(iArr);
        }
        Bitmap bitmap = this.f20427lIiI;
        if (bitmap != null) {
            this.f34077I1I.I1I(bitmap);
        }
        this.f20427lIiI = null;
        this.f20422IL = null;
        this.f34084iIi1 = null;
        byte[] bArr2 = this.f34081Ilil;
        if (bArr2 != null) {
            this.f34077I1I.Ilil(bArr2);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public synchronized void m17167llL1ii(I1I i1i, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.f34082Lil = 0;
            this.f20424Ll1 = i1i;
            this.f34079ILL = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f20422IL = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f20422IL.order(ByteOrder.LITTLE_ENDIAN);
            this.f20421ILl = false;
            Iterator it = i1i.f34067Ilil.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ILil) it.next()).f20417iILLL1 == 3) {
                    this.f20421ILl = true;
                    break;
                }
            }
            this.f34083LlLI1 = iHighestOneBit;
            int i2 = i1i.f20412lLi1LL;
            this.f20428lIlii = i2 / iHighestOneBit;
            int i3 = i1i.f20410iILLL1;
            this.f20429llL1ii = i3 / iHighestOneBit;
            this.f20425L11I = this.f34077I1I.IL1Iii(i2 * i3);
            this.f20431il = this.f34077I1I.mo2219IL(this.f20428lIlii * this.f20429llL1ii);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p278LLlI1.IL1Iii
    public int I1I() {
        return this.f34079ILL;
    }

    @Override // p278LLlI1.IL1Iii
    public void IL1Iii(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f34085iIlLiL = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public final void ILL(ILil iLil) {
        ILil iLil2 = iLil;
        int[] iArr = this.f20431il;
        int i = iLil2.f20414IL;
        int i2 = iLil2.f34071ILil;
        int i3 = iLil2.f34068I1I;
        int i4 = iLil2.f34069IL1Iii;
        boolean z = this.f34079ILL == 0;
        int i5 = this.f20428lIlii;
        byte[] bArr = this.f20425L11I;
        int[] iArr2 = this.f34078IL1Iii;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = iLil2.f34068I1I * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int[] iArr3 = iArr;
                int i13 = b2 & 255;
                if (i13 != b) {
                    int i14 = iArr2[i13];
                    if (i14 != 0) {
                        iArr3[i12] = i14;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                iArr = iArr3;
            }
            i6++;
            iLil2 = iLil;
        }
        Boolean bool = this.f34084iIi1;
        this.f34084iIi1 = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f34084iIi1 == null && z && b != -1));
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Bitmap m17162ILl() {
        Boolean bool = this.f34084iIi1;
        Bitmap bitmapILil = this.f34077I1I.ILil(this.f20428lIlii, this.f20429llL1ii, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f34085iIlLiL);
        bitmapILil.setHasAlpha(true);
        return bitmapILil;
    }

    @Override // p278LLlI1.IL1Iii
    /* JADX INFO: renamed from: I丨L */
    public int mo17147IL() {
        return this.f20422IL.limit() + this.f20425L11I.length + (this.f20431il.length * 4);
    }

    @Override // p278LLlI1.IL1Iii
    /* JADX INFO: renamed from: I丨iL */
    public int mo17148IiL() {
        int i;
        if (this.f20424Ll1.f34063I1I <= 0 || (i = this.f34079ILL) < 0) {
            return 0;
        }
        return m17165lIiI(i);
    }

    public final int LlLI1() {
        return this.f20422IL.get() & 255;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m17163Ll1(ILil iLil) {
        int i;
        int i2;
        byte[] bArr;
        short s;
        lLi1LL lli1ll = this;
        if (iLil != null) {
            lli1ll.f20422IL.position(iLil.f20419il);
        }
        if (iLil == null) {
            I1I i1i = lli1ll.f20424Ll1;
            i = i1i.f20412lLi1LL;
            i2 = i1i.f20410iILLL1;
        } else {
            i = iLil.f34068I1I;
            i2 = iLil.f20414IL;
        }
        int i3 = i * i2;
        byte[] bArr2 = lli1ll.f20425L11I;
        if (bArr2 == null || bArr2.length < i3) {
            lli1ll.f20425L11I = lli1ll.f34077I1I.IL1Iii(i3);
        }
        byte[] bArr3 = lli1ll.f20425L11I;
        if (lli1ll.f20430lLi1LL == null) {
            lli1ll.f20430lLi1LL = new short[4096];
        }
        short[] sArr = lli1ll.f20430lLi1LL;
        if (lli1ll.f20426iILLL1 == null) {
            lli1ll.f20426iILLL1 = new byte[4096];
        }
        byte[] bArr4 = lli1ll.f20426iILLL1;
        if (lli1ll.f20423IiL == null) {
            lli1ll.f20423IiL = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        byte[] bArr5 = lli1ll.f20423IiL;
        int iLlLI1 = lli1ll.LlLI1();
        int i4 = 1 << iLlLI1;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iLlLI1 + 1;
        int i8 = (1 << i7) - 1;
        byte b = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            sArr[i9] = 0;
            bArr4[i9] = (byte) i9;
        }
        byte[] bArr6 = lli1ll.f34081Ilil;
        int i10 = i7;
        int i11 = i6;
        int i12 = i8;
        int i13 = 0;
        int iLil2 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        while (true) {
            if (i13 >= i3) {
                break;
            }
            if (iLil2 == 0) {
                iLil2 = lli1ll.Lil();
                if (iLil2 <= 0) {
                    lli1ll.f34082Lil = 3;
                    break;
                }
                i14 = b;
            }
            i16 += (bArr6[i14] & 255) << i15;
            i14++;
            iLil2--;
            int i21 = i15 + 8;
            int i22 = i11;
            int i23 = i10;
            int i24 = i20;
            short[] sArr2 = sArr;
            int i25 = i18;
            while (true) {
                bArr = bArr4;
                if (i21 < i23) {
                    i11 = i22;
                    i18 = i25;
                    break;
                }
                int i26 = i16 & i12;
                i16 >>= i23;
                i21 -= i23;
                if (i26 == i4) {
                    i23 = i7;
                    i22 = i6;
                    i12 = i8;
                    bArr4 = bArr;
                    i24 = -1;
                } else {
                    if (i26 == i5) {
                        i18 = i25;
                        i11 = i22;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i24 == -1) {
                        bArr3[i17] = bArr[i26];
                        i17++;
                        i13++;
                        i24 = i26;
                        i25 = i24;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i26 >= i22) {
                            bArr7[i19] = (byte) i25;
                            i19++;
                            s = i24;
                        } else {
                            s = i26;
                        }
                        while (s >= i4) {
                            bArr7[i19] = bArr[s];
                            i19++;
                            s = sArr2[s];
                        }
                        int i27 = bArr[s] & 255;
                        byte b2 = (byte) i27;
                        bArr3[i17] = b2;
                        while (true) {
                            i17++;
                            i13++;
                            if (i19 <= 0) {
                                break;
                            }
                            i19--;
                            bArr3[i17] = bArr7[i19];
                        }
                        if (i22 < 4096) {
                            sArr2[i22] = (short) i24;
                            bArr[i22] = b2;
                            i22++;
                            if ((i22 & i12) == 0 && i22 < 4096) {
                                i23++;
                                i12 += i22;
                            }
                        }
                        i24 = i26;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i25 = i27;
                    }
                }
            }
            i15 = i21;
            sArr = sArr2;
            bArr4 = bArr;
            b = 0;
            i20 = i24;
            i10 = i23;
            lli1ll = this;
        }
        Arrays.fill(bArr3, i17, i3, b);
    }

    @Override // p278LLlI1.IL1Iii
    public ByteBuffer getData() {
        return this.f20422IL;
    }

    @Override // p278LLlI1.IL1Iii
    /* JADX INFO: renamed from: iI丨LLL1 */
    public int mo17149iILLL1() {
        return this.f20424Ll1.f34063I1I;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m17165lIiI(int i) {
        if (i < 0) {
            return -1;
        }
        I1I i1i = this.f20424Ll1;
        if (i < i1i.f34063I1I) {
            return ((ILil) i1i.f34067Ilil.get(i)).f20416L11I;
        }
        return -1;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final Bitmap m17166lIlii(ILil iLil, ILil iLil2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f20431il;
        int i3 = 0;
        if (iLil2 == null) {
            Bitmap bitmap2 = this.f20427lIiI;
            if (bitmap2 != null) {
                this.f34077I1I.I1I(bitmap2);
            }
            this.f20427lIiI = null;
            Arrays.fill(iArr, 0);
        }
        if (iLil2 != null && iLil2.f20417iILLL1 == 3 && this.f20427lIiI == null) {
            Arrays.fill(iArr, 0);
        }
        if (iLil2 != null && (i2 = iLil2.f20417iILLL1) > 0) {
            if (i2 == 2) {
                if (!iLil.f20418lLi1LL) {
                    I1I i1i = this.f20424Ll1;
                    int i4 = i1i.f20408Ll1;
                    if (iLil.f34070ILL == null || i1i.f20413il != iLil.f20415IiL) {
                        i3 = i4;
                    }
                }
                int i5 = iLil2.f20414IL;
                int i6 = this.f34083LlLI1;
                int i7 = i5 / i6;
                int i8 = iLil2.f34071ILil / i6;
                int i9 = iLil2.f34068I1I / i6;
                int i10 = iLil2.f34069IL1Iii / i6;
                int i11 = this.f20428lIlii;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f20428lIlii;
                }
            } else if (i2 == 3 && (bitmap = this.f20427lIiI) != null) {
                int i16 = this.f20428lIlii;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f20429llL1ii);
            }
        }
        m17163Ll1(iLil);
        if (iLil.f34072Ilil || this.f34083LlLI1 != 1) {
            m17168il(iLil);
        } else {
            ILL(iLil);
        }
        if (this.f20421ILl && ((i = iLil.f20417iILLL1) == 0 || i == 1)) {
            if (this.f20427lIiI == null) {
                this.f20427lIiI = m17162ILl();
            }
            Bitmap bitmap3 = this.f20427lIiI;
            int i17 = this.f20428lIlii;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f20429llL1ii);
        }
        Bitmap bitmapM17162ILl = m17162ILl();
        int i18 = this.f20428lIlii;
        bitmapM17162ILl.setPixels(iArr, 0, i18, 0, 0, i18, this.f20429llL1ii);
        return bitmapM17162ILl;
    }

    @Override // p278LLlI1.IL1Iii
    /* JADX INFO: renamed from: l丨Li1LL */
    public void mo17150lLi1LL() {
        this.f34079ILL = (this.f34079ILL + 1) % this.f20424Ll1.f34063I1I;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m17168il(ILil iLil) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.f20431il;
        int i5 = iLil.f20414IL;
        int i6 = this.f34083LlLI1;
        int i7 = i5 / i6;
        int i8 = iLil.f34071ILil / i6;
        int i9 = iLil.f34068I1I / i6;
        int i10 = iLil.f34069IL1Iii / i6;
        boolean z = this.f34079ILL == 0;
        int i11 = this.f20428lIlii;
        int i12 = this.f20429llL1ii;
        byte[] bArr = this.f20425L11I;
        int[] iArr2 = this.f34078IL1Iii;
        Boolean bool = this.f34084iIi1;
        int i13 = 8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        while (i15 < i7) {
            int[] iArr3 = iArr;
            if (iLil.f34072Ilil) {
                if (i14 >= i7) {
                    int i17 = i16 + 1;
                    i = i7;
                    if (i17 == 2) {
                        i16 = i17;
                        i14 = 4;
                    } else if (i17 == 3) {
                        i16 = i17;
                        i13 = 4;
                        i14 = 2;
                    } else if (i17 != 4) {
                        i16 = i17;
                    } else {
                        i16 = i17;
                        i14 = 1;
                        i13 = 2;
                    }
                } else {
                    i = i7;
                }
                i2 = i14 + i13;
            } else {
                i = i7;
                i2 = i14;
                i14 = i15;
            }
            int i18 = i14 + i8;
            boolean z2 = i6 == 1;
            if (i18 < i12) {
                int i19 = i18 * i11;
                int i20 = i19 + i10;
                int i21 = i20 + i9;
                int i22 = i19 + i11;
                if (i22 < i21) {
                    i21 = i22;
                }
                i3 = i2;
                int i23 = i15 * i6 * iLil.f34068I1I;
                if (z2) {
                    int i24 = i20;
                    while (i24 < i21) {
                        int i25 = i24;
                        int i26 = iArr2[bArr[i23] & 255];
                        if (i26 != 0) {
                            iArr3[i25] = i26;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i6;
                        i24 = i25 + 1;
                    }
                } else {
                    int i27 = ((i21 - i20) * i6) + i23;
                    i4 = i6;
                    int i28 = i20;
                    while (i28 < i21) {
                        int i29 = i21;
                        int iM17164L11I = m17164L11I(i23, i27, iLil.f34068I1I);
                        if (iM17164L11I != 0) {
                            iArr3[i28] = iM17164L11I;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i4;
                        i28++;
                        i21 = i29;
                    }
                    i15++;
                    i6 = i4;
                    iArr = iArr3;
                    i7 = i;
                    i14 = i3;
                }
            } else {
                i3 = i2;
            }
            i4 = i6;
            i15++;
            i6 = i4;
            iArr = iArr3;
            i7 = i;
            i14 = i3;
        }
        if (this.f34084iIi1 == null) {
            this.f34084iIi1 = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public lLi1LL(IL1Iii.InterfaceC1148IL1Iii interfaceC1148IL1Iii) {
        this.f34080ILil = new int[256];
        this.f34085iIlLiL = Bitmap.Config.ARGB_8888;
        this.f34077I1I = interfaceC1148IL1Iii;
        this.f20424Ll1 = new I1I();
    }

    public final int Lil() {
        int iLlLI1 = LlLI1();
        if (iLlLI1 <= 0) {
            return iLlLI1;
        }
        ByteBuffer byteBuffer = this.f20422IL;
        byteBuffer.get(this.f34081Ilil, 0, Math.min(iLlLI1, byteBuffer.remaining()));
        return iLlLI1;
    }
}
