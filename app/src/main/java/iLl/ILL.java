package iLl;

import LIlLi.IL1Iii;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import xyz.fycz.myreader.greendao.gen.ChapterBeanDao;
import xyz.fycz.myreader.greendao.gen.DaoMaster;
import xyz.fycz.myreader.greendao.gen.NovelBeanDao;
import xyz.fycz.myreader.greendao.gen.ShortVideoBeanDao;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILL extends DaoMaster.OpenHelper {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Context f15462ill;

    public class IL1Iii implements IL1Iii.InterfaceC0046IL1Iii {
        public IL1Iii() {
        }

        @Override // LIlLi.IL1Iii.InterfaceC0046IL1Iii
        public void IL1Iii(p276LL1i1.IL1Iii iL1Iii, boolean z) {
            DaoMaster.createAllTables(iL1Iii, z);
        }

        @Override // LIlLi.IL1Iii.InterfaceC0046IL1Iii
        public void ILil(p276LL1i1.IL1Iii iL1Iii, boolean z) {
            DaoMaster.dropAllTables(iL1Iii, z);
        }
    }

    @Override // p276LL1i1.ILil
    public void onUpgrade(p276LL1i1.IL1Iii iL1Iii, int i, int i2) {
        LIlLi.IL1Iii.m2037iILLL1(iL1Iii, new IL1Iii(), NovelBeanDao.class, ChapterBeanDao.class, ShortVideoBeanDao.class);
    }

    public ILL(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, str, cursorFactory);
        this.f15462ill = context;
    }
}
