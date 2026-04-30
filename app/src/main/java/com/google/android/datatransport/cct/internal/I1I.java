package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.ComplianceData;
import p235i.iIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I1I extends ComplianceData {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final iIi1 f25224IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ComplianceData.ProductIdOrigin f25225ILil;

    public static final class ILil extends ComplianceData.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public iIi1 f25226IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public ComplianceData.ProductIdOrigin f25227ILil;

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.IL1Iii
        public ComplianceData.IL1Iii I1I(ComplianceData.ProductIdOrigin productIdOrigin) {
            this.f25227ILil = productIdOrigin;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.IL1Iii
        public ComplianceData IL1Iii() {
            return new I1I(this.f25226IL1Iii, this.f25227ILil);
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.IL1Iii
        public ComplianceData.IL1Iii ILil(iIi1 iii1) {
            this.f25226IL1Iii = iii1;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ComplianceData) {
            ComplianceData complianceData = (ComplianceData) obj;
            iIi1 iii1 = this.f25224IL1Iii;
            if (iii1 != null ? iii1.equals(complianceData.ILil()) : complianceData.ILil() == null) {
                ComplianceData.ProductIdOrigin productIdOrigin = this.f25225ILil;
                if (productIdOrigin != null ? productIdOrigin.equals(complianceData.I1I()) : complianceData.I1I() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public I1I(iIi1 iii1, ComplianceData.ProductIdOrigin productIdOrigin) {
        this.f25224IL1Iii = iii1;
        this.f25225ILil = productIdOrigin;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public ComplianceData.ProductIdOrigin I1I() {
        return this.f25225ILil;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    public iIi1 ILil() {
        return this.f25224IL1Iii;
    }

    public int hashCode() {
        iIi1 iii1 = this.f25224IL1Iii;
        int iHashCode = ((iii1 == null ? 0 : iii1.hashCode()) ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin productIdOrigin = this.f25225ILil;
        return iHashCode ^ (productIdOrigin != null ? productIdOrigin.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f25224IL1Iii + ", productIdOrigin=" + this.f25225ILil + "}";
    }
}
