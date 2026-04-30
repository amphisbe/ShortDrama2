package com.bumptech.glide.request;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        public boolean isComplete() {
            return this.isComplete;
        }

        RequestState(boolean z) {
            this.isComplete = z;
        }
    }

    void I1I(p184li11.ILil iLil);

    boolean IL1Iii();

    boolean ILil(p184li11.ILil iLil);

    /* JADX INFO: renamed from: I丨L */
    boolean mo4309IL(p184li11.ILil iLil);

    /* JADX INFO: renamed from: I丨iL */
    boolean mo4310IiL(p184li11.ILil iLil);

    /* JADX INFO: renamed from: L丨1丨1丨I */
    void mo4312L11I(p184li11.ILil iLil);

    RequestCoordinator getRoot();
}
