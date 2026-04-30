package com.tapjoy.internal;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class d {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.a.equals(((d) obj).a);
        }
        return false;
    }

    public final String toString() {
        return this.a;
    }

    public d(String str) {
        int length = str.length();
        if (str.matches("[A-Za-z0-9\\-_]*") && length >= 60 && (length & 3) == 0) {
            try {
                byte[] bArrDecode = Base64.decode(str, 8);
                int length2 = bArrDecode.length;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrDecode);
                byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                int length3 = bArrDecode.length - 4;
                int i = byteBufferWrap.getInt(length3);
                CRC32 crc32 = new CRC32();
                crc32.update(bArrDecode, 0, length3);
                if (i == ((int) crc32.getValue())) {
                    this.a = str;
                    this.d = new UUID(byteBufferWrap.getLong(0), byteBufferWrap.getLong(8)).toString();
                    byte b = byteBufferWrap.get(16);
                    this.b = b;
                    byte b2 = byteBufferWrap.get(17);
                    int[] iArr = new int[1];
                    System.arraycopy(y.a, 0, iArr, 0, 1);
                    int i2 = iArr[0];
                    if (i2 != 0) {
                        int i3 = 2 == b2 ? i2 : 0;
                        this.c = i3;
                        this.e = str.substring(24, 44);
                        if (b == 2 && i3 == 1) {
                            if (length2 < 57) {
                                throw new IllegalArgumentException("The given API key was invalid.");
                            }
                            return;
                        } else if (b == 1) {
                            return;
                        } else {
                            throw new IllegalArgumentException("The given API key was not supported.");
                        }
                    }
                    throw null;
                }
                throw new IllegalArgumentException("The given API key was invalid.");
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("The given API key was malformed.", e);
            }
        }
        throw new IllegalArgumentException("The given API key was malformed.");
    }
}
