package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.lLi1LL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final lLi1LL.IL1Iii f24896ILil = new IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f24897IL1Iii = new HashMap();

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.iI丨LLL1$IL1Iii */
    public class IL1Iii implements lLi1LL.IL1Iii {
        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        public Class IL1Iii() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.lLi1LL.IL1Iii
        public lLi1LL ILil(Object obj) {
            return new ILil(obj);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.iI丨LLL1$ILil */
    public static final class ILil implements lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f24898IL1Iii;

        @Override // com.bumptech.glide.load.data.lLi1LL
        public void ILil() {
        }

        @Override // com.bumptech.glide.load.data.lLi1LL
        public Object IL1Iii() {
            return this.f24898IL1Iii;
        }

        public ILil(Object obj) {
            this.f24898IL1Iii = obj;
        }
    }

    public synchronized lLi1LL IL1Iii(Object obj) {
        lLi1LL.IL1Iii iL1Iii;
        try {
            p048LIl.ILL.m2054IL(obj);
            iL1Iii = (lLi1LL.IL1Iii) this.f24897IL1Iii.get(obj.getClass());
            if (iL1Iii == null) {
                Iterator it = this.f24897IL1Iii.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    lLi1LL.IL1Iii iL1Iii2 = (lLi1LL.IL1Iii) it.next();
                    if (iL1Iii2.IL1Iii().isAssignableFrom(obj.getClass())) {
                        iL1Iii = iL1Iii2;
                        break;
                    }
                }
            }
            if (iL1Iii == null) {
                iL1Iii = f24896ILil;
            }
        } catch (Throwable th) {
            throw th;
        }
        return iL1Iii.ILil(obj);
    }

    public synchronized void ILil(lLi1LL.IL1Iii iL1Iii) {
        this.f24897IL1Iii.put(iL1Iii.IL1Iii(), iL1Iii);
    }
}
