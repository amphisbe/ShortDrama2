package p020IlLLl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String[] f21775I1I = {"name", SessionDescription.ATTR_LENGTH, "last_touch_timestamp"};

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final DatabaseProvider f21776IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f21777ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Cursor m1015IL() {
        Assertions.checkNotNull(this.f21777ILil);
        return this.f21776IL1Iii.getReadableDatabase().query(this.f21777ILil, f21775I1I, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m1016IiL(Set set) throws DatabaseIOException {
        Assertions.checkNotNull(this.f21777ILil);
        try {
            SQLiteDatabase writableDatabase = this.f21776IL1Iii.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f21777ILil, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m1017L11I(String str, long j, long j2) throws DatabaseIOException {
        Assertions.checkNotNull(this.f21777ILil);
        try {
            SQLiteDatabase writableDatabase = this.f21776IL1Iii.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put(SessionDescription.ATTR_LENGTH, Long.valueOf(j));
            contentValues.put("last_touch_timestamp", Long.valueOf(j2));
            writableDatabase.replaceOrThrow(this.f21777ILil, null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m1018iILLL1(String str) throws DatabaseIOException {
        Assertions.checkNotNull(this.f21777ILil);
        try {
            this.f21776IL1Iii.getWritableDatabase().delete(this.f21777ILil, "name = ?", new String[]{str});
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public ILil(DatabaseProvider databaseProvider) {
        this.f21776IL1Iii = databaseProvider;
    }

    public static void IL1Iii(DatabaseProvider databaseProvider, long j) throws DatabaseIOException {
        String hexString = Long.toHexString(j);
        try {
            String strIlil = Ilil(hexString);
            SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                VersionTable.removeVersion(writableDatabase, 2, hexString);
                ILil(writableDatabase, strIlil);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    public static void ILil(SQLiteDatabase sQLiteDatabase, String str) {
        String str2;
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            str2 = "DROP TABLE IF EXISTS ".concat(strValueOf);
        } else {
            str2 = new String("DROP TABLE IF EXISTS ");
        }
        sQLiteDatabase.execSQL(str2);
    }

    public static String Ilil(String str) {
        String strValueOf = String.valueOf(str);
        if (strValueOf.length() != 0) {
            return "ExoPlayerCacheFileMetadata".concat(strValueOf);
        }
        return new String("ExoPlayerCacheFileMetadata");
    }

    public Map I1I() throws DatabaseIOException {
        try {
            Cursor cursorM1015IL = m1015IL();
            try {
                HashMap map = new HashMap(cursorM1015IL.getCount());
                while (cursorM1015IL.moveToNext()) {
                    map.put((String) Assertions.checkNotNull(cursorM1015IL.getString(0)), new IL1Iii(cursorM1015IL.getLong(1), cursorM1015IL.getLong(2)));
                }
                cursorM1015IL.close();
                return map;
            } finally {
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m1019lLi1LL(long j) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j);
            this.f21777ILil = Ilil(hexString);
            if (VersionTable.getVersion(this.f21776IL1Iii.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f21776IL1Iii.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.setVersion(writableDatabase, 2, hexString, 1);
                    ILil(writableDatabase, this.f21777ILil);
                    String str = this.f21777ILil;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 108);
                    sb.append("CREATE TABLE ");
                    sb.append(str);
                    sb.append(" ");
                    sb.append("(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.execSQL(sb.toString());
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}
