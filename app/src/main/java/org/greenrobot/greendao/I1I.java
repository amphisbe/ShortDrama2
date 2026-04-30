package org.greenrobot.greendao;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import p083LiI11.lLi1LL;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class I1I {
    private final p276LL1i1.IL1Iii db;
    private final Map<Class<?>, IL1Iii> entityToDao = new HashMap();
    private volatile p043L1ll.I1I rxTxIo;
    private volatile p043L1ll.I1I rxTxPlain;

    public <V> V callInTx(Callable<V> callable) throws Exception {
        this.db.beginTransaction();
        try {
            V vCall = callable.call();
            this.db.setTransactionSuccessful();
            return vCall;
        } finally {
            this.db.endTransaction();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.db.beginTransaction();
        try {
            try {
                V vCall = callable.call();
                this.db.setTransactionSuccessful();
                return vCall;
            } catch (Exception e) {
                throw new DaoException("Callable failed", e);
            }
        } finally {
            this.db.endTransaction();
        }
    }

    public Collection<IL1Iii> getAllDaos() {
        return Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public IL1Iii getDao(Class<? extends Object> cls) {
        IL1Iii iL1Iii = this.entityToDao.get(cls);
        if (iL1Iii != null) {
            return iL1Iii;
        }
        throw new DaoException("No DAO registered for " + cls);
    }

    public p276LL1i1.IL1Iii getDatabase() {
        return this.db;
    }

    public <T> void registerDao(Class<T> cls, IL1Iii iL1Iii) {
        this.entityToDao.put(cls, iL1Iii);
    }

    public void runInTx(Runnable runnable) {
        this.db.beginTransaction();
        try {
            runnable.run();
            this.db.setTransactionSuccessful();
        } finally {
            this.db.endTransaction();
        }
    }

    public p043L1ll.I1I rxTx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new p043L1ll.I1I(this, Schedulers.io());
        }
        return this.rxTxIo;
    }

    public p043L1ll.I1I rxTxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new p043L1ll.I1I(this);
        }
        return this.rxTxPlain;
    }

    public org.greenrobot.greendao.async.ILil startAsyncSession() {
        return new org.greenrobot.greendao.async.ILil(this);
    }

    public I1I(p276LL1i1.IL1Iii iL1Iii) {
        this.db = iL1Iii;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t) {
        getDao(t.getClass()).delete(t);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t) {
        return getDao(t.getClass()).insert(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t) {
        return getDao(t.getClass()).insertOrReplace(t);
    }

    public <T, K> T load(Class<T> cls, K k) {
        return (T) getDao(cls).load(k);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return (List<T>) getDao(cls).loadAll();
    }

    public <T> lLi1LL queryBuilder(Class<T> cls) {
        return getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return (List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t) {
        getDao(t.getClass()).refresh(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t) {
        getDao(t.getClass()).update(t);
    }
}
