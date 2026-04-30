package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: 丨L1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL extends Lil {

    /* JADX INFO: renamed from: 丨L1.I丨L$IL1Iii */
    public enum IL1Iii {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // p215L1.Lil, com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.IL1Iii(str, barcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static IL1Iii m15755iILLL1(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return IL1Iii.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return IL1Iii.FNC_1;
        }
        if (cCharAt >= '0' && cCharAt <= '9') {
            int i2 = i + 1;
            if (i2 >= length) {
                return IL1Iii.ONE_DIGIT;
            }
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                return IL1Iii.TWO_DIGITS;
            }
            return IL1Iii.ONE_DIGIT;
        }
        return IL1Iii.UNCODABLE;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m15756lLi1LL(CharSequence charSequence, int i, int i2) {
        IL1Iii iL1IiiM15755iILLL1;
        IL1Iii iL1IiiM15755iILLL12;
        char cCharAt;
        IL1Iii iL1IiiM15755iILLL13 = m15755iILLL1(charSequence, i);
        IL1Iii iL1Iii = IL1Iii.ONE_DIGIT;
        if (iL1IiiM15755iILLL13 == iL1Iii) {
            return 100;
        }
        IL1Iii iL1Iii2 = IL1Iii.UNCODABLE;
        if (iL1IiiM15755iILLL13 == iL1Iii2) {
            if (i >= charSequence.length() || ((cCharAt = charSequence.charAt(i)) >= ' ' && (i2 != 101 || cCharAt >= '`'))) {
                return 100;
            }
            return 101;
        }
        if (i2 == 99) {
            return 99;
        }
        if (i2 == 100) {
            IL1Iii iL1Iii3 = IL1Iii.FNC_1;
            if (iL1IiiM15755iILLL13 == iL1Iii3 || (iL1IiiM15755iILLL1 = m15755iILLL1(charSequence, i + 2)) == iL1Iii2 || iL1IiiM15755iILLL1 == iL1Iii) {
                return 100;
            }
            if (iL1IiiM15755iILLL1 == iL1Iii3) {
                if (m15755iILLL1(charSequence, i + 3) != IL1Iii.TWO_DIGITS) {
                    return 100;
                }
                return 99;
            }
            int i3 = i + 4;
            while (true) {
                iL1IiiM15755iILLL12 = m15755iILLL1(charSequence, i3);
                if (iL1IiiM15755iILLL12 != IL1Iii.TWO_DIGITS) {
                    break;
                }
                i3 += 2;
            }
            if (iL1IiiM15755iILLL12 == IL1Iii.ONE_DIGIT) {
                return 100;
            }
            return 99;
        }
        if (iL1IiiM15755iILLL13 == IL1Iii.FNC_1) {
            iL1IiiM15755iILLL13 = m15755iILLL1(charSequence, i + 1);
        }
        if (iL1IiiM15755iILLL13 != IL1Iii.TWO_DIGITS) {
            return 100;
        }
        return 99;
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int length = str.length();
        if (length > 0 && length <= 80) {
            int iILil = 0;
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                switch (cCharAt) {
                    case 241:
                    case 242:
                    case 243:
                    case 244:
                        break;
                    default:
                        if (cCharAt > 127) {
                            throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                        }
                        break;
                        break;
                }
            }
            ArrayList<int[]> arrayList = new ArrayList();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 1;
            while (true) {
                int i6 = 103;
                if (i2 < length) {
                    int iM15756lLi1LL = m15756lLi1LL(str, i2, i4);
                    int iCharAt = 100;
                    if (iM15756lLi1LL == i4) {
                        switch (str.charAt(i2)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case 242:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case 244:
                                if (i4 == 101) {
                                    iCharAt = 101;
                                }
                                break;
                            default:
                                if (i4 == 100) {
                                    iCharAt = str.charAt(i2) - ' ';
                                } else if (i4 != 101) {
                                    iCharAt = Integer.parseInt(str.substring(i2, i2 + 2));
                                    i2++;
                                } else {
                                    char cCharAt2 = str.charAt(i2);
                                    iCharAt = cCharAt2 - ' ';
                                    if (iCharAt < 0) {
                                        iCharAt = cCharAt2 + '@';
                                    }
                                }
                                break;
                        }
                        i2++;
                    } else {
                        if (i4 == 0) {
                            if (iM15756lLi1LL != 100) {
                                if (iM15756lLi1LL != 101) {
                                    i6 = 105;
                                }
                            } else {
                                i6 = 104;
                            }
                        } else {
                            i6 = iM15756lLi1LL;
                        }
                        iCharAt = i6;
                        i4 = iM15756lLi1LL;
                    }
                    arrayList.add(I1I.f33350IL1Iii[iCharAt]);
                    i3 += iCharAt * i5;
                    if (i2 != 0) {
                        i5++;
                    }
                } else {
                    int[][] iArr = I1I.f33350IL1Iii;
                    arrayList.add(iArr[i3 % 103]);
                    arrayList.add(iArr[106]);
                    int i7 = 0;
                    for (int[] iArr2 : arrayList) {
                        for (int i8 : iArr2) {
                            i7 += i8;
                        }
                    }
                    boolean[] zArr = new boolean[i7];
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        iILil += Lil.ILil(zArr, iILil, (int[]) it.next(), true);
                    }
                    return zArr;
                }
            }
        } else {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
    }
}
