package com.thinkup.core.common.no.m.o;

import com.thinkup.core.common.no.m.m0o;
import com.thinkup.core.common.no.m.om0;
import com.thinkup.core.common.no.m.onn;
import com.thinkup.core.common.no.m.oom;
import com.thinkup.core.common.no.m.ooo;
import com.thinkup.core.common.no.n.nn;
import com.thinkup.core.common.no.n.om;
import com.thinkup.core.common.no.n.oo;
import com.thinkup.core.common.no.n.oon;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.AccessControlException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class n {
    private static final Method mn;
    private static final Pattern n0;
    public static final byte[] o;
    public static final m0o o0;
    public static final onn oo;
    public static final String[] m = new String[0];
    public static final ooo n = ooo.o(new String[0]);
    private static final nn m0 = nn.o(om.n("efbbbf"), om.n("feff"), om.n("fffe"), om.n("0000ffff"), om.n("ffff0000"));
    private static final Charset mo = Charset.forName("UTF-32BE");
    private static final Charset mm = Charset.forName("UTF-32LE");
    public static final TimeZone om = TimeZone.getTimeZone("GMT");
    public static final Comparator<String> on = new Comparator<String>() { // from class: com.thinkup.core.common.no.m.o.n.1
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(String str, String str2) {
            return str.compareTo(str2);
        }

        private static int o(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    public static boolean m(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String n(String str, int i, int i2) {
        int iO = o(str, i, i2);
        return str.substring(iO, m(str, iO, i2));
    }

    public static int o(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    private static boolean o0(String str) {
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    static {
        byte[] bArr = new byte[0];
        o = bArr;
        Method declaredMethod = null;
        o0 = m0o.o((om0) null, bArr);
        oo = onn.o((om0) null, bArr);
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        mn = declaredMethod;
        n0 = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static void o(Throwable th, Throwable th2) {
        Method method = mn;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    private n() {
    }

    public static boolean n(String str) {
        return n0.matcher(str).matches();
    }

    public static void o(long j, long j2) {
        if (j2 < 0 || 0 > j || j < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x008e, code lost:
    
        if ((r13 - r9) != 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        r3[r11] = (byte) r14;
        r10 = r18;
        r11 = r11 + 1;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00da, code lost:
    
        if (r7 == 16) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
    
        if (r8 != (-1)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00de, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00df, code lost:
    
        r0 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r0, r0);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ef, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00f5, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.InetAddress o0(java.lang.String r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.no.m.o.n.o0(java.lang.String, int, int):java.net.InetAddress");
    }

    public static int m(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3 + 1;
            }
        }
        return i;
    }

    public static void o(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    public static void o(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!o(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static ooo m(List<com.thinkup.core.common.no.m.o.oo.n> list) {
        ooo.o oVar = new ooo.o();
        for (com.thinkup.core.common.no.m.o.oo.n nVar : list) {
            o.o.o(oVar, nVar.n0.o(), nVar.no.o());
        }
        return oVar.o();
    }

    private static void o(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean o(oon oonVar, TimeUnit timeUnit) {
        try {
            return o(oonVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean o(oon oonVar, int i, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jE_ = oonVar.o().d_() ? oonVar.o().e_() - jNanoTime : Long.MAX_VALUE;
        oonVar.o().o(Math.min(jE_, timeUnit.toNanos(i)) + jNanoTime);
        try {
            com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
            while (oonVar.a_(nVar, 8192L) != -1) {
                nVar.omm();
            }
            if (jE_ == Long.MAX_VALUE) {
                oonVar.o().om();
                return true;
            }
            oonVar.o().o(jNanoTime + jE_);
            return true;
        } catch (InterruptedIOException unused) {
            if (jE_ == Long.MAX_VALUE) {
                oonVar.o().om();
                return false;
            }
            oonVar.o().o(jNanoTime + jE_);
            return false;
        } catch (Throwable th) {
            if (jE_ == Long.MAX_VALUE) {
                oonVar.o().om();
            } else {
                oonVar.o().o(jNanoTime + jE_);
            }
            throw th;
        }
    }

    public static <T> List<T> o(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <K, V> Map<K, V> o(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    @SafeVarargs
    public static <T> List<T> o(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory o(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.thinkup.core.common.no.m.o.n.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    public static String[] o(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String o(oom oomVar, boolean z) {
        String strOm;
        if (oomVar.om().contains(":")) {
            strOm = "[" + oomVar.om() + "]";
        } else {
            strOm = oomVar.om();
        }
        if (!z && oomVar.on() == oom.o(oomVar.m())) {
            return strOm;
        }
        return strOm + ":" + oomVar.on();
    }

    public static boolean o(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int o(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static String[] o(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    public static int o(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int o(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int o(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static String o(String str) {
        InetAddress inetAddressO0;
        if (str.contains(":")) {
            int i = 0;
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressO0 = o0(str, 1, str.length() - 1);
            } else {
                inetAddressO0 = o0(str, 0, str.length());
            }
            if (inetAddressO0 == null) {
                return null;
            }
            byte[] address = inetAddressO0.getAddress();
            if (address.length == 16) {
                int i2 = -1;
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i2 = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
                while (i < address.length) {
                    if (i == i2) {
                        nVar.n0(58);
                        i += i4;
                        if (i == 16) {
                            nVar.n0(58);
                        }
                    } else {
                        if (i > 0) {
                            nVar.n0(58);
                        }
                        nVar.nm(((address[i] & 255) << 8) | (address[i + 1] & 255));
                        i += 2;
                    }
                }
                return nVar.ooo();
            }
            if (address.length == 4) {
                return inetAddressO0.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (o0(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String o(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset o(oo ooVar, Charset charset) {
        int iO = ooVar.o(m0);
        if (iO == -1) {
            return charset;
        }
        if (iO == 0) {
            return StandardCharsets.UTF_8;
        }
        if (iO == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (iO == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (iO == 3) {
            return mo;
        }
        if (iO == 4) {
            return mm;
        }
        throw new AssertionError();
    }

    public static int o(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(str + " < 0");
        }
        if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            throw new IllegalArgumentException(str + " too small.");
        }
        throw new NullPointerException("unit == null");
    }

    private static boolean o(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == 16) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char cCharAt = str.charAt(i5);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i5++;
            }
            if (i5 - i == 0) {
                return false;
            }
            bArr[i4] = (byte) i6;
            i4++;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    private static String o(byte[] bArr) {
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < bArr.length) {
            int i5 = i3;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i3;
            if (i6 > i4 && i6 >= 4) {
                i = i3;
                i4 = i6;
            }
            i3 = i5 + 2;
        }
        com.thinkup.core.common.no.n.n nVar = new com.thinkup.core.common.no.n.n();
        while (i2 < bArr.length) {
            if (i2 == i) {
                nVar.n0(58);
                i2 += i4;
                if (i2 == 16) {
                    nVar.n0(58);
                }
            } else {
                if (i2 > 0) {
                    nVar.n0(58);
                }
                nVar.nm(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return nVar.ooo();
    }

    public static X509TrustManager o() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    public static List<com.thinkup.core.common.no.m.o.oo.n> o(ooo oooVar) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < oooVar.o(); i++) {
            arrayList.add(new com.thinkup.core.common.no.m.o.oo.n(oooVar.o(i), oooVar.m(i)));
        }
        return arrayList;
    }

    public static String o(String str, String str2) {
        String property;
        try {
            property = System.getProperty(str);
        } catch (AccessControlException unused) {
        }
        return property != null ? property : str2;
    }

    public static boolean o(oom oomVar, oom oomVar2) {
        return oomVar.om().equals(oomVar2.om()) && oomVar.on() == oomVar2.on() && oomVar.m().equals(oomVar2.m());
    }
}
