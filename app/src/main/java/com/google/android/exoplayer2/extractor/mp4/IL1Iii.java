package com.google.android.exoplayer2.extractor.mp4;

import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f25696IL1Iii;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.mp4.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0370IL1Iii extends IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final List f25697I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f25698ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final List f5330IL;

        public void Ilil(ILil iLil) {
            this.f25697I1I.add(iLil);
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public void m4918IL(C0370IL1Iii c0370IL1Iii) {
            this.f5330IL.add(c0370IL1Iii);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public ILil m4919iILLL1(int i) {
            int size = this.f25697I1I.size();
            for (int i2 = 0; i2 < size; i2++) {
                ILil iLil = (ILil) this.f25697I1I.get(i2);
                if (iLil.f25696IL1Iii == i) {
                    return iLil;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public C0370IL1Iii m4920lLi1LL(int i) {
            int size = this.f5330IL.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0370IL1Iii c0370IL1Iii = (C0370IL1Iii) this.f5330IL.get(i2);
                if (c0370IL1Iii.f25696IL1Iii == i) {
                    return c0370IL1Iii;
                }
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.IL1Iii
        public String toString() {
            String strIL1Iii = IL1Iii.IL1Iii(this.f25696IL1Iii);
            String string = Arrays.toString(this.f25697I1I.toArray());
            String string2 = Arrays.toString(this.f5330IL.toArray());
            StringBuilder sb = new StringBuilder(String.valueOf(strIL1Iii).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
            sb.append(strIL1Iii);
            sb.append(" leaves: ");
            sb.append(string);
            sb.append(" containers: ");
            sb.append(string2);
            return sb.toString();
        }

        public C0370IL1Iii(int i, long j) {
            super(i);
            this.f25698ILil = j;
            this.f25697I1I = new ArrayList();
            this.f5330IL = new ArrayList();
        }
    }

    public static int I1I(int i) {
        return (i >> 24) & 255;
    }

    public static int ILil(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static final class ILil extends IL1Iii {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final ParsableByteArray f25699ILil;

        public ILil(int i, ParsableByteArray parsableByteArray) {
            super(i);
            this.f25699ILil = parsableByteArray;
        }
    }

    public static String IL1Iii(int i) {
        StringBuilder sb = new StringBuilder(4);
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }

    public String toString() {
        return IL1Iii(this.f25696IL1Iii);
    }

    public IL1Iii(int i) {
        this.f25696IL1Iii = i;
    }
}
