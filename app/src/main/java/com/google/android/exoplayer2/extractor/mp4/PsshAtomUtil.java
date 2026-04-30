package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.container.Mp4Box;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.thinkup.core.common.n.mo;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class PsshAtomUtil {
    private static final String TAG = "PsshAtomUtil";

    public static class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final byte[] f25722I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final UUID f25723IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f25724ILil;

        public IL1Iii(UUID uuid, int i, byte[] bArr) {
            this.f25723IL1Iii = uuid;
            this.f25724ILil = i;
            this.f25722I1I = bArr;
        }
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable byte[] bArr) {
        return buildPsshAtom(uuid, null, bArr);
    }

    public static byte[] buildPsshAtom(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(Mp4Box.TYPE_pssh);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    @Nullable
    private static IL1Iii parsePsshAtom(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.limit() < 32) {
            return null;
        }
        parsableByteArray.setPosition(0);
        if (parsableByteArray.readInt() != parsableByteArray.bytesLeft() + 4 || parsableByteArray.readInt() != 1886614376) {
            return null;
        }
        int iI1I = com.google.android.exoplayer2.extractor.mp4.IL1Iii.I1I(parsableByteArray.readInt());
        if (iI1I > 1) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Unsupported pssh version: ");
            sb.append(iI1I);
            Log.w(TAG, sb.toString());
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
        if (iI1I == 1) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedIntToInt() * 16);
        }
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        if (unsignedIntToInt != parsableByteArray.bytesLeft()) {
            return null;
        }
        byte[] bArr2 = new byte[unsignedIntToInt];
        parsableByteArray.readBytes(bArr2, 0, unsignedIntToInt);
        return new IL1Iii(uuid, iI1I, bArr2);
    }

    private PsshAtomUtil() {
    }

    public static boolean isPsshAtom(byte[] bArr) {
        if (parsePsshAtom(bArr) != null) {
            return true;
        }
        return false;
    }

    @Nullable
    public static byte[] parseSchemeSpecificData(byte[] bArr, UUID uuid) {
        IL1Iii psshAtom = parsePsshAtom(bArr);
        if (psshAtom == null) {
            return null;
        }
        if (uuid.equals(psshAtom.f25723IL1Iii)) {
            return psshAtom.f25722I1I;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(psshAtom.f25723IL1Iii);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb.append("UUID mismatch. Expected: ");
        sb.append(strValueOf);
        sb.append(", got: ");
        sb.append(strValueOf2);
        sb.append(mo.ono);
        Log.w(TAG, sb.toString());
        return null;
    }

    @Nullable
    public static UUID parseUuid(byte[] bArr) {
        IL1Iii psshAtom = parsePsshAtom(bArr);
        if (psshAtom != null) {
            return psshAtom.f25723IL1Iii;
        }
        return null;
    }

    public static int parseVersion(byte[] bArr) {
        IL1Iii psshAtom = parsePsshAtom(bArr);
        if (psshAtom != null) {
            return psshAtom.f25724ILil;
        }
        return -1;
    }
}
