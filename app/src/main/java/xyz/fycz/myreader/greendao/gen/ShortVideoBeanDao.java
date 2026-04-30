package xyz.fycz.myreader.greendao.gen;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.novelah.net.response.ShortVideoBean;
import org.greenrobot.greendao.IL1Iii;
import org.greenrobot.greendao.iILLL1;
import p276LL1i1.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ShortVideoBeanDao extends IL1Iii {
    public static final String TABLENAME = "SHORT_VIDEO_BEAN";

    public static class Properties {
        public static final iILLL1 PlayletId = new iILLL1(0, Long.class, "playletId", true, "_id");
        public static final iILLL1 UpdateTime = new iILLL1(1, Long.class, "updateTime", false, "UPDATE_TIME");
    }

    public ShortVideoBeanDao(p181ll1iI.IL1Iii iL1Iii) {
        super(iL1Iii);
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final boolean isEntityUpdateable() {
        return true;
    }

    public ShortVideoBeanDao(p181ll1iI.IL1Iii iL1Iii, DaoSession daoSession) {
        super(iL1Iii, daoSession);
    }

    public static void createTable(p276LL1i1.IL1Iii iL1Iii, boolean z) {
        iL1Iii.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"SHORT_VIDEO_BEAN\" (\"_id\" INTEGER PRIMARY KEY ,\"UPDATE_TIME\" INTEGER);");
    }

    public static void dropTable(p276LL1i1.IL1Iii iL1Iii, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"SHORT_VIDEO_BEAN\"");
        iL1Iii.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public Long getKey(ShortVideoBean shortVideoBean) {
        if (shortVideoBean != null) {
            return shortVideoBean.getPlayletId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public boolean hasKey(ShortVideoBean shortVideoBean) {
        return shortVideoBean.getPlayletId() != null;
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public Long readKey(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final Long updateKeyAfterInsert(ShortVideoBean shortVideoBean, long j) {
        shortVideoBean.setPlayletId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final void bindValues(I1I i1i, ShortVideoBean shortVideoBean) {
        i1i.clearBindings();
        Long playletId = shortVideoBean.getPlayletId();
        if (playletId != null) {
            i1i.bindLong(1, playletId.longValue());
        }
        Long updateTime = shortVideoBean.getUpdateTime();
        if (updateTime != null) {
            i1i.bindLong(2, updateTime.longValue());
        }
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public ShortVideoBean readEntity(Cursor cursor, int i) {
        Long lValueOf = cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i));
        int i2 = i + 1;
        return new ShortVideoBean(lValueOf, cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public void readEntity(Cursor cursor, ShortVideoBean shortVideoBean, int i) {
        shortVideoBean.setPlayletId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        int i2 = i + 1;
        shortVideoBean.setUpdateTime(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
    }

    @Override // org.greenrobot.greendao.IL1Iii
    public final void bindValues(SQLiteStatement sQLiteStatement, ShortVideoBean shortVideoBean) {
        sQLiteStatement.clearBindings();
        Long playletId = shortVideoBean.getPlayletId();
        if (playletId != null) {
            sQLiteStatement.bindLong(1, playletId.longValue());
        }
        Long updateTime = shortVideoBean.getUpdateTime();
        if (updateTime != null) {
            sQLiteStatement.bindLong(2, updateTime.longValue());
        }
    }
}
