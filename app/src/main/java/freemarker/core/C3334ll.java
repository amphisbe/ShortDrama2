package freemarker.core;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: freemarker.core.丨l丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class C3334ll extends I1IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3334ll f29758IL1Iii = new C3334ll();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final iL.I1I f29759ILil = iL.I1I.m10239il("freemarker.runtime");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ConcurrentHashMap f29757I1I = new ConcurrentHashMap();

    /* JADX INFO: renamed from: freemarker.core.丨l丨l$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f29760IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Locale f29761ILil;

        public boolean equals(Object obj) {
            if (obj instanceof IL1Iii) {
                IL1Iii iL1Iii = (IL1Iii) obj;
                if (iL1Iii.f29760IL1Iii.equals(this.f29760IL1Iii) && iL1Iii.f29761ILil.equals(this.f29761ILil)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f29760IL1Iii.hashCode() ^ this.f29761ILil.hashCode();
        }

        public IL1Iii(String str, Locale locale) {
            this.f29760IL1Iii = str;
            this.f29761ILil = locale;
        }
    }

    @Override // freemarker.core.I1IL
    public I1ILII1 IL1Iii(String str, Locale locale, Environment environment) throws InvalidFormatParametersException {
        NumberFormat numberFormatM9557lIiI;
        boolean z;
        IL1Iii iL1Iii = new IL1Iii(str, locale);
        ConcurrentHashMap concurrentHashMap = f29757I1I;
        NumberFormat numberFormat = (NumberFormat) concurrentHashMap.get(iL1Iii);
        if (numberFormat == null) {
            if ("number".equals(str)) {
                numberFormatM9557lIiI = NumberFormat.getNumberInstance(locale);
            } else if ("currency".equals(str)) {
                numberFormatM9557lIiI = NumberFormat.getCurrencyInstance(locale);
            } else if ("percent".equals(str)) {
                numberFormatM9557lIiI = NumberFormat.getPercentInstance(locale);
            } else if ("computer".equals(str)) {
                numberFormatM9557lIiI = environment.m9366IiILI();
            } else {
                try {
                    numberFormatM9557lIiI = C3263iIli.m9557lIiI(str, locale);
                } catch (java.text.ParseException e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Invalid DecimalFormat pattern";
                    }
                    throw new InvalidFormatParametersException(message, e);
                }
            }
            numberFormat = numberFormatM9557lIiI;
            if (concurrentHashMap.size() >= 1024) {
                synchronized (C3334ll.class) {
                    try {
                        if (concurrentHashMap.size() >= 1024) {
                            concurrentHashMap.clear();
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    f29759ILil.mo10248l("Global Java NumberFormat cache has exceeded 1024 entries => cache flushed. Typical cause: Some template generates high variety of format pattern strings.");
                }
            }
            NumberFormat numberFormat2 = (NumberFormat) concurrentHashMap.putIfAbsent(iL1Iii, numberFormat);
            if (numberFormat2 != null) {
                numberFormat = numberFormat2;
            }
        }
        return new Ll11((NumberFormat) numberFormat.clone(), str);
    }
}
