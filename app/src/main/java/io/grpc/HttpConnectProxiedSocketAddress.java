package io.grpc;

import com.applovin.sdk.AppLovinEventParameters;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import p016IiL.ILL;
import p016IiL.LlLI1;
import p016IiL.lIiI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class HttpConnectProxiedSocketAddress extends ProxiedSocketAddress {
    private static final long serialVersionUID = 0;
    private final String password;
    private final SocketAddress proxyAddress;
    private final InetSocketAddress targetAddress;
    private final String username;

    public static final class ILil {
        public ILil() {
        }
    }

    private HttpConnectProxiedSocketAddress(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        LlLI1.m415lIlii(socketAddress, "proxyAddress");
        LlLI1.m415lIlii(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            LlLI1.m420l(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.proxyAddress = socketAddress;
        this.targetAddress = inetSocketAddress;
        this.username = str;
        this.password = str2;
    }

    public static ILil newBuilder() {
        return new ILil();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpConnectProxiedSocketAddress)) {
            return false;
        }
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress = (HttpConnectProxiedSocketAddress) obj;
        return lIiI.IL1Iii(this.proxyAddress, httpConnectProxiedSocketAddress.proxyAddress) && lIiI.IL1Iii(this.targetAddress, httpConnectProxiedSocketAddress.targetAddress) && lIiI.IL1Iii(this.username, httpConnectProxiedSocketAddress.username) && lIiI.IL1Iii(this.password, httpConnectProxiedSocketAddress.password);
    }

    public String getPassword() {
        return this.password;
    }

    public SocketAddress getProxyAddress() {
        return this.proxyAddress;
    }

    public InetSocketAddress getTargetAddress() {
        return this.targetAddress;
    }

    public String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return lIiI.ILil(this.proxyAddress, this.targetAddress, this.username, this.password);
    }

    public String toString() {
        boolean z;
        ILL.ILil iLilM395IL = ILL.ILil(this).m395IL("proxyAddr", this.proxyAddress).m395IL("targetAddr", this.targetAddress).m395IL(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, this.username);
        if (this.password != null) {
            z = true;
        } else {
            z = false;
        }
        return iLilM395IL.Ilil("hasPassword", z).toString();
    }
}
