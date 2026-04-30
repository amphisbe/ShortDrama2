package com.thinkup.core.common.no.m;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class m0m {
    final Proxy m;
    final InetSocketAddress n;
    final o o;

    public final boolean equals(Object obj) {
        if (!(obj instanceof m0m)) {
            return false;
        }
        m0m m0mVar = (m0m) obj;
        return m0mVar.o.equals(this.o) && m0mVar.m.equals(this.m) && m0mVar.n.equals(this.n);
    }

    public final int hashCode() {
        return ((((this.o.hashCode() + 527) * 31) + this.m.hashCode()) * 31) + this.n.hashCode();
    }

    public final Proxy m() {
        return this.m;
    }

    public final InetSocketAddress n() {
        return this.n;
    }

    public final o o() {
        return this.o;
    }

    public final boolean o0() {
        return this.o.mo != null && this.m.type() == Proxy.Type.HTTP;
    }

    public final String toString() {
        return "Route{" + this.n + "}";
    }

    public m0m(o oVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (oVar != null) {
            if (proxy != null) {
                if (inetSocketAddress != null) {
                    this.o = oVar;
                    this.m = proxy;
                    this.n = inetSocketAddress;
                    return;
                }
                throw new NullPointerException("inetSocketAddress == null");
            }
            throw new NullPointerException("proxy == null");
        }
        throw new NullPointerException("address == null");
    }
}
