package com.blankj.utilcode.util;

import com.smartdigimkt.o1.b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class iIi1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final String f24823IL1Iii = System.getProperty("line.separator");

    public static String IL1Iii(Throwable th) {
        List listILil;
        ArrayList arrayList = new ArrayList();
        while (th != null && !arrayList.contains(th)) {
            arrayList.add(th);
            th = th.getCause();
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        int i = size - 1;
        List listILil2 = ILil((Throwable) arrayList.get(i));
        while (true) {
            int i2 = size - 1;
            if (i2 < 0) {
                break;
            }
            if (i2 != 0) {
                listILil = ILil((Throwable) arrayList.get(size - 2));
                I1I(listILil2, listILil);
            } else {
                listILil = listILil2;
            }
            if (i2 == i) {
                arrayList2.add(((Throwable) arrayList.get(i2)).toString());
            } else {
                arrayList2.add(" Caused by: " + ((Throwable) arrayList.get(i2)).toString());
            }
            arrayList2.addAll(listILil2);
            listILil2 = listILil;
            size = i2;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(f24823IL1Iii);
        }
        return sb.toString();
    }

    public static List ILil(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.toString(), f24823IL1Iii);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(b.Z2);
            if (iIndexOf != -1 && strNextToken.substring(0, iIndexOf).trim().isEmpty()) {
                arrayList.add(strNextToken);
                z = true;
            } else if (z) {
                break;
            }
        }
        return arrayList;
    }

    public static void I1I(List list, List list2) {
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (((String) list.get(size)).equals((String) list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }
}
