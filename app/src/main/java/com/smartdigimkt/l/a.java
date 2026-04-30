package com.smartdigimkt.l;

import com.smartdigimkt.l.c;
import com.thinkup.core.common.n.mo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a extends Exception {
    private static final long b = 1;
    private List<c.b.a> a;

    public void a(c.b.a aVar) {
        this.a.add(aVar);
    }

    public void a(List<c.b.a> list) {
        this.a.addAll(list);
    }

    public List<c.b.a> b() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (c.b.a aVar : this.a) {
            sb.append(aVar.toString());
            sb.append(";");
            try {
                int i = 0;
                if (aVar.getCause() instanceof NoSuchFieldException) {
                    Field[] declaredFields = aVar.b().getDeclaredFields();
                    sb.append(aVar.b().getName());
                    sb.append(mo.ono);
                    sb.append(aVar.c());
                    sb.append(";");
                    while (i < declaredFields.length) {
                        sb.append(declaredFields[i].getName());
                        sb.append("/");
                        i++;
                    }
                } else if (aVar.getCause() instanceof NoSuchMethodException) {
                    Method[] declaredMethods = aVar.b().getDeclaredMethods();
                    sb.append(aVar.b().getName());
                    sb.append("->");
                    sb.append(aVar.d());
                    sb.append(";");
                    while (i < declaredMethods.length) {
                        if (aVar.d().equals(declaredMethods[i].getName())) {
                            sb.append(declaredMethods[i].toGenericString());
                            sb.append("/");
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            sb.append("@@@@");
        }
        return sb.toString();
    }

    public a(String str) {
        super(str);
        this.a = new ArrayList();
    }

    public static a a(a aVar, a aVar2) {
        if (aVar == null) {
            return aVar2;
        }
        if (aVar2 == null) {
            return aVar;
        }
        a aVar3 = new a(aVar.getMessage() + ";" + aVar2.getMessage());
        aVar3.a(aVar.b());
        aVar3.a(aVar2.b());
        return aVar3;
    }
}
