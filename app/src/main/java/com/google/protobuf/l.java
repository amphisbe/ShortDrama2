package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class l implements IL1 {
    private static final IillIi EMPTY_FACTORY = new IL1Iii();
    private final IillIi messageInfoFactory;

    /* JADX INFO: renamed from: com.google.protobuf.l丨$I1I */
    public static class I1I implements IillIi {
        private IillIi[] factories;

        @Override // com.google.protobuf.IillIi
        public boolean isSupported(Class<?> cls) {
            for (IillIi iillIi : this.factories) {
                if (iillIi.isSupported(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.IillIi
        public li messageInfoFor(Class<?> cls) {
            for (IillIi iillIi : this.factories) {
                if (iillIi.isSupported(cls)) {
                    return iillIi.messageInfoFor(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        public I1I(IillIi... iillIiArr) {
            this.factories = iillIiArr;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.l丨$IL1Iii */
    public class IL1Iii implements IillIi {
        @Override // com.google.protobuf.IillIi
        public boolean isSupported(Class<?> cls) {
            return false;
        }

        @Override // com.google.protobuf.IillIi
        public li messageInfoFor(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }
    }

    public l() {
        this(getDefaultMessageInfoFactory());
    }

    /* JADX INFO: renamed from: com.google.protobuf.l丨$ILil */
    public static /* synthetic */ class ILil {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$ProtoSyntax;

        static {
            int[] iArr = new int[ProtoSyntax.values().length];
            $SwitchMap$com$google$protobuf$ProtoSyntax = iArr;
            try {
                iArr[ProtoSyntax.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private l(IillIi iillIi) {
        this.messageInfoFactory = (IillIi) l1Lll.checkNotNull(iillIi, "messageInfoFactory");
    }

    private static boolean allowExtensions(li liVar) {
        return ILil.$SwitchMap$com$google$protobuf$ProtoSyntax[liVar.getSyntax().ordinal()] != 1;
    }

    private static IillIi getDefaultMessageInfoFactory() {
        return new I1I(iiIIi11.getInstance(), getDescriptorMessageInfoFactory());
    }

    private static IillIi getDescriptorMessageInfoFactory() {
        try {
            return (IillIi) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return EMPTY_FACTORY;
        }
    }

    private static <T> LllI11 newSchema(Class<T> cls, li liVar) {
        return GeneratedMessageLite.class.isAssignableFrom(cls) ? allowExtensions(liVar) ? lLIL1.newSchema(cls, liVar, IIi1II.lite(), C1.lite(), Ll1.unknownFieldSetLiteSchema(), iIilII1.lite(), lI1I1.lite()) : lLIL1.newSchema(cls, liVar, IIi1II.lite(), C1.lite(), Ll1.unknownFieldSetLiteSchema(), null, lI1I1.lite()) : allowExtensions(liVar) ? lLIL1.newSchema(cls, liVar, IIi1II.full(), C1.full(), Ll1.unknownFieldSetFullSchema(), iIilII1.full(), lI1I1.full()) : lLIL1.newSchema(cls, liVar, IIi1II.full(), C1.full(), Ll1.unknownFieldSetFullSchema(), null, lI1I1.full());
    }

    @Override // com.google.protobuf.IL1
    public <T> LllI11 createSchema(Class<T> cls) {
        Ll1.requireGeneratedMessage(cls);
        li liVarMessageInfoFor = this.messageInfoFactory.messageInfoFor(cls);
        if (liVarMessageInfoFor.isMessageSetWireFormat()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                return iI1L1Ll.newSchema(Ll1.unknownFieldSetLiteSchema(), iIilII1.lite(), liVarMessageInfoFor.getDefaultInstance());
            }
            return iI1L1Ll.newSchema(Ll1.unknownFieldSetFullSchema(), iIilII1.full(), liVarMessageInfoFor.getDefaultInstance());
        }
        return newSchema(cls, liVarMessageInfoFor);
    }
}
