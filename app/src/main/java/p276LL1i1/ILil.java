package p276LL1i1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class ILil extends SQLiteOpenHelper {
    private final Context context;
    private IL1Iii encryptedHelper;
    private boolean loadSQLCipherNativeLibs;
    private final String name;
    private final int version;

    public interface IL1Iii {
    }

    public ILil(Context context, String str, int i) {
        this(context, str, null, i);
    }

    public final IL1Iii ILil() {
        try {
            Class.forName("net.sqlcipher.database.SQLiteOpenHelper");
            try {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(Class.forName("丨丨LL1丨i1.I丨L").getConstructor(ILil.class, Context.class, String.class, Integer.TYPE, Boolean.TYPE).newInstance(this, this.context, this.name, Integer.valueOf(this.version), Boolean.valueOf(this.loadSQLCipherNativeLibs)));
                return null;
            } catch (Exception e) {
                throw new DaoException(e);
            }
        } catch (ClassNotFoundException unused) {
            throw new DaoException("Using an encrypted database requires SQLCipher, make sure to add it to dependencies: https://greenrobot.org/greendao/documentation/database-encryption/");
        }
    }

    public p276LL1i1.IL1Iii getEncryptedReadableDb(String str) {
        ILil();
        throw null;
    }

    public p276LL1i1.IL1Iii getEncryptedWritableDb(String str) {
        ILil();
        throw null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onCreate(wrap(sQLiteDatabase));
    }

    public abstract void onCreate(p276LL1i1.IL1Iii iL1Iii);

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        onOpen(wrap(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(wrap(sQLiteDatabase), i, i2);
    }

    public ILil(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.loadSQLCipherNativeLibs = true;
        this.context = context;
        this.name = str;
        this.version = i;
    }

    public void onOpen(p276LL1i1.IL1Iii iL1Iii) {
    }

    public void onUpgrade(p276LL1i1.IL1Iii iL1Iii, int i, int i2) {
    }

    public void setLoadSQLCipherNativeLibs(boolean z) {
        this.loadSQLCipherNativeLibs = z;
    }

    public p276LL1i1.IL1Iii wrap(SQLiteDatabase sQLiteDatabase) {
        return new lLi1LL(sQLiteDatabase);
    }

    public p276LL1i1.IL1Iii getEncryptedReadableDb(char[] cArr) {
        ILil();
        throw null;
    }

    public p276LL1i1.IL1Iii getEncryptedWritableDb(char[] cArr) {
        ILil();
        throw null;
    }

    public p276LL1i1.IL1Iii getReadableDb() {
        return wrap(getReadableDatabase());
    }

    public p276LL1i1.IL1Iii getWritableDb() {
        return wrap(getWritableDatabase());
    }
}
