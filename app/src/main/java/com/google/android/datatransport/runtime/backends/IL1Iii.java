package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.BackendResponse;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii extends BackendResponse {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final BackendResponse.Status f25268IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final long f25269ILil;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BackendResponse) {
            BackendResponse backendResponse = (BackendResponse) obj;
            if (this.f25268IL1Iii.equals(backendResponse.I1I()) && this.f25269ILil == backendResponse.ILil()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status I1I() {
        return this.f25268IL1Iii;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long ILil() {
        return this.f25269ILil;
    }

    public int hashCode() {
        int iHashCode = (this.f25268IL1Iii.hashCode() ^ 1000003) * 1000003;
        long j = this.f25269ILil;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f25268IL1Iii + ", nextRequestWaitMillis=" + this.f25269ILil + "}";
    }

    public IL1Iii(BackendResponse.Status status, long j) {
        if (status != null) {
            this.f25268IL1Iii = status;
            this.f25269ILil = j;
            return;
        }
        throw new NullPointerException("Null status");
    }
}
