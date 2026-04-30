package freemarker.core;

import com.smartdigimkt.o1.b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: freemarker.core.i丨li丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class C3286ili extends LIIL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3286ili f29637IL1Iii = new C3286ili();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final iL.I1I f29638ILil = iL.I1I.m10239il("freemarker.runtime");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ConcurrentHashMap f29636I1I = new ConcurrentHashMap();

    /* JADX INFO: renamed from: freemarker.core.i丨li丨$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Locale f29639I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f29640IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f29641ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final TimeZone f14811IL;

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (this.f29640IL1Iii == iL1Iii.f29640IL1Iii && iL1Iii.f29641ILil.equals(this.f29641ILil) && iL1Iii.f29639I1I.equals(this.f29639I1I) && iL1Iii.f14811IL.equals(this.f14811IL)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f29640IL1Iii ^ this.f29641ILil.hashCode()) ^ this.f29639I1I.hashCode()) ^ this.f14811IL.hashCode();
        }

        public IL1Iii(int i, String str, Locale locale, TimeZone timeZone) {
            this.f29640IL1Iii = i;
            this.f29641ILil = str;
            this.f29639I1I = locale;
            this.f14811IL = timeZone;
        }
    }

    public final int I1I(String str) {
        if ("short".equals(str)) {
            return 3;
        }
        if ("medium".equals(str)) {
            return 2;
        }
        if ("long".equals(str)) {
            return 1;
        }
        return b.x0.equals(str) ? 0 : -1;
    }

    @Override // freemarker.core.LIIL
    public LLi1 IL1Iii(String str, int i, Locale locale, TimeZone timeZone, boolean z, Environment environment) {
        return new C1ILLL1(ILil(i, str, locale, timeZone));
    }

    public final DateFormat ILil(int i, String str, Locale locale, TimeZone timeZone) throws UnknownDateTypeFormattingUnsupportedException, InvalidFormatParametersException {
        IL1Iii iL1Iii = new IL1Iii(i, str, locale, timeZone);
        ConcurrentHashMap concurrentHashMap = f29636I1I;
        DateFormat simpleDateFormat = (DateFormat) concurrentHashMap.get(iL1Iii);
        if (simpleDateFormat == null) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, "_");
            int iI1I = stringTokenizer.hasMoreTokens() ? I1I(stringTokenizer.nextToken()) : 2;
            boolean z = true;
            if (iI1I != -1) {
                if (i == 0) {
                    throw new UnknownDateTypeFormattingUnsupportedException();
                }
                if (i == 1) {
                    simpleDateFormat = DateFormat.getTimeInstance(iI1I, iL1Iii.f29639I1I);
                } else if (i == 2) {
                    simpleDateFormat = DateFormat.getDateInstance(iI1I, iL1Iii.f29639I1I);
                } else if (i == 3) {
                    int iI1I2 = stringTokenizer.hasMoreTokens() ? I1I(stringTokenizer.nextToken()) : iI1I;
                    if (iI1I2 != -1) {
                        simpleDateFormat = DateFormat.getDateTimeInstance(iI1I, iI1I2, iL1Iii.f29639I1I);
                    }
                }
            }
            if (simpleDateFormat == null) {
                try {
                    simpleDateFormat = new SimpleDateFormat(str, iL1Iii.f29639I1I);
                } catch (IllegalArgumentException e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Invalid SimpleDateFormat pattern";
                    }
                    throw new InvalidFormatParametersException(message, e);
                }
            }
            simpleDateFormat.setTimeZone(iL1Iii.f14811IL);
            if (concurrentHashMap.size() >= 1024) {
                synchronized (C3286ili.class) {
                    try {
                        if (concurrentHashMap.size() >= 1024) {
                            concurrentHashMap.clear();
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    f29638ILil.mo10248l("Global Java DateFormat cache has exceeded 1024 entries => cache flushed. Typical cause: Some template generates high variety of format pattern strings.");
                }
            }
            DateFormat dateFormat = (DateFormat) concurrentHashMap.putIfAbsent(iL1Iii, simpleDateFormat);
            if (dateFormat != null) {
                simpleDateFormat = dateFormat;
            }
        }
        return (DateFormat) simpleDateFormat.clone();
    }
}
