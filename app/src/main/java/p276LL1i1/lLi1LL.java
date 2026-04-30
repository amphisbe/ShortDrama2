package p276LL1i1;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: 丨丨LL1丨i1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL implements IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SQLiteDatabase f34051IL1Iii;

    @Override // p276LL1i1.IL1Iii
    public Object IL1Iii() {
        return this.f34051IL1Iii;
    }

    @Override // p276LL1i1.IL1Iii
    public void beginTransaction() {
        this.f34051IL1Iii.beginTransaction();
    }

    @Override // p276LL1i1.IL1Iii
    public I1I compileStatement(String str) {
        return new iILLL1(this.f34051IL1Iii.compileStatement(str));
    }

    @Override // p276LL1i1.IL1Iii
    public void endTransaction() {
        this.f34051IL1Iii.endTransaction();
    }

    @Override // p276LL1i1.IL1Iii
    public void execSQL(String str) {
        this.f34051IL1Iii.execSQL(str);
    }

    @Override // p276LL1i1.IL1Iii
    public boolean isDbLockedByCurrentThread() {
        return this.f34051IL1Iii.isDbLockedByCurrentThread();
    }

    @Override // p276LL1i1.IL1Iii
    public Cursor rawQuery(String str, String[] strArr) {
        return this.f34051IL1Iii.rawQuery(str, strArr);
    }

    @Override // p276LL1i1.IL1Iii
    public void setTransactionSuccessful() {
        this.f34051IL1Iii.setTransactionSuccessful();
    }

    public lLi1LL(SQLiteDatabase sQLiteDatabase) {
        this.f34051IL1Iii = sQLiteDatabase;
    }
}
