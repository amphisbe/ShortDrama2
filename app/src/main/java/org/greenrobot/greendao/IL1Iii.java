package org.greenrobot.greendao;

import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p083LiI11.IL;
import p181ll1iI.lLi1LL;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii {
    protected final p181ll1iI.IL1Iii config;
    protected final p276LL1i1.IL1Iii db;
    protected final p287I1.IL1Iii identityScope;
    protected final p287I1.ILil identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    private volatile p043L1ll.ILil rxDao;
    private volatile p043L1ll.ILil rxDaoPlain;
    protected final I1I session;
    protected final lLi1LL statements;

    public IL1Iii(p181ll1iI.IL1Iii iL1Iii) {
        this(iL1Iii, null);
    }

    public final long Ilil(Object obj, p276LL1i1.I1I i1i) {
        synchronized (i1i) {
            try {
                if (!this.isStandardSQLite) {
                    bindValues(i1i, obj);
                    return i1i.executeInsert();
                }
                SQLiteStatement sQLiteStatement = (SQLiteStatement) i1i.IL1Iii();
                bindValues(sQLiteStatement, obj);
                return sQLiteStatement.executeInsert();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void attachEntity(Object obj) {
    }

    public abstract void bindValues(SQLiteStatement sQLiteStatement, Object obj);

    public abstract void bindValues(p276LL1i1.I1I i1i, Object obj);

    public void deleteByKeyInTx(Iterable<Object> iterable) {
        ILil(null, iterable);
    }

    public void deleteInTx(Iterable<Object> iterable) {
        ILil(iterable, null);
    }

    public abstract Object getKey(Object obj);

    public abstract boolean hasKey(Object obj);

    public void insertInTx(Iterable<Object> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(Iterable<Object> iterable, boolean z) {
        m15322IL(this.statements.I1I(), iterable, z);
    }

    public abstract boolean isEntityUpdateable();

    public final <O> O loadCurrentOther(IL1Iii iL1Iii, Cursor cursor, int i) {
        return (O) iL1Iii.loadCurrent(cursor, i, true);
    }

    public abstract Object readEntity(Cursor cursor, int i);

    public abstract void readEntity(Cursor cursor, Object obj, int i);

    public abstract Object readKey(Cursor cursor, int i);

    public void saveInTx(Object... objArr) {
        saveInTx(Arrays.asList(objArr));
    }

    public void updateInTx(Iterable<Object> iterable) {
        p276LL1i1.I1I i1iM13963IiL = this.statements.m13963IiL();
        this.db.beginTransaction();
        try {
            synchronized (i1iM13963IiL) {
                p287I1.IL1Iii iL1Iii = this.identityScope;
                if (iL1Iii != null) {
                    iL1Iii.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) i1iM13963IiL.IL1Iii();
                        Iterator<Object> it = iterable.iterator();
                        while (it.hasNext()) {
                            updateInsideSynchronized(it.next(), sQLiteStatement, false);
                        }
                    } else {
                        Iterator<Object> it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            updateInsideSynchronized(it2.next(), i1iM13963IiL, false);
                        }
                    }
                    p287I1.IL1Iii iL1Iii2 = this.identityScope;
                    if (iL1Iii2 != null) {
                        iL1Iii2.unlock();
                    }
                } catch (Throwable th) {
                    p287I1.IL1Iii iL1Iii3 = this.identityScope;
                    if (iL1Iii3 != null) {
                        iL1Iii3.unlock();
                    }
                    throw th;
                }
            }
            this.db.setTransactionSuccessful();
            this.db.endTransaction();
            e = null;
        } catch (RuntimeException e) {
            e = e;
            try {
                this.db.endTransaction();
            } catch (RuntimeException e2) {
                IL.m15325IL("Could not end transaction (rethrowing initial exception)", e2);
                throw e;
            }
        } catch (Throwable th2) {
            this.db.endTransaction();
            throw th2;
        }
        if (e != null) {
            throw e;
        }
    }

    public void updateInsideSynchronized(Object obj, p276LL1i1.I1I i1i, boolean z) {
        bindValues(i1i, obj);
        int length = this.config.f17760LlIl.length + 1;
        Object key = getKey(obj);
        if (key instanceof Long) {
            i1i.bindLong(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            i1i.bindString(length, key.toString());
        }
        i1i.execute();
        attachEntity(key, obj, z);
    }

    public abstract Object updateKeyAfterInsert(Object obj, long j);

    public IL1Iii(p181ll1iI.IL1Iii iL1Iii, I1I i1i) {
        this.config = iL1Iii;
        this.session = i1i;
        p276LL1i1.IL1Iii iL1Iii2 = iL1Iii.f17762ill;
        this.db = iL1Iii2;
        this.isStandardSQLite = iL1Iii2.IL1Iii() instanceof SQLiteDatabase;
        p287I1.IL1Iii iL1IiiI1I = iL1Iii.I1I();
        this.identityScope = iL1IiiI1I;
        if (iL1IiiI1I instanceof p287I1.ILil) {
            this.identityScopeLong = (p287I1.ILil) iL1IiiI1I;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = iL1Iii.f17756I1L11L;
        iILLL1 iilll1 = iL1Iii.f31927LLL;
        this.pkOrdinal = iilll1 != null ? iilll1.f32835IL1Iii : -1;
    }

    public final long I1I(Object obj, p276LL1i1.I1I i1i, boolean z) {
        long jIlil;
        if (this.db.isDbLockedByCurrentThread()) {
            jIlil = Ilil(obj, i1i);
        } else {
            this.db.beginTransaction();
            try {
                jIlil = Ilil(obj, i1i);
                this.db.setTransactionSuccessful();
            } finally {
                this.db.endTransaction();
            }
        }
        if (z) {
            updateKeyAfterInsertAndAttach(obj, jIlil, true);
        }
        return jIlil;
    }

    public final void IL1Iii(Object obj, p276LL1i1.I1I i1i) {
        if (obj instanceof Long) {
            i1i.bindLong(1, ((Long) obj).longValue());
        } else {
            if (obj == null) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            i1i.bindString(1, obj.toString());
        }
        i1i.execute();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m15322IL(p276LL1i1.I1I i1i, Iterable iterable, boolean z) {
        this.db.beginTransaction();
        try {
            synchronized (i1i) {
                p287I1.IL1Iii iL1Iii = this.identityScope;
                if (iL1Iii != null) {
                    iL1Iii.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = (SQLiteStatement) i1i.IL1Iii();
                        for (Object obj : iterable) {
                            bindValues(sQLiteStatement, obj);
                            if (z) {
                                updateKeyAfterInsertAndAttach(obj, sQLiteStatement.executeInsert(), false);
                            } else {
                                sQLiteStatement.execute();
                            }
                        }
                    } else {
                        for (Object obj2 : iterable) {
                            bindValues(i1i, obj2);
                            if (z) {
                                updateKeyAfterInsertAndAttach(obj2, i1i.executeInsert(), false);
                            } else {
                                i1i.execute();
                            }
                        }
                    }
                    p287I1.IL1Iii iL1Iii2 = this.identityScope;
                    if (iL1Iii2 != null) {
                        iL1Iii2.unlock();
                    }
                } catch (Throwable th) {
                    p287I1.IL1Iii iL1Iii3 = this.identityScope;
                    if (iL1Iii3 != null) {
                        iL1Iii3.unlock();
                    }
                    throw th;
                }
            }
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public void assertSinglePk() {
        if (this.config.f17757IIiI.length == 1) {
            return;
        }
        throw new DaoException(this + " (" + this.config.f17764 + ") does not have a single-column primary key");
    }

    public final void attachEntity(Object obj, Object obj2, boolean z) {
        attachEntity(obj2);
        p287I1.IL1Iii iL1Iii = this.identityScope;
        if (iL1Iii == null || obj == null) {
            return;
        }
        if (z) {
            iL1Iii.put(obj, obj2);
        } else {
            iL1Iii.mo17833IL(obj, obj2);
        }
    }

    public long count() {
        return this.statements.IL1Iii().simpleQueryForLong();
    }

    public void deleteAll() {
        this.db.execSQL("DELETE FROM '" + this.config.f17764 + "'");
        p287I1.IL1Iii iL1Iii = this.identityScope;
        if (iL1Iii != null) {
            iL1Iii.clear();
        }
    }

    public void deleteByKeyInTx(Object... objArr) {
        ILil(null, Arrays.asList(objArr));
    }

    public void deleteInTx(Object... objArr) {
        ILil(Arrays.asList(objArr), null);
    }

    public boolean detach(Object obj) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.I1I(getKeyVerified(obj), obj);
    }

    public void detachAll() {
        p287I1.IL1Iii iL1Iii = this.identityScope;
        if (iL1Iii != null) {
            iL1Iii.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.f17760LlIl;
    }

    public p276LL1i1.IL1Iii getDatabase() {
        return this.db;
    }

    public String[] getNonPkColumns() {
        return this.config.f17763lliiI1;
    }

    public String[] getPkColumns() {
        return this.config.f17757IIiI;
    }

    public iILLL1 getPkProperty() {
        return this.config.f31927LLL;
    }

    public iILLL1[] getProperties() {
        return this.config.f17759L11;
    }

    public I1I getSession() {
        return this.session;
    }

    public lLi1LL getStatements() {
        return this.config.f17756I1L11L;
    }

    public String getTablename() {
        return this.config.f17764;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final CursorWindow m15323iILLL1(Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((CrossProcessCursor) cursor).getWindow();
            }
            this.identityScope.lock();
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    public long insert(Object obj) {
        return I1I(obj, this.statements.m13962IL(), true);
    }

    public void insertInTx(Object... objArr) {
        insertInTx(Arrays.asList(objArr), isEntityUpdateable());
    }

    public long insertOrReplace(Object obj) {
        return I1I(obj, this.statements.I1I(), true);
    }

    public long insertWithoutSettingPk(Object obj) {
        return I1I(obj, this.statements.I1I(), false);
    }

    public List<Object> loadAll() {
        return loadAllAndCloseCursor(this.db.rawQuery(this.statements.Ilil(), null));
    }

    public final Object loadCurrent(Cursor cursor, int i, boolean z) {
        if (this.identityScopeLong != null) {
            if (i != 0 && cursor.isNull(this.pkOrdinal + i)) {
                return null;
            }
            long j = cursor.getLong(this.pkOrdinal + i);
            p287I1.ILil iLil = this.identityScopeLong;
            Object objM17835IiL = z ? iLil.m17835IiL(j) : iLil.m17837L11I(j);
            if (objM17835IiL != null) {
                return objM17835IiL;
            }
            Object entity = readEntity(cursor, i);
            attachEntity(entity);
            if (z) {
                this.identityScopeLong.m17836Ll1(j, entity);
                return entity;
            }
            this.identityScopeLong.m17839lIiI(j, entity);
            return entity;
        }
        if (this.identityScope == null) {
            if (i != 0 && readKey(cursor, i) == null) {
                return null;
            }
            Object entity2 = readEntity(cursor, i);
            attachEntity(entity2);
            return entity2;
        }
        Object key = readKey(cursor, i);
        if (i != 0 && key == null) {
            return null;
        }
        p287I1.IL1Iii iL1Iii = this.identityScope;
        Object objIlil = z ? iL1Iii.get(key) : iL1Iii.Ilil(key);
        if (objIlil != null) {
            return objIlil;
        }
        Object entity3 = readEntity(cursor, i);
        attachEntity(key, entity3, z);
        return entity3;
    }

    public List<Object> queryRaw(String str, String... strArr) {
        return loadAllAndCloseCursor(this.db.rawQuery(this.statements.Ilil() + str, strArr));
    }

    public IL queryRawCreateListArgs(String str, Collection<Object> collection) {
        return IL.m2868IL(this, this.statements.Ilil() + str, collection.toArray());
    }

    public p043L1ll.ILil rx() {
        if (this.rxDao == null) {
            this.rxDao = new p043L1ll.ILil(this, Schedulers.io());
        }
        return this.rxDao;
    }

    public p043L1ll.ILil rxPlain() {
        if (this.rxDaoPlain == null) {
            this.rxDaoPlain = new p043L1ll.ILil(this);
        }
        return this.rxDaoPlain;
    }

    public void saveInTx(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i++;
            } else {
                i2++;
            }
        }
        if (i <= 0 || i2 <= 0) {
            if (i2 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i);
        ArrayList arrayList2 = new ArrayList(i2);
        for (Object obj : iterable) {
            if (hasKey(obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        this.db.beginTransaction();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public void updateKeyAfterInsertAndAttach(Object obj, long j, boolean z) {
        if (j != -1) {
            attachEntity(updateKeyAfterInsert(obj, j), obj, z);
        } else {
            IL.I1I("Could not insert row (executeInsert returned -1)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:51:0x0021, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063 A[Catch: all -> 0x001c, TryCatch #2 {, blocks: (B:4:0x000f, B:6:0x0013, B:32:0x005f, B:34:0x0063, B:35:0x0066, B:28:0x0057, B:30:0x005b, B:31:0x005e, B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:53:0x000f, outer: #0, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ILil(java.lang.Iterable r4, java.lang.Iterable r5) {
        /*
            r3 = this;
            r3.assertSinglePk()
            l丨l1iI.l丨Li1LL r0 = r3.statements
            丨丨LL1丨i1.I1I r0 = r0.ILil()
            丨丨LL1丨i1.IL1Iii r1 = r3.db
            r1.beginTransaction()
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L76
            丨丨丨丨I丨1.IL1Iii r1 = r3.identityScope     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L1e
            r1.lock()     // Catch: java.lang.Throwable -> L1c
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1c
            r1.<init>()     // Catch: java.lang.Throwable -> L1c
            goto L1f
        L1c:
            r4 = move-exception
            goto L7e
        L1e:
            r1 = 0
        L1f:
            if (r4 == 0) goto L3e
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L3c
        L25:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r3.getKeyVerified(r2)     // Catch: java.lang.Throwable -> L3c
            r3.IL1Iii(r2, r0)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L25
            r1.add(r2)     // Catch: java.lang.Throwable -> L3c
            goto L25
        L3c:
            r4 = move-exception
            goto L57
        L3e:
            if (r5 == 0) goto L5f
            java.util.Iterator r4 = r5.iterator()     // Catch: java.lang.Throwable -> L3c
        L44:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L5f
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L3c
            r3.IL1Iii(r5, r0)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L44
            r1.add(r5)     // Catch: java.lang.Throwable -> L3c
            goto L44
        L57:
            丨丨丨丨I丨1.IL1Iii r5 = r3.identityScope     // Catch: java.lang.Throwable -> L1c
            if (r5 == 0) goto L5e
            r5.unlock()     // Catch: java.lang.Throwable -> L1c
        L5e:
            throw r4     // Catch: java.lang.Throwable -> L1c
        L5f:
            丨丨丨丨I丨1.IL1Iii r4 = r3.identityScope     // Catch: java.lang.Throwable -> L1c
            if (r4 == 0) goto L66
            r4.unlock()     // Catch: java.lang.Throwable -> L1c
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            丨丨LL1丨i1.IL1Iii r4 = r3.db     // Catch: java.lang.Throwable -> L76
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L78
            丨丨丨丨I丨1.IL1Iii r4 = r3.identityScope     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L78
            r4.IL1Iii(r1)     // Catch: java.lang.Throwable -> L76
            goto L78
        L76:
            r4 = move-exception
            goto L80
        L78:
            丨丨LL1丨i1.IL1Iii r4 = r3.db
            r4.endTransaction()
            return
        L7e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L76
        L80:
            丨丨LL1丨i1.IL1Iii r5 = r3.db
            r5.endTransaction()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.IL1Iii.ILil(java.lang.Iterable, java.lang.Iterable):void");
    }

    public void delete(Object obj) {
        assertSinglePk();
        deleteByKey(getKeyVerified(obj));
    }

    public void deleteByKey(Object obj) {
        assertSinglePk();
        p276LL1i1.I1I i1iILil = this.statements.ILil();
        if (this.db.isDbLockedByCurrentThread()) {
            synchronized (i1iILil) {
                IL1Iii(obj, i1iILil);
            }
        } else {
            this.db.beginTransaction();
            try {
                synchronized (i1iILil) {
                    IL1Iii(obj, i1iILil);
                }
                this.db.setTransactionSuccessful();
            } finally {
                this.db.endTransaction();
            }
        }
        p287I1.IL1Iii iL1Iii = this.identityScope;
        if (iL1Iii != null) {
            iL1Iii.remove(obj);
        }
    }

    public Object getKeyVerified(Object obj) {
        Object key = getKey(obj);
        if (key == null) {
            if (obj == null) {
                throw new NullPointerException("Entity may not be null");
            }
            throw new DaoException("Entity has no key");
        }
        return key;
    }

    public void insertInTx(Iterable<Object> iterable, boolean z) {
        m15322IL(this.statements.m13962IL(), iterable, z);
    }

    public void insertOrReplaceInTx(Iterable<Object> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public Object load(Object obj) {
        Object obj2;
        assertSinglePk();
        if (obj == null) {
            return null;
        }
        p287I1.IL1Iii iL1Iii = this.identityScope;
        if (iL1Iii != null && (obj2 = iL1Iii.get(obj)) != null) {
            return obj2;
        }
        return loadUniqueAndCloseCursor(this.db.rawQuery(this.statements.m13965lLi1LL(), new String[]{obj.toString()}));
    }

    public List<Object> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.Object> loadAllFromCursor(android.database.Cursor r7) {
        /*
            r6 = this;
            int r0 = r7.getCount()
            if (r0 != 0) goto Lc
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            return r7
        Lc:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            boolean r2 = r7 instanceof android.database.CrossProcessCursor
            r3 = 0
            if (r2 == 0) goto L4e
            r2 = r7
            android.database.CrossProcessCursor r2 = (android.database.CrossProcessCursor) r2
            android.database.CursorWindow r2 = r2.getWindow()
            if (r2 == 0) goto L4c
            int r4 = r2.getNumRows()
            if (r4 != r0) goto L2c
            l丨l1iI.ILil r7 = new l丨l1iI.ILil
            r7.<init>(r2)
            r4 = 1
            goto L50
        L2c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Window vs. result size: "
            r4.append(r5)
            int r5 = r2.getNumRows()
            r4.append(r5)
            java.lang.String r5 = "/"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            org.greenrobot.greendao.IL.IL1Iii(r4)
        L4c:
            r4 = r3
            goto L50
        L4e:
            r2 = 0
            goto L4c
        L50:
            boolean r5 = r7.moveToFirst()
            if (r5 == 0) goto L8d
            丨丨丨丨I丨1.IL1Iii r5 = r6.identityScope
            if (r5 == 0) goto L62
            r5.lock()
            丨丨丨丨I丨1.IL1Iii r5 = r6.identityScope
            r5.ILil(r0)
        L62:
            if (r4 != 0) goto L70
            if (r2 == 0) goto L70
            丨丨丨丨I丨1.IL1Iii r0 = r6.identityScope     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L70
            r6.m15324lLi1LL(r7, r2, r1)     // Catch: java.lang.Throwable -> L6e
            goto L7d
        L6e:
            r7 = move-exception
            goto L85
        L70:
            java.lang.Object r0 = r6.loadCurrent(r7, r3, r3)     // Catch: java.lang.Throwable -> L6e
            r1.add(r0)     // Catch: java.lang.Throwable -> L6e
            boolean r0 = r7.moveToNext()     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L70
        L7d:
            丨丨丨丨I丨1.IL1Iii r7 = r6.identityScope
            if (r7 == 0) goto L8d
            r7.unlock()
            return r1
        L85:
            丨丨丨丨I丨1.IL1Iii r0 = r6.identityScope
            if (r0 == 0) goto L8c
            r0.unlock()
        L8c:
            throw r7
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.IL1Iii.loadAllFromCursor(android.database.Cursor):java.util.List");
    }

    public Object loadByRowId(long j) {
        return loadUniqueAndCloseCursor(this.db.rawQuery(this.statements.m13964iILLL1(), new String[]{Long.toString(j)}));
    }

    public Object loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    public Object loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m15324lLi1LL(Cursor cursor, CursorWindow cursorWindow, List list) {
        int startPosition = cursorWindow.getStartPosition() + cursorWindow.getNumRows();
        int i = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            if (i + 1 >= startPosition) {
                CursorWindow cursorWindowM15323iILLL1 = m15323iILLL1(cursor);
                if (cursorWindowM15323iILLL1 != null) {
                    startPosition = cursorWindowM15323iILLL1.getStartPosition() + cursorWindowM15323iILLL1.getNumRows();
                } else {
                    return;
                }
            } else if (!cursor.moveToNext()) {
                return;
            }
            i += 2;
        }
    }

    public p083LiI11.lLi1LL queryBuilder() {
        return p083LiI11.lLi1LL.m2872L11I(this);
    }

    public IL queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public void refresh(Object obj) {
        assertSinglePk();
        Object keyVerified = getKeyVerified(obj);
        Cursor cursorRawQuery = this.db.rawQuery(this.statements.m13965lLi1LL(), new String[]{keyVerified.toString()});
        try {
            if (cursorRawQuery.moveToFirst()) {
                if (cursorRawQuery.isLast()) {
                    readEntity(cursorRawQuery, obj, 0);
                    attachEntity(keyVerified, obj, true);
                    return;
                } else {
                    throw new DaoException("Expected unique result, but count was " + cursorRawQuery.getCount());
                }
            }
            throw new DaoException("Entity does not exist in the database anymore: " + obj.getClass() + " with key " + keyVerified);
        } finally {
            cursorRawQuery.close();
        }
    }

    public void save(Object obj) {
        if (hasKey(obj)) {
            update(obj);
        } else {
            insert(obj);
        }
    }

    public void update(Object obj) {
        assertSinglePk();
        p276LL1i1.I1I i1iM13963IiL = this.statements.m13963IiL();
        if (this.db.isDbLockedByCurrentThread()) {
            synchronized (i1iM13963IiL) {
                try {
                    if (this.isStandardSQLite) {
                        updateInsideSynchronized(obj, (SQLiteStatement) i1iM13963IiL.IL1Iii(), true);
                    } else {
                        updateInsideSynchronized(obj, i1iM13963IiL, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        this.db.beginTransaction();
        try {
            synchronized (i1iM13963IiL) {
                updateInsideSynchronized(obj, i1iM13963IiL, true);
            }
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public void insertOrReplaceInTx(Object... objArr) {
        insertOrReplaceInTx(Arrays.asList(objArr), isEntityUpdateable());
    }

    public void updateInsideSynchronized(Object obj, SQLiteStatement sQLiteStatement, boolean z) {
        bindValues(sQLiteStatement, obj);
        int length = this.config.f17760LlIl.length + 1;
        Object key = getKey(obj);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, obj, z);
    }

    public void updateInTx(Object... objArr) {
        updateInTx(Arrays.asList(objArr));
    }
}
