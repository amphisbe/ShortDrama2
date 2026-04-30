package p139il1Li;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.core.content.ContextCompat;
import io.adjoe.sdk.internal.C3402ILl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class llliI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final llliI f30848IL1Iii = new llliI();

    public static final class IL1Iii extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Function0 f30849IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ConnectivityManager f30850ILil;

        public IL1Iii(Function0 function0, ConnectivityManager connectivityManager) {
            this.f30849IL1Iii = function0;
            this.f30850ILil = connectivityManager;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.f30849IL1Iii.invoke();
            ConnectivityManager connectivityManager = this.f30850ILil;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(this);
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
        }
    }

    public final void IL1Iii(Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextCompat.getSystemService(C3402ILl.IL1Iii(), ConnectivityManager.class);
        IL1Iii iL1Iii = new IL1Iii(task, connectivityManager);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
        if (connectivityManager != null) {
            connectivityManager.registerNetworkCallback(networkRequestBuild, iL1Iii);
        }
    }
}
