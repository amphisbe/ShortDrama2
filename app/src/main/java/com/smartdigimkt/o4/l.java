package com.smartdigimkt.o4;

import androidx.annotation.Nullable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class l implements i {
    public static final l d = new l(Collections.EMPTY_MAP);
    private static final int e = 10485760;
    private int b;
    private final Map<String, byte[]> c;

    public static l a(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0 || i3 > e) {
                throw new IOException("Invalid value size: " + i3);
            }
            byte[] bArr = new byte[i3];
            dataInputStream.readFully(bArr);
            map.put(utf, bArr);
        }
        return new l(map);
    }

    @Override // com.smartdigimkt.o4.i
    public final boolean contains(String str) {
        return this.c.containsKey(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return a(((l) obj).c);
    }

    public int hashCode() {
        if (this.b == 0) {
            int iHashCode = 0;
            for (Map.Entry<String, byte[]> entry : this.c.entrySet()) {
                iHashCode += Arrays.hashCode(entry.getValue()) ^ entry.getKey().hashCode();
            }
            this.b = iHashCode;
        }
        return this.b;
    }

    private l(Map<String, byte[]> map) {
        this.c = Collections.unmodifiableMap(map);
    }

    public l a(k kVar) {
        Map<String, byte[]> mapA = a(this.c, kVar);
        return a(mapA) ? this : new l(mapA);
    }

    public void a(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.c.size());
        for (Map.Entry<String, byte[]> entry : this.c.entrySet()) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    @Override // com.smartdigimkt.o4.i
    public final byte[] a(String str, byte[] bArr) {
        if (!this.c.containsKey(str)) {
            return bArr;
        }
        byte[] bArr2 = this.c.get(str);
        return Arrays.copyOf(bArr2, bArr2.length);
    }

    @Override // com.smartdigimkt.o4.i
    public final String a(String str, String str2) {
        return this.c.containsKey(str) ? new String(this.c.get(str), Charset.forName("UTF-8")) : str2;
    }

    @Override // com.smartdigimkt.o4.i
    public final long a(String str, long j) {
        return this.c.containsKey(str) ? ByteBuffer.wrap(this.c.get(str)).getLong() : j;
    }

    private boolean a(Map<String, byte[]> map) {
        if (this.c.size() != map.size()) {
            return false;
        }
        for (Map.Entry<String, byte[]> entry : this.c.entrySet()) {
            if (!Arrays.equals(entry.getValue(), map.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    private static Map<String, byte[]> a(Map<String, byte[]> map, k kVar) {
        HashMap map2 = new HashMap(map);
        a((HashMap<String, byte[]>) map2, kVar.b());
        a((HashMap<String, byte[]>) map2, kVar.a());
        return map2;
    }

    private static void a(HashMap<String, byte[]> map, List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            map.remove(list.get(i));
        }
    }

    private static void a(HashMap<String, byte[]> map, Map<String, Object> map2) {
        for (String str : map2.keySet()) {
            byte[] bArrA = a(map2.get(str));
            if (bArrA.length <= e) {
                map.put(str, bArrA);
            } else {
                throw new IllegalArgumentException(String.format("The size of %s (%d) is greater than maximum allowed: %d", str, Integer.valueOf(bArrA.length), Integer.valueOf(e)));
            }
        }
    }

    private static byte[] a(Object obj) {
        if (obj instanceof Long) {
            return ByteBuffer.allocate(8).putLong(((Long) obj).longValue()).array();
        }
        if (obj instanceof String) {
            return ((String) obj).getBytes(Charset.forName("UTF-8"));
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        throw new IllegalArgumentException();
    }
}
