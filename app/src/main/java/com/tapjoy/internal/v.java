package com.tapjoy.internal;

import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class v extends t {
    public static final u n = new u();
    public final StringReader b;
    public final ArrayList h;
    public int i;
    public String j;
    public String k;
    public int l;
    public int m;
    public final j0 a = new j0();
    public final char[] c = new char[1024];
    public int d = 0;
    public int e = 0;
    public int f = 1;
    public int g = 1;

    public final void a(int i) {
        e();
        if (this.i == i) {
            e();
            this.i = 0;
            this.k = null;
            this.j = null;
            return;
        }
        throw new IllegalStateException("Expected " + x.a(i) + " but was " + x.a(e()));
    }

    public final int b(boolean z) throws b0, EOFException {
        if (!z) {
            int iC = c();
            if (iC != 44 && iC != 59) {
                if (iC != 125) {
                    a("Unterminated object");
                    throw null;
                }
                this.i = 4;
                return 4;
            }
        } else {
            if (c() == 125) {
                this.i = 4;
                return 4;
            }
            this.d--;
        }
        int iC2 = c();
        if (iC2 != 34) {
            if (iC2 != 39) {
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
            a("Use JsonReader.setLenient(true) to accept malformed JSON");
            throw null;
        }
        this.j = a((char) iC2);
        w wVar = w.d;
        this.h.set(r0.size() - 1, wVar);
        this.i = 5;
        return 5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.k = null;
        this.i = 0;
        this.h.clear();
        this.h.add(w.h);
        this.b.close();
    }

    public final int c() throws b0, EOFException {
        while (true) {
            if (this.d >= this.e && !b(1)) {
                throw new EOFException("End of input");
            }
            char[] cArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            char c = cArr[i];
            if (c != '\t' && c != '\n' && c != '\r' && c != ' ') {
                if (c == '#') {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (c != '/' || (i2 == this.e && !b(1))) {
                    return c;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006b, code lost:
    
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.v.d():int");
    }

    public final int e() {
        int i = this.i;
        if (i != 0) {
            return i;
        }
        ArrayList arrayList = this.h;
        switch ((w) arrayList.get(arrayList.size() - 1)) {
            case a:
                return a(true);
            case b:
                return a(false);
            case c:
                return b(true);
            case d:
                int iC = c();
                if (iC == 58) {
                    w wVar = w.e;
                    ArrayList arrayList2 = this.h;
                    arrayList2.set(arrayList2.size() - 1, wVar);
                    return d();
                }
                if (iC != 61) {
                    a("Expected ':'");
                    throw null;
                }
                a("Use JsonReader.setLenient(true) to accept malformed JSON");
                throw null;
            case e:
                return b(false);
            case f:
                w wVar2 = w.g;
                ArrayList arrayList3 = this.h;
                arrayList3.set(arrayList3.size() - 1, wVar2);
                int iD = d();
                int i2 = this.i;
                if (i2 == 1 || i2 == 3) {
                    return iD;
                }
                throw new IOException("Expected JSON document to start with '[' or '{' but was ".concat(x.a(this.i)));
            case g:
                try {
                    d();
                    a("Expected EOF");
                    throw null;
                } catch (EOFException unused) {
                    this.i = 10;
                    return 10;
                }
            case h:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(v.class.getSimpleName());
        sb.append(" near ");
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(this.d, 20);
        sb2.append(this.c, this.d - iMin, iMin);
        sb2.append(this.c, this.d, Math.min(this.e - this.d, 20));
        sb.append((Object) sb2);
        return sb.toString();
    }

    public v(StringReader stringReader) {
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.add(w.f);
        this.b = stringReader;
    }

    public final int a(boolean z) throws b0, EOFException {
        if (z) {
            w wVar = w.b;
            this.h.set(r7.size() - 1, wVar);
        } else {
            int iC = c();
            if (iC != 44) {
                if (iC == 59) {
                    a("Use JsonReader.setLenient(true) to accept malformed JSON");
                    throw null;
                }
                if (iC == 93) {
                    this.i = 2;
                    return 2;
                }
                a("Unterminated array");
                throw null;
            }
        }
        int iC2 = c();
        if (iC2 != 44 && iC2 != 59) {
            if (iC2 != 93) {
                this.d--;
                return d();
            }
            if (z) {
                this.i = 2;
                return 2;
            }
        }
        a("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final boolean b(int i) throws IOException {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        while (true) {
            i2 = this.d;
            if (i5 >= i2) {
                break;
            }
            if (this.c[i5] == '\n') {
                this.f++;
                this.g = 1;
            } else {
                this.g++;
            }
            i5++;
        }
        int i6 = this.e;
        if (i6 != i2) {
            int i7 = i6 - i2;
            this.e = i7;
            char[] cArr = this.c;
            System.arraycopy(cArr, i2, cArr, 0, i7);
        } else {
            this.e = 0;
        }
        this.d = 0;
        do {
            StringReader stringReader = this.b;
            char[] cArr2 = this.c;
            int i8 = this.e;
            int i9 = stringReader.read(cArr2, i8, cArr2.length - i8);
            if (i9 == -1) {
                return false;
            }
            i3 = this.e + i9;
            this.e = i3;
            if (this.f == 1 && (i4 = this.g) == 1 && i3 > 0 && this.c[0] == 65279) {
                this.d++;
                this.g = i4 - 1;
            }
        } while (i3 < i);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b2, code lost:
    
        if (r1 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b4, code lost:
    
        r1 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b9, code lost:
    
        r1.append(r7.c, r2, r7.d - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(char r8) throws com.tapjoy.internal.b0 {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.v.a(char):java.lang.String");
    }

    public final void a(String str) throws b0 {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" at line ");
        int i = this.f;
        for (int i2 = 0; i2 < this.d; i2++) {
            if (this.c[i2] == '\n') {
                i++;
            }
        }
        sb.append(i);
        sb.append(" column ");
        int i3 = this.g;
        for (int i4 = 0; i4 < this.d; i4++) {
            i3 = this.c[i4] == '\n' ? 1 : i3 + 1;
        }
        sb.append(i3);
        throw new b0(sb.toString());
    }
}
