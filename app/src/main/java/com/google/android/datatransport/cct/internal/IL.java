package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;

/* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class IL extends NetworkConnectionInfo {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final NetworkConnectionInfo.NetworkType f25264IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final NetworkConnectionInfo.MobileSubtype f25265ILil;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.I丨L$ILil */
    public static final class ILil extends NetworkConnectionInfo.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public NetworkConnectionInfo.NetworkType f25266IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public NetworkConnectionInfo.MobileSubtype f25267ILil;

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.IL1Iii
        public NetworkConnectionInfo.IL1Iii I1I(NetworkConnectionInfo.NetworkType networkType) {
            this.f25266IL1Iii = networkType;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.IL1Iii
        public NetworkConnectionInfo IL1Iii() {
            return new IL(this.f25266IL1Iii, this.f25267ILil);
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.IL1Iii
        public NetworkConnectionInfo.IL1Iii ILil(NetworkConnectionInfo.MobileSubtype mobileSubtype) {
            this.f25267ILil = mobileSubtype;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NetworkConnectionInfo) {
            NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
            NetworkConnectionInfo.NetworkType networkType = this.f25264IL1Iii;
            if (networkType != null ? networkType.equals(networkConnectionInfo.I1I()) : networkConnectionInfo.I1I() == null) {
                NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f25265ILil;
                if (mobileSubtype != null ? mobileSubtype.equals(networkConnectionInfo.ILil()) : networkConnectionInfo.ILil() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public IL(NetworkConnectionInfo.NetworkType networkType, NetworkConnectionInfo.MobileSubtype mobileSubtype) {
        this.f25264IL1Iii = networkType;
        this.f25265ILil = mobileSubtype;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    public NetworkConnectionInfo.NetworkType I1I() {
        return this.f25264IL1Iii;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    public NetworkConnectionInfo.MobileSubtype ILil() {
        return this.f25265ILil;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType networkType = this.f25264IL1Iii;
        int iHashCode = ((networkType == null ? 0 : networkType.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f25265ILil;
        return iHashCode ^ (mobileSubtype != null ? mobileSubtype.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f25264IL1Iii + ", mobileSubtype=" + this.f25265ILil + "}";
    }
}
