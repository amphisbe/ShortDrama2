package com.smartdigimkt.n8;

import com.smartdigimkt.sdk.api.SDMAdConst;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class j {
    private static final String a = "j";
    private static double b;
    private static double c;

    public static double a() {
        return b;
    }

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SDMAdConst.CURRENCY.values().length];
            a = iArr;
            try {
                iArr[SDMAdConst.CURRENCY.RMB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SDMAdConst.CURRENCY.RMB_CENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SDMAdConst.CURRENCY.USD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void a(double d) {
        b = d;
        if (d > 0.0d) {
            c = 1.0d / d;
        }
    }

    public static double b() {
        return c;
    }

    public static SDMAdConst.CURRENCY a(String str) {
        if ("CNY".equalsIgnoreCase(str)) {
            return SDMAdConst.CURRENCY.RMB;
        }
        if ("USD".equalsIgnoreCase(str)) {
            return SDMAdConst.CURRENCY.USD;
        }
        return SDMAdConst.CURRENCY.RMB_CENT;
    }

    public static double a(double d, SDMAdConst.CURRENCY currency, SDMAdConst.CURRENCY currency2) {
        double d2;
        if (d > 0.0d && currency2 != null && currency != null) {
            try {
                int i = a.a[currency.ordinal()];
                if (i == 1) {
                    if (currency2 == SDMAdConst.CURRENCY.USD) {
                        d2 = b;
                        return d * d2;
                    }
                    if (currency2 == SDMAdConst.CURRENCY.RMB_CENT) {
                        return d * 100.0d;
                    }
                    return d * 1.0d;
                }
                if (i != 2) {
                    if (currency2 == SDMAdConst.CURRENCY.RMB) {
                        d2 = c;
                        return d * d2;
                    }
                    if (currency2 == SDMAdConst.CURRENCY.RMB_CENT) {
                        return d * c * 100.0d;
                    }
                    return d * 1.0d;
                }
                if (currency2 == SDMAdConst.CURRENCY.USD) {
                    d2 = b;
                    d /= 100.0d;
                    return d * d2;
                }
                if (currency2 == SDMAdConst.CURRENCY.RMB) {
                    return d / 100.0d;
                }
                return d * 1.0d;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return d;
    }
}
