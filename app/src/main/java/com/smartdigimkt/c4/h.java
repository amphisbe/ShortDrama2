package com.smartdigimkt.c4;

import androidx.annotation.Nullable;
import com.smartdigimkt.p4.s;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class h {
    private static final String a = "PsshAtomUtil";

    public static class a {
        private final UUID a;
        private final int b;
        private final byte[] c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.a = uuid;
            this.b = i;
            this.c = bArr;
        }
    }

    public static byte[] a(UUID uuid, @Nullable byte[] bArr) {
        return a(uuid, null, bArr);
    }

    public static byte[] a(UUID uuid, @Nullable UUID[] uuidArr, @Nullable byte[] bArr) {
        boolean z = uuidArr != null;
        int length = bArr != null ? bArr.length : 0;
        int length2 = length + 32;
        if (z) {
            length2 += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
        byteBufferAllocate.putInt(length2);
        byteBufferAllocate.putInt(com.smartdigimkt.c4.a.a0);
        byteBufferAllocate.putInt(z ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (z) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    private h() {
    }

    @Nullable
    public static UUID b(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA != null) {
            return aVarA.a;
        }
        return null;
    }

    public static int c(byte[] bArr) {
        a aVarA = a(bArr);
        if (aVarA != null) {
            return aVarA.b;
        }
        return -1;
    }

    @Nullable
    public static byte[] a(byte[] bArr, UUID uuid) {
        a aVarA = a(bArr);
        if (aVarA == null) {
            return null;
        }
        if (uuid == null || uuid.equals(aVarA.a)) {
            return aVarA.c;
        }
        uuid.toString();
        Objects.toString(aVarA.a);
        return null;
    }

    @Nullable
    private static a a(byte[] bArr) {
        int iC;
        s sVar = new s(bArr);
        if (sVar.d() < 32) {
            return null;
        }
        sVar.e(0);
        if (sVar.i() != sVar.a() + 4 || sVar.i() != com.smartdigimkt.c4.a.a0 || (iC = com.smartdigimkt.c4.a.c(sVar.i())) > 1) {
            return null;
        }
        UUID uuid = new UUID(sVar.t(), sVar.t());
        if (iC == 1) {
            sVar.f(sVar.B() * 16);
        }
        int iB = sVar.B();
        if (iB != sVar.a()) {
            return null;
        }
        byte[] bArr2 = new byte[iB];
        sVar.a(bArr2, 0, iB);
        return new a(uuid, iC, bArr2);
    }
}
