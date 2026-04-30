package l1Lll;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import p237i11i.lIiI;
import p237i11i.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class IL1Iii extends SQLiteOpenHelper implements I1I {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public static final String[] f16860ill = {"_id", "url", SessionDescription.ATTR_LENGTH, "mime"};

    public IL1Iii(Context context) {
        super(context, "AndroidVideoCache.db", (SQLiteDatabase.CursorFactory) null, 1);
        lIiI.m16359IL(context);
    }

    @Override // l1Lll.I1I
    public void ILil(String str, llL1ii lll1ii) {
        lIiI.IL1Iii(str, lll1ii);
        boolean z = get(str) != null;
        ContentValues contentValuesI1I = I1I(lll1ii);
        if (z) {
            getWritableDatabase().update("SourceInfo", contentValuesI1I, "url=?", new String[]{str});
        } else {
            getWritableDatabase().insert("SourceInfo", null, contentValuesI1I);
        }
    }

    public final ContentValues I1I(llL1ii lll1ii) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("url", lll1ii.f33541IL1Iii);
        contentValues.put(SessionDescription.ATTR_LENGTH, Long.valueOf(lll1ii.f33542ILil));
        contentValues.put("mime", lll1ii.f33540I1I);
        return contentValues;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final llL1ii m12844IL(Cursor cursor) {
        return new llL1ii(cursor.getString(cursor.getColumnIndexOrThrow("url")), cursor.getLong(cursor.getColumnIndexOrThrow(SessionDescription.ATTR_LENGTH)), cursor.getString(cursor.getColumnIndexOrThrow("mime")));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new IllegalStateException("Should not be called. There is no any migration");
    }

    @Override // l1Lll.I1I
    public llL1ii get(String str) {
        llL1ii lll1iiM12844IL;
        lIiI.m16359IL(str);
        Cursor cursorQuery = getReadableDatabase().query("SourceInfo", f16860ill, "url=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    lll1iiM12844IL = m12844IL(cursorQuery);
                } else {
                    lll1iiM12844IL = null;
                }
            } finally {
            }
        } else {
            lll1iiM12844IL = null;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return lll1iiM12844IL;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        lIiI.m16359IL(sQLiteDatabase);
        sQLiteDatabase.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
    }
}
