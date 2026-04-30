package com.google.android.play.core.integrity;

import android.app.Activity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IntegrityDialogRequest {

    public static abstract class Builder {
        public abstract IntegrityDialogRequest build();

        public abstract Builder setActivity(Activity activity);

        public abstract Builder setIntegrityResponse(IntegrityResponse integrityResponse);

        public abstract Builder setTypeCode(int i);
    }

    public static abstract class IntegrityResponse {

        public static final class ExceptionDetails extends IntegrityResponse {
            private final IntegrityServiceException a;

            public ExceptionDetails(IntegrityServiceException integrityServiceException) {
                super(null);
                integrityServiceException.getClass();
                this.a = integrityServiceException;
            }

            public final IntegrityServiceException a() {
                return this.a;
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final boolean c(int i) {
                if (i == 4 || i == 5) {
                    return this.a.b();
                }
                return false;
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final void b(boolean z) {
                this.a.a(true);
            }
        }

        public static final class TokenResponse extends IntegrityResponse {
            private final IntegrityTokenResponse a;

            public TokenResponse(IntegrityTokenResponse integrityTokenResponse) {
                super(null);
                integrityTokenResponse.getClass();
                this.a = integrityTokenResponse;
            }

            public final IntegrityTokenResponse a() {
                return this.a;
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final void b(boolean z) {
                IntegrityTokenResponse integrityTokenResponse = this.a;
                if (integrityTokenResponse instanceof av) {
                    ((av) integrityTokenResponse).b(true);
                }
            }

            @Override // com.google.android.play.core.integrity.IntegrityDialogRequest.IntegrityResponse
            public final boolean c(int i) {
                IntegrityTokenResponse integrityTokenResponse = this.a;
                if (integrityTokenResponse instanceof av) {
                    return ((av) integrityTokenResponse).c();
                }
                return false;
            }
        }

        private IntegrityResponse() {
            throw null;
        }

        public abstract void b(boolean z);

        public abstract boolean c(int i);

        public /* synthetic */ IntegrityResponse(af afVar) {
        }
    }

    public static Builder builder() {
        return new c();
    }

    public abstract Activity activity();

    public abstract IntegrityResponse integrityResponse();

    public abstract int typeCode();
}
