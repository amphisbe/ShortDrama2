package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class IiL extends CrashlyticsReport.IL.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26955IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final byte[] f26956ILil;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.I丨iL$ILil */
    public static final class ILil extends CrashlyticsReport.IL.ILil.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public String f26957IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public byte[] f26958ILil;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.ILil.IL1Iii
        public CrashlyticsReport.IL.ILil.IL1Iii I1I(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f26957IL1Iii = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.ILil.IL1Iii
        public CrashlyticsReport.IL.ILil IL1Iii() {
            byte[] bArr;
            String str = this.f26957IL1Iii;
            if (str != null && (bArr = this.f26958ILil) != null) {
                return new IiL(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f26957IL1Iii == null) {
                sb.append(" filename");
            }
            if (this.f26958ILil == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.ILil.IL1Iii
        public CrashlyticsReport.IL.ILil.IL1Iii ILil(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f26958ILil = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.IL.ILil) {
            CrashlyticsReport.IL.ILil iLil = (CrashlyticsReport.IL.ILil) obj;
            if (this.f26955IL1Iii.equals(iLil.I1I())) {
                if (Arrays.equals(this.f26956ILil, iLil instanceof IiL ? ((IiL) iLil).f26956ILil : iLil.ILil())) {
                    return true;
                }
            }
        }
        return false;
    }

    public IiL(String str, byte[] bArr) {
        this.f26955IL1Iii = str;
        this.f26956ILil = bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.ILil
    public String I1I() {
        return this.f26955IL1Iii;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.IL.ILil
    public byte[] ILil() {
        return this.f26956ILil;
    }

    public int hashCode() {
        return ((this.f26955IL1Iii.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f26956ILil);
    }

    public String toString() {
        return "File{filename=" + this.f26955IL1Iii + ", contents=" + Arrays.toString(this.f26956ILil) + "}";
    }
}
