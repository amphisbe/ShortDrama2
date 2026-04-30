package p042L1ll;

import freemarker.template.L111;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: L1丨ll.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LlIl extends ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Member f22280IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Class[] f22281ILil;

    public LlIl(Method method, Class[] clsArr) {
        this.f22280IL1Iii = method;
        this.f22281ILil = clsArr;
    }

    @Override // p042L1ll.ILL
    public Object I1I(iILLL1 iilll1, Object[] objArr) {
        return ((Constructor) this.f22280IL1Iii).newInstance(objArr);
    }

    @Override // p042L1ll.ILL
    public String IL1Iii() {
        return I.m1703ILl(this.f22280IL1Iii);
    }

    @Override // p042L1ll.ILL
    public Class[] ILil() {
        return this.f22281ILil;
    }

    @Override // p042L1ll.ILL
    public boolean Ilil() {
        return this.f22280IL1Iii instanceof Constructor;
    }

    @Override // p042L1ll.ILL
    /* JADX INFO: renamed from: I丨L */
    public L111 mo1695IL(iILLL1 iilll1, Object obj, Object[] objArr) {
        return iilll1.I11L(obj, (Method) this.f22280IL1Iii, objArr);
    }

    @Override // p042L1ll.ILL
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo1696iILLL1() {
        return I.m1705IiL(this.f22280IL1Iii);
    }

    @Override // p042L1ll.ILL
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo1697lLi1LL() {
        return (this.f22280IL1Iii.getModifiers() & 8) != 0;
    }

    public LlIl(Constructor constructor, Class[] clsArr) {
        this.f22280IL1Iii = constructor;
        this.f22281ILil = clsArr;
    }
}
