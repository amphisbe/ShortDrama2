package p240iIl;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String[] f33550ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Object[] f33549IL1Iii = new Object[0];

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final boolean f33548I1I = ((Boolean) AccessController.doPrivileged(new C1138IL1Iii())).booleanValue();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Object f19795IL = new Object();

    /* JADX INFO: renamed from: 丨iIl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C1138IL1Iii implements PrivilegedAction {
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Boolean run() {
            return Boolean.valueOf("ignore".equals(System.getProperty("osgi.nls.warnings")));
        }
    }

    public class ILil implements PrivilegedAction {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ String f33551IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Class f33552ILil;

        public ILil(String str, Class cls) {
            this.f33551IL1Iii = str;
            this.f33552ILil = cls;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void run() {
            IL1Iii.m16369lLi1LL(this.f33551IL1Iii, this.f33552ILil);
            return null;
        }
    }

    public static void I1I(String str, Class cls, Map map, Field[] fieldArr, boolean z) {
        for (Field field : fieldArr) {
            if ((field.getModifiers() & 25) == 9 && map.get(field.getName()) != f19795IL) {
                try {
                    String str2 = "NLS missing message: " + field.getName() + " in: " + str;
                    if (p230Ll.IL1Iii.f33430IL1Iii) {
                        System.out.println(str2);
                    }
                    m16368iILLL1(2, str2, null);
                    if (!z) {
                        field.setAccessible(true);
                    }
                    field.set(null, str2);
                } catch (Exception e) {
                    m16368iILLL1(4, "Error setting the missing message value for: " + field.getName(), e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m16368iILLL1(int i, String str, Exception exc) {
        if (i == 2 && f33548I1I) {
            return;
        }
        String str2 = i != 4 ? "Warning: " : "Error: ";
        if (str != null) {
            str2 = str2 + str;
        }
        if (exc != null) {
            str2 = String.valueOf(str2) + ": " + exc.getMessage();
        }
        System.err.println(str2);
        if (exc != null) {
            exc.printStackTrace();
        }
    }

    public static class I1I extends Properties {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final boolean f19796L11;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f19797ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Map f19798;

        @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
        public synchronized Object put(Object obj, Object obj2) {
            try {
                Map map = this.f19798;
                Object obj3 = IL1Iii.f19795IL;
                Object objPut = map.put(obj, obj3);
                if (objPut == obj3) {
                    return null;
                }
                if (objPut != null) {
                    Field field = (Field) objPut;
                    if ((field.getModifiers() & 25) != 9) {
                        return null;
                    }
                    try {
                        if (!this.f19796L11) {
                            field.setAccessible(true);
                        }
                        field.set(null, new String(((String) obj2).toCharArray()));
                    } catch (Exception e) {
                        IL1Iii.m16368iILLL1(4, "Exception setting field value.", e);
                    }
                    return null;
                }
                String str = "NLS unused message: " + obj + " in: " + this.f19797ill;
                if (p230Ll.IL1Iii.f33430IL1Iii) {
                    System.out.println(str);
                }
                if ((obj instanceof String) && ((String) obj).indexOf(46) < 0) {
                    IL1Iii.m16368iILLL1(2, str, null);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }

        public I1I(Map map, String str, boolean z) {
            this.f19798 = map;
            this.f19797ill = str;
            this.f19796L11 = z;
        }
    }

    public static String[] ILil(String str) {
        if (f33550ILil == null) {
            String string = Locale.getDefault().toString();
            ArrayList arrayList = new ArrayList(4);
            while (true) {
                arrayList.add(String.valueOf('_') + string + ".properties");
                int iLastIndexOf = string.lastIndexOf(95);
                if (iLastIndexOf == -1) {
                    break;
                }
                string = string.substring(0, iLastIndexOf);
            }
            arrayList.add(".properties");
            f33550ILil = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        String strReplace = str.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
        int length = f33550ILil.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = String.valueOf(strReplace) + f33550ILil[i];
        }
        return strArr;
    }

    public static String Ilil(String str, Object[] objArr, String str2, String str3) {
        int iIndexOf;
        if (str == null) {
            return "No message available.";
        }
        if (objArr == null || objArr.length == 0) {
            objArr = f33549IL1Iii;
        }
        int length = str.length();
        int length2 = (objArr.length * 5) + length;
        if (str2 != null) {
            length2 += str2.length() - 3;
        }
        if (str3 != null) {
            length2 += str3.length() - 3;
        }
        int i = 0;
        if (length2 < 0) {
            length2 = 0;
        }
        StringBuilder sb = new StringBuilder(length2);
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\'') {
                int i2 = i + 1;
                if (i2 >= length) {
                    sb.append(cCharAt);
                } else if (str.charAt(i2) == '\'') {
                    sb.append(cCharAt);
                    i = i2;
                } else {
                    iIndexOf = str.indexOf(39, i2);
                    if (iIndexOf == -1) {
                        sb.append(cCharAt);
                    } else {
                        sb.append((CharSequence) str, i2, iIndexOf);
                        i = iIndexOf;
                    }
                }
            } else if (cCharAt != '{') {
                sb.append(cCharAt);
            } else {
                iIndexOf = str.indexOf(125, i);
                if (iIndexOf == -1) {
                    sb.append(cCharAt);
                } else {
                    i++;
                    if (i >= length) {
                        sb.append(cCharAt);
                    } else {
                        try {
                            int i3 = Integer.parseInt(str.substring(i, iIndexOf));
                            if (i3 == 0 && str2 != null) {
                                sb.append(str2);
                            } else if (i3 == 1 && str3 != null) {
                                sb.append(str3);
                            } else if (i3 >= objArr.length || i3 < 0) {
                                sb.append("<missing argument>");
                            } else {
                                sb.append(objArr[i3]);
                            }
                            i = iIndexOf;
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException(e);
                        }
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    public static String IL1Iii(String str, Object obj) {
        return Ilil(str, null, String.valueOf(obj), null);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m16367IL(String str, Class cls) {
        if (System.getSecurityManager() == null) {
            m16369lLi1LL(str, cls);
        } else {
            AccessController.doPrivileged(new ILil(str, cls));
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m16369lLi1LL(String str, Class cls) {
        InputStream resourceAsStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Field[] declaredFields = cls.getDeclaredFields();
        ClassLoader classLoader = cls.getClassLoader();
        boolean z = true;
        if ((cls.getModifiers() & 1) == 0) {
            z = false;
        }
        int length = declaredFields.length;
        HashMap map = new HashMap(length * 2);
        for (int i = 0; i < length; i++) {
            map.put(declaredFields[i].getName(), declaredFields[i]);
        }
        for (String str2 : ILil(str)) {
            if (classLoader == null) {
                resourceAsStream = ClassLoader.getSystemResourceAsStream(str2);
            } else {
                resourceAsStream = classLoader.getResourceAsStream(str2);
            }
            if (resourceAsStream != null) {
                try {
                    try {
                        new I1I(map, str, z).load(resourceAsStream);
                    } catch (IOException e) {
                        m16368iILLL1(4, "Error loading " + str2, e);
                    }
                } finally {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
        I1I(str, cls, map, declaredFields, z);
        if (p230Ll.IL1Iii.f33430IL1Iii) {
            System.out.println("Time to load message bundle: " + str + " was " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
        }
    }
}
