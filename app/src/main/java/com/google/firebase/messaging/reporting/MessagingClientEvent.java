package com.google.firebase.messaging.reporting;

import ililL1L1.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class MessagingClientEvent {

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public static final MessagingClientEvent f27210LlLI1 = new IL1Iii().IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f27211I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final long f27212IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final long f27213ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f27214ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final long f7573ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final SDKPlatform f27215Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final MessageType f7574IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f7575IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final String f27216Lil;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Event f7576Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f7577L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f7578iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String f7579lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f7580lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String f7581il;

    public enum Event implements ILil {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        @Override // ililL1L1.ILil
        public int getNumber() {
            return this.number_;
        }

        Event(int i) {
            this.number_ = i;
        }
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f27218IL1Iii = 0;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f27220ILil = "";

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public String f27217I1I = "";

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public MessageType f7583IL = MessageType.UNKNOWN;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public SDKPlatform f27221Ilil = SDKPlatform.UNKNOWN_OS;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public String f7589lLi1LL = "";

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public String f7587iILLL1 = "";

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public int f7584IiL = 0;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f7586L11I = 0;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public String f7590il = "";

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public long f27219ILL = 0;

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public Event f7585Ll1 = Event.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public String f7588lIiI = "";

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public long f7582ILl = 0;

        /* JADX INFO: renamed from: Lil, reason: collision with root package name */
        public String f27222Lil = "";

        public IL1Iii I1I(String str) {
            this.f7587iILLL1 = str;
            return this;
        }

        public MessagingClientEvent IL1Iii() {
            return new MessagingClientEvent(this.f27218IL1Iii, this.f27220ILil, this.f27217I1I, this.f7583IL, this.f27221Ilil, this.f7589lLi1LL, this.f7587iILLL1, this.f7584IiL, this.f7586L11I, this.f7590il, this.f27219ILL, this.f7585Ll1, this.f7588lIiI, this.f7582ILl, this.f27222Lil);
        }

        public IL1Iii ILL(long j) {
            this.f27218IL1Iii = j;
            return this;
        }

        public IL1Iii ILil(String str) {
            this.f7588lIiI = str;
            return this;
        }

        /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
        public IL1Iii m6834ILl(int i) {
            this.f7586L11I = i;
            return this;
        }

        public IL1Iii Ilil(Event event) {
            this.f7585Ll1 = event;
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m6835IL(String str) {
            this.f27222Lil = str;
            return this;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public IL1Iii m6836IiL(MessageType messageType) {
            this.f7583IL = messageType;
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public IL1Iii m6837Ll1(SDKPlatform sDKPlatform) {
            this.f27221Ilil = sDKPlatform;
            return this;
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL1Iii m6838L11I(String str) {
            this.f7589lLi1LL = str;
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public IL1Iii m6839iILLL1(String str) {
            this.f27220ILil = str;
            return this;
        }

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        public IL1Iii m6840lIiI(String str) {
            this.f7590il = str;
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public IL1Iii m6841lLi1LL(String str) {
            this.f27217I1I = str;
            return this;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m6842il(int i) {
            this.f7584IiL = i;
            return this;
        }
    }

    public enum MessageType implements ILil {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        @Override // ililL1L1.ILil
        public int getNumber() {
            return this.number_;
        }

        MessageType(int i) {
            this.number_ = i;
        }
    }

    public enum SDKPlatform implements ILil {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        @Override // ililL1L1.ILil
        public int getNumber() {
            return this.number_;
        }

        SDKPlatform(int i) {
            this.number_ = i;
        }
    }

    public MessagingClientEvent(long j, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i, int i2, String str5, long j2, Event event, String str6, long j3, String str7) {
        this.f27212IL1Iii = j;
        this.f27214ILil = str;
        this.f27211I1I = str2;
        this.f7574IL = messageType;
        this.f27215Ilil = sDKPlatform;
        this.f7580lLi1LL = str3;
        this.f7578iILLL1 = str4;
        this.f7575IiL = i;
        this.f7577L11I = i2;
        this.f7581il = str5;
        this.f27213ILL = j2;
        this.f7576Ll1 = event;
        this.f7579lIiI = str6;
        this.f7573ILl = j3;
        this.f27216Lil = str7;
    }

    public static IL1Iii LlLI1() {
        return new IL1Iii();
    }

    public long I1I() {
        return this.f7573ILl;
    }

    public String IL1Iii() {
        return this.f7579lIiI;
    }

    public int ILL() {
        return this.f7575IiL;
    }

    public long ILil() {
        return this.f27213ILL;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public String m6825ILl() {
        return this.f7581il;
    }

    public String Ilil() {
        return this.f27216Lil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m6826IL() {
        return this.f7578iILLL1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m6827IiL() {
        return this.f27214ILil;
    }

    public int Lil() {
        return this.f7577L11I;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public long m6828Ll1() {
        return this.f27212IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public MessageType m6829L11I() {
        return this.f7574IL;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public String m6830iILLL1() {
        return this.f27211I1I;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public SDKPlatform m6831lIiI() {
        return this.f27215Ilil;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Event m6832lLi1LL() {
        return this.f7576Ll1;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public String m6833il() {
        return this.f7580lLi1LL;
    }
}
