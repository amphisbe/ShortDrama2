package LlIII;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class IL1Iii {
    public static long IL1Iii(char[] cArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        char c;
        int length = cArr.length;
        int i6 = 0;
        if (cArr[0] != '0') {
            throw new NumberFormatException();
        }
        int i7 = 1;
        char c2 = cArr[1];
        if (c2 != 'X' && c2 != 'x') {
            throw new NumberFormatException();
        }
        int i8 = 2;
        int i9 = -1;
        while (true) {
            char c3 = cArr[i8];
            if (c3 == '.') {
                i9 = i8;
                i8++;
            } else {
                if (c3 != '0') {
                    break;
                }
                i8++;
            }
            i6 = 0;
        }
        int i10 = i6;
        int i11 = -1;
        long j3 = 0;
        while (true) {
            char c4 = cArr[i8];
            if (c4 != '.') {
                switch (c4) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        i = i7;
                        i2 = c4 - '0';
                        break;
                    default:
                        switch (c4) {
                            case 'A':
                            case 'B':
                            case 'C':
                            case 'D':
                            case 'E':
                            case 'F':
                                i = i7;
                                i2 = c4 - '7';
                                break;
                            default:
                                switch (c4) {
                                    case 'a':
                                    case 'b':
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'f':
                                        i = i7;
                                        i2 = c4 - 'W';
                                        break;
                                    default:
                                        if (i9 < 0) {
                                            i9 = i8;
                                        }
                                        if (c4 != 'P' && c4 != 'p') {
                                            throw new NumberFormatException();
                                        }
                                        int i12 = i8 + i7;
                                        int i13 = i6;
                                        int i14 = i7;
                                        while (true) {
                                            if (i12 >= length) {
                                                i3 = i7;
                                            } else {
                                                char c5 = cArr[i12];
                                                i3 = i7;
                                                if (c5 != '+') {
                                                    if (c5 != '-') {
                                                        switch (c5) {
                                                            case '0':
                                                            case '1':
                                                            case '2':
                                                            case '3':
                                                            case '4':
                                                            case '5':
                                                            case '6':
                                                            case '7':
                                                            case '8':
                                                            case '9':
                                                                i13 = (i13 * 10) + (c5 - '0');
                                                                i12++;
                                                        }
                                                    } else {
                                                        i12++;
                                                        i14 = -1;
                                                    }
                                                    i7 = i3;
                                                } else {
                                                    i12++;
                                                    i7 = i3;
                                                    i14 = i7;
                                                }
                                            }
                                            break;
                                        }
                                        if (i12 >= length || (c = cArr[i12]) == 'D') {
                                            i4 = i3;
                                        } else {
                                            if (c != 'F') {
                                                if (c != 'd') {
                                                    if (c != 'f') {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                i4 = i3;
                                            }
                                            i4 = 0;
                                        }
                                        if (j3 == 0) {
                                            return 0L;
                                        }
                                        long j4 = j3 >>> (i10 - 4);
                                        if ((8 & j4) == 0) {
                                            int i15 = i10 - 1;
                                            if ((4 & j4) == 0) {
                                                int i16 = i10 - 2;
                                                if ((j4 & 2) == 0) {
                                                    i10 -= 3;
                                                    i5 = 3;
                                                } else {
                                                    i10 = i16;
                                                    i5 = 2;
                                                }
                                            } else {
                                                i10 = i15;
                                                i5 = i3;
                                            }
                                        } else {
                                            i5 = 0;
                                        }
                                        if (i4 != 0) {
                                            if (i10 > 53) {
                                                long j5 = j3 >>> (i10 - 54);
                                                long j6 = j5 + (1 & j5);
                                                j2 = j6 >>> i3;
                                                if ((9007199254740992L & j2) != 0) {
                                                    j2 = j6 >>> 2;
                                                    i5--;
                                                }
                                            } else {
                                                j2 = j3 << (53 - i10);
                                            }
                                            int i17 = (i14 * i13) + (i10 > 0 ? i11 < i9 ? ((i9 - i11) * 4) - i5 : (((i11 - i9) - 1) * (-4)) - i5 : 0);
                                            int i18 = i17 - 1;
                                            return i18 > 1023 ? Double.doubleToLongBits(Double.POSITIVE_INFINITY) : i18 >= -1022 ? (((long) (i17 - (-1022))) << 52) | (j2 & (-4503599627370497L)) : i18 > -1075 ? j2 >>> ((-1021) - i17) : Double.doubleToLongBits(Double.NaN);
                                        }
                                        if (i10 > 24) {
                                            long j7 = j3 >>> (i10 - 25);
                                            long j8 = j7 + (1 & j7);
                                            j = j8 >>> i3;
                                            if ((16777216 & j) != 0) {
                                                j = j8 >>> 2;
                                                i5--;
                                            }
                                        } else {
                                            j = j3 << (24 - i10);
                                        }
                                        int i19 = (i14 * i13) + (i10 > 0 ? i11 < i9 ? ((i9 - i11) * 4) - i5 : (((i11 - i9) - 1) * (-4)) - i5 : 0);
                                        int i20 = i19 - 1;
                                        return i20 > 127 ? Float.floatToIntBits(Float.POSITIVE_INFINITY) : i20 >= -126 ? (((long) (i19 - (-126))) << 23) | (j & (-8388609)) : i20 > -150 ? j >>> ((-125) - i19) : Float.floatToIntBits(Float.NaN);
                                }
                                break;
                        }
                        break;
                }
                if (i10 == 0) {
                    j3 = i2;
                    i11 = i8;
                    i10 = 4;
                } else if (i10 < 60) {
                    i10 += 4;
                    j3 = (j3 << 4) | ((long) i2);
                }
                i8++;
                i7 = i;
            } else {
                i9 = i8;
                i8++;
            }
            i6 = 0;
        }
    }

    public static float I1I(char[] cArr) {
        return Float.intBitsToFloat((int) IL1Iii(cArr));
    }

    public static double ILil(char[] cArr) {
        return Double.longBitsToDouble(IL1Iii(cArr));
    }
}
