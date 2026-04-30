package com.google.zxing;

import java.util.Map;
import p215L1.IL;
import p215L1.ILL;
import p215L1.L11I;
import p215L1.Ll1;
import p215L1.LlLI1;
import p215L1.iILLL1;
import p215L1.iIlLiL;
import p215L1.lIiI;
import p252lI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil implements IL {

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f27496IL1Iii;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            f27496IL1Iii = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f27496IL1Iii[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.IL
    public IIllLll1.ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        IL ll1;
        switch (IL1Iii.f27496IL1Iii[barcodeFormat.ordinal()]) {
            case 1:
                ll1 = new Ll1();
                break;
            case 2:
                ll1 = new iIlLiL();
                break;
            case 3:
                ll1 = new ILL();
                break;
            case 4:
                ll1 = new LlLI1();
                break;
            case 5:
                ll1 = new lLi1LL();
                break;
            case 6:
                ll1 = new iILLL1();
                break;
            case 7:
                ll1 = new L11I();
                break;
            case 8:
                ll1 = new IL();
                break;
            case 9:
                ll1 = new lIiI();
                break;
            case 10:
                ll1 = new p2681l1.IL1Iii();
                break;
            case 11:
                ll1 = new p215L1.ILil();
                break;
            case 12:
                ll1 = new iiilI.IL1Iii();
                break;
            case 13:
                ll1 = new IlLLII1I.IL1Iii();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return ll1.IL1Iii(str, barcodeFormat, i, i2, map);
    }
}
