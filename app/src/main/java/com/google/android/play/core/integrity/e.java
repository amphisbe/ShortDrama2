package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.play.core.integrity.IntegrityDialogRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class e extends IntegrityDialogRequest {
    private final int a;
    private final Activity b;
    private final IntegrityDialogRequest.IntegrityResponse c;

    public /* synthetic */ e(int i, Activity activity, IntegrityDialogRequest.IntegrityResponse integrityResponse, d dVar) {
        this.a = i;
        this.b = activity;
        this.c = integrityResponse;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final Activity activity() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityDialogRequest) {
            IntegrityDialogRequest integrityDialogRequest = (IntegrityDialogRequest) obj;
            if (this.a == integrityDialogRequest.typeCode() && this.b.equals(integrityDialogRequest.activity()) && this.c.equals(integrityDialogRequest.integrityResponse())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final IntegrityDialogRequest.IntegrityResponse integrityResponse() {
        return this.c;
    }

    @Override // com.google.android.play.core.integrity.IntegrityDialogRequest
    public final int typeCode() {
        return this.a;
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        IntegrityDialogRequest.IntegrityResponse integrityResponse = this.c;
        return "IntegrityDialogRequest{typeCode=" + this.a + ", activity=" + this.b.toString() + ", integrityResponse=" + integrityResponse.toString() + "}";
    }
}
