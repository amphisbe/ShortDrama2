package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.Nullable;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final MMKVLogLevel[] f29334I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final EnumMap f29335IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final EnumMap f29336ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static String f29337Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Set f14159IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static boolean f14160IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final HashMap f14161iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static boolean f14162lLi1LL;
    private final long nativeHandle;

    public interface ILil {
        void IL1Iii(String str);
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, @Nullable String str3);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z);

    private static native long createNB(int i);

    private native boolean decodeBool(long j, String str, boolean z);

    @Nullable
    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d);

    private native float decodeFloat(long j, String str, float f);

    private native int decodeInt(long j, String str, int i);

    private native long decodeLong(long j, String str, long j2);

    @Nullable
    private native String decodeString(long j, String str, @Nullable String str2);

    @Nullable
    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i);

    private native boolean encodeBool(long j, String str, boolean z);

    private native boolean encodeBool_2(long j, String str, boolean z, int i);

    private native boolean encodeBytes(long j, String str, @Nullable byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, @Nullable byte[] bArr, int i);

    private native boolean encodeDouble(long j, String str, double d);

    private native boolean encodeDouble_2(long j, String str, double d, int i);

    private native boolean encodeFloat(long j, String str, float f);

    private native boolean encodeFloat_2(long j, String str, float f, int i);

    private native boolean encodeInt(long j, String str, int i);

    private native boolean encodeInt_2(long j, String str, int i, int i2);

    private native boolean encodeLong(long j, String str, long j2);

    private native boolean encodeLong_2(long j, String str, long j2, int i);

    private native boolean encodeSet(long j, String str, @Nullable String[] strArr);

    private native boolean encodeSet_2(long j, String str, @Nullable String[] strArr, int i);

    private native boolean encodeString(long j, String str, @Nullable String str2);

    private native boolean encodeString_2(long j, String str, @Nullable String str2, int i);

    private static native long getDefaultMMKV(int i, @Nullable String str);

    private static native long getMMKVWithAshmemFD(String str, int i, int i2, @Nullable String str2);

    private static native long getMMKVWithID(String str, int i, @Nullable String str2, @Nullable String str3, long j);

    private static native long getMMKVWithIDAndSize(String str, int i, int i2, @Nullable String str2);

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, @Nullable String str2);

    private static native void jniInitialize(String str, String str2, int i, boolean z);

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    public static native int pageSize();

    public static native boolean removeStorage(String str, @Nullable String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, @Nullable String str3);

    private static native void setCallbackHandler(boolean z, boolean z2);

    private static native void setLogLevel(int i);

    private static native void setWantsContentChangeNotify(boolean z);

    private native void sync(boolean z);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j2, int i);

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@Nullable String str);

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        sync(true);
        return true;
    }

    @Nullable
    public native String cryptKey();

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i);

    public native void lock();

    public native String mmapID();

    public native boolean reKey(@Nullable String str);

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29338IL1Iii;

        static {
            int[] iArr = new int[MMKVLogLevel.values().length];
            f29338IL1Iii = iArr;
            try {
                iArr[MMKVLogLevel.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29338IL1Iii[MMKVLogLevel.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29338IL1Iii[MMKVLogLevel.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29338IL1Iii[MMKVLogLevel.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29338IL1Iii[MMKVLogLevel.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        EnumMap enumMap = new EnumMap(MMKVRecoverStrategic.class);
        f29335IL1Iii = enumMap;
        enumMap.put(MMKVRecoverStrategic.OnErrorDiscard, 0);
        enumMap.put(MMKVRecoverStrategic.OnErrorRecover, 1);
        EnumMap enumMap2 = new EnumMap(MMKVLogLevel.class);
        f29336ILil = enumMap2;
        MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelDebug;
        enumMap2.put(mMKVLogLevel, 0);
        MMKVLogLevel mMKVLogLevel2 = MMKVLogLevel.LevelInfo;
        enumMap2.put(mMKVLogLevel2, 1);
        MMKVLogLevel mMKVLogLevel3 = MMKVLogLevel.LevelWarning;
        enumMap2.put(mMKVLogLevel3, 2);
        MMKVLogLevel mMKVLogLevel4 = MMKVLogLevel.LevelError;
        enumMap2.put(mMKVLogLevel4, 3);
        MMKVLogLevel mMKVLogLevel5 = MMKVLogLevel.LevelNone;
        enumMap2.put(mMKVLogLevel5, 4);
        f29334I1I = new MMKVLogLevel[]{mMKVLogLevel, mMKVLogLevel2, mMKVLogLevel3, mMKVLogLevel4, mMKVLogLevel5};
        f14159IL = new HashSet();
        f29337Ilil = null;
        f14162lLi1LL = true;
        f14161iILLL1 = new HashMap();
        f14160IiL = false;
    }

    public static MMKV IL1Iii(long j, String str, int i) {
        String str2;
        if (j == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        }
        if (!f14162lLi1LL) {
            return new MMKV(j);
        }
        Set set = f14159IL;
        synchronized (set) {
            try {
                if (!set.contains(Long.valueOf(j))) {
                    if (!checkProcessMode(j)) {
                        if (i == 1) {
                            str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str2);
                    }
                    set.add(Long.valueOf(j));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(j);
    }

    public static String ILL(String str, String str2, ILil iLil, MMKVLogLevel mMKVLogLevel, boolean z) {
        if (iLil != null) {
            iLil.IL1Iii("mmkv");
        } else {
            System.loadLibrary("mmkv");
        }
        jniInitialize(str, str2, m9038lL(mMKVLogLevel), z);
        f29337Ilil = str;
        return str;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static void m9035Ll1() {
        synchronized (f14159IL) {
            f14162lLi1LL = true;
        }
    }

    public static String iIlLiL(Context context) {
        return I11li1(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, MMKVLogLevel.LevelInfo, null);
    }

    public static MMKV llliI(Context context, String str, int i, int i2, String str2) {
        MMKV mmkvIL1Iii;
        if (f29337Ilil == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        String strILil = MMKVContentProvider.ILil(context, Process.myPid());
        if (strILil == null || strILil.length() == 0) {
            m9036LlLLL(MMKVLogLevel.LevelError, "process name detect fail, try again later");
            throw new IllegalStateException("process name detect fail, try again later");
        }
        if (strILil.contains(":")) {
            Uri uriIL1Iii = MMKVContentProvider.IL1Iii(context);
            if (uriIL1Iii == null) {
                m9036LlLLL(MMKVLogLevel.LevelError, "MMKVContentProvider has invalid authority");
                throw new IllegalStateException("MMKVContentProvider has invalid authority");
            }
            MMKVLogLevel mMKVLogLevel = MMKVLogLevel.LevelInfo;
            m9036LlLLL(mMKVLogLevel, "getting parcelable mmkv in process, Uri = " + uriIL1Iii);
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_SIZE", i);
            bundle.putInt("KEY_MODE", i2);
            if (str2 != null) {
                bundle.putString("KEY_CRYPT", str2);
            }
            Bundle bundleCall = context.getContentResolver().call(uriIL1Iii, "mmkvFromAshmemID", str, bundle);
            if (bundleCall != null) {
                bundleCall.setClassLoader(ParcelableMMKV.class.getClassLoader());
                ParcelableMMKV parcelableMMKV = (ParcelableMMKV) bundleCall.getParcelable("KEY");
                if (parcelableMMKV != null && (mmkvIL1Iii = parcelableMMKV.IL1Iii()) != null) {
                    m9036LlLLL(mMKVLogLevel, mmkvIL1Iii.mmapID() + " fd = " + mmkvIL1Iii.ashmemFD() + ", meta fd = " + mmkvIL1Iii.ashmemMetaFD());
                    return mmkvIL1Iii;
                }
            }
        }
        m9036LlLLL(MMKVLogLevel.LevelInfo, "getting mmkv in main process");
        long mMKVWithIDAndSize = getMMKVWithIDAndSize(str, i, i2 | 8, str2);
        if (mMKVWithIDAndSize != 0) {
            return new MMKV(mMKVWithIDAndSize);
        }
        throw new IllegalStateException("Fail to create an Ashmem MMKV instance [" + str + "]");
    }

    private static void mmkvLogImp(int i, String str, int i2, String str2, String str3) {
        int i3 = IL1Iii.f29338IL1Iii[f29334I1I[i].ordinal()];
    }

    private static int onMMKVCRCCheckFail(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        m9036LlLLL(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) f29335IL1Iii.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        MMKVRecoverStrategic mMKVRecoverStrategic = MMKVRecoverStrategic.OnErrorDiscard;
        m9036LlLLL(MMKVLogLevel.LevelInfo, "Recover strategic for " + str + " is " + mMKVRecoverStrategic);
        Integer num = (Integer) f29335IL1Iii.get(mMKVRecoverStrategic);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m9037il() {
        synchronized (f14159IL) {
            f14162lLi1LL = false;
        }
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static int m9038lL(MMKVLogLevel mMKVLogLevel) {
        int i = IL1Iii.f29338IL1Iii[mMKVLogLevel.ordinal()];
        if (i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    return 1;
                }
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static MMKV m9039l(String str) {
        if (f29337Ilil != null) {
            return IL1Iii(getMMKVWithID(str, 1, null, null, 0L), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean I1I(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    public boolean ILil(String str) {
        return containsKey(this.nativeHandle, str);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m9040ILl(String str, int i) {
        return encodeInt(this.nativeHandle, str, i);
    }

    public int Ilil(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float m9041IL(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Set m9042IiL(String str, Set set) {
        return m9043L11I(str, set, HashSet.class);
    }

    public boolean Lil(String str, long j) {
        return encodeLong(this.nativeHandle, str, j);
    }

    public boolean LlLI1(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Set m9043L11I(String str, Set set, Class cls) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet != null) {
            try {
                Set set2 = (Set) cls.newInstance();
                set2.addAll(Arrays.asList(strArrDecodeStringSet));
                return set2;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return set;
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return decodeFloat(this.nativeHandle, str, f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return decodeInt(this.nativeHandle, str, i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m9044iILLL1(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m9045lIiI(String str, float f) {
        return encodeFloat(this.nativeHandle, str, f);
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public boolean m9046lIlii(String str, boolean z) {
        return encodeBool(this.nativeHandle, str, z);
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m9047llL1ii(String str, Set set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long m9048lLi1LL(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        encodeFloat(this.nativeHandle, str, f);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        encodeInt(this.nativeHandle, str, i);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public void m90491(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    public static MMKV I11L(String str, int i, int i2, String str2) {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i, i2, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException("Fail to create an ashmem MMKV instance [" + str + "] in JNI");
    }

    public static String I11li1(Context context, String str, ILil iLil, MMKVLogLevel mMKVLogLevel, p155lL1i.IL1Iii iL1Iii) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            m9037il();
        } else {
            m9035Ll1();
        }
        return ILL(str, context.getCacheDir().getAbsolutePath(), iLil, mMKVLogLevel, f14160IiL);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public static void m9036LlLLL(MMKVLogLevel mMKVLogLevel, String str) {
        int iIntValue;
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = (Integer) f29336ILil.get(mMKVLogLevel);
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        mmkvLogImp(iIntValue, stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return ILil(str);
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        return m9042IiL(str, set);
    }

    public int iIi1(SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all != null && all.size() > 0) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null) {
                    if (value != null) {
                        if (value instanceof Boolean) {
                            encodeBool(this.nativeHandle, key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Integer) {
                            encodeInt(this.nativeHandle, key, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            encodeLong(this.nativeHandle, key, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            encodeFloat(this.nativeHandle, key, ((Float) value).floatValue());
                        } else if (value instanceof Double) {
                            encodeDouble(this.nativeHandle, key, ((Double) value).doubleValue());
                        } else if (value instanceof String) {
                            encodeString(this.nativeHandle, key, (String) value);
                        } else if (value instanceof Set) {
                            m9047llL1ii(key, (Set) value);
                        } else {
                            m9036LlLLL(MMKVLogLevel.LevelError, "unknown type: " + value.getClass());
                        }
                    }
                }
            }
            return all.size();
        }
        return 0;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set set) {
        m9047llL1ii(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        m90491(str);
        return this;
    }
}
