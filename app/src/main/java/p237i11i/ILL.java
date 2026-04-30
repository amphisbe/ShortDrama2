package p237i11i;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ILL extends ProxySelector {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final List f19767IL = Collections.singletonList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f33513I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ProxySelector f33514IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33515ILil;

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f33514IL1Iii.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List select(URI uri) {
        return (this.f33515ILil.equals(uri.getHost()) && this.f33513I1I == uri.getPort()) ? f19767IL : this.f33514IL1Iii.select(uri);
    }

    public ILL(ProxySelector proxySelector, String str, int i) {
        this.f33514IL1Iii = (ProxySelector) lIiI.m16359IL(proxySelector);
        this.f33515ILil = (String) lIiI.m16359IL(str);
        this.f33513I1I = i;
    }

    public static void IL1Iii(String str, int i) {
        ProxySelector.setDefault(new ILL(ProxySelector.getDefault(), str, i));
    }
}
