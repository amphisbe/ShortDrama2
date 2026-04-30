package p116il1L;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import lILi1lLl.iILLL1;

/* JADX INFO: renamed from: il1L丨.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3393il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f30403IL1Iii = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 il1L丨.丨il$IL1Iii, still in use, count: 1, list:
  (r0v0 il1L丨.丨il$IL1Iii) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 il1L丨.丨il$IL1Iii) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:135)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: il1L丨.丨il$IL1Iii */
    public static final class IL1Iii {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final Map f15767ill;

        static {
            HashMap map = new HashMap(4);
            f15767ill = map;
            map.put("armeabi-v7a", new IL1Iii());
            map.put("armeabi", new IL1Iii());
            map.put("arm64-v8a", new IL1Iii());
            map.put("x86", new IL1Iii());
        }

        public static IL1Iii ILil() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                iILLL1.m12885lLi1LL().m12889L11I("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            IL1Iii iL1Iii = (IL1Iii) f15767ill.get(str.toLowerCase(Locale.US));
            return iL1Iii == null ? UNKNOWN : iL1Iii;
        }

        public static IL1Iii valueOf(String str) {
            return (IL1Iii) Enum.valueOf(IL1Iii.class, str);
        }

        public static IL1Iii[] values() {
            return (IL1Iii[]) $VALUES.clone();
        }

        public IL1Iii() {
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m10655IiL(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            String string = sb.toString();
            if (string.length() > 0) {
                return m106671(string);
            }
        }
        return null;
    }

    public static String iIlLiL(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f30403IL1Iii;
            cArr[i2] = cArr2[(b & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static List m10664il(Context context) {
        ArrayList arrayList = new ArrayList();
        int iLlLI1 = LlLI1(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iLlLI12 = LlLI1(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iLlLI13 = LlLI1(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iLlLI1 == 0 || iLlLI12 == 0 || iLlLI13 == 0) {
            iILLL1.m12885lLi1LL().ILil(String.format("Could not find resources: %d %d %d", Integer.valueOf(iLlLI1), Integer.valueOf(iLlLI12), Integer.valueOf(iLlLI13)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iLlLI1);
        String[] stringArray2 = context.getResources().getStringArray(iLlLI12);
        String[] stringArray3 = context.getResources().getStringArray(iLlLI13);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            iILLL1.m12885lLi1LL().ILil(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i = 0; i < stringArray3.length; i++) {
            arrayList.add(new iILLL1(stringArray[i], stringArray2[i], stringArray3[i]));
        }
        return arrayList;
    }

    public static boolean I11L() {
        if (Build.PRODUCT.contains(ServerProtocol.DIALOG_PARAM_SDK_VERSION)) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    public static long I1I(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    public static long IL1Iii(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static synchronized long ILil(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m10654IL(Context context) {
        if (!Ilil(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static boolean m10657L11I(Context context, String str, boolean z) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iLlLI1 = LlLI1(context, str, "bool");
            if (iLlLI1 > 0) {
                return resources.getBoolean(iLlLI1);
            }
            int iLlLI12 = LlLI1(context, str, "string");
            if (iLlLI12 > 0) {
                return Boolean.parseBoolean(context.getString(iLlLI12));
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static String m10658LlLLL(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m10659iILLL1(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static String m10660lIiI(Context context) {
        int iLlLI1 = LlLI1(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iLlLI1 == 0) {
            iLlLI1 = LlLI1(context, "com.crashlytics.android.build_id", "string");
        }
        if (iLlLI1 != 0) {
            return context.getResources().getString(iLlLI1);
        }
        return null;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static SharedPreferences m10662llL1ii(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m10663lLi1LL(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                iILLL1.m12885lLi1LL().Ilil(str, e);
            }
        }
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m10666l(String str, String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public static String m106671(String str) {
        return m10661lIlii(str, "SHA-1");
    }

    public static boolean I11li1(Context context) {
        if ((context.getApplicationInfo().flags & 2) != 0) {
            return true;
        }
        return false;
    }

    public static int ILL() {
        return IL1Iii.ILil().ordinal();
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m10653ILl(Context context) {
        if (I11L() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) {
            return false;
        }
        return true;
    }

    public static boolean Ilil(Context context, String str) {
        if (context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static String Lil(Context context) {
        int i = context.getApplicationContext().getApplicationInfo().icon;
        if (i > 0) {
            try {
                String resourcePackageName = context.getResources().getResourcePackageName(i);
                if ("android".equals(resourcePackageName)) {
                    return context.getPackageName();
                }
                return resourcePackageName;
            } catch (Resources.NotFoundException unused) {
                return context.getPackageName();
            }
        }
        return context.getPackageName();
    }

    public static int LlLI1(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, Lil(context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m10656Ll1() {
        boolean zI11L = I11L();
        ?? r0 = zI11L;
        if (llliI()) {
            r0 = (zI11L ? 1 : 0) | 2;
        }
        if (m10665lL()) {
            return r0 | 4;
        }
        return r0;
    }

    public static String iIi1(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return iIlLiL(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            iILLL1.m12885lLi1LL().Ilil("Could not create hashing algorithm: " + str + ", returning empty string.", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static String m10661lIlii(String str, String str2) {
        return iIi1(str.getBytes(), str2);
    }

    public static boolean llliI() {
        boolean zI11L = I11L();
        String str = Build.TAGS;
        if ((!zI11L && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        File file = new File("/system/xbin/su");
        if (!zI11L && file.exists()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static boolean m10665lL() {
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            return false;
        }
        return true;
    }
}
