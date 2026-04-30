package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class IL1Iii implements RequestCoordinator, p184li11.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile p184li11.ILil f24961I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f24962IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final RequestCoordinator f24963ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public RequestCoordinator.RequestState f24964Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile p184li11.ILil f4612IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public RequestCoordinator.RequestState f4613lLi1LL;

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void I1I(p184li11.ILil iLil) {
        synchronized (this.f24962IL1Iii) {
            try {
                if (iLil.equals(this.f24961I1I)) {
                    this.f24964Ilil = RequestCoordinator.RequestState.SUCCESS;
                } else if (iLil.equals(this.f4612IL)) {
                    this.f4613lLi1LL = RequestCoordinator.RequestState.SUCCESS;
                }
                RequestCoordinator requestCoordinator = this.f24963ILil;
                if (requestCoordinator != null) {
                    requestCoordinator.I1I(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, p184li11.ILil
    public boolean IL1Iii() {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                z = this.f24961I1I.IL1Iii() || this.f4612IL.IL1Iii();
            } finally {
            }
        }
        return z;
    }

    public final boolean ILL(p184li11.ILil iLil) {
        RequestCoordinator.RequestState requestState = this.f24964Ilil;
        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.FAILED;
        if (requestState != requestState2) {
            return iLil.equals(this.f24961I1I);
        }
        if (!iLil.equals(this.f4612IL)) {
            return false;
        }
        RequestCoordinator.RequestState requestState3 = this.f4613lLi1LL;
        return requestState3 == RequestCoordinator.RequestState.SUCCESS || requestState3 == requestState2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean ILil(p184li11.ILil iLil) {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                z = m4314lIiI() && ILL(iLil);
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final boolean m4308ILl() {
        RequestCoordinator requestCoordinator = this.f24963ILil;
        return requestCoordinator == null || requestCoordinator.mo4310IiL(this);
    }

    @Override // p184li11.ILil
    public boolean Ilil(p184li11.ILil iLil) {
        if (iLil instanceof IL1Iii) {
            IL1Iii iL1Iii = (IL1Iii) iLil;
            if (this.f24961I1I.Ilil(iL1Iii.f24961I1I) && this.f4612IL.Ilil(iL1Iii.f4612IL)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean mo4309IL(p184li11.ILil iLil) {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                z = m4311Ll1() && iLil.equals(this.f24961I1I);
            } finally {
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo4310IiL(p184li11.ILil iLil) {
        boolean zM4308ILl;
        synchronized (this.f24962IL1Iii) {
            zM4308ILl = m4308ILl();
        }
        return zM4308ILl;
    }

    public void Lil(p184li11.ILil iLil, p184li11.ILil iLil2) {
        this.f24961I1I = iLil;
        this.f4612IL = iLil2;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final boolean m4311Ll1() {
        RequestCoordinator requestCoordinator = this.f24963ILil;
        return requestCoordinator == null || requestCoordinator.mo4309IL(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void mo4312L11I(p184li11.ILil iLil) {
        synchronized (this.f24962IL1Iii) {
            try {
                if (iLil.equals(this.f4612IL)) {
                    this.f4613lLi1LL = RequestCoordinator.RequestState.FAILED;
                    RequestCoordinator requestCoordinator = this.f24963ILil;
                    if (requestCoordinator != null) {
                        requestCoordinator.mo4312L11I(this);
                    }
                    return;
                }
                this.f24964Ilil = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f4613lLi1LL;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f4613lLi1LL = requestState2;
                    this.f4612IL.mo4316il();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p184li11.ILil
    public void clear() {
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f24964Ilil = requestState;
                this.f24961I1I.clear();
                if (this.f4613lLi1LL != requestState) {
                    this.f4613lLi1LL = requestState;
                    this.f4612IL.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator requestCoordinator = this.f24963ILil;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean mo4313iILLL1() {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = this.f24964Ilil;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z = requestState == requestState2 || this.f4613lLi1LL == requestState2;
            } finally {
            }
        }
        return z;
    }

    @Override // p184li11.ILil
    public boolean isRunning() {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = this.f24964Ilil;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z = requestState == requestState2 || this.f4613lLi1LL == requestState2;
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final boolean m4314lIiI() {
        RequestCoordinator requestCoordinator = this.f24963ILil;
        return requestCoordinator == null || requestCoordinator.ILil(this);
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean mo4315lLi1LL() {
        boolean z;
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = this.f24964Ilil;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z = requestState == requestState2 && this.f4613lLi1LL == requestState2;
            } finally {
            }
        }
        return z;
    }

    @Override // p184li11.ILil
    public void pause() {
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = this.f24964Ilil;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f24964Ilil = RequestCoordinator.RequestState.PAUSED;
                    this.f24961I1I.pause();
                }
                if (this.f4613lLi1LL == requestState2) {
                    this.f4613lLi1LL = RequestCoordinator.RequestState.PAUSED;
                    this.f4612IL.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void mo4316il() {
        synchronized (this.f24962IL1Iii) {
            try {
                RequestCoordinator.RequestState requestState = this.f24964Ilil;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f24964Ilil = requestState2;
                    this.f24961I1I.mo4316il();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IL1Iii(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f24964Ilil = requestState;
        this.f4613lLi1LL = requestState;
        this.f24962IL1Iii = obj;
        this.f24963ILil = requestCoordinator;
    }
}
