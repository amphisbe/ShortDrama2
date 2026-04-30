package freemarker.core;

import freemarker.template.utility.DateUtil;

/* JADX INFO: renamed from: freemarker.core.li丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC3297li extends LIIL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Object f29668IL1Iii = new Object();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Object f29669ILil = new Object();

    public DateUtil.ILil I1I(Environment environment) {
        Object obj = f29668IL1Iii;
        DateUtil.ILil iLil = (DateUtil.ILil) environment.lILIlI(obj);
        if (iLil != null) {
            return iLil;
        }
        DateUtil.IL il2 = new DateUtil.IL();
        environment.m9371LLi(obj, il2);
        return il2;
    }

    public DateUtil.IL1Iii ILil(Environment environment) {
        Object obj = f29669ILil;
        DateUtil.IL1Iii iL1Iii = (DateUtil.IL1Iii) environment.lILIlI(obj);
        if (iL1Iii != null) {
            return iL1Iii;
        }
        DateUtil.I1I i1i = new DateUtil.I1I();
        environment.m9371LLi(obj, i1i);
        return i1i;
    }
}
