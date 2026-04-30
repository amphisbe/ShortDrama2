package iiLl;

import com.google.firebase.messaging.reporting.MessagingClientEvent;
import liIi.AbstractC3665ill;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL1Iii f30179ILil = new C1055IL1Iii().IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final MessagingClientEvent f30180IL1Iii;

    /* JADX INFO: renamed from: iiLl.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C1055IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public MessagingClientEvent f30181IL1Iii = null;

        public IL1Iii IL1Iii() {
            return new IL1Iii(this.f30181IL1Iii);
        }

        public C1055IL1Iii ILil(MessagingClientEvent messagingClientEvent) {
            this.f30181IL1Iii = messagingClientEvent;
            return this;
        }
    }

    public static C1055IL1Iii ILil() {
        return new C1055IL1Iii();
    }

    public MessagingClientEvent IL1Iii() {
        return this.f30180IL1Iii;
    }

    public IL1Iii(MessagingClientEvent messagingClientEvent) {
        this.f30180IL1Iii = messagingClientEvent;
    }

    public byte[] I1I() {
        return AbstractC3665ill.IL1Iii(this);
    }
}
