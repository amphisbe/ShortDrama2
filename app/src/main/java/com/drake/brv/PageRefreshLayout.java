package com.drake.brv;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.recyclerview.widget.RecyclerView;
import com.drake.brv.listener.OnBindViewHolderListener;
import com.drake.brv.listener.OnMultiStateListener;
import com.drake.brv.utils.RecyclerUtilsKt;
import com.drake.statelayout.StateChangedHandler;
import com.drake.statelayout.StateConfig;
import com.drake.statelayout.StateLayout;
import com.drake.statelayout.Status;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001I1ILII1.L11I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000  \u00012\u00020\u00012\u00020\u0002:\u0002 \u0001B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ\u0019\u0010\u0014\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015JV\u0010 \u001a\u00020\n2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0019\b\u0002\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\u0002\b\u001e¢\u0006\u0004\b \u0010!J.\u0010%\u001a\u00020\u00002\u001f\u0010$\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b\u001e¢\u0006\u0004\b%\u0010&J.\u0010'\u001a\u00020\u00002\u001f\u0010$\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b\u001e¢\u0006\u0004\b'\u0010&J.\u0010(\u001a\u00020\u00002\u001f\u0010$\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b\u001e¢\u0006\u0004\b(\u0010&J.\u0010)\u001a\u00020\u00002\u001f\u0010$\u001a\u001b\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\n0\"¢\u0006\u0002\b\u001e¢\u0006\u0004\b)\u0010&J&\u0010*\u001a\u00020\u00002\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001e¢\u0006\u0004\b*\u0010+J&\u0010,\u001a\u00020\u00002\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0002\b\u001e¢\u0006\u0004\b,\u0010+J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J!\u00102\u001a\u00020\n2\b\b\u0002\u00101\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001b¢\u0006\u0004\b2\u00103J)\u00108\u001a\u0002072\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u00020\u001b2\b\u00106\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002072\u0006\u00106\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010;J'\u0010<\u001a\u0002072\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001bH\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u001b¢\u0006\u0004\b>\u0010?J\u001b\u0010B\u001a\u00020\u00002\f\b\u0001\u0010A\u001a\u00020@\"\u000204¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bD\u0010\u0015J#\u0010F\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010E\u001a\u00020\u001b¢\u0006\u0004\bF\u0010GJ#\u0010H\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u001b¢\u0006\u0004\bH\u0010GJ#\u0010I\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020\u001b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u0002072\u0006\u0010K\u001a\u00020\u001bH\u0016¢\u0006\u0004\bL\u0010;J\u0017\u0010M\u001a\u0002072\u0006\u0010K\u001a\u00020\u001bH\u0016¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u00020\nH\u0014¢\u0006\u0004\bN\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010O\u001a\u000207H\u0016¢\u0006\u0004\b,\u0010PJ\u0017\u0010*\u001a\u00020\n2\u0006\u0010O\u001a\u000207H\u0016¢\u0006\u0004\b*\u0010PR\"\u0010Q\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010^\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010R\u001a\u0004\b_\u0010T\"\u0004\b`\u0010VR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010R\u001a\u0004\bi\u0010T\"\u0004\bj\u0010VR*\u0010l\u001a\u00020\u001b2\u0006\u0010k\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010?\"\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0018\u0010x\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010mR\u0016\u0010{\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010mR\u0016\u0010>\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010mR\u0016\u0010|\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010mR\u0016\u0010}\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010mR)\u0010*\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d¢\u0006\u0002\b\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010~R)\u0010,\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n\u0018\u00010\u001d¢\u0006\u0002\b\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010~R%\u0010\u0082\u0001\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010R\u001a\u0005\b\u0080\u0001\u0010T\"\u0005\b\u0081\u0001\u0010VR&\u0010\u0083\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010m\u001a\u0005\b\u0084\u0001\u0010?\"\u0005\b\u0085\u0001\u0010pR.\u0010\u0086\u0001\u001a\u00020\u001b2\u0006\u0010k\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010m\u001a\u0005\b\u0087\u0001\u0010?\"\u0005\b\u0088\u0001\u0010pR.\u0010\u0089\u0001\u001a\u0002042\u0006\u0010k\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010R\u001a\u0005\b\u008a\u0001\u0010T\"\u0005\b\u008b\u0001\u0010VR.\u0010\u008c\u0001\u001a\u0002042\u0006\u0010k\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u008c\u0001\u0010R\u001a\u0005\b\u008d\u0001\u0010T\"\u0005\b\u008e\u0001\u0010VR.\u0010\u008f\u0001\u001a\u0002042\u0006\u0010k\u001a\u0002048\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010R\u001a\u0005\b\u0090\u0001\u0010T\"\u0005\b\u0091\u0001\u0010VR&\u0010\u0095\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0092\u0001\u0010m\u001a\u0005\b\u0093\u0001\u0010?\"\u0005\b\u0094\u0001\u0010pR&\u0010\u0099\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0096\u0001\u0010m\u001a\u0005\b\u0097\u0001\u0010?\"\u0005\b\u0098\u0001\u0010pR+\u0010\u009f\u0001\u001a\u00030\u009a\u00012\u0007\u0010k\u001a\u00030\u009a\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/drake/brv/PageRefreshLayout;", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "LI1IL丨II1/L丨1丨1丨I;", "Landroid/content/Context;", AdminPermission.CONTEXT, "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "reverseContentView", "()V", "initializeState", "onAttachedToWindow", "initialize$brv_release", "initialize", "refresh", "", ViewHierarchyConstants.TAG_KEY, "refreshing", "(Ljava/lang/Object;)V", "", "data", "Lcom/drake/brv/BindingAdapter;", "adapter", "Lkotlin/Function0;", "", "isEmpty", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "hasMore", "addData", "(Ljava/util/List;Lcom/drake/brv/BindingAdapter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "Landroid/view/View;", "block", "onError", "(Lkotlin/jvm/functions/Function2;)Lcom/drake/brv/PageRefreshLayout;", "onEmpty", "onLoading", "onContent", "onRefresh", "(Lkotlin/jvm/functions/Function1;)Lcom/drake/brv/PageRefreshLayout;", "onLoadMore", "Lcom/drake/brv/listener/OnMultiStateListener;", "onMultiStateListener", "setOnMultiStateListener", "(Lcom/drake/brv/listener/OnMultiStateListener;)Lcom/drake/brv/PageRefreshLayout;", "success", "finish", "(ZZ)V", "", "delayed", "noMoreData", "Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "finishRefresh", "(IZLjava/lang/Boolean;)Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "setNoMoreData", "(Z)Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "finishLoadMore", "(IZZ)Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "trigger", "()Z", "", "ids", "setRetryIds", "([I)Lcom/drake/brv/PageRefreshLayout;", "showEmpty", "force", "showError", "(Ljava/lang/Object;Z)V", "showLoading", "showContent", "(ZLjava/lang/Object;)V", TJAdUnitConstants.String.ENABLED, "setEnableLoadMore", "setEnableRefresh", "onFinishInflate", "refreshLayout", "(Lcom/scwang/smart/refresh/layout/api/RefreshLayout;)V", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "I", "getIndex", "()I", "setIndex", "(I)V", "Lcom/drake/statelayout/StateLayout;", "stateLayout", "Lcom/drake/statelayout/StateLayout;", "getStateLayout", "()Lcom/drake/statelayout/StateLayout;", "setStateLayout", "(Lcom/drake/statelayout/StateLayout;)V", "stateLayoutId", "getStateLayoutId", "setStateLayoutId", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerViewId", "getRecyclerViewId", "setRecyclerViewId", "value", "upFetchEnabled", "Z", "getUpFetchEnabled", "setUpFetchEnabled", "(Z)V", "Lcom/drake/brv/listener/OnBindViewHolderListener;", "onBindViewHolderListener", "Lcom/drake/brv/listener/OnBindViewHolderListener;", "getOnBindViewHolderListener", "()Lcom/drake/brv/listener/OnBindViewHolderListener;", "setOnBindViewHolderListener", "(Lcom/drake/brv/listener/OnBindViewHolderListener;)V", "refreshContent", "Landroid/view/View;", "stateChanged", "finishInflate", "realEnableLoadMore", "realEnableRefresh", "Lkotlin/jvm/functions/Function1;", "preloadIndex$1", "getPreloadIndex", "setPreloadIndex", "preloadIndex", "loaded", "getLoaded", "setLoaded", "stateEnabled", "getStateEnabled", "setStateEnabled", "emptyLayout", "getEmptyLayout", "setEmptyLayout", "errorLayout", "getErrorLayout", "setErrorLayout", "loadingLayout", "getLoadingLayout", "setLoadingLayout", "refreshEnableWhenEmpty$1", "getRefreshEnableWhenEmpty", "setRefreshEnableWhenEmpty", "refreshEnableWhenEmpty", "refreshEnableWhenError$1", "getRefreshEnableWhenError", "setRefreshEnableWhenError", "refreshEnableWhenError", "Lcom/drake/statelayout/StateChangedHandler;", "getStateChangedHandler", "()Lcom/drake/statelayout/StateChangedHandler;", "setStateChangedHandler", "(Lcom/drake/statelayout/StateChangedHandler;)V", "stateChangedHandler", "Companion", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class PageRefreshLayout extends SmartRefreshLayout implements L11I {
    private int emptyLayout;
    private int errorLayout;
    private boolean finishInflate;
    private int index;
    private boolean loaded;
    private int loadingLayout;

    @NotNull
    private OnBindViewHolderListener onBindViewHolderListener;

    @Nullable
    private Function1<? super PageRefreshLayout, Unit> onLoadMore;

    @Nullable
    private Function1<? super PageRefreshLayout, Unit> onRefresh;

    /* JADX INFO: renamed from: preloadIndex$1, reason: from kotlin metadata */
    private int preloadIndex;
    private boolean realEnableLoadMore;
    private boolean realEnableRefresh;
    private int recyclerViewId;

    @Nullable
    private View refreshContent;

    /* JADX INFO: renamed from: refreshEnableWhenEmpty$1, reason: from kotlin metadata */
    private boolean refreshEnableWhenEmpty;

    /* JADX INFO: renamed from: refreshEnableWhenError$1, reason: from kotlin metadata */
    private boolean refreshEnableWhenError;

    @Nullable
    private RecyclerView rv;
    private boolean stateChanged;
    private boolean stateEnabled;

    @Nullable
    private StateLayout stateLayout;
    private int stateLayoutId;
    private boolean trigger;
    private boolean upFetchEnabled;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int startIndex = 1;
    private static int preloadIndex = 3;
    private static boolean refreshEnableWhenEmpty = true;
    private static boolean refreshEnableWhenError = true;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/drake/brv/PageRefreshLayout$Companion;", "", "()V", "preloadIndex", "", "getPreloadIndex", "()I", "setPreloadIndex", "(I)V", "refreshEnableWhenEmpty", "", "getRefreshEnableWhenEmpty", "()Z", "setRefreshEnableWhenEmpty", "(Z)V", "refreshEnableWhenError", "getRefreshEnableWhenError", "setRefreshEnableWhenError", "startIndex", "getStartIndex", "setStartIndex", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getPreloadIndex() {
            return PageRefreshLayout.preloadIndex;
        }

        public final boolean getRefreshEnableWhenEmpty() {
            return PageRefreshLayout.refreshEnableWhenEmpty;
        }

        public final boolean getRefreshEnableWhenError() {
            return PageRefreshLayout.refreshEnableWhenError;
        }

        public final int getStartIndex() {
            return PageRefreshLayout.startIndex;
        }

        public final void setPreloadIndex(int i) {
            PageRefreshLayout.preloadIndex = i;
        }

        public final void setRefreshEnableWhenEmpty(boolean z) {
            PageRefreshLayout.refreshEnableWhenEmpty = z;
        }

        public final void setRefreshEnableWhenError(boolean z) {
            PageRefreshLayout.refreshEnableWhenError = z;
        }

        public final void setStartIndex(int i) {
            PageRefreshLayout.startIndex = i;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageRefreshLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final PageRefreshLayout onLoadMore(@NotNull Function1<? super PageRefreshLayout, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onLoadMore = block;
        return this;
    }

    @NotNull
    public final PageRefreshLayout onRefresh(@NotNull Function1<? super PageRefreshLayout, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onRefresh = block;
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageRefreshLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.index = startIndex;
        this.stateLayoutId = -1;
        this.recyclerViewId = -1;
        this.onBindViewHolderListener = new PageRefreshLayout$onBindViewHolderListener$1(this);
        this.preloadIndex = preloadIndex;
        this.stateEnabled = true;
        this.emptyLayout = -1;
        this.errorLayout = -1;
        this.loadingLayout = -1;
        this.refreshEnableWhenEmpty = refreshEnableWhenEmpty;
        this.refreshEnableWhenError = refreshEnableWhenError;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PageRefreshLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…leable.PageRefreshLayout)");
        try {
            setUpFetchEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PageRefreshLayout_page_upFetchEnabled, this.upFetchEnabled));
            setStateEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PageRefreshLayout_stateEnabled, this.stateEnabled));
            this.stateLayoutId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PageRefreshLayout_page_state, this.stateLayoutId);
            this.recyclerViewId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PageRefreshLayout_page_rv, this.recyclerViewId);
            this.mEnableLoadMoreWhenContentNotFull = false;
            this.mEnableLoadMoreWhenContentNotFull = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, false);
            setEmptyLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.PageRefreshLayout_empty_layout, this.emptyLayout));
            setErrorLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.PageRefreshLayout_error_layout, this.errorLayout));
            setLoadingLayout(typedArrayObtainStyledAttributes.getResourceId(R$styleable.PageRefreshLayout_loading_layout, this.loadingLayout));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addData$default(PageRefreshLayout pageRefreshLayout, final List list, BindingAdapter bindingAdapter, Function0 function0, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addData");
        }
        if ((i & 2) != 0) {
            bindingAdapter = null;
        }
        if ((i & 4) != 0) {
            function0 = new Function0<Boolean>() { // from class: com.drake.brv.PageRefreshLayout.addData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    List<Object> list2 = list;
                    return Boolean.valueOf(list2 == null || list2.isEmpty());
                }
            };
        }
        if ((i & 8) != 0) {
            function1 = new Function1<BindingAdapter, Boolean>() { // from class: com.drake.brv.PageRefreshLayout.addData.2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull BindingAdapter bindingAdapter2) {
                    Intrinsics.checkNotNullParameter(bindingAdapter2, "$this$null");
                    return Boolean.TRUE;
                }
            };
        }
        pageRefreshLayout.addData(list, bindingAdapter, function0, function1);
    }

    public static /* synthetic */ void finish$default(PageRefreshLayout pageRefreshLayout, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finish");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        pageRefreshLayout.finish(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initialize$lambda-0, reason: not valid java name */
    public static final void m4339initialize$lambda0(View view, PageRefreshLayout this$0, View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
        if (adapter instanceof BindingAdapter) {
            ((BindingAdapter) adapter).getOnBindViewHolders().add(this$0.onBindViewHolderListener);
        }
    }

    public static /* synthetic */ void refreshing$default(PageRefreshLayout pageRefreshLayout, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshing");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        pageRefreshLayout.refreshing(obj);
    }

    private final void reverseContentView() {
        float f = this.upFetchEnabled ? -1.0f : 1.0f;
        getLayout().setScaleY(f);
        this.mRefreshContent.getView().setScaleY(f);
        RefreshFooter refreshFooter = getRefreshFooter();
        View view = refreshFooter == null ? null : refreshFooter.getView();
        if (view == null) {
            return;
        }
        view.setScaleY(f);
    }

    public static /* synthetic */ void showContent$default(PageRefreshLayout pageRefreshLayout, boolean z, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showContent");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        pageRefreshLayout.showContent(z, obj);
    }

    public static /* synthetic */ void showEmpty$default(PageRefreshLayout pageRefreshLayout, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showEmpty");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        pageRefreshLayout.showEmpty(obj);
    }

    public static /* synthetic */ void showError$default(PageRefreshLayout pageRefreshLayout, Object obj, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showError");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        pageRefreshLayout.showError(obj, z);
    }

    public static /* synthetic */ void showLoading$default(PageRefreshLayout pageRefreshLayout, Object obj, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        pageRefreshLayout.showLoading(obj, z);
    }

    public final void addData(@Nullable List<? extends Object> data, @Nullable BindingAdapter adapter, @NotNull Function0<Boolean> isEmpty, @NotNull Function1<? super BindingAdapter, Boolean> hasMore) {
        Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
        Intrinsics.checkNotNullParameter(hasMore, "hasMore");
        View view = this.refreshContent;
        RecyclerView recyclerView = this.rv;
        if (adapter == null) {
            if (recyclerView != null) {
                adapter = RecyclerUtilsKt.getBindingAdapter(recyclerView);
            } else {
                if (!(view instanceof RecyclerView)) {
                    throw new UnsupportedOperationException("Use parameter [adapter] on [addData] function or PageRefreshLayout direct wrap RecyclerView");
                }
                adapter = RecyclerUtilsKt.getBindingAdapter((RecyclerView) view);
            }
        }
        BindingAdapter bindingAdapter = adapter;
        boolean z = getState() == RefreshState.Refreshing || this.index == startIndex;
        if (z) {
            List<Object> models = bindingAdapter.getModels();
            if (models == null) {
                bindingAdapter.setModels(data);
            } else if (TypeIntrinsics.isMutableList(models)) {
                int size = models.size();
                models.clear();
                bindingAdapter.getCheckedPosition().clear();
                List<? extends Object> list = data;
                if (list == null || list.isEmpty()) {
                    bindingAdapter.notifyItemRangeRemoved(bindingAdapter.getHeaderCount(), size);
                } else {
                    BindingAdapter.addModels$default(bindingAdapter, data, false, 0, 6, null);
                }
            }
            if (isEmpty.invoke().booleanValue()) {
                showEmpty$default(this, null, 1, null);
                return;
            }
        } else {
            BindingAdapter.addModels$default(bindingAdapter, data, false, 0, 6, null);
        }
        boolean zBooleanValue = hasMore.invoke(bindingAdapter).booleanValue();
        this.index++;
        if (z) {
            showContent$default(this, zBooleanValue, null, 2, null);
        } else {
            finish(true, zBooleanValue);
        }
    }

    public final void finish(boolean success, boolean hasMore) {
        if (this.trigger) {
            this.stateChanged = true;
        }
        RefreshState state = getState();
        Intrinsics.checkNotNullExpressionValue(state, "state");
        if (success) {
            this.loaded = true;
        }
        StateLayout stateLayout = this.stateLayout;
        if (this.realEnableRefresh) {
            if (stateLayout == null) {
                super.setEnableRefresh(true);
            } else if ((stateLayout.getStatus() != Status.EMPTY || this.refreshEnableWhenEmpty) && (stateLayout.getStatus() != Status.ERROR || this.refreshEnableWhenError)) {
                super.setEnableRefresh(true);
            } else {
                super.setEnableRefresh(false);
            }
        }
        if (state == RefreshState.Refreshing) {
            if (hasMore) {
                finishRefresh(success);
            } else {
                finishRefreshWithNoMoreData();
            }
        } else if (hasMore) {
            finishLoadMore(success);
        } else {
            finishLoadMoreWithNoMoreData();
        }
        if (isRefreshing()) {
            notifyStateChanged(RefreshState.None);
        }
    }

    public final int getEmptyLayout() {
        return this.emptyLayout;
    }

    public final int getErrorLayout() {
        return this.errorLayout;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean getLoaded() {
        return this.loaded;
    }

    public final int getLoadingLayout() {
        return this.loadingLayout;
    }

    @NotNull
    public final OnBindViewHolderListener getOnBindViewHolderListener() {
        return this.onBindViewHolderListener;
    }

    public final int getPreloadIndex() {
        return this.preloadIndex;
    }

    public final int getRecyclerViewId() {
        return this.recyclerViewId;
    }

    public final boolean getRefreshEnableWhenEmpty() {
        return this.refreshEnableWhenEmpty;
    }

    public final boolean getRefreshEnableWhenError() {
        return this.refreshEnableWhenError;
    }

    @Nullable
    public final RecyclerView getRv() {
        return this.rv;
    }

    @NotNull
    public final StateChangedHandler getStateChangedHandler() {
        StateLayout stateLayout = this.stateLayout;
        Intrinsics.checkNotNull(stateLayout);
        return stateLayout.getStateChangedHandler();
    }

    public final boolean getStateEnabled() {
        return this.stateEnabled;
    }

    @Nullable
    public final StateLayout getStateLayout() {
        return this.stateLayout;
    }

    public final int getStateLayoutId() {
        return this.stateLayoutId;
    }

    public final boolean getUpFetchEnabled() {
        return this.upFetchEnabled;
    }

    public final void initialize$brv_release() {
        this.rv = (RecyclerView) findViewById(this.recyclerViewId);
        setOnRefreshLoadMoreListener(this);
        this.realEnableLoadMore = this.mEnableLoadMore;
        this.realEnableRefresh = this.mEnableRefresh;
        if (this.refreshContent == null) {
            int childCount = getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                int i2 = i + 1;
                View childAt = getChildAt(i);
                if (!(childAt instanceof RefreshComponent)) {
                    this.refreshContent = childAt;
                    break;
                }
                i = i2;
            }
            if (this.stateEnabled) {
                initializeState();
            }
            final View view = this.rv;
            if (view == null) {
                view = this.refreshContent;
            }
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.drake.brv.l丨Li1LL
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                        PageRefreshLayout.m4339initialize$lambda0(view, this, view2, i3, i4, i5, i6, i7, i8, i9, i10);
                    }
                });
            }
        }
    }

    @NotNull
    public final PageRefreshLayout onContent(@NotNull Function2<? super View, Object, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return this;
        }
        stateLayout.onContent(block);
        return this;
    }

    @NotNull
    public final PageRefreshLayout onEmpty(@NotNull Function2<? super View, Object, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return this;
        }
        stateLayout.onEmpty(block);
        return this;
    }

    @NotNull
    public final PageRefreshLayout onError(@NotNull Function2<? super View, Object, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return this;
        }
        stateLayout.onError(block);
        return this;
    }

    @Override // p001I1ILII1.lLi1LL
    public void onLoadMore(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Function1<? super PageRefreshLayout, Unit> function1 = this.onLoadMore;
        if (function1 != null) {
            if (function1 == null) {
                return;
            }
            function1.invoke(this);
        } else {
            Function1<? super PageRefreshLayout, Unit> function12 = this.onRefresh;
            if (function12 == null) {
                return;
            }
            function12.invoke(this);
        }
    }

    @NotNull
    public final PageRefreshLayout onLoading(@NotNull Function2<? super View, Object, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return this;
        }
        stateLayout.onLoading(block);
        return this;
    }

    @Override // p001I1ILII1.IiL
    public void onRefresh(@NotNull RefreshLayout refreshLayout) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        setNoMoreData(false);
        if (this.realEnableLoadMore) {
            super.setEnableLoadMore(false);
        }
        this.index = startIndex;
        Function1<? super PageRefreshLayout, Unit> function1 = this.onRefresh;
        if (function1 == null) {
            return;
        }
        function1.invoke(this);
    }

    public final void refreshing(@Nullable Object tag) {
        if (this.loaded) {
            refresh();
        } else {
            showLoading$default(this, tag, false, 2, null);
        }
    }

    public final void setEmptyLayout(int i) {
        this.emptyLayout = i;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setEmptyLayout(i);
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, com.scwang.smart.refresh.layout.api.RefreshLayout
    @NotNull
    public RefreshLayout setEnableLoadMore(boolean enabled) {
        this.realEnableLoadMore = enabled;
        RefreshLayout enableLoadMore = super.setEnableLoadMore(enabled);
        Intrinsics.checkNotNullExpressionValue(enableLoadMore, "super.setEnableLoadMore(enabled)");
        return enableLoadMore;
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, com.scwang.smart.refresh.layout.api.RefreshLayout
    @NotNull
    public RefreshLayout setEnableRefresh(boolean enabled) {
        this.realEnableRefresh = enabled;
        RefreshLayout enableRefresh = super.setEnableRefresh(enabled);
        Intrinsics.checkNotNullExpressionValue(enableRefresh, "super.setEnableRefresh(enabled)");
        return enableRefresh;
    }

    public final void setErrorLayout(int i) {
        this.errorLayout = i;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setErrorLayout(i);
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLoaded(boolean z) {
        this.loaded = z;
    }

    public final void setLoadingLayout(int i) {
        this.loadingLayout = i;
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return;
        }
        stateLayout.setLoadingLayout(i);
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, com.scwang.smart.refresh.layout.api.RefreshLayout
    @NotNull
    public RefreshLayout setNoMoreData(boolean noMoreData) {
        if (this.mRefreshFooter != null && this.mRefreshContent != null) {
            super.setNoMoreData(noMoreData);
        }
        return this;
    }

    public final void setOnBindViewHolderListener(@NotNull OnBindViewHolderListener onBindViewHolderListener) {
        Intrinsics.checkNotNullParameter(onBindViewHolderListener, "<set-?>");
        this.onBindViewHolderListener = onBindViewHolderListener;
    }

    @NotNull
    public final PageRefreshLayout setOnMultiStateListener(@NotNull OnMultiStateListener onMultiStateListener) {
        Intrinsics.checkNotNullParameter(onMultiStateListener, "onMultiStateListener");
        setOnMultiListener(onMultiStateListener);
        return this;
    }

    public final void setPreloadIndex(int i) {
        this.preloadIndex = i;
    }

    public final void setRecyclerViewId(int i) {
        this.recyclerViewId = i;
    }

    public final void setRefreshEnableWhenEmpty(boolean z) {
        this.refreshEnableWhenEmpty = z;
    }

    public final void setRefreshEnableWhenError(boolean z) {
        this.refreshEnableWhenError = z;
    }

    @NotNull
    public final PageRefreshLayout setRetryIds(@IdRes @NotNull int... ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        StateLayout stateLayout = this.stateLayout;
        if (stateLayout == null) {
            return this;
        }
        stateLayout.setRetryIds(Arrays.copyOf(ids, ids.length));
        return this;
    }

    public final void setRv(@Nullable RecyclerView recyclerView) {
        this.rv = recyclerView;
    }

    public final void setStateChangedHandler(@NotNull StateChangedHandler value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StateLayout stateLayout = this.stateLayout;
        Intrinsics.checkNotNull(stateLayout);
        stateLayout.setStateChangedHandler(value);
    }

    public final void setStateEnabled(boolean z) {
        StateLayout stateLayout;
        this.stateEnabled = z;
        if (this.finishInflate) {
            if (z && this.stateLayout == null) {
                initializeState();
            } else {
                if (z || (stateLayout = this.stateLayout) == null) {
                    return;
                }
                StateLayout.showContent$default(stateLayout, null, 1, null);
            }
        }
    }

    public final void setStateLayout(@Nullable StateLayout stateLayout) {
        this.stateLayout = stateLayout;
    }

    public final void setStateLayoutId(int i) {
        this.stateLayoutId = i;
    }

    public final void setUpFetchEnabled(boolean z) {
        if (z == this.upFetchEnabled) {
            return;
        }
        this.upFetchEnabled = z;
        if (z) {
            setEnableRefresh(false);
            setEnableNestedScroll(false);
            setEnableAutoLoadMore(true);
            setEnableScrollContentWhenLoaded(true);
            setScrollBoundaryDecider(new p004I1IL.IL1Iii() { // from class: com.drake.brv.PageRefreshLayout$upFetchEnabled$1
                @Override // p004I1IL.IL1Iii, p001I1ILII1.ILL
                public boolean canLoadMore(@Nullable View content) {
                    return super.canRefresh(content);
                }
            });
        } else {
            setEnableNestedScroll(false);
            setScrollBoundaryDecider(new p004I1IL.IL1Iii());
        }
        if (this.finishInflate) {
            reverseContentView();
        }
    }

    public final void showContent(boolean hasMore, @Nullable Object tag) {
        StateLayout stateLayout;
        if (this.trigger && this.stateChanged) {
            return;
        }
        if (this.stateEnabled && (stateLayout = this.stateLayout) != null) {
            stateLayout.showContent(tag);
        }
        finish$default(this, false, hasMore, 1, null);
    }

    public final void showEmpty(@Nullable Object tag) {
        StateLayout stateLayout;
        if (this.stateEnabled && (stateLayout = this.stateLayout) != null) {
            stateLayout.showEmpty(tag);
        }
        finish$default(this, false, false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showError(@org.jetbrains.annotations.Nullable java.lang.Object r3, boolean r4) {
        /*
            r2 = this;
            boolean r0 = r2.stateEnabled
            r1 = 0
            if (r0 == 0) goto L21
            if (r4 != 0) goto L19
            boolean r4 = r2.loaded
            if (r4 == 0) goto L19
            com.drake.statelayout.StateLayout r4 = r2.stateLayout
            if (r4 != 0) goto L11
            r4 = r1
            goto L15
        L11:
            com.drake.statelayout.Status r4 = r4.getStatus()
        L15:
            com.drake.statelayout.Status r0 = com.drake.statelayout.Status.CONTENT
            if (r4 == r0) goto L21
        L19:
            com.drake.statelayout.StateLayout r4 = r2.stateLayout
            if (r4 != 0) goto L1e
            goto L21
        L1e:
            r4.showError(r3)
        L21:
            r3 = 2
            r4 = 0
            finish$default(r2, r4, r4, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.PageRefreshLayout.showError(java.lang.Object, boolean):void");
    }

    public final void showLoading(@Nullable Object tag, boolean refresh) {
        StateLayout stateLayout;
        if (!this.stateEnabled || (stateLayout = this.stateLayout) == null) {
            return;
        }
        StateLayout.showLoading$default(stateLayout, tag, false, refresh, 2, null);
    }

    public final boolean trigger() {
        boolean z = this.trigger;
        boolean z2 = !z;
        this.trigger = z2;
        if (z) {
            this.stateChanged = false;
        }
        return z2;
    }

    private final void initializeState() {
        StateLayout stateLayout;
        if (StateConfig.getErrorLayout() == -1 && this.errorLayout == -1 && StateConfig.getEmptyLayout() == -1 && this.emptyLayout == -1 && StateConfig.getLoadingLayout() == -1 && this.loadingLayout == -1) {
            setStateEnabled(false);
            return;
        }
        if (this.stateLayout == null) {
            int i = this.stateLayoutId;
            if (i == -1) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                stateLayout = new StateLayout(context, null, 0, 6, null);
                removeView(this.refreshContent);
                stateLayout.addView(this.refreshContent);
                View view = this.refreshContent;
                Intrinsics.checkNotNull(view);
                stateLayout.setContent(view);
                setRefreshContent(stateLayout);
            } else {
                stateLayout = (StateLayout) findViewById(i);
            }
            this.stateLayout = stateLayout;
        }
        StateLayout stateLayout2 = this.stateLayout;
        if (stateLayout2 == null) {
            return;
        }
        stateLayout2.setEmptyLayout(getEmptyLayout());
        stateLayout2.setErrorLayout(getErrorLayout());
        stateLayout2.setLoadingLayout(getLoadingLayout());
        stateLayout2.onRefresh(new Function2<StateLayout, Object, Unit>() { // from class: com.drake.brv.PageRefreshLayout$initializeState$2$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(StateLayout stateLayout3, Object obj) {
                invoke2(stateLayout3, obj);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StateLayout onRefresh, @Nullable Object obj) {
                Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                if (this.this$0.realEnableRefresh) {
                    super/*com.scwang.smart.refresh.layout.SmartRefreshLayout*/.setEnableRefresh(false);
                }
                this.this$0.notifyStateChanged(RefreshState.Refreshing);
                PageRefreshLayout pageRefreshLayout = this.this$0;
                pageRefreshLayout.onRefresh(pageRefreshLayout);
            }
        });
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, com.scwang.smart.refresh.layout.api.RefreshLayout
    @NotNull
    public RefreshLayout finishLoadMore(int delayed, boolean success, boolean noMoreData) {
        Status status;
        super.finishLoadMore(delayed, success, noMoreData);
        if (this.realEnableLoadMore) {
            if (this.stateEnabled) {
                StateLayout stateLayout = this.stateLayout;
                if (stateLayout == null) {
                    status = null;
                } else {
                    status = stateLayout.getStatus();
                }
                if (status != Status.CONTENT) {
                    super.setEnableLoadMore(false);
                    return this;
                }
            }
            super.setEnableLoadMore(true);
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, com.scwang.smart.refresh.layout.api.RefreshLayout
    @NotNull
    public RefreshLayout finishRefresh(int delayed, boolean success, @Nullable Boolean noMoreData) {
        Status status;
        boolean z;
        super.finishRefresh(delayed, success, noMoreData);
        if (!this.mEnableLoadMoreWhenContentNotFull) {
            if (!Intrinsics.areEqual(noMoreData, Boolean.FALSE) && this.mFooterNoMoreData) {
                z = false;
            } else {
                z = true;
            }
            setEnableLoadMoreWhenContentNotFull(z);
        }
        if (this.realEnableLoadMore) {
            if (this.stateEnabled) {
                StateLayout stateLayout = this.stateLayout;
                if (stateLayout == null) {
                    status = null;
                } else {
                    status = stateLayout.getStatus();
                }
                if (status != Status.CONTENT) {
                    super.setEnableLoadMore(false);
                    return this;
                }
            }
            super.setEnableLoadMore(true);
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        reverseContentView();
    }

    @Override // com.scwang.smart.refresh.layout.SmartRefreshLayout, android.view.View
    public void onFinishInflate() {
        initialize$brv_release();
        super.onFinishInflate();
        this.finishInflate = true;
    }

    public final void refresh() {
        if (getState() == RefreshState.None) {
            notifyStateChanged(RefreshState.Refreshing);
            onRefresh(this);
        }
    }
}
