package org.htmlcleaner;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: org.htmlcleaner.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Map f32896IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public llliI f32897ILil = new llliI();

    public llliI I1I(String str) {
        if (str != null) {
            return (llliI) this.f32896IL1Iii.get(str.toLowerCase());
        }
        return null;
    }

    public void IL1Iii() {
        this.f32896IL1Iii.clear();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean m15416IL(String str) {
        return str != null && this.f32896IL1Iii.containsKey(str.toLowerCase());
    }

    public String ILil(String str) {
        llliI llliiI1I;
        if (m15416IL(str) && (llliiI1I = I1I(str)) != null) {
            return llliiI1I.m15425IL();
        }
        return str;
    }

    public Map Ilil(String str, Map map) {
        llliI llliiI1I = I1I(str);
        if (llliiI1I != null) {
            map = llliiI1I.IL1Iii(map);
        }
        return this.f32897ILil.IL1Iii(map);
    }
}
