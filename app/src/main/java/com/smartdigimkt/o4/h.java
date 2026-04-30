package com.smartdigimkt.o4;

import android.util.SparseArray;
import com.smartdigimkt.o4.a;
import com.smartdigimkt.p4.f0;
import com.smartdigimkt.p4.x;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
class h {
    public static final String i = "cached_content_index.exi";
    private static final int j = 2;
    private static final int k = 1;
    private final HashMap<String, g> a;
    private final SparseArray<String> b;
    private final com.smartdigimkt.p4.b c;
    private final Cipher d;
    private final SecretKeySpec e;
    private final boolean f;
    private boolean g;
    private x h;

    public h(File file) {
        this(file, null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void h() throws Throwable {
        DataOutputStream dataOutputStream;
        Throwable th;
        IOException e;
        DataOutputStream dataOutputStream2 = null;
        DataOutputStream dataOutputStream3 = null;
        try {
            OutputStream outputStreamD = this.c.d();
            x xVar = this.h;
            if (xVar == null) {
                this.h = new x(outputStreamD);
            } else {
                xVar.a(outputStreamD);
            }
            dataOutputStream = new DataOutputStream(this.h);
            try {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.f ? 1 : 0);
                if (this.f) {
                    byte[] bArr = new byte[16];
                    new Random().nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        this.d.init(1, this.e, new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(this.h, this.d));
                    } catch (InvalidAlgorithmParameterException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e3) {
                        e = e3;
                        throw new IllegalStateException(e);
                    }
                }
            } catch (IOException e4) {
                e = e4;
                throw new a.C0827a(e);
            } catch (Throwable th2) {
                th = th2;
                f0.a(dataOutputStream);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (Throwable th3) {
            th = th3;
            Throwable th4 = th;
            dataOutputStream = dataOutputStream2;
            th = th4;
            f0.a(dataOutputStream);
            throw th;
        }
        try {
            try {
                dataOutputStream.writeInt(this.a.size());
                int iA = 0;
                for (g gVar : this.a.values()) {
                    gVar.a(dataOutputStream);
                    iA += gVar.a(2);
                }
                dataOutputStream.writeInt(iA);
                this.c.a(dataOutputStream);
                f0.a((Closeable) null);
            } catch (Throwable th5) {
                DataOutputStream dataOutputStream4 = dataOutputStream;
                th = th5;
                dataOutputStream2 = dataOutputStream4;
                Throwable th42 = th;
                dataOutputStream = dataOutputStream2;
                th = th42;
                f0.a(dataOutputStream);
                throw th;
            }
        } catch (IOException e6) {
            DataOutputStream dataOutputStream5 = dataOutputStream;
            e = e6;
            dataOutputStream3 = dataOutputStream5;
            IOException iOException = e;
            dataOutputStream = dataOutputStream3;
            e = iOException;
            throw new a.C0827a(e);
        }
    }

    public Collection<g> a() {
        return this.a.values();
    }

    public int b(String str) {
        return e(str).a;
    }

    public g c(String str) {
        return this.a.get(str);
    }

    public void d() {
        com.smartdigimkt.p4.a.b(!this.g);
        if (e()) {
            return;
        }
        this.c.a();
        this.a.clear();
        this.b.clear();
    }

    public g e(String str) {
        g gVar = this.a.get(str);
        return gVar == null ? a(str) : gVar;
    }

    public void f(String str) {
        g gVar = this.a.get(str);
        if (gVar == null || !gVar.c() || gVar.d()) {
            return;
        }
        this.a.remove(str);
        this.b.remove(gVar.a);
        this.g = true;
    }

    public h(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    private static Cipher b() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (f0.a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public String a(int i2) {
        return this.b.get(i2);
    }

    public Set<String> c() {
        return this.a.keySet();
    }

    public void g() throws Throwable {
        if (this.g) {
            h();
            this.g = false;
        }
    }

    public h(File file, byte[] bArr, boolean z) {
        this.f = z;
        if (bArr != null) {
            com.smartdigimkt.p4.a.a(bArr.length == 16);
            try {
                this.d = b();
                this.e = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            com.smartdigimkt.p4.a.b(!z);
            this.d = null;
            this.e = null;
        }
        this.a = new HashMap<>();
        this.b = new SparseArray<>();
        this.c = new com.smartdigimkt.p4.b(new File(file, "cached_content_index.exi"));
    }

    private boolean e() throws Throwable {
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(this.c.b());
            dataInputStream = new DataInputStream(bufferedInputStream);
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            int i2 = dataInputStream.readInt();
            if (i2 >= 0 && i2 <= 2) {
                if ((dataInputStream.readInt() & 1) != 0) {
                    if (this.d == null) {
                        f0.a((Closeable) dataInputStream);
                        return false;
                    }
                    byte[] bArr = new byte[16];
                    dataInputStream.readFully(bArr);
                    try {
                        this.d.init(2, this.e, new IvParameterSpec(bArr));
                        dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.d));
                    } catch (InvalidAlgorithmParameterException e) {
                        e = e;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    }
                } else if (this.f) {
                    this.g = true;
                }
                int i3 = dataInputStream.readInt();
                int iA = 0;
                for (int i4 = 0; i4 < i3; i4++) {
                    g gVarA = g.a(i2, dataInputStream);
                    a(gVarA);
                    iA += gVarA.a(i2);
                }
                int i5 = dataInputStream.readInt();
                boolean z = dataInputStream.read() == -1;
                if (i5 == iA && z) {
                    f0.a((Closeable) dataInputStream);
                    return true;
                }
                f0.a((Closeable) dataInputStream);
                return false;
            }
            f0.a((Closeable) dataInputStream);
            return false;
        } catch (IOException unused2) {
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                f0.a((Closeable) dataInputStream2);
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            if (dataInputStream2 != null) {
                f0.a((Closeable) dataInputStream2);
            }
            throw th;
        }
    }

    public void a(String str, k kVar) {
        if (e(str).a(kVar)) {
            this.g = true;
        }
    }

    private g a(String str) {
        g gVar = new g(a(this.b), str);
        a(gVar);
        this.g = true;
        return gVar;
    }

    public i d(String str) {
        g gVarC = c(str);
        return gVarC != null ? gVarC.a() : l.d;
    }

    public void f() {
        int size = this.a.size();
        String[] strArr = new String[size];
        this.a.keySet().toArray(strArr);
        for (int i2 = 0; i2 < size; i2++) {
            f(strArr[i2]);
        }
    }

    private void a(g gVar) {
        this.a.put(gVar.b, gVar);
        this.b.put(gVar.a, gVar.b);
    }

    public static int a(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i2 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i2 < size && i2 == sparseArray.keyAt(i2)) {
            i2++;
        }
        return i2;
    }
}
