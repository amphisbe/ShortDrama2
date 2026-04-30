package com.google.android.datatransport.runtime.firebase.transport;

import ililL1L1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final LogEventDropped f25270I1I = new IL1Iii().IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f25271IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Reason f25272ILil;

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f25273IL1Iii = 0;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public Reason f25274ILil = Reason.REASON_UNKNOWN;

        public IL1Iii I1I(Reason reason) {
            this.f25274ILil = reason;
            return this;
        }

        public LogEventDropped IL1Iii() {
            return new LogEventDropped(this.f25273IL1Iii, this.f25274ILil);
        }

        public IL1Iii ILil(long j) {
            this.f25273IL1Iii = j;
            return this;
        }
    }

    public enum Reason implements ILil {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        @Override // ililL1L1.ILil
        public int getNumber() {
            return this.number_;
        }

        Reason(int i) {
            this.number_ = i;
        }
    }

    public static IL1Iii I1I() {
        return new IL1Iii();
    }

    public long IL1Iii() {
        return this.f25271IL1Iii;
    }

    public Reason ILil() {
        return this.f25272ILil;
    }

    public LogEventDropped(long j, Reason reason) {
        this.f25271IL1Iii = j;
        this.f25272ILil = reason;
    }
}
