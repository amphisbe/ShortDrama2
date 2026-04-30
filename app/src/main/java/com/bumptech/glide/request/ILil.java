package com.bumptech.glide.request;

import com.bumptech.glide.request.RequestCoordinator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ILil implements RequestCoordinator, p184li11.ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile p184li11.ILil f24965I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final RequestCoordinator f24966IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Object f24967ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public RequestCoordinator.RequestState f24968Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public volatile p184li11.ILil f4614IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean f4615iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public RequestCoordinator.RequestState f4616lLi1LL;

    private boolean ILL() {
        RequestCoordinator requestCoordinator = this.f24966IL1Iii;
        return requestCoordinator == null || requestCoordinator.mo4309IL(this);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    private boolean m4317Ll1() {
        RequestCoordinator requestCoordinator = this.f24966IL1Iii;
        return requestCoordinator == null || requestCoordinator.ILil(this);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    private boolean m4318lIiI() {
        RequestCoordinator requestCoordinator = this.f24966IL1Iii;
        return requestCoordinator == null || requestCoordinator.mo4310IiL(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public void I1I(p184li11.ILil iLil) {
        synchronized (this.f24967ILil) {
            try {
                if (iLil.equals(this.f4614IL)) {
                    this.f4616lLi1LL = RequestCoordinator.RequestState.SUCCESS;
                    return;
                }
                this.f24968Ilil = RequestCoordinator.RequestState.SUCCESS;
                RequestCoordinator requestCoordinator = this.f24966IL1Iii;
                if (requestCoordinator != null) {
                    requestCoordinator.I1I(this);
                }
                if (!this.f4616lLi1LL.isComplete()) {
                    this.f4614IL.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, p184li11.ILil
    public boolean IL1Iii() {
        boolean z;
        synchronized (this.f24967ILil) {
            try {
                z = this.f4614IL.IL1Iii() || this.f24965I1I.IL1Iii();
            } finally {
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public boolean ILil(p184li11.ILil iLil) {
        boolean z;
        synchronized (this.f24967ILil) {
            try {
                z = m4317Ll1() && iLil.equals(this.f24965I1I) && !IL1Iii();
            } finally {
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m4319ILl(p184li11.ILil iLil, p184li11.ILil iLil2) {
        this.f24965I1I = iLil;
        this.f4614IL = iLil2;
    }

    @Override // p184li11.ILil
    public boolean Ilil(p184li11.ILil iLil) {
        if (iLil instanceof ILil) {
            ILil iLil2 = (ILil) iLil;
            if (this.f24965I1I != null ? this.f24965I1I.Ilil(iLil2.f24965I1I) : iLil2.f24965I1I == null) {
                if (this.f4614IL == null) {
                    if (iLil2.f4614IL == null) {
                        return true;
                    }
                } else if (this.f4614IL.Ilil(iLil2.f4614IL)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: I丨L */
    public boolean mo4309IL(p184li11.ILil iLil) {
        boolean z;
        synchronized (this.f24967ILil) {
            try {
                z = ILL() && iLil.equals(this.f24965I1I) && this.f24968Ilil != RequestCoordinator.RequestState.PAUSED;
            } finally {
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: I丨iL */
    public boolean mo4310IiL(p184li11.ILil iLil) {
        boolean z;
        synchronized (this.f24967ILil) {
            try {
                z = m4318lIiI() && (iLil.equals(this.f24965I1I) || this.f24968Ilil != RequestCoordinator.RequestState.SUCCESS);
            } finally {
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* JADX INFO: renamed from: L丨1丨1丨I */
    public void mo4312L11I(p184li11.ILil iLil) {
        synchronized (this.f24967ILil) {
            try {
                if (!iLil.equals(this.f24965I1I)) {
                    this.f4616lLi1LL = RequestCoordinator.RequestState.FAILED;
                    return;
                }
                this.f24968Ilil = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator requestCoordinator = this.f24966IL1Iii;
                if (requestCoordinator != null) {
                    requestCoordinator.mo4312L11I(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p184li11.ILil
    public void clear() {
        synchronized (this.f24967ILil) {
            this.f4615iILLL1 = false;
            RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
            this.f24968Ilil = requestState;
            this.f4616lLi1LL = requestState;
            this.f4614IL.clear();
            this.f24965I1I.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f24967ILil) {
            try {
                RequestCoordinator requestCoordinator = this.f24966IL1Iii;
                root = requestCoordinator != null ? requestCoordinator.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: iI丨LLL1 */
    public boolean mo4313iILLL1() {
        boolean z;
        synchronized (this.f24967ILil) {
            z = this.f24968Ilil == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // p184li11.ILil
    public boolean isRunning() {
        boolean z;
        synchronized (this.f24967ILil) {
            z = this.f24968Ilil == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: l丨Li1LL */
    public boolean mo4315lLi1LL() {
        boolean z;
        synchronized (this.f24967ILil) {
            z = this.f24968Ilil == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // p184li11.ILil
    public void pause() {
        synchronized (this.f24967ILil) {
            try {
                if (!this.f4616lLi1LL.isComplete()) {
                    this.f4616lLi1LL = RequestCoordinator.RequestState.PAUSED;
                    this.f4614IL.pause();
                }
                if (!this.f24968Ilil.isComplete()) {
                    this.f24968Ilil = RequestCoordinator.RequestState.PAUSED;
                    this.f24965I1I.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p184li11.ILil
    /* JADX INFO: renamed from: 丨il */
    public void mo4316il() {
        synchronized (this.f24967ILil) {
            try {
                this.f4615iILLL1 = true;
                try {
                    if (this.f24968Ilil != RequestCoordinator.RequestState.SUCCESS) {
                        RequestCoordinator.RequestState requestState = this.f4616lLi1LL;
                        RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState != requestState2) {
                            this.f4616lLi1LL = requestState2;
                            this.f4614IL.mo4316il();
                        }
                    }
                    if (this.f4615iILLL1) {
                        RequestCoordinator.RequestState requestState3 = this.f24968Ilil;
                        RequestCoordinator.RequestState requestState4 = RequestCoordinator.RequestState.RUNNING;
                        if (requestState3 != requestState4) {
                            this.f24968Ilil = requestState4;
                            this.f24965I1I.mo4316il();
                        }
                    }
                    this.f4615iILLL1 = false;
                } catch (Throwable th) {
                    this.f4615iILLL1 = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ILil(Object obj, RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f24968Ilil = requestState;
        this.f4616lLi1LL = requestState;
        this.f24967ILil = obj;
        this.f24966IL1Iii = requestCoordinator;
    }
}
