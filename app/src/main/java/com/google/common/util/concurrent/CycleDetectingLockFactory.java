package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.LLIIllII;
import com.google.common.collect.LLlIiil;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class CycleDetectingLockFactory {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ConcurrentMap f26705IL1Iii = new LLlIiil().m6066Ll1().m6067L11I();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final I11li1 f26706ILil = new I11li1(CycleDetectingLockFactory.class);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ThreadLocal f26704I1I = new IL1Iii();

    public static class I1I {
    }

    public class IL1Iii extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public ArrayList initialValue() {
            return LLIIllII.m6058Ll1(3);
        }
    }

    public static class ILil extends IllegalStateException {
        static final StackTraceElement[] EMPTY_STACK_TRACE = new StackTraceElement[0];
        static final ImmutableSet<String> EXCLUDED_CLASS_NAMES = ImmutableSet.of(CycleDetectingLockFactory.class.getName(), ILil.class.getName(), I1I.class.getName());

        public ILil(I1I i1i, I1I i1i2) {
            throw null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class Policies {
        public static final Policies THROW = new IL1Iii("THROW", 0);
        public static final Policies WARN = new ILil("WARN", 1);
        public static final Policies DISABLED = new I1I("DISABLED", 2);
        private static final /* synthetic */ Policies[] $VALUES = $values();

        public enum I1I extends Policies {
            public I1I(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
            }
        }

        public enum IL1Iii extends Policies {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                throw potentialDeadlockException;
            }
        }

        private static /* synthetic */ Policies[] $values() {
            return new Policies[]{THROW, WARN, DISABLED};
        }

        private Policies(String str, int i) {
        }

        public abstract /* synthetic */ void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException);

        public enum ILil extends Policies {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(PotentialDeadlockException potentialDeadlockException) {
                CycleDetectingLockFactory.f26706ILil.IL1Iii().log(Level.SEVERE, "Detected potential deadlock", (Throwable) potentialDeadlockException);
            }
        }

        public /* synthetic */ Policies(String str, int i, IL1Iii iL1Iii) {
            this(str, i);
        }

        public static Policies valueOf(String str) {
            return (Policies) Enum.valueOf(Policies.class, str);
        }

        public static Policies[] values() {
            return (Policies[]) $VALUES.clone();
        }
    }

    public static final class PotentialDeadlockException extends ILil {
        private final ILil conflictingStackTrace;

        public /* synthetic */ PotentialDeadlockException(I1I i1i, I1I i1i2, ILil iLil, IL1Iii iL1Iii) {
            this(i1i, i1i2, iLil);
        }

        private PotentialDeadlockException(I1I i1i, I1I i1i2, ILil iLil) {
            super(i1i, i1i2);
            this.conflictingStackTrace = iLil;
            initCause(iLil);
        }

        public ILil getConflictingStackTrace() {
            return this.conflictingStackTrace;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb = new StringBuilder(message);
            for (Throwable cause = this.conflictingStackTrace; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }
    }
}
