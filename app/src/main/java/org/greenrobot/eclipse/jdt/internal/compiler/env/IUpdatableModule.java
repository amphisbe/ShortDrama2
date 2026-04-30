package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface IUpdatableModule {

    public static class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static /* synthetic */ int[] f32380I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f32381IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public List f32382ILil;

        public static /* synthetic */ int[] IL1Iii() {
            int[] iArr = f32380I1I;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[UpdateKind.valuesCustom().length];
            try {
                iArr2[UpdateKind.MODULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr2[UpdateKind.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32380I1I = iArr2;
            return iArr2;
        }

        public I1I() {
            List list = Collections.EMPTY_LIST;
            this.f32381IL1Iii = list;
            this.f32382ILil = list;
        }

        public List ILil(UpdateKind updateKind, boolean z) {
            int i = IL1Iii()[updateKind.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (this.f32382ILil == Collections.EMPTY_LIST && z) {
                        this.f32382ILil = new ArrayList();
                    }
                    return this.f32382ILil;
                }
                throw new IllegalArgumentException("Unknown enum value " + updateKind);
            }
            if (this.f32381IL1Iii == Collections.EMPTY_LIST && z) {
                this.f32381IL1Iii = new ArrayList();
            }
            return this.f32381IL1Iii;
        }
    }

    public static class IL1Iii implements Consumer {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f18328ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public char[][] f18329;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IL1Iii)) {
                return false;
            }
            IL1Iii iL1Iii = (IL1Iii) obj;
            return p046LIIi.ILil.I11li1(this.f18328ill, iL1Iii.f18328ill) && p046LIIi.ILil.m1975l(this.f18329, iL1Iii.f18329);
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void accept(IUpdatableModule iUpdatableModule) {
            iUpdatableModule.I1I(this.f18328ill, this.f18329);
        }

        public int hashCode() {
            int iM1966lIII = p046LIIi.ILil.m1966lIII(this.f18328ill);
            if (this.f18329 == null) {
                return iM1966lIII;
            }
            int i = 0;
            while (true) {
                char[][] cArr = this.f18329;
                if (i >= cArr.length) {
                    return iM1966lIII;
                }
                iM1966lIII += p046LIIi.ILil.m1966lIII(cArr[i]) * 17;
                i++;
            }
        }

        public IL1Iii(char[] cArr, char[][] cArr2) {
            this.f18328ill = cArr;
            this.f18329 = cArr2;
        }
    }

    public static class ILil implements Consumer {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public char[] f18330ill;

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void accept(IUpdatableModule iUpdatableModule) {
            iUpdatableModule.ILil(this.f18330ill);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ILil) {
                return p046LIIi.ILil.I11li1(this.f18330ill, ((ILil) obj).f18330ill);
            }
            return false;
        }

        public int hashCode() {
            return p046LIIi.ILil.m1966lIII(this.f18330ill);
        }

        public ILil(char[] cArr) {
            this.f18330ill = cArr;
        }
    }

    public enum UpdateKind {
        MODULE,
        PACKAGE;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static UpdateKind[] valuesCustom() {
            UpdateKind[] updateKindArrValuesCustom = values();
            int length = updateKindArrValuesCustom.length;
            UpdateKind[] updateKindArr = new UpdateKind[length];
            System.arraycopy(updateKindArrValuesCustom, 0, updateKindArr, 0, length);
            return updateKindArr;
        }
    }

    void I1I(char[] cArr, char[][] cArr2);

    void ILil(char[] cArr);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    void mo14692IL(char[] cArr);

    char[] name();
}
