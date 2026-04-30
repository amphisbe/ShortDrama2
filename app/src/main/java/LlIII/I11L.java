package LlIII;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class I11L {

    /* JADX INFO: renamed from: I11li1, reason: collision with root package name */
    public static String f23126I11li1;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static String f23127I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String[] f23128IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static String f23129ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static String f23130ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static String f2008ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static String f23131Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String f2009IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String f2010IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public static String f23132Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static String f23133LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String f2011Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static String f2012L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public static String f23134iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public static String f23135iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String f2013iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String f2014lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String f2015lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static String f2016llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String f2017lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String f2018il;

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static String f2019lL;

    public static String IL1Iii(String str, Object obj) {
        return I1I(str, new Object[]{obj});
    }

    public static String ILil(String str, Object obj, Object obj2) {
        return I1I(str, new Object[]{obj, obj2});
    }

    public static class IL1Iii extends Properties {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Map f2020ill;

        @Override // java.util.Hashtable, java.util.Dictionary, java.util.Map
        public synchronized Object put(Object obj, Object obj2) {
            Field field;
            try {
                field = (Field) this.f2020ill.get(obj);
            } catch (SecurityException | Exception unused) {
            }
            if (field == null) {
                return null;
            }
            if ((field.getModifiers() & 25) != 9) {
                return null;
            }
            field.set(null, obj2);
            return null;
        }

        public IL1Iii(Field[] fieldArr, String str) {
            int length = fieldArr.length;
            this.f2020ill = new HashMap(length * 2);
            for (int i = 0; i < length; i++) {
                this.f2020ill.put(fieldArr[i].getName(), fieldArr[i]);
            }
        }
    }

    static {
        Ilil("org.greenrobot.eclipse.jdt.internal.compiler.messages", I11L.class);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String[] m2481IL(String str) {
        if (f23128IL1Iii == null) {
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
            f23128IL1Iii = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        String strReplace = str.replace(FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX);
        int length = f23128IL1Iii.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = String.valueOf(strReplace) + f23128IL1Iii[i];
        }
        return strArr;
    }

    public static String I1I(String str, Object[] objArr) {
        return MessageFormat.format(str, objArr);
    }

    public static void Ilil(String str, Class cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        m2482lLi1LL(str, cls.getClassLoader(), declaredFields);
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 25) == 9) {
                try {
                    if (field.get(cls) == null) {
                        field.set(null, "Missing message: " + field.getName() + " in: " + str);
                    }
                } catch (IllegalAccessException | IllegalArgumentException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m2482lLi1LL(String str, ClassLoader classLoader, Field[] fieldArr) {
        InputStream resourceAsStream;
        String[] strArrM2481IL = m2481IL(str);
        int length = strArrM2481IL.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            if (classLoader == null) {
                resourceAsStream = ClassLoader.getSystemResourceAsStream(strArrM2481IL[length]);
            } else {
                resourceAsStream = classLoader.getResourceAsStream(strArrM2481IL[length]);
            }
            if (resourceAsStream != null) {
                try {
                    new IL1Iii(fieldArr, str).load(resourceAsStream);
                } catch (IOException unused) {
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
                try {
                    resourceAsStream.close();
                } catch (IOException unused3) {
                }
            }
        }
    }
}
