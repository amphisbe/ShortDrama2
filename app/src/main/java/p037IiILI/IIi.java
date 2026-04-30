package p037IiILI;

import android.util.Pair;
import androidx.mediarouter.media.MediaRouter;
import com.facebook.internal.security.OidcSecurityUtil;
import com.google.android.play.core.splitinstall.internal.zzf;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: I丨丨iILI.I丨Ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IIi {
    public static int ILil(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m1249IL(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unknown content digest algorthm: " + i);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m1250IiL(Map map, FileChannel fileChannel, long j, long j2, long j3, ByteBuffer byteBuffer) {
        if (map.isEmpty()) {
            throw new SecurityException("No digests provided");
        }
        C0030 c0030 = new C0030(fileChannel, 0L, j);
        C0030 c00302 = new C0030(fileChannel, j2, j3 - j2);
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        LIll.m1263IL(byteBufferDuplicate, j);
        IL1Iii iL1Iii = new IL1Iii(byteBufferDuplicate);
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        try {
            byte[][] bArrILL = ILL(iArr, new iIlLiL[]{c0030, c00302, iL1Iii});
            for (int i2 = 0; i2 < size; i2++) {
                int i3 = iArr[i2];
                if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i3)), bArrILL[i2])) {
                    throw new SecurityException(m1249IL(i3).concat(" digest of contents did not verify"));
                }
            }
        } catch (DigestException e) {
            throw new SecurityException("Failed to compute digest(s) of contents", e);
        }
    }

    public static int I1I(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED /* 259 */:
                return 1;
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
        }
    }

    public static X509Certificate[][] IL1Iii(String str) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            Pair pairI1I = LIll.I1I(randomAccessFile);
            if (pairI1I == null) {
                throw new zzf("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
            }
            ByteBuffer byteBuffer = (ByteBuffer) pairI1I.first;
            long jLongValue = ((Long) pairI1I.second).longValue();
            long j = (-20) + jLongValue;
            if (j >= 0) {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new zzf("ZIP64 APK not supported");
                }
            }
            long jIL1Iii = LIll.IL1Iii(byteBuffer);
            if (jIL1Iii >= jLongValue) {
                throw new zzf("ZIP Central Directory offset out of range: " + jIL1Iii + ". ZIP End of Central Directory offset: " + jLongValue);
            }
            if (LIll.ILil(byteBuffer) + jIL1Iii != jLongValue) {
                throw new zzf("ZIP Central Directory is not immediately followed by End of Central Directory");
            }
            if (jIL1Iii < 32) {
                throw new zzf("APK too small for APK Signing Block. ZIP Central Directory offset: " + jIL1Iii);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferAllocate.order(byteOrder);
            randomAccessFile.seek(jIL1Iii - ((long) byteBufferAllocate.capacity()));
            randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
            if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                throw new zzf("No APK Signing Block before ZIP Central Directory");
            }
            int i = 0;
            long j2 = byteBufferAllocate.getLong(0);
            if (j2 < byteBufferAllocate.capacity() || j2 > 2147483639) {
                throw new zzf("APK Signing Block size out of range: " + j2);
            }
            int i2 = (int) (8 + j2);
            long j3 = jIL1Iii - ((long) i2);
            if (j3 < 0) {
                throw new zzf("APK Signing Block offset out of range: " + j3);
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
            byteBufferAllocate2.order(byteOrder);
            randomAccessFile.seek(j3);
            randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
            long j4 = byteBufferAllocate2.getLong(0);
            if (j4 != j2) {
                throw new zzf("APK Signing Block sizes in header and footer do not match: " + j4 + " vs " + j2);
            }
            Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j3));
            ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
            long jLongValue2 = ((Long) pairCreate.second).longValue();
            if (byteBuffer2.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBuffer2.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBuffer2.capacity();
            if (iCapacity > byteBuffer2.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBuffer2.limit();
            int iPosition = byteBuffer2.position();
            try {
                byteBuffer2.position(0);
                byteBuffer2.limit(iCapacity);
                byteBuffer2.position(8);
                ByteBuffer byteBufferSlice = byteBuffer2.slice();
                byteBufferSlice.order(byteBuffer2.order());
                while (byteBufferSlice.hasRemaining()) {
                    i++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new zzf("Insufficient data to read size of APK Signing Block entry #" + i);
                    }
                    long j5 = byteBufferSlice.getLong();
                    if (j5 < 4 || j5 > 2147483647L) {
                        throw new zzf("APK Signing Block entry #" + i + " size out of range: " + j5);
                    }
                    int i3 = (int) j5;
                    int iPosition2 = byteBufferSlice.position() + i3;
                    if (i3 > byteBufferSlice.remaining()) {
                        throw new zzf("APK Signing Block entry #" + i + " size out of range: " + i3 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == 1896449818) {
                        X509Certificate[][] x509CertificateArrM1251Ll1 = m1251Ll1(randomAccessFile.getChannel(), new l1IIi1(Ilil(byteBufferSlice, i3 - 4), jLongValue2, jIL1Iii, jLongValue, byteBuffer, null));
                        randomAccessFile.close();
                        return x509CertificateArrM1251Ll1;
                    }
                    long j6 = jLongValue2;
                    byteBufferSlice.position(iPosition2);
                    jLongValue2 = j6;
                }
                throw new zzf("No APK Signature Scheme v2 block in APK Signing Block");
            } finally {
                byteBuffer2.position(0);
                byteBuffer2.limit(iLimit);
                byteBuffer2.position(iPosition);
            }
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[][] ILL(int[] iArr, iIlLiL[] iillilArr) throws DigestException {
        long j;
        int i;
        int length;
        char c;
        int i2;
        String str;
        int i3 = 0;
        int i4 = 0;
        long jZza = 0;
        while (true) {
            j = 1048576;
            i = 3;
            if (i4 >= 3) {
                break;
            }
            jZza += (iillilArr[i4].zza() + 1048575) / 1048576;
            i4++;
        }
        if (jZza >= 2097151) {
            throw new DigestException("Too many chunks: " + jZza);
        }
        byte[][] bArr = new byte[iArr.length][];
        int i5 = 0;
        while (true) {
            length = iArr.length;
            c = 5;
            i2 = 1;
            if (i5 >= length) {
                break;
            }
            int i6 = (int) jZza;
            byte[] bArr2 = new byte[(ILil(iArr[i5]) * i6) + 5];
            bArr2[0] = 90;
            m1253iILLL1(i6, bArr2, 1);
            bArr[i5] = bArr2;
            i5++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        int i7 = 0;
        while (true) {
            str = " digest not supported";
            if (i7 >= iArr.length) {
                break;
            }
            String strM1249IL = m1249IL(iArr[i7]);
            try {
                messageDigestArr[i7] = MessageDigest.getInstance(strM1249IL);
                i7++;
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(strM1249IL.concat(" digest not supported"), e);
            }
        }
        int i8 = 0;
        int i9 = 0;
        while (i8 < i) {
            iIlLiL iillil = iillilArr[i8];
            int i10 = i8;
            long jZza2 = iillil.zza();
            byte[][] bArr4 = bArr;
            long j2 = 0;
            while (jZza2 > 0) {
                int i11 = i9;
                String str2 = str;
                int iMin = (int) Math.min(jZza2, j);
                m1253iILLL1(iMin, bArr3, i2);
                for (int i12 = 0; i12 < length; i12++) {
                    messageDigestArr[i12].update(bArr3);
                }
                try {
                    iillil.zzb(messageDigestArr, j2, iMin);
                    int i13 = 0;
                    while (i13 < iArr.length) {
                        int i14 = iArr[i13];
                        byte[] bArr5 = bArr4[i13];
                        int iILil = ILil(i14);
                        char c2 = c;
                        MessageDigest messageDigest = messageDigestArr[i13];
                        int iDigest = messageDigest.digest(bArr5, (i11 * iILil) + 5, iILil);
                        if (iDigest != iILil) {
                            throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                        }
                        i13++;
                        c = c2;
                    }
                    long j3 = iMin;
                    j2 += j3;
                    jZza2 -= j3;
                    i9 = i11 + 1;
                    str = str2;
                    j = 1048576;
                    i2 = 1;
                } catch (IOException e2) {
                    throw new DigestException("Failed to digest chunk #" + i11 + " of section #" + i3, e2);
                }
            }
            i3++;
            i8 = i10 + 1;
            bArr = bArr4;
            j = 1048576;
            i = 3;
            i2 = 1;
        }
        byte[][] bArr6 = bArr;
        String str3 = str;
        byte[][] bArr7 = new byte[iArr.length][];
        for (int i15 = 0; i15 < iArr.length; i15++) {
            int i16 = iArr[i15];
            byte[] bArr8 = bArr6[i15];
            String strM1249IL2 = m1249IL(i16);
            try {
                bArr7[i15] = MessageDigest.getInstance(strM1249IL2).digest(bArr8);
            } catch (NoSuchAlgorithmException e3) {
                throw new RuntimeException(strM1249IL2.concat(str3), e3);
            }
        }
        return bArr7;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static X509Certificate[][] m1251Ll1(FileChannel fileChannel, l1IIi1 l1iii1) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer byteBufferM1254lLi1LL = m1254lLi1LL(l1iii1.f22004IL1Iii);
                int i = 0;
                while (byteBufferM1254lLi1LL.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(m1255il(m1254lLi1LL(byteBufferM1254lLi1LL), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                m1250IiL(map, fileChannel, l1iii1.f22005ILil, l1iii1.f22003I1I, l1iii1.f934IL, l1iii1.f22006Ilil);
                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1253iILLL1(int i, byte[] bArr, int i2) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }

    public static ByteBuffer Ilil(ByteBuffer byteBuffer, int i) {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (i2 >= iPosition && i2 <= iLimit) {
            byteBuffer.limit(i2);
            try {
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                byteBufferSlice.order(byteBuffer.order());
                byteBuffer.position(i2);
                return byteBufferSlice;
            } finally {
                byteBuffer.limit(iLimit);
            }
        }
        throw new BufferUnderflowException();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static byte[] m1252L11I(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i >= 0) {
            if (i <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i + ", available: " + byteBuffer.remaining());
        }
        throw new IOException("Negative length");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static ByteBuffer m1254lLi1LL(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i >= 0) {
                if (i <= byteBuffer.remaining()) {
                    return Ilil(byteBuffer, i);
                }
                throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i + ", remaining: " + byteBuffer.remaining());
            }
            throw new IllegalArgumentException("Negative length");
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static X509Certificate[] m1255il(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferM1254lLi1LL = m1254lLi1LL(byteBuffer);
        ByteBuffer byteBufferM1254lLi1LL2 = m1254lLi1LL(byteBuffer);
        byte[] bArrM1252L11I = m1252L11I(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrM1252L11I2 = null;
        byte[] bArrM1252L11I3 = null;
        int i = -1;
        int i2 = 0;
        while (byteBufferM1254lLi1LL2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferM1254lLi1LL3 = m1254lLi1LL(byteBufferM1254lLi1LL2);
                if (byteBufferM1254lLi1LL3.remaining() >= 8) {
                    int i3 = byteBufferM1254lLi1LL3.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (i3 != 513 && i3 != 514 && i3 != 769) {
                        switch (i3) {
                            case 257:
                            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED /* 259 */:
                            case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i != -1) {
                        int iI1I = I1I(i3);
                        int iI1I2 = I1I(i);
                        if (iI1I != 1 && iI1I2 == 1) {
                        }
                    }
                    bArrM1252L11I3 = m1252L11I(byteBufferM1254lLi1LL3);
                    i = i3;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #" + i2, e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #" + i2, e);
            }
        }
        if (i == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i != 513 && i != 514) {
            if (i != 769) {
                switch (i) {
                    case 257:
                    case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                    case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED /* 259 */:
                    case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                        str = "RSA";
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                }
            } else {
                str = "DSA";
            }
        } else {
            str = "EC";
        }
        if (i != 513) {
            if (i != 514) {
                if (i != 769) {
                    switch (i) {
                        case 257:
                            pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                            break;
                        case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_REMOVED /* 258 */:
                            pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                            break;
                        case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_CHANGED /* 259 */:
                            pairCreate = Pair.create(OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256, null);
                            break;
                        case MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_VOLUME_CHANGED /* 260 */:
                            pairCreate = Pair.create("SHA512withRSA", null);
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i))));
                    }
                } else {
                    pairCreate = Pair.create("SHA256withDSA", null);
                }
            } else {
                pairCreate = Pair.create("SHA512withECDSA", null);
            }
        } else {
            pairCreate = Pair.create("SHA256withECDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrM1252L11I));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferM1254lLi1LL);
            if (signature.verify(bArrM1252L11I3)) {
                byteBufferM1254lLi1LL.clear();
                ByteBuffer byteBufferM1254lLi1LL4 = m1254lLi1LL(byteBufferM1254lLi1LL);
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                while (byteBufferM1254lLi1LL4.hasRemaining()) {
                    i4++;
                    try {
                        ByteBuffer byteBufferM1254lLi1LL5 = m1254lLi1LL(byteBufferM1254lLi1LL4);
                        if (byteBufferM1254lLi1LL5.remaining() >= 8) {
                            int i5 = byteBufferM1254lLi1LL5.getInt();
                            arrayList2.add(Integer.valueOf(i5));
                            if (i5 == i) {
                                bArrM1252L11I2 = m1252L11I(byteBufferM1254lLi1LL5);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new IOException("Failed to parse digest record #" + i4, e);
                    } catch (BufferUnderflowException e4) {
                        e = e4;
                        throw new IOException("Failed to parse digest record #" + i4, e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int iI1I3 = I1I(i);
                    byte[] bArr = (byte[]) map.put(Integer.valueOf(iI1I3), bArrM1252L11I2);
                    if (bArr != null && !MessageDigest.isEqual(bArr, bArrM1252L11I2)) {
                        throw new SecurityException(m1249IL(iI1I3).concat(" contents digest does not match the digest specified by a preceding signer"));
                    }
                    ByteBuffer byteBufferM1254lLi1LL6 = m1254lLi1LL(byteBufferM1254lLi1LL);
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (byteBufferM1254lLi1LL6.hasRemaining()) {
                        i6++;
                        byte[] bArrM1252L11I4 = m1252L11I(byteBufferM1254lLi1LL6);
                        try {
                            arrayList3.add(new L1l((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM1252L11I4)), bArrM1252L11I4));
                        } catch (CertificateException e5) {
                            throw new SecurityException("Failed to decode certificate #" + i6, e5);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(bArrM1252L11I, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str2 + " signature", e);
        }
    }
}
