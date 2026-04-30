package p008II1LL;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.dynamiclinks.IL1Iii;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;
import com.google.firebase.dynamiclinks.internal.ShortDynamicLinkImpl;
import lLi.lIlii;
import p008II1LL.IiL;

/* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class iILLL1 extends com.google.firebase.dynamiclinks.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final com.google.firebase.lLi1LL f21242I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final GoogleApi f21243IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Ilii.I1I f21244ILil;

    /* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1$I1I */
    public static final class I1I extends TaskApiCall {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f21245IL1Iii;

        public I1I(Bundle bundle) {
            super(null, false, 13202);
            this.f21245IL1Iii = bundle;
        }

        @Override // com.google.android.gms.common.api.internal.TaskApiCall
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void doExecute(p008II1LL.IL il2, TaskCompletionSource taskCompletionSource) {
            il2.ILil(new ILil(taskCompletionSource), this.f21245IL1Iii);
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1$IL1Iii */
    public static class IL1Iii extends IiL.IL1Iii {
        @Override // p008II1LL.IiL
        /* JADX INFO: renamed from: I丨iL */
        public void mo267IiL(Status status, DynamicLinkData dynamicLinkData) {
            throw new UnsupportedOperationException();
        }

        @Override // p008II1LL.IiL
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public void mo268L11I(Status status, ShortDynamicLinkImpl shortDynamicLinkImpl) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1$ILil */
    public static class ILil extends IL1Iii {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final TaskCompletionSource f191ill;

        @Override // p008II1LL.iILLL1.IL1Iii, p008II1LL.IiL
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public void mo268L11I(Status status, ShortDynamicLinkImpl shortDynamicLinkImpl) {
            TaskUtil.setResultOrApiException(status, shortDynamicLinkImpl, this.f191ill);
        }

        public ILil(TaskCompletionSource taskCompletionSource) {
            this.f191ill = taskCompletionSource;
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1$I丨L, reason: invalid class name */
    public static class IL extends IL1Iii {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final TaskCompletionSource f192ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Ilii.I1I f193;

        @Override // p008II1LL.iILLL1.IL1Iii, p008II1LL.IiL
        /* JADX INFO: renamed from: I丨iL */
        public void mo267IiL(Status status, DynamicLinkData dynamicLinkData) {
            Bundle bundle;
            lIlii lilii;
            TaskUtil.setResultOrApiException(status, dynamicLinkData == null ? null : new p166lilI1.IL1Iii(dynamicLinkData), this.f192ill);
            if (dynamicLinkData == null || (bundle = dynamicLinkData.m6671I().getBundle("scionData")) == null || bundle.keySet() == null || (lilii = (lIlii) this.f193.get()) == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                lilii.IL1Iii("fdl", str, bundle.getBundle(str));
            }
        }

        public IL(Ilii.I1I i1i, TaskCompletionSource taskCompletionSource) {
            this.f193 = i1i;
            this.f192ill = taskCompletionSource;
        }
    }

    /* JADX INFO: renamed from: II丨丨1LL.iI丨LLL1$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL extends TaskApiCall {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f21246IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Ilii.I1I f21247ILil;

        public lLi1LL(Ilii.I1I i1i, String str) {
            super(null, false, 13201);
            this.f21246IL1Iii = str;
            this.f21247ILil = i1i;
        }

        @Override // com.google.android.gms.common.api.internal.TaskApiCall
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void doExecute(p008II1LL.IL il2, TaskCompletionSource taskCompletionSource) {
            il2.I1I(new IL(this.f21247ILil, taskCompletionSource), this.f21246IL1Iii);
        }
    }

    public iILLL1(com.google.firebase.lLi1LL lli1ll, Ilii.I1I i1i) {
        this(new p008II1LL.I1I(lli1ll.m6751Ll1()), lli1ll, i1i);
    }

    public iILLL1(GoogleApi googleApi, com.google.firebase.lLi1LL lli1ll, Ilii.I1I i1i) {
        this.f21243IL1Iii = googleApi;
        this.f21242I1I = (com.google.firebase.lLi1LL) Preconditions.checkNotNull(lli1ll);
        this.f21244ILil = i1i;
        i1i.get();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m272L11I(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (TextUtils.isEmpty(bundle.getString("domainUriPrefix")) && uri == null) {
            throw new IllegalArgumentException("FDL domain is missing. Set with setDomainUriPrefix() or setDynamicLinkDomain().");
        }
    }

    @Override // com.google.firebase.dynamiclinks.ILil
    public IL1Iii.I1I IL1Iii() {
        return new IL1Iii.I1I(this);
    }

    @Override // com.google.firebase.dynamiclinks.ILil
    public Task ILil(Intent intent) {
        p166lilI1.IL1Iii iL1IiiM273IiL;
        return (intent == null || (iL1IiiM273IiL = m273IiL(intent)) == null) ? this.f21243IL1Iii.doWrite(new lLi1LL(this.f21244ILil, intent != null ? intent.getDataString() : null)) : Tasks.forResult(iL1IiiM273IiL);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public p166lilI1.IL1Iii m273IiL(Intent intent) {
        DynamicLinkData dynamicLinkData = (DynamicLinkData) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.firebase.dynamiclinks.DYNAMIC_LINK_DATA", DynamicLinkData.CREATOR);
        if (dynamicLinkData != null) {
            return new p166lilI1.IL1Iii(dynamicLinkData);
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public com.google.firebase.lLi1LL m274iILLL1() {
        return this.f21242I1I;
    }

    public static Uri Ilil(Bundle bundle) {
        m272L11I(bundle);
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (uri == null) {
            Uri.Builder builder = new Uri.Builder();
            Uri uri2 = Uri.parse((String) Preconditions.checkNotNull(bundle.getString("domainUriPrefix")));
            builder.scheme(uri2.getScheme());
            builder.authority(uri2.getAuthority());
            builder.path(uri2.getPath());
            Bundle bundle2 = bundle.getBundle("parameters");
            if (bundle2 != null) {
                for (String str : bundle2.keySet()) {
                    Object obj = bundle2.get(str);
                    if (obj != null) {
                        builder.appendQueryParameter(str, obj.toString());
                    }
                }
            }
            return builder.build();
        }
        return uri;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Task m275lLi1LL(Bundle bundle) {
        m272L11I(bundle);
        return this.f21243IL1Iii.doWrite(new I1I(bundle));
    }
}
