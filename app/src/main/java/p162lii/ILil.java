package p162lii;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import p156lL1Ll.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f31310IL1Iii = new HashMap();

    public static ILil I1I(IiL iiL) {
        return (ILil) iiL.m12932iILLL1(ILil.class, new Supplier() { // from class: lii丨.IL1Iii
            @Override // java.util.function.Supplier
            public final Object get() {
                return ILil.ILil();
            }
        });
    }

    public static ILil ILil() {
        return new ILil();
    }

    public void Ilil(String str, boolean z) {
        synchronized (this.f31310IL1Iii) {
            this.f31310IL1Iii.put(str, Boolean.valueOf(z));
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Boolean m13181IL(String str) {
        Boolean bool;
        synchronized (this.f31310IL1Iii) {
            bool = (Boolean) this.f31310IL1Iii.get(str);
        }
        return bool;
    }
}
