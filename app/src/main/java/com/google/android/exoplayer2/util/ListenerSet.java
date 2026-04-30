package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.util.FlagSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class ListenerSet<T> {
    private static final int MSG_ITERATION_FINISHED = 0;
    private final Clock clock;
    private final ArrayDeque<Runnable> flushingEvents;
    private final HandlerWrapper handler;
    private final IterationFinishedEvent<T> iterationFinishedEvent;
    private final CopyOnWriteArraySet<IL1Iii> listeners;
    private final ArrayDeque<Runnable> queuedEvents;
    private boolean released;

    public interface Event<T> {
        void invoke(T t);
    }

    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f26308I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f26309IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public FlagSet.Builder f26310ILil = new FlagSet.Builder();

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f6167IL;

        /* JADX WARN: Multi-variable type inference failed */
        public void I1I(IterationFinishedEvent iterationFinishedEvent) {
            this.f6167IL = true;
            if (this.f26308I1I) {
                iterationFinishedEvent.invoke(this.f26309IL1Iii, this.f26310ILil.build());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void IL1Iii(int i, Event event) {
            if (this.f6167IL) {
                return;
            }
            if (i != -1) {
                this.f26310ILil.add(i);
            }
            this.f26308I1I = true;
            event.invoke(this.f26309IL1Iii);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void ILil(IterationFinishedEvent iterationFinishedEvent) {
            if (this.f6167IL || !this.f26308I1I) {
                return;
            }
            FlagSet flagSetBuild = this.f26310ILil.build();
            this.f26310ILil = new FlagSet.Builder();
            this.f26308I1I = false;
            iterationFinishedEvent.invoke(this.f26309IL1Iii, flagSetBuild);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || IL1Iii.class != obj.getClass()) {
                return false;
            }
            return this.f26309IL1Iii.equals(((IL1Iii) obj).f26309IL1Iii);
        }

        public int hashCode() {
            return this.f26309IL1Iii.hashCode();
        }

        public IL1Iii(Object obj) {
            this.f26309IL1Iii = obj;
        }
    }

    public interface IterationFinishedEvent<T> {
        void invoke(T t, FlagSet flagSet);
    }

    public ListenerSet(Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent);
    }

    private ListenerSet(CopyOnWriteArraySet<IL1Iii> copyOnWriteArraySet, Looper looper, Clock clock, IterationFinishedEvent<T> iterationFinishedEvent) {
        this.clock = clock;
        this.listeners = copyOnWriteArraySet;
        this.iterationFinishedEvent = iterationFinishedEvent;
        this.flushingEvents = new ArrayDeque<>();
        this.queuedEvents = new ArrayDeque<>();
        this.handler = clock.createHandler(looper, new Handler.Callback() { // from class: com.google.android.exoplayer2.util.ILil
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f6166ill.handleMessage(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleMessage(Message message) {
        Iterator<IL1Iii> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().ILil(this.iterationFinishedEvent);
            if (this.handler.hasMessages(0)) {
                return true;
            }
        }
        return true;
    }

    public void add(T t) {
        if (this.released) {
            return;
        }
        Assertions.checkNotNull(t);
        this.listeners.add(new IL1Iii(t));
    }

    @CheckResult
    public ListenerSet<T> copy(Looper looper, IterationFinishedEvent<T> iterationFinishedEvent) {
        return new ListenerSet<>(this.listeners, looper, this.clock, iterationFinishedEvent);
    }

    public void flushEvents() {
        if (this.queuedEvents.isEmpty()) {
            return;
        }
        if (!this.handler.hasMessages(0)) {
            HandlerWrapper handlerWrapper = this.handler;
            handlerWrapper.sendMessageAtFrontOfQueue(handlerWrapper.obtainMessage(0));
        }
        boolean zIsEmpty = this.flushingEvents.isEmpty();
        this.flushingEvents.addAll(this.queuedEvents);
        this.queuedEvents.clear();
        if (zIsEmpty) {
            while (!this.flushingEvents.isEmpty()) {
                this.flushingEvents.peekFirst().run();
                this.flushingEvents.removeFirst();
            }
        }
    }

    public void queueEvent(final int i, final Event<T> event) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.listeners);
        this.queuedEvents.add(new Runnable() { // from class: com.google.android.exoplayer2.util.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.IL1Iii(copyOnWriteArraySet, i, event);
            }
        });
    }

    public void release() {
        Iterator<IL1Iii> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().I1I(this.iterationFinishedEvent);
        }
        this.listeners.clear();
        this.released = true;
    }

    public void remove(T t) {
        for (IL1Iii iL1Iii : this.listeners) {
            if (iL1Iii.f26309IL1Iii.equals(t)) {
                iL1Iii.I1I(this.iterationFinishedEvent);
                this.listeners.remove(iL1Iii);
            }
        }
    }

    public int size() {
        return this.listeners.size();
    }

    public static /* synthetic */ void IL1Iii(CopyOnWriteArraySet copyOnWriteArraySet, int i, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((IL1Iii) it.next()).IL1Iii(i, event);
        }
    }

    public void sendEvent(int i, Event<T> event) {
        queueEvent(i, event);
        flushEvents();
    }
}
