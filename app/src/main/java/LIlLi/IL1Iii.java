package LIlLi;

import android.database.Cursor;
import android.database.SQLException;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static WeakReference f22535IL1Iii;

    /* JADX INFO: renamed from: LIlLi.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0046IL1Iii {
        void IL1Iii(p276LL1i1.IL1Iii iL1Iii, boolean z);

        void ILil(p276LL1i1.IL1Iii iL1Iii, boolean z);
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f22536I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public int f22537IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f22538ILil;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public String f22539Ilil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f1420IL;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public boolean f1421lLi1LL;

        public static List ILil(p276LL1i1.IL1Iii iL1Iii, String str) {
            String str2 = "PRAGMA table_info(`" + str + "`)";
            IL1Iii.m2036L11I(str2);
            Cursor cursorRawQuery = iL1Iii.rawQuery(str2, null);
            if (cursorRawQuery == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            while (cursorRawQuery.moveToNext()) {
                ILil iLil = new ILil();
                boolean z = false;
                iLil.f22537IL1Iii = cursorRawQuery.getInt(0);
                iLil.f22538ILil = cursorRawQuery.getString(1);
                iLil.f22536I1I = cursorRawQuery.getString(2);
                iLil.f1420IL = cursorRawQuery.getInt(3) == 1;
                iLil.f22539Ilil = cursorRawQuery.getString(4);
                if (cursorRawQuery.getInt(5) == 1) {
                    z = true;
                }
                iLil.f1421lLi1LL = z;
                arrayList.add(iLil);
            }
            cursorRawQuery.close();
            return arrayList;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return obj != null && getClass() == obj.getClass() && this.f22538ILil.equals(((ILil) obj).f22538ILil);
            }
            return true;
        }

        public String toString() {
            return "TableInfo{cid=" + this.f22537IL1Iii + ", name='" + this.f22538ILil + "', type='" + this.f22536I1I + "', notnull=" + this.f1420IL + ", dfltValue='" + this.f22539Ilil + "', pk=" + this.f1421lLi1LL + AbstractJsonLexerKt.END_OBJ;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m2034IL(p276LL1i1.IL1Iii iL1Iii, Class... clsArr) {
        for (Class cls : clsArr) {
            p181ll1iI.IL1Iii iL1Iii2 = new p181ll1iI.IL1Iii(iL1Iii, cls);
            String str = iL1Iii2.f17764;
            if (m2038lLi1LL(iL1Iii, false, str)) {
                try {
                    String strConcat = iL1Iii2.f17764.concat("_TEMP");
                    iL1Iii.execSQL("DROP TABLE IF EXISTS " + strConcat + ";");
                    iL1Iii.execSQL("CREATE TEMPORARY TABLE " + strConcat + " AS SELECT * FROM `" + str + "`;");
                    StringBuilder sb = new StringBuilder();
                    sb.append("【Table】");
                    sb.append(str);
                    sb.append("\n ---Columns-->");
                    sb.append(Ilil(iL1Iii2));
                    m2036L11I(sb.toString());
                    m2036L11I("【Generate temp table】" + strConcat);
                } catch (SQLException unused) {
                }
            } else {
                m2036L11I("【New Table】" + str);
            }
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m2036L11I(String str) {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean m2038lLi1LL(p276LL1i1.IL1Iii iL1Iii, boolean z, String str) {
        int i;
        if (iL1Iii == null || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = iL1Iii.rawQuery("SELECT COUNT(*) FROM `" + (z ? "sqlite_temp_master" : "sqlite_master") + "` WHERE type = ? AND name = ?", new String[]{"table", str});
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                i = 0;
            }
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst()) {
                i = cursorRawQuery.getInt(0);
                cursorRawQuery.close();
                return i > 0;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return false;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m2039il(p276LL1i1.IL1Iii iL1Iii, String str, boolean z, Class... clsArr) {
        if (clsArr.length < 1) {
            return;
        }
        try {
            for (Class cls : clsArr) {
                cls.getDeclaredMethod(str, p276LL1i1.IL1Iii.class, Boolean.TYPE).invoke(null, iL1Iii, Boolean.valueOf(z));
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }

    public static void I1I(p276LL1i1.IL1Iii iL1Iii, boolean z, Class... clsArr) {
        m2039il(iL1Iii, "dropTable", z, clsArr);
        m2036L11I("【Drop all table by reflect】");
    }

    public static void ILL(p276LL1i1.IL1Iii iL1Iii, Class... clsArr) {
        for (Class cls : clsArr) {
            String str = new p181ll1iI.IL1Iii(iL1Iii, cls).f17764;
            String strConcat = str.concat("_TEMP");
            if (m2038lLi1LL(iL1Iii, true, strConcat)) {
                try {
                    List<ILil> listILil = ILil.ILil(iL1Iii, str);
                    List<ILil> listILil2 = ILil.ILil(iL1Iii, strConcat);
                    ArrayList arrayList = new ArrayList(listILil.size());
                    ArrayList arrayList2 = new ArrayList(listILil.size());
                    for (ILil iLil : listILil2) {
                        if (listILil.contains(iLil)) {
                            String str2 = '`' + iLil.f22538ILil + '`';
                            arrayList2.add(str2);
                            arrayList.add(str2);
                        }
                    }
                    for (ILil iLil2 : listILil) {
                        if (iLil2.f1420IL && !listILil2.contains(iLil2)) {
                            String str3 = '`' + iLil2.f22538ILil + '`';
                            arrayList2.add(str3);
                            arrayList.add((iLil2.f22539Ilil != null ? "'" + iLil2.f22539Ilil + "' AS " : "'' AS ") + str3);
                        }
                    }
                    if (arrayList2.size() != 0) {
                        iL1Iii.execSQL("REPLACE INTO `" + str + "` (" + TextUtils.join(",", arrayList2) + ") SELECT " + TextUtils.join(",", arrayList) + " FROM " + strConcat + ";");
                        StringBuilder sb = new StringBuilder();
                        sb.append("【Restore data】 to ");
                        sb.append(str);
                        m2036L11I(sb.toString());
                    }
                    iL1Iii.execSQL("DROP TABLE " + strConcat);
                    m2036L11I("【Drop temp table】" + strConcat);
                } catch (SQLException unused) {
                }
            }
        }
    }

    public static void ILil(p276LL1i1.IL1Iii iL1Iii, boolean z, Class... clsArr) {
        m2039il(iL1Iii, "createTable", z, clsArr);
        m2036L11I("【Create all table by reflect】");
    }

    public static String Ilil(p181ll1iI.IL1Iii iL1Iii) {
        if (iL1Iii == null) {
            return "no columns";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            String[] strArr = iL1Iii.f17760LlIl;
            if (i >= strArr.length) {
                break;
            }
            sb.append(strArr[i]);
            sb.append(",");
            i++;
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m2035IiL(p276LL1i1.IL1Iii iL1Iii, Class... clsArr) {
        m2036L11I("【Generate temp table】start");
        m2034IL(iL1Iii, clsArr);
        m2036L11I("【Generate temp table】complete");
        WeakReference weakReference = f22535IL1Iii;
        InterfaceC0046IL1Iii interfaceC0046IL1Iii = weakReference != null ? (InterfaceC0046IL1Iii) weakReference.get() : null;
        if (interfaceC0046IL1Iii != null) {
            interfaceC0046IL1Iii.ILil(iL1Iii, true);
            m2036L11I("【Drop all table by listener】");
            interfaceC0046IL1Iii.IL1Iii(iL1Iii, false);
            m2036L11I("【Create all table by listener】");
        } else {
            I1I(iL1Iii, true, clsArr);
            ILil(iL1Iii, false, clsArr);
        }
        m2036L11I("【Restore data】start");
        ILL(iL1Iii, clsArr);
        m2036L11I("【Restore data】complete");
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m2037iILLL1(p276LL1i1.IL1Iii iL1Iii, InterfaceC0046IL1Iii interfaceC0046IL1Iii, Class... clsArr) {
        f22535IL1Iii = new WeakReference(interfaceC0046IL1Iii);
        m2035IiL(iL1Iii, clsArr);
    }
}
