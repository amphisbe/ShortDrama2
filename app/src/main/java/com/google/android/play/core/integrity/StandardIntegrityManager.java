package com.google.android.play.core.integrity;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public interface StandardIntegrityManager {

    public static abstract class PrepareIntegrityTokenRequest {

        public static abstract class Builder {
            public abstract PrepareIntegrityTokenRequest build();

            public abstract Builder setCloudProjectNumber(long j);

            public abstract Builder setWebViewRequestMode(int i);
        }

        public abstract int a();

        public abstract long b();

        @Nullable
        public abstract String c();

        public static Builder builder() {
            i iVar = new i();
            iVar.setWebViewRequestMode(0);
            return iVar;
        }
    }

    public static abstract class StandardIntegrityDialogRequest {

        public static abstract class Builder {
            public abstract StandardIntegrityDialogRequest build();

            public abstract Builder setActivity(Activity activity);

            public abstract Builder setStandardIntegrityResponse(StandardIntegrityResponse standardIntegrityResponse);

            public abstract Builder setTypeCode(int i);
        }

        public static abstract class StandardIntegrityResponse {

            public static final class ExceptionDetails extends StandardIntegrityResponse {
                private final StandardIntegrityException a;

                public ExceptionDetails(StandardIntegrityException standardIntegrityException) {
                    super(null);
                    standardIntegrityException.getClass();
                    this.a = standardIntegrityException;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i) {
                    if (i == 4 || i == 5) {
                        return this.a.b();
                    }
                    return false;
                }

                public StandardIntegrityException getException() {
                    return this.a;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z) {
                    this.a.a(true);
                }
            }

            public static final class TokenResponse extends StandardIntegrityResponse {
                private final StandardIntegrityToken a;

                public TokenResponse(StandardIntegrityToken standardIntegrityToken) {
                    super(null);
                    standardIntegrityToken.getClass();
                    this.a = standardIntegrityToken;
                }

                public StandardIntegrityToken getToken() {
                    return this.a;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z) {
                    StandardIntegrityToken standardIntegrityToken = this.a;
                    if (standardIntegrityToken instanceof bw) {
                        ((bw) standardIntegrityToken).b(true);
                    }
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i) {
                    StandardIntegrityToken standardIntegrityToken = this.a;
                    if (standardIntegrityToken instanceof bw) {
                        return ((bw) standardIntegrityToken).c();
                    }
                    return false;
                }
            }

            private StandardIntegrityResponse() {
                throw null;
            }

            public abstract void a(boolean z);

            public abstract boolean b(int i);

            public /* synthetic */ StandardIntegrityResponse(bc bcVar) {
            }
        }

        public static Builder builder() {
            return new l();
        }

        public abstract Activity activity();

        public abstract StandardIntegrityResponse standardIntegrityResponse();

        public abstract int typeCode();
    }

    public static abstract class StandardIntegrityToken {
        @Deprecated
        public abstract Task<Integer> showDialog(Activity activity, int i);

        public abstract String token();
    }

    public interface StandardIntegrityTokenProvider {
        Task<StandardIntegrityToken> request(StandardIntegrityTokenRequest standardIntegrityTokenRequest);
    }

    public static abstract class StandardIntegrityTokenRequest {

        public static abstract class Builder {
            public abstract StandardIntegrityTokenRequest build();

            public abstract Builder setRequestHash(@Nullable String str);

            public abstract Builder setVerdictOptOut(Set<Integer> set);
        }

        @Nullable
        public abstract String requestHash();

        public abstract Set<Integer> verdictOptOut();

        public static Builder builder() {
            o oVar = new o();
            oVar.setVerdictOptOut(com.google.android.play.integrity.internal.aq.h());
            return oVar;
        }
    }

    Task<StandardIntegrityTokenProvider> prepareIntegrityToken(PrepareIntegrityTokenRequest prepareIntegrityTokenRequest);

    Task<Integer> showDialog(StandardIntegrityDialogRequest standardIntegrityDialogRequest);
}
