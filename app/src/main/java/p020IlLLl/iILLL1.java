package p020IlLLl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import com.google.android.exoplayer2.upstream.cache.ContentMetadataMutations;
import com.google.android.exoplayer2.upstream.cache.DefaultContentMetadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.liIlil;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: IlL丨Ll.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final SparseBooleanArray f21778I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final HashMap f21779IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final SparseArray f21780ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public I1I f21781Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final SparseBooleanArray f609IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public I1I f610lLi1LL;

    /* JADX INFO: renamed from: IlL丨Ll.iI丨LLL1$I1I */
    public interface I1I {
        void IL1Iii(lLi1LL lli1ll, boolean z);

        void ILil(lLi1LL lli1ll);

        void delete() throws IOException;

        boolean exists() throws IOException;

        void initialize(long j);

        void load(HashMap<String, lLi1LL> map, SparseArray<String> sparseArray) throws IOException;

        void storeFully(HashMap<String, lLi1LL> map) throws IOException;

        void storeIncremental(HashMap<String, lLi1LL> map) throws IOException;
    }

    /* JADX INFO: renamed from: IlL丨Ll.iI丨LLL1$IL1Iii */
    public static final class IL1Iii implements I1I {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final String[] f21782Ilil = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f21783I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final DatabaseProvider f21784IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final SparseArray f21785ILil = new SparseArray();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public String f611IL;

        public final void I1I(SQLiteDatabase sQLiteDatabase, lLi1LL lli1ll) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            iILLL1.m1024lL(lli1ll.m1041IL(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(lli1ll.f21791IL1Iii));
            contentValues.put("key", lli1ll.f21792ILil);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) Assertions.checkNotNull(this.f611IL), null, contentValues);
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void IL1Iii(lLi1LL lli1ll, boolean z) {
            if (z) {
                this.f21785ILil.delete(lli1ll.f21791IL1Iii);
            } else {
                this.f21785ILil.put(lli1ll.f21791IL1Iii, null);
            }
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void ILil(lLi1LL lli1ll) {
            this.f21785ILil.put(lli1ll.f21791IL1Iii, lli1ll);
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final Cursor m1035IiL() {
            return this.f21784IL1Iii.getReadableDatabase().query((String) Assertions.checkNotNull(this.f611IL), f21782Ilil, null, null, null, null, null);
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void delete() throws DatabaseIOException {
            Ilil(this.f21784IL1Iii, (String) Assertions.checkNotNull(this.f21783I1I));
        }

        @Override // p020IlLLl.iILLL1.I1I
        public boolean exists() {
            return VersionTable.getVersion(this.f21784IL1Iii.getReadableDatabase(), 1, (String) Assertions.checkNotNull(this.f21783I1I)) != -1;
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void load(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
            Assertions.checkState(this.f21785ILil.size() == 0);
            try {
                if (VersionTable.getVersion(this.f21784IL1Iii.getReadableDatabase(), 1, (String) Assertions.checkNotNull(this.f21783I1I)) != 1) {
                    SQLiteDatabase writableDatabase = this.f21784IL1Iii.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m1037il(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorM1035IiL = m1035IiL();
                while (cursorM1035IiL.moveToNext()) {
                    try {
                        lLi1LL lli1ll = new lLi1LL(cursorM1035IiL.getInt(0), (String) Assertions.checkNotNull(cursorM1035IiL.getString(1)), iILLL1.iIi1(new DataInputStream(new ByteArrayInputStream(cursorM1035IiL.getBlob(2)))));
                        map.put(lli1ll.f21792ILil, lli1ll);
                        sparseArray.put(lli1ll.f21791IL1Iii, lli1ll.f21792ILil);
                    } finally {
                    }
                }
                cursorM1035IiL.close();
            } catch (SQLiteException e) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m1036lLi1LL(SQLiteDatabase sQLiteDatabase, int i) {
            sQLiteDatabase.delete((String) Assertions.checkNotNull(this.f611IL), "id = ?", new String[]{Integer.toString(i)});
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void storeFully(HashMap map) throws DatabaseIOException {
            try {
                SQLiteDatabase writableDatabase = this.f21784IL1Iii.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m1037il(writableDatabase);
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        I1I(writableDatabase, (lLi1LL) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f21785ILil.clear();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void storeIncremental(HashMap map) throws DatabaseIOException {
            if (this.f21785ILil.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f21784IL1Iii.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.f21785ILil.size(); i++) {
                    try {
                        lLi1LL lli1ll = (lLi1LL) this.f21785ILil.valueAt(i);
                        if (lli1ll == null) {
                            m1036lLi1LL(writableDatabase, this.f21785ILil.keyAt(i));
                        } else {
                            I1I(writableDatabase, lli1ll);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f21785ILil.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public final void m1037il(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            VersionTable.setVersion(sQLiteDatabase, 1, (String) Assertions.checkNotNull(this.f21783I1I), 1);
            m1034iILLL1(sQLiteDatabase, (String) Assertions.checkNotNull(this.f611IL));
            String str = this.f611IL;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("CREATE TABLE ");
            sb.append(str);
            sb.append(" ");
            sb.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb.toString());
        }

        public IL1Iii(DatabaseProvider databaseProvider) {
            this.f21784IL1Iii = databaseProvider;
        }

        public static void Ilil(DatabaseProvider databaseProvider, String str) throws DatabaseIOException {
            try {
                String strM1033L11I = m1033L11I(str);
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.removeVersion(writableDatabase, 1, str);
                    m1034iILLL1(writableDatabase, strM1033L11I);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static void m1032IL(DatabaseProvider databaseProvider, long j) throws DatabaseIOException {
            Ilil(databaseProvider, Long.toHexString(j));
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public static String m1033L11I(String str) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                return "ExoPlayerCacheIndex".concat(strValueOf);
            }
            return new String("ExoPlayerCacheIndex");
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static void m1034iILLL1(SQLiteDatabase sQLiteDatabase, String str) {
            String str2;
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() != 0) {
                str2 = "DROP TABLE IF EXISTS ".concat(strValueOf);
            } else {
                str2 = new String("DROP TABLE IF EXISTS ");
            }
            sQLiteDatabase.execSQL(str2);
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void initialize(long j) {
            String hexString = Long.toHexString(j);
            this.f21783I1I = hexString;
            this.f611IL = m1033L11I(hexString);
        }
    }

    /* JADX INFO: renamed from: IlL丨Ll.iI丨LLL1$ILil */
    public static class ILil implements I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final SecretKeySpec f21786I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final boolean f21787IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Cipher f21788ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public final AtomicFile f21789Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final SecureRandom f612IL;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public C1201il f613iILLL1;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f614lLi1LL;

        @Override // p020IlLLl.iILLL1.I1I
        public void IL1Iii(lLi1LL lli1ll, boolean z) {
            this.f614lLi1LL = true;
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void ILil(lLi1LL lli1ll) {
            this.f614lLi1LL = true;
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
        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final void m1039iILLL1(HashMap map) throws Throwable {
            DataOutputStream dataOutputStream = null;
            try {
                OutputStream outputStreamStartWrite = this.f21789Ilil.startWrite();
                C1201il c1201il = this.f613iILLL1;
                if (c1201il == null) {
                    this.f613iILLL1 = new C1201il(outputStreamStartWrite);
                } else {
                    c1201il.ILil(outputStreamStartWrite);
                }
                C1201il c1201il2 = this.f613iILLL1;
                DataOutputStream dataOutputStream2 = new DataOutputStream(c1201il2);
                try {
                    dataOutputStream2.writeInt(2);
                    int iI1I = 0;
                    dataOutputStream2.writeInt(this.f21787IL1Iii ? 1 : 0);
                    if (this.f21787IL1Iii) {
                        byte[] bArr = new byte[16];
                        ((SecureRandom) Util.castNonNull(this.f612IL)).nextBytes(bArr);
                        dataOutputStream2.write(bArr);
                        try {
                            ((Cipher) Util.castNonNull(this.f21788ILil)).init(1, (Key) Util.castNonNull(this.f21786I1I), new IvParameterSpec(bArr));
                            dataOutputStream2.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(c1201il2, this.f21788ILil));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream2.writeInt(map.size());
                    for (lLi1LL lli1ll : map.values()) {
                        m1040lLi1LL(lli1ll, dataOutputStream2);
                        iI1I += I1I(lli1ll, 2);
                    }
                    dataOutputStream2.writeInt(iI1I);
                    this.f21789Ilil.endWrite(dataOutputStream2);
                    Util.closeQuietly(null);
                } catch (Throwable th) {
                    th = th;
                    dataOutputStream = dataOutputStream2;
                    Util.closeQuietly(dataOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void initialize(long j) {
        }

        public final int I1I(lLi1LL lli1ll, int i) {
            int i2;
            int iHashCode;
            int iHashCode2 = (lli1ll.f21791IL1Iii * 31) + lli1ll.f21792ILil.hashCode();
            if (i < 2) {
                long jIL1Iii = IiL.IL1Iii(lli1ll.m1041IL());
                i2 = iHashCode2 * 31;
                iHashCode = (int) (jIL1Iii ^ (jIL1Iii >>> 32));
            } else {
                i2 = iHashCode2 * 31;
                iHashCode = lli1ll.m1041IL().hashCode();
            }
            return i2 + iHashCode;
        }

        public final boolean Ilil(HashMap map, SparseArray sparseArray) throws Throwable {
            if (!this.f21789Ilil.exists()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f21789Ilil.openRead());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream2.readInt();
                    if (i >= 0 && i <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (this.f21788ILil == null) {
                                Util.closeQuietly(dataInputStream2);
                                return false;
                            }
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.f21788ILil.init(2, (Key) Util.castNonNull(this.f21786I1I), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f21788ILil));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else if (this.f21787IL1Iii) {
                            this.f614lLi1LL = true;
                        }
                        int i2 = dataInputStream2.readInt();
                        int iI1I = 0;
                        for (int i3 = 0; i3 < i2; i3++) {
                            lLi1LL lli1llM1038IL = m1038IL(i, dataInputStream2);
                            map.put(lli1llM1038IL.f21792ILil, lli1llM1038IL);
                            sparseArray.put(lli1llM1038IL.f21791IL1Iii, lli1llM1038IL.f21792ILil);
                            iI1I += I1I(lli1llM1038IL, i);
                        }
                        int i4 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (i4 == iI1I && z) {
                            Util.closeQuietly(dataInputStream2);
                            return true;
                        }
                        Util.closeQuietly(dataInputStream2);
                        return false;
                    }
                    Util.closeQuietly(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.closeQuietly(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.closeQuietly(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void delete() {
            this.f21789Ilil.delete();
        }

        @Override // p020IlLLl.iILLL1.I1I
        public boolean exists() {
            return this.f21789Ilil.exists();
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void load(HashMap map, SparseArray sparseArray) {
            Assertions.checkState(!this.f614lLi1LL);
            if (Ilil(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f21789Ilil.delete();
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final void m1040lLi1LL(lLi1LL lli1ll, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(lli1ll.f21791IL1Iii);
            dataOutputStream.writeUTF(lli1ll.f21792ILil);
            iILLL1.m1024lL(lli1ll.m1041IL(), dataOutputStream);
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void storeIncremental(HashMap map) throws Throwable {
            if (this.f614lLi1LL) {
                storeFully(map);
            }
        }

        public ILil(File file, byte[] bArr, boolean z) {
            boolean z2;
            Cipher cipherM1023il;
            SecretKeySpec secretKeySpec;
            if (bArr == null && z) {
                z2 = false;
            } else {
                z2 = true;
            }
            Assertions.checkState(z2);
            if (bArr != null) {
                Assertions.checkArgument(bArr.length == 16);
                try {
                    cipherM1023il = iILLL1.m1023il();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                    throw new IllegalStateException(e);
                }
            } else {
                Assertions.checkArgument(!z);
                cipherM1023il = null;
                secretKeySpec = null;
            }
            this.f21787IL1Iii = z;
            this.f21788ILil = cipherM1023il;
            this.f21786I1I = secretKeySpec;
            this.f612IL = z ? new SecureRandom() : null;
            this.f21789Ilil = new AtomicFile(file);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final lLi1LL m1038IL(int i, DataInputStream dataInputStream) throws IOException {
            DefaultContentMetadata defaultContentMetadataIIi1;
            int i2 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i >= 2) {
                defaultContentMetadataIIi1 = iILLL1.iIi1(dataInputStream);
            } else {
                long j = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.setContentLength(contentMetadataMutations, j);
                defaultContentMetadataIIi1 = DefaultContentMetadata.EMPTY.copyWithMutationsApplied(contentMetadataMutations);
            }
            return new lLi1LL(i2, utf, defaultContentMetadataIIi1);
        }

        @Override // p020IlLLl.iILLL1.I1I
        public void storeFully(HashMap map) throws Throwable {
            m1039iILLL1(map);
            this.f614lLi1LL = false;
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m1022llL1ii(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static Cipher m1023il() {
        if (Util.SDK_INT == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    public void I11li1() throws IOException {
        this.f21781Ilil.storeIncremental(this.f21779IL1Iii);
        int size = this.f21778I1I.size();
        for (int i = 0; i < size; i++) {
            this.f21780ILil.remove(this.f21778I1I.keyAt(i));
        }
        this.f21778I1I.clear();
        this.f609IL.clear();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lLi1LL m1025IL(String str) {
        int iM1020ILl = m1020ILl(this.f21780ILil);
        lLi1LL lli1ll = new lLi1LL(iM1020ILl, str);
        this.f21779IL1Iii.put(str, lli1ll);
        this.f21780ILil.put(iM1020ILl, str);
        this.f609IL.put(iM1020ILl, true);
        this.f21781Ilil.ILil(lli1ll);
        return lli1ll;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public lLi1LL m1026IiL(String str) {
        return (lLi1LL) this.f21779IL1Iii.get(str);
    }

    public lLi1LL Lil(String str) {
        lLi1LL lli1ll = (lLi1LL) this.f21779IL1Iii.get(str);
        return lli1ll == null ? m1025IL(str) : lli1ll;
    }

    public void LlLI1(long j) throws IOException {
        I1I i1i;
        this.f21781Ilil.initialize(j);
        I1I i1i2 = this.f610lLi1LL;
        if (i1i2 != null) {
            i1i2.initialize(j);
        }
        if (this.f21781Ilil.exists() || (i1i = this.f610lLi1LL) == null || !i1i.exists()) {
            this.f21781Ilil.load(this.f21779IL1Iii, this.f21780ILil);
        } else {
            this.f610lLi1LL.load(this.f21779IL1Iii, this.f21780ILil);
            this.f21781Ilil.storeFully(this.f21779IL1Iii);
        }
        I1I i1i3 = this.f610lLi1LL;
        if (i1i3 != null) {
            i1i3.delete();
            this.f610lLi1LL = null;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String m1027Ll1(int i) {
        return (String) this.f21780ILil.get(i);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Collection m1028L11I() {
        return Collections.unmodifiableCollection(this.f21779IL1Iii.values());
    }

    public void iIlLiL() {
        liIlil it = ImmutableSet.copyOf((Collection) this.f21779IL1Iii.keySet()).iterator();
        while (it.hasNext()) {
            m1030lIlii((String) it.next());
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public Set m1029lIiI() {
        return this.f21779IL1Iii.keySet();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m1030lIlii(String str) {
        lLi1LL lli1ll = (lLi1LL) this.f21779IL1Iii.get(str);
        if (lli1ll != null && lli1ll.m1045iILLL1() && lli1ll.m1044L11I()) {
            this.f21779IL1Iii.remove(str);
            int i = lli1ll.f21791IL1Iii;
            boolean z = this.f609IL.get(i);
            this.f21781Ilil.IL1Iii(lli1ll, z);
            if (z) {
                this.f21780ILil.remove(i);
                this.f609IL.delete(i);
            } else {
                this.f21780ILil.put(i, null);
                this.f21778I1I.put(i, true);
            }
        }
    }

    public iILLL1(DatabaseProvider databaseProvider, File file, byte[] bArr, boolean z, boolean z2) {
        boolean z3;
        IL1Iii iL1Iii;
        if (databaseProvider == null && file == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        Assertions.checkState(z3);
        this.f21779IL1Iii = new HashMap();
        this.f21780ILil = new SparseArray();
        this.f21778I1I = new SparseBooleanArray();
        this.f609IL = new SparseBooleanArray();
        if (databaseProvider != null) {
            iL1Iii = new IL1Iii(databaseProvider);
        } else {
            iL1Iii = null;
        }
        ILil iLil = file != null ? new ILil(new File(file, "cached_content_index.exi"), bArr, z) : null;
        if (iL1Iii != null && (iLil == null || !z2)) {
            this.f21781Ilil = iL1Iii;
            this.f610lLi1LL = iLil;
        } else {
            this.f21781Ilil = (I1I) Util.castNonNull(iLil);
            this.f610lLi1LL = iL1Iii;
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static int m1020ILl(SparseArray sparseArray) {
        int iKeyAt;
        int size = sparseArray.size();
        int i = 0;
        if (size == 0) {
            iKeyAt = 0;
        } else {
            iKeyAt = sparseArray.keyAt(size - 1) + 1;
        }
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            return i;
        }
        return iKeyAt;
    }

    public static DefaultContentMetadata iIi1(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 >= 0) {
                int iMin = Math.min(i3, 10485760);
                byte[] bArrCopyOf = Util.EMPTY_BYTE_ARRAY;
                int i4 = 0;
                while (i4 != i3) {
                    int i5 = i4 + iMin;
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                    dataInputStream.readFully(bArrCopyOf, i4, iMin);
                    iMin = Math.min(i3 - i5, 10485760);
                    i4 = i5;
                }
                map.put(utf, bArrCopyOf);
            } else {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid value size: ");
                sb.append(i3);
                throw new IOException(sb.toString());
            }
        }
        return new DefaultContentMetadata(map);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m1021iILLL1(DatabaseProvider databaseProvider, long j) throws DatabaseIOException {
        IL1Iii.m1032IL(databaseProvider, j);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m1024lL(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = defaultContentMetadata.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public ContentMetadata ILL(String str) {
        lLi1LL lli1llM1026IiL = m1026IiL(str);
        if (lli1llM1026IiL != null) {
            return lli1llM1026IiL.m1041IL();
        }
        return DefaultContentMetadata.EMPTY;
    }

    public void Ilil(String str, ContentMetadataMutations contentMetadataMutations) {
        lLi1LL lli1llLil = Lil(str);
        if (lli1llLil.ILil(contentMetadataMutations)) {
            this.f21781Ilil.ILil(lli1llLil);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1031lLi1LL(String str) {
        return Lil(str).f21791IL1Iii;
    }
}
