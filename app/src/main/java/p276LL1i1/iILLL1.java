package p276LL1i1;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: renamed from: 丨丨LL1丨i1.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iILLL1 implements I1I {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SQLiteStatement f34050IL1Iii;

    @Override // p276LL1i1.I1I
    public Object IL1Iii() {
        return this.f34050IL1Iii;
    }

    @Override // p276LL1i1.I1I
    public void bindLong(int i, long j) {
        this.f34050IL1Iii.bindLong(i, j);
    }

    @Override // p276LL1i1.I1I
    public void bindString(int i, String str) {
        this.f34050IL1Iii.bindString(i, str);
    }

    @Override // p276LL1i1.I1I
    public void clearBindings() {
        this.f34050IL1Iii.clearBindings();
    }

    @Override // p276LL1i1.I1I
    public void close() {
        this.f34050IL1Iii.close();
    }

    @Override // p276LL1i1.I1I
    public void execute() {
        this.f34050IL1Iii.execute();
    }

    @Override // p276LL1i1.I1I
    public long executeInsert() {
        return this.f34050IL1Iii.executeInsert();
    }

    @Override // p276LL1i1.I1I
    public long simpleQueryForLong() {
        return this.f34050IL1Iii.simpleQueryForLong();
    }

    public iILLL1(SQLiteStatement sQLiteStatement) {
        this.f34050IL1Iii = sQLiteStatement;
    }
}
