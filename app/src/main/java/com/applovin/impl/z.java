package com.applovin.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class z {
    private final Map a;
    private final List b;

    public boolean a(Object obj) {
        return obj instanceof z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (!zVar.a(this)) {
            return false;
        }
        Map mapA = a();
        Map mapA2 = zVar.a();
        if (mapA != null ? !mapA.equals(mapA2) : mapA2 != null) {
            return false;
        }
        List listB = b();
        List listB2 = zVar.b();
        return listB != null ? listB.equals(listB2) : listB2 == null;
    }

    public Map a() {
        return this.a;
    }

    public List b() {
        return this.b;
    }

    public String toString() {
        return "AppAdsTxt(domainEntries=" + a() + ", invalidEntries=" + b() + ")";
    }

    public z(Map map, List list) {
        this.a = map;
        this.b = list;
    }

    public int hashCode() {
        int iHashCode;
        Map mapA = a();
        int iHashCode2 = 43;
        if (mapA == null) {
            iHashCode = 43;
        } else {
            iHashCode = mapA.hashCode();
        }
        List listB = b();
        int i = (iHashCode + 59) * 59;
        if (listB != null) {
            iHashCode2 = listB.hashCode();
        }
        return i + iHashCode2;
    }
}
