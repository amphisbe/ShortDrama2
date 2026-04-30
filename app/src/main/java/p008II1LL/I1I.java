package p008II1LL;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends GoogleApi {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Api f21237I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Api.ClientKey f21238IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Api.AbstractClientBuilder f21239ILil;

    public class IL1Iii extends Api.AbstractClientBuilder {
        @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public IL buildClient(Context context, Looper looper, ClientSettings clientSettings, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new IL(context, looper, clientSettings, connectionCallbacks, onConnectionFailedListener);
        }
    }

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        f21238IL1Iii = clientKey;
        IL1Iii iL1Iii = new IL1Iii();
        f21239ILil = iL1Iii;
        f21237I1I = new Api("DynamicLinks.API", iL1Iii, clientKey);
    }

    public I1I(Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) f21237I1I, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }
}
