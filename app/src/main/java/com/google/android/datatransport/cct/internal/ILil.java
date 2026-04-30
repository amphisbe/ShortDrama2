package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.ClientInfo;
import p235i.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class ILil extends ClientInfo {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ClientInfo.ClientType f25260IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f25261ILil;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.ILil$ILil, reason: collision with other inner class name */
    public static final class C0364ILil extends ClientInfo.IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public ClientInfo.ClientType f25262IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public iILLL1 f25263ILil;

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.IL1Iii
        public ClientInfo.IL1Iii I1I(ClientInfo.ClientType clientType) {
            this.f25262IL1Iii = clientType;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.IL1Iii
        public ClientInfo IL1Iii() {
            return new ILil(this.f25262IL1Iii, this.f25263ILil);
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.IL1Iii
        public ClientInfo.IL1Iii ILil(iILLL1 iilll1) {
            this.f25263ILil = iilll1;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ClientInfo) {
            ClientInfo clientInfo = (ClientInfo) obj;
            ClientInfo.ClientType clientType = this.f25260IL1Iii;
            if (clientType != null ? clientType.equals(clientInfo.I1I()) : clientInfo.I1I() == null) {
                iILLL1 iilll1 = this.f25261ILil;
                if (iilll1 != null ? iilll1.equals(clientInfo.ILil()) : clientInfo.ILil() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public ILil(ClientInfo.ClientType clientType, iILLL1 iilll1) {
        this.f25260IL1Iii = clientType;
        this.f25261ILil = iilll1;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public ClientInfo.ClientType I1I() {
        return this.f25260IL1Iii;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public iILLL1 ILil() {
        return this.f25261ILil;
    }

    public int hashCode() {
        ClientInfo.ClientType clientType = this.f25260IL1Iii;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        iILLL1 iilll1 = this.f25261ILil;
        return iHashCode ^ (iilll1 != null ? iilll1.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f25260IL1Iii + ", androidClientInfo=" + this.f25261ILil + "}";
    }
}
