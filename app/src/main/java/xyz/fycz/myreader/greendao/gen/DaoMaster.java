package xyz.fycz.myreader.greendao.gen;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import org.greenrobot.greendao.ILil;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import p276LL1i1.IL1Iii;
import p276LL1i1.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class DaoMaster extends ILil {
    public static final int SCHEMA_VERSION = 1;

    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        @Override // p276LL1i1.ILil
        public void onUpgrade(IL1Iii iL1Iii, int i, int i2) {
            DaoMaster.dropAllTables(iL1Iii, true);
            onCreate(iL1Iii);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }
    }

    public static abstract class OpenHelper extends p276LL1i1.ILil {
        public OpenHelper(Context context, String str) {
            super(context, str, 1);
        }

        @Override // p276LL1i1.ILil
        public void onCreate(IL1Iii iL1Iii) {
            DaoMaster.createAllTables(iL1Iii, false);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 1);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new lLi1LL(sQLiteDatabase));
    }

    public DaoMaster(IL1Iii iL1Iii) {
        super(iL1Iii, 1);
        registerDaoClass(ChapterBeanDao.class);
        registerDaoClass(NovelBeanDao.class);
        registerDaoClass(ShortVideoBeanDao.class);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    public static void createAllTables(IL1Iii iL1Iii, boolean z) {
        ChapterBeanDao.createTable(iL1Iii, z);
        NovelBeanDao.createTable(iL1Iii, z);
        ShortVideoBeanDao.createTable(iL1Iii, z);
    }

    public static void dropAllTables(IL1Iii iL1Iii, boolean z) {
        ChapterBeanDao.dropTable(iL1Iii, z);
        NovelBeanDao.dropTable(iL1Iii, z);
        ShortVideoBeanDao.dropTable(iL1Iii, z);
    }

    public DaoSession newSession() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    public DaoSession newSession(IdentityScopeType identityScopeType) {
        return new DaoSession(this.db, identityScopeType, this.daoConfigMap);
    }
}
