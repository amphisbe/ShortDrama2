package p044LI1l;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p116il1L.AbstractC3393il;
import p270I11.IiL;

/* JADX INFO: renamed from: LI1丨l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Charset f22413ILil = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f22414IL1Iii;

    /* JADX INFO: renamed from: LI1丨l.iI丨LLL1$IL1Iii */
    public class IL1Iii extends JSONObject {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f22415IL1Iii;

        public IL1Iii(String str) throws JSONException {
            this.f22415IL1Iii = str;
            put("userId", str);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1865llL1ii(String str, Map map) throws Throwable {
        m1864lIlii(str, map, false);
    }

    public static Map Ilil(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, LlLI1(jSONObject, next));
        }
        return map;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m1857IiL(Map map) {
        return new JSONObject(map).toString();
    }

    public static String Lil(String str) {
        return new IL1Iii(str).toString();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m1858Ll1(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(new JSONObject(AbstractC1249il.f22419IL1Iii.ILil(list.get(i))));
            } catch (JSONException e) {
                lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Exception parsing rollout assignment!", e);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static List m1860lLi1LL(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(AbstractC1249il.IL1Iii(string));
            } catch (Exception e) {
                lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Failed de-serializing rollouts state. " + string, e);
            }
        }
        return arrayList;
    }

    public File I1I(String str) {
        return this.f22414IL1Iii.m17033llL1ii(str, "rollouts-state");
    }

    public File IL1Iii(String str) {
        return this.f22414IL1Iii.m17033llL1ii(str, "internal-keys");
    }

    public String ILL(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM1861IL = m1861IL(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM1861IL.exists() || fileM1861IL.length() == 0) {
            lILi1lLl.iILLL1.m12885lLi1LL().ILil("No userId set for session " + str);
            m1859lIiI(fileM1861IL);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM1861IL);
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
            AbstractC3393il.m10663lLi1LL(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
        try {
            try {
                String strM1863iILLL1 = m1863iILLL1(AbstractC3393il.m10658LlLLL(fileInputStream));
                lILi1lLl.iILLL1.m12885lLi1LL().ILil("Loaded userId " + strM1863iILLL1 + " for session " + str);
                AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close user metadata file.");
                return strM1863iILLL1;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                AbstractC3393il.m10663lLi1LL(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error deserializing user metadata.", e);
            m1859lIiI(fileM1861IL);
            AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close user metadata file.");
            return null;
        }
    }

    public File ILil(String str) {
        return this.f22414IL1Iii.m17033llL1ii(str, "keys");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public File m1861IL(String str) {
        return this.f22414IL1Iii.m17033llL1ii(str, "user-data");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Map m1862L11I(String str, boolean z) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        File fileIL1Iii = z ? IL1Iii(str) : ILil(str);
        if (!fileIL1Iii.exists() || fileIL1Iii.length() == 0) {
            m1856ILl(fileIL1Iii, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        try {
            try {
                fileInputStream = new FileInputStream(fileIL1Iii);
            } catch (Exception e2) {
                fileInputStream = null;
                e = e2;
            } catch (Throwable th2) {
                ?? r1 = 0;
                th = th2;
                AbstractC3393il.m10663lLi1LL(r1, "Failed to close user metadata file.");
                throw th;
            }
            try {
                Map mapIlil = Ilil(AbstractC3393il.m10658LlLLL(fileInputStream));
                AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close user metadata file.");
                return mapIlil;
            } catch (Exception e3) {
                e = e3;
                lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error deserializing user metadata.", e);
                m1859lIiI(fileIL1Iii);
                AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close user metadata file.");
                return Collections.EMPTY_MAP;
            }
        } catch (Throwable th3) {
            th = th3;
            AbstractC3393il.m10663lLi1LL(r1, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    public void iIi1(String str, List list) throws Throwable {
        Throwable th;
        BufferedWriter bufferedWriter;
        Exception e;
        String strM1858Ll1;
        File fileI1I = I1I(str);
        ?? IsEmpty = list.isEmpty();
        if (IsEmpty != 0) {
            m1856ILl(fileI1I, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            try {
                strM1858Ll1 = m1858Ll1(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileI1I), f22413ILil));
            } catch (Exception e2) {
                bufferedWriter = null;
                e = e2;
            } catch (Throwable th2) {
                IsEmpty = 0;
                th = th2;
                AbstractC3393il.m10663lLi1LL(IsEmpty, "Failed to close rollouts state file.");
                throw th;
            }
            try {
                bufferedWriter.write(strM1858Ll1);
                bufferedWriter.flush();
                AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error serializing rollouts state.", e);
                m1859lIiI(fileI1I);
                AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close rollouts state file.");
            }
        } catch (Throwable th3) {
            th = th3;
            AbstractC3393il.m10663lLi1LL(IsEmpty, "Failed to close rollouts state file.");
            throw th;
        }
    }

    public void iIlLiL(String str, String str2) throws Throwable {
        File fileM1861IL = m1861IL(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strLil = Lil(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM1861IL), f22413ILil));
                try {
                    bufferedWriter2.write(strLil);
                    bufferedWriter2.flush();
                    AbstractC3393il.m10663lLi1LL(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error serializing user metadata.", e);
                    AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m1863iILLL1(String str) {
        return LlLI1(new JSONObject(str), "userId");
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m1864lIlii(String str, Map map, boolean z) throws Throwable {
        File fileIL1Iii = z ? IL1Iii(str) : ILil(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM1857IiL = m1857IiL(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileIL1Iii), f22413ILil));
                try {
                    bufferedWriter2.write(strM1857IiL);
                    bufferedWriter2.flush();
                    AbstractC3393il.m10663lLi1LL(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error serializing key/value metadata.", e);
                    m1859lIiI(fileIL1Iii);
                    AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    AbstractC3393il.m10663lLi1LL(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public List m1866il(String str) throws Throwable {
        File fileI1I = I1I(str);
        if (!fileI1I.exists() || fileI1I.length() == 0) {
            m1856ILl(fileI1I, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileI1I);
                try {
                    List listM1860lLi1LL = m1860lLi1LL(AbstractC3393il.m10658LlLLL(fileInputStream2));
                    lILi1lLl.iILLL1.m12885lLi1LL().ILil("Loaded rollouts state:\n" + listM1860lLi1LL + "\nfor session " + str);
                    AbstractC3393il.m10663lLi1LL(fileInputStream2, "Failed to close rollouts state file.");
                    return listM1860lLi1LL;
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    lILi1lLl.iILLL1.m12885lLi1LL().m12888Ll1("Error deserializing rollouts state.", e);
                    m1859lIiI(fileI1I);
                    AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.EMPTY_LIST;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    AbstractC3393il.m10663lLi1LL(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public iILLL1(IiL iiL) {
        this.f22414IL1Iii = iiL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static void m1856ILl(File file, String str) {
        if (file.exists() && file.delete()) {
            lILi1lLl.iILLL1.m12885lLi1LL().m12890iILLL1(String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    public static String LlLI1(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static void m1859lIiI(File file) {
        if (file.exists() && file.delete()) {
            lILi1lLl.iILLL1.m12885lLi1LL().m12890iILLL1("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }
}
