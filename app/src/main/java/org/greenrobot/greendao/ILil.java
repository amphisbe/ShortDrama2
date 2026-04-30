package org.greenrobot.greendao;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil {
    protected final Map<Class<? extends IL1Iii>, p181ll1iI.IL1Iii> daoConfigMap = new HashMap();
    protected final p276LL1i1.IL1Iii db;
    protected final int schemaVersion;

    public p276LL1i1.IL1Iii getDatabase() {
        return this.db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public void registerDaoClass(Class<? extends IL1Iii> cls) {
        this.daoConfigMap.put(cls, new p181ll1iI.IL1Iii(this.db, cls));
    }

    public ILil(p276LL1i1.IL1Iii iL1Iii, int i) {
        this.db = iL1Iii;
        this.schemaVersion = i;
    }
}
