package com.robinhood.ticker;

import com.robinhood.ticker.TickerView;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f29123I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f29124IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final char[] f29125ILil;

    public class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f29128IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f29129ILil;

        public ILil(int i, int i2) {
            this.f29128IL1Iii = i;
            this.f29129ILil = i2;
        }
    }

    /* JADX INFO: renamed from: com.robinhood.ticker.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static /* synthetic */ class C0684IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f29126IL1Iii;

        static {
            int[] iArr = new int[TickerView.ScrollingDirection.values().length];
            f29126IL1Iii = iArr;
            try {
                iArr[TickerView.ScrollingDirection.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29126IL1Iii[TickerView.ScrollingDirection.UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29126IL1Iii[TickerView.ScrollingDirection.ANY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public final int I1I(char c) {
        if (c == 0) {
            return 0;
        }
        if (this.f29123I1I.containsKey(Character.valueOf(c))) {
            return ((Integer) this.f29123I1I.get(Character.valueOf(c))).intValue() + 1;
        }
        return -1;
    }

    public char[] ILil() {
        return this.f29125ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Set m8925IL() {
        return this.f29123I1I.keySet();
    }

    public IL1Iii(String str) {
        int i = 0;
        if (!str.contains(Character.toString((char) 0))) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            this.f29124IL1Iii = length;
            this.f29123I1I = new HashMap(length);
            for (int i2 = 0; i2 < length; i2++) {
                this.f29123I1I.put(Character.valueOf(charArray[i2]), Integer.valueOf(i2));
            }
            char[] cArr = new char[(length * 2) + 1];
            this.f29125ILil = cArr;
            cArr[0] = 0;
            while (i < length) {
                char[] cArr2 = this.f29125ILil;
                int i3 = i + 1;
                cArr2[i3] = charArray[i];
                cArr2[length + 1 + i] = charArray[i];
                i = i3;
            }
            return;
        }
        throw new IllegalArgumentException("You cannot include TickerUtils.EMPTY_CHAR in the character list.");
    }

    public ILil IL1Iii(char c, char c2, TickerView.ScrollingDirection scrollingDirection) {
        int iI1I = I1I(c);
        int iI1I2 = I1I(c2);
        if (iI1I >= 0 && iI1I2 >= 0) {
            int i = C0684IL1Iii.f29126IL1Iii[scrollingDirection.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && c != 0 && c2 != 0) {
                        if (iI1I2 < iI1I) {
                            int i2 = iI1I - iI1I2;
                            int i3 = this.f29124IL1Iii;
                            if ((i3 - iI1I) + iI1I2 < i2) {
                                iI1I2 += i3;
                            }
                        } else if (iI1I < iI1I2) {
                            int i4 = iI1I2 - iI1I;
                            int i5 = this.f29124IL1Iii;
                            if ((i5 - iI1I2) + iI1I < i4) {
                                iI1I += i5;
                            }
                        }
                    }
                } else if (iI1I < iI1I2) {
                    iI1I += this.f29124IL1Iii;
                }
            } else if (c2 == 0) {
                iI1I2 = this.f29125ILil.length;
            } else if (iI1I2 < iI1I) {
                iI1I2 += this.f29124IL1Iii;
            }
            return new ILil(iI1I, iI1I2);
        }
        return null;
    }
}
