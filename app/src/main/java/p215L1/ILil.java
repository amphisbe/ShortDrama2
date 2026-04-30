package p215L1;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ILil extends Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final char[] f33355IL1Iii;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final char f19620IL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final char[] f33356ILil = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final char[] f33354I1I = {IOUtils.DIR_SEPARATOR_UNIX, AbstractJsonLexerKt.COLON, '+', FilenameUtils.EXTENSION_SEPARATOR};

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f33355IL1Iii = cArr;
        f19620IL = cArr[0];
    }

    @Override // p215L1.Lil
    public boolean[] I1I(String str) {
        int i;
        if (str.length() < 2) {
            StringBuilder sb = new StringBuilder();
            char c = f19620IL;
            sb.append(c);
            sb.append(str);
            sb.append(c);
            str = sb.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f33355IL1Iii;
            boolean zIL1Iii = IL1Iii.IL1Iii(cArr, upperCase);
            boolean zIL1Iii2 = IL1Iii.IL1Iii(cArr, upperCase2);
            char[] cArr2 = f33356ILil;
            boolean zIL1Iii3 = IL1Iii.IL1Iii(cArr2, upperCase);
            boolean zIL1Iii4 = IL1Iii.IL1Iii(cArr2, upperCase2);
            if (zIL1Iii) {
                if (!zIL1Iii2) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (zIL1Iii3) {
                if (!zIL1Iii4) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!zIL1Iii2 && !zIL1Iii4) {
                StringBuilder sb2 = new StringBuilder();
                char c2 = f19620IL;
                sb2.append(c2);
                sb2.append(str);
                sb2.append(c2);
                str = sb2.toString();
            } else {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i2 = 20;
        for (int i3 = 1; i3 < str.length() - 1; i3++) {
            if (!Character.isDigit(str.charAt(i3)) && str.charAt(i3) != '-' && str.charAt(i3) != '$') {
                if (IL1Iii.IL1Iii(f33354I1I, str.charAt(i3))) {
                    i2 += 10;
                } else {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
                }
            } else {
                i2 += 9;
            }
        }
        boolean[] zArr = new boolean[i2 + (str.length() - 1)];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == str.length() - 1) {
                if (upperCase3 != '*') {
                    if (upperCase3 != 'E') {
                        if (upperCase3 != 'N') {
                            if (upperCase3 == 'T') {
                                upperCase3 = 'A';
                            }
                        } else {
                            upperCase3 = 'B';
                        }
                    } else {
                        upperCase3 = 'D';
                    }
                } else {
                    upperCase3 = 'C';
                }
            }
            int i6 = 0;
            while (true) {
                char[] cArr3 = IL1Iii.f33352IL1Iii;
                if (i6 < cArr3.length) {
                    if (upperCase3 == cArr3[i6]) {
                        i = IL1Iii.f33353ILil[i6];
                        break;
                    }
                    i6++;
                } else {
                    i = 0;
                    break;
                }
            }
            int i7 = 0;
            int i8 = 0;
            boolean z = true;
            while (i7 < 7) {
                zArr[i4] = z;
                i4++;
                if (((i >> (6 - i7)) & 1) != 0 && i8 != 1) {
                    i8++;
                } else {
                    z = !z;
                    i7++;
                    i8 = 0;
                }
            }
            if (i5 < str.length() - 1) {
                zArr[i4] = false;
                i4++;
            }
        }
        return zArr;
    }
}
