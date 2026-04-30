package com.inmobi.media;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class A3 {
    public static final SQLiteDatabase b;
    public static final A3 a = new A3();
    public static final Object c = new Object();

    @JvmStatic
    public static final int a(@NotNull String tableName, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            long jA = a(tableName, contentValues);
            if (jA == -1) {
                return b(tableName, contentValues, str, strArr);
            }
            return (int) jA;
        }
    }

    @JvmStatic
    public static final int b(@NotNull String tableName, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        int iUpdateWithOnConflict;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = b;
                if (sQLiteDatabase != null) {
                    iUpdateWithOnConflict = sQLiteDatabase.updateWithOnConflict(tableName, contentValues, str, strArr, 4);
                } else {
                    Intrinsics.checkNotNullExpressionValue("A3", "TAG");
                    iUpdateWithOnConflict = -1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iUpdateWithOnConflict;
    }

    static {
        try {
            b = new C2511z3(Uc.d()).getWritableDatabase();
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final long a(@NotNull String tableName, @Nullable ContentValues contentValues) {
        long jInsertWithOnConflict;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = b;
                if (sQLiteDatabase != null) {
                    jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict(tableName, null, contentValues, 4);
                } else {
                    Intrinsics.checkNotNullExpressionValue("A3", "TAG");
                    jInsertWithOnConflict = -1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jInsertWithOnConflict;
    }

    @JvmStatic
    @NotNull
    public static final List<ContentValues> b(@NotNull String tableName, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Cursor cursorQuery;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = b;
                cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(tableName, strArr, str, strArr2, str2, str3, str4, str5) : null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cursorQuery != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (cursorQuery.moveToFirst()) {
                    do {
                        ContentValues contentValues = new ContentValues();
                        DatabaseUtils.cursorRowToContentValues(cursorQuery, contentValues);
                        arrayList.add(contentValues);
                    } while (cursorQuery.moveToNext());
                }
                CloseableKt.closeFinally(cursorQuery, null);
                return arrayList;
            } finally {
            }
        } else {
            return CollectionsKt.emptyList();
        }
    }

    @JvmStatic
    public static final int a(@NotNull String tableName, @Nullable String str, @Nullable String[] strArr) {
        int iDelete;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = b;
                if (sQLiteDatabase != null) {
                    iDelete = sQLiteDatabase.delete(tableName, str, strArr);
                } else {
                    Intrinsics.checkNotNullExpressionValue("A3", "TAG");
                    iDelete = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iDelete;
    }

    @JvmStatic
    public static final void a(@NotNull String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        String str = "DROP TABLE IF EXISTS \"" + tableName + '\"';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void a(@NotNull String tableName, @NotNull String tableSchema) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(tableSchema, "tableSchema");
        String str = "CREATE TABLE IF NOT EXISTS " + tableName + tableSchema + ';';
        synchronized (c) {
            SQLiteDatabase sQLiteDatabase = b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.execSQL(str);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @JvmStatic
    public static final int a(@NotNull String tableName, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Cursor cursorQuery;
        int columnIndex;
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        synchronized (c) {
            try {
                SQLiteDatabase sQLiteDatabase = b;
                cursorQuery = sQLiteDatabase != null ? sQLiteDatabase.query(tableName, new String[]{"COUNT(*) AS count"}, str, strArr2, str2, str3, str4, str5) : null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        int i = 0;
        try {
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("count")) >= 0) {
                        i = cursorQuery.getInt(columnIndex);
                    }
                    CloseableKt.closeFinally(cursorQuery, null);
                    return i;
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        return i;
    }
}
