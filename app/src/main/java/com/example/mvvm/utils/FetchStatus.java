package com.example.mvvm.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/example/mvvm/utils/FetchStatus;", "", "<init>", "()V", "Fetching", "Fetched", "NotFetched", "Lcom/example/mvvm/utils/FetchStatus$Fetched;", "Lcom/example/mvvm/utils/FetchStatus$Fetching;", "Lcom/example/mvvm/utils/FetchStatus$NotFetched;", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class FetchStatus {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/mvvm/utils/FetchStatus$Fetched;", "Lcom/example/mvvm/utils/FetchStatus;", "<init>", "()V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Fetched extends FetchStatus {

        @NotNull
        public static final Fetched INSTANCE = new Fetched();

        private Fetched() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/mvvm/utils/FetchStatus$Fetching;", "Lcom/example/mvvm/utils/FetchStatus;", "<init>", "()V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Fetching extends FetchStatus {

        @NotNull
        public static final Fetching INSTANCE = new Fetching();

        private Fetching() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/example/mvvm/utils/FetchStatus$NotFetched;", "Lcom/example/mvvm/utils/FetchStatus;", "<init>", "()V", "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotFetched extends FetchStatus {

        @NotNull
        public static final NotFetched INSTANCE = new NotFetched();

        private NotFetched() {
            super(null);
        }
    }

    public /* synthetic */ FetchStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FetchStatus() {
    }
}
